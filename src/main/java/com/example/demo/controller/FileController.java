package com.example.demo.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.UploadedFile;
import com.example.demo.services.application.FileScannerService;
import com.example.demo.utils.FileValidator;

import jakarta.servlet.http.HttpServletResponse;

@Controller
public class FileController {

	private final FileScannerService fileScannerService;

	public FileController(FileScannerService fileScannerService) {
		this.fileScannerService = fileScannerService;
	}

	@GetMapping("/files")
	public String listFiles(Model model) {
		List<UploadedFile> files = fileScannerService.scanFiles();
		model.addAttribute("files", files);
		return "download";
	}

	@GetMapping("/files/{fileName}/download")
	public void download(@PathVariable String fileName, HttpServletResponse response) throws IOException {

		if (!FileValidator.isSafeFileName(fileName)) {
			sendErrorResponse(response, HttpServletResponse.SC_BAD_REQUEST, "Tên file không hợp lệ!");
			return;
		}

		Optional<UploadedFile> optionalFile = findFileByName(fileName);

		if (optionalFile.isEmpty()) {
			sendErrorResponse(response, HttpServletResponse.SC_NOT_FOUND, "File không tồn tại!");
			return;
		}

		UploadedFile file = optionalFile.get();
		Path filePath = Path.of(file.getUploadPath());

		if (!Files.exists(filePath)) {
			sendErrorResponse(response, HttpServletResponse.SC_NOT_FOUND, "File không tồn tại!");
			return;
		}

		sendFileResponse(response, file, filePath);
	}

	private Optional<UploadedFile> findFileByName(String fileName) {
		return fileScannerService.scanFiles().stream().filter(f -> f.getFileName().equalsIgnoreCase(fileName))
				.findFirst();
	}

	private void sendErrorResponse(HttpServletResponse response, int status, String message) throws IOException {
		response.setStatus(status);
		response.getWriter().write(message);
	}

	private void sendFileResponse(HttpServletResponse response, UploadedFile file, Path filePath) throws IOException {
		response.setContentType(file.getFileType());
		response.setHeader("Content-Disposition", "attachment; filename=\"" + file.getFileName() + "\"");
		Files.copy(filePath, response.getOutputStream());
		response.getOutputStream().flush();
	}
}
