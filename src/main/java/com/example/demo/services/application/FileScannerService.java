package com.example.demo.services.application;

import com.example.demo.dto.UploadedFile;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class FileScannerService {

	@Value("${file.upload-folder}")
	private String folderPath;

	@Value("${file.metadata-json-path}")
	private String metadataJsonPath;

	private final ObjectMapper objectMapper = new ObjectMapper();
	private List<UploadedFile> cachedFiles = new ArrayList<>();

	@PostConstruct
	public void init() throws IOException {
		refreshMetadata();
	}

	@Scheduled(fixedDelay = 10000)
	public void scheduledRefresh() throws IOException {
		refreshMetadata();
	}

	public synchronized List<UploadedFile> scanFiles() {
		return cachedFiles;
	}

	public synchronized void refreshMetadata() throws IOException {
		File folder = new File(folderPath);
		if (!folder.exists() || !folder.isDirectory()) {
			throw new IOException("Upload folder not found: " + folderPath);
		}

		File[] files = folder.listFiles();
		List<UploadedFile> fileList = new ArrayList<>();
		long id = 1;

		if (files != null) {
			for (File file : files) {
				if (file.isFile()) {
					UploadedFile f = new UploadedFile();
					f.setId(id++);
					f.setFileName(file.getName());
					f.setFileType(getMimeType(file));
					f.setUploadDate(new Date(file.lastModified()));
					f.setUploadPath(file.getAbsolutePath());
					f.setFileCategory(getFileCategory(file));
					fileList.add(f);
				}
			}
		}

		File metadataFile = new File(metadataJsonPath);
		metadataFile.getParentFile().mkdirs();
		objectMapper.writerWithDefaultPrettyPrinter().writeValue(metadataFile, fileList);
		cachedFiles = fileList;
	}

	private String getMimeType(File file) {
		try {
			String type = Files.probeContentType(file.toPath());
			return type != null ? type : "application/octet-stream";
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
			return "Image";
		if (name.endsWith(".zip") || name.endsWith(".rar"))
			return "Archive";
		if (name.endsWith(".txt"))
			return "Text";
		if (name.endsWith(".mp4"))
			return "Video";
		if (name.endsWith(".json"))
			return "JSON";
		return "Other";
	}
}
