package com.example.demo.services.application;

import org.springframework.scheduling.annotation.Scheduled;

import com.example.demo.dto.UploadedFile;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service("fileScanService")
public class FileScannerService {

	@Scheduled(fixedDelay = 5000) // 5s
	public void scheduledRefresh() throws IOException {
		refreshMetadata();
	}

//	@Value("${file.upload-folder:/app/upload}")
//	private String folderPath;
//
//	@Value("${file.metadata-json-path}")
//	private String metadataJsonPath;

	@Value("${file.upload-folder:/tmp/uploads}")
	private String folderPath;

	@Value("${file.metadata-json-path:/tmp/uploads/files.json}")
	private String metadataJsonPath;

	private final ObjectMapper objectMapper = new ObjectMapper();

	private List<UploadedFile> cachedFiles = new ArrayList<>();

//
//	@PostConstruct
//	public void init() throws IOException {
//		
//		// Khi khởi động: scan folder và ghi metadata vào json
//		refreshMetadata();
//		System.out.println("=== Upload folder being used: " + folderPath);
//
//	}
	@PostConstruct
	public void init() throws IOException {
		ensureMetadataFileExists();
		refreshMetadata();
		System.out.println("=== Upload folder being used: " + folderPath);
	}

	private void ensureMetadataFileExists() throws IOException {
		Path metadataPath = Paths.get(metadataJsonPath);
		if (!Files.exists(metadataPath.getParent())) {
			Files.createDirectories(metadataPath.getParent());
		}
		if (!Files.exists(metadataPath)) {
			Files.createFile(metadataPath);
			Files.writeString(metadataPath, "[]"); // Mảng JSON rỗng
		}
	}

	public synchronized List<UploadedFile> scanFiles() {
		// Trả về cached files đọc từ json
		return cachedFiles;
	}

	// Scan thư mục và cập nhật metadata file json
	public synchronized void refreshMetadata() throws IOException {
		File folder = new File(folderPath);

		if (!folder.exists() || !folder.isDirectory()) {
			throw new IOException("Upload folder không tồn tại hoặc không phải thư mục: " + folderPath);
		}

		File[] files = folder.listFiles();
		List<UploadedFile> fileList = new ArrayList<>();

		if (files != null) {
			long id = 1;
			for (File file : files) {
				if (file.isFile()) {
					UploadedFile uploadedFile = new UploadedFile();
					uploadedFile.setId(id++);
					uploadedFile.setFileName(file.getName());
					uploadedFile.setFileType(getMimeType(file));
					uploadedFile.setUploadPath(file.getAbsolutePath());
					uploadedFile.setUploadDate(new Date(file.lastModified()));
					uploadedFile.setFileCategory(getFileCategory(file));

					fileList.add(uploadedFile);
				}
			}
		}

		// Lưu vào files.json
		File metadataFile = new File(metadataJsonPath);
		metadataFile.getParentFile().mkdirs(); // tạo thư mục cha nếu chưa có
		objectMapper.writerWithDefaultPrettyPrinter().writeValue(metadataFile, fileList);

		// Cập nhật cache
		cachedFiles = fileList;
	}

	// Đọc metadata từ file JSON (nếu cần)
	public synchronized void loadMetadataFromJson() throws IOException {
		File metadataFile = new File(metadataJsonPath);
		if (metadataFile.exists()) {
			cachedFiles = objectMapper.readValue(metadataFile, new TypeReference<List<UploadedFile>>() {
			});
		} else {
			cachedFiles = new ArrayList<>();
		}
	}

	private String getMimeType(File file) {
		try {
			String mimeType = Files.probeContentType(file.toPath());
			return mimeType != null ? mimeType : "application/octet-stream";
		} catch (Exception e) {
			return "application/octet-stream";
		}
	}

	private String getFileCategory(File file) {
		String name = file.getName().toLowerCase();

		if (name.endsWith(".pdf"))
			return "PDF";
		if (name.endsWith(".doc") || name.endsWith(".docx"))
			return "Word";
		if (name.endsWith(".xls") || name.endsWith(".xlsx"))
			return "Excel";
		if (name.endsWith(".ppt") || name.endsWith(".pptx"))
			return "PowerPoint";
		if (name.endsWith(".jpg") || name.endsWith(".jpeg") || name.endsWith(".png") || name.endsWith(".gif"))
			return "Picture";
		if (name.endsWith(".zip") || name.endsWith(".rar"))
			return "WinRAR archive";
		if (name.endsWith(".txt"))
			return "Text Document";
		if (name.endsWith(".mp4"))
			return "MP4 Video";
		if (name.endsWith(".json"))
			return "JSON File";

		return "Other";
	}

}
