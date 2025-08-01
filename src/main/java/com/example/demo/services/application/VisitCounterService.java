package com.example.demo.services.application;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;

@Service("visitCounterService")
public class VisitCounterService {

	private final ObjectMapper objectMapper = new ObjectMapper();
//	private final Path storagePath = Paths.get("uploads/visit-count.json");
	private final Path storagePath;
	private long visitCount = 0L;

//	public VisitCounterService() {
//		loadFromFile(); // Load dữ liệu khi khởi động
//	}
	
    public VisitCounterService(@Value("${visit-count-path:/tmp/uploads/visit-count.json}") String visitCountPathStr) throws IOException {
        this.storagePath = Paths.get(visitCountPathStr);
        ensureFileExists(storagePath);
        loadFromFile();
    }

    private void ensureFileExists(Path path) throws IOException {
        if (!Files.exists(path.getParent())) {
            Files.createDirectories(path.getParent());
        }
        if (!Files.exists(path)) {
            Files.createFile(path);
            Files.writeString(path, "0"); // Khởi tạo count = 0
        }
    }

	public synchronized long incrementAndGet() {
		visitCount++;
		saveToFile();
		return visitCount;
	}

	public long getVisitCount() {
		return visitCount;
	}

	private void loadFromFile() {
		try {
			if (Files.exists(storagePath)) {
				visitCount = objectMapper.readValue(storagePath.toFile(), Long.class);
			}
		} catch (IOException e) {
			System.err.println("⚠️ Không thể load file lượt truy cập: " + e.getMessage());
		}
	}

	private void saveToFile() {
		try {
			Files.createDirectories(storagePath.getParent()); // Tạo thư mục nếu chưa có
			objectMapper.writeValue(storagePath.toFile(), visitCount);
		} catch (IOException e) {
			System.err.println("⚠️ Không thể ghi file lượt truy cập: " + e.getMessage());
		}
	}
}