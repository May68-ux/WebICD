package com.example.demo.services.application;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;

@Service
public class VisitCounterService {

	private final ObjectMapper objectMapper = new ObjectMapper();
	private final File visitCountFile;

	private long visitCount = 0L;

	public VisitCounterService(@Value("${visit-count-path}") String visitCountPath) {
		this.visitCountFile = new File(visitCountPath);
		loadFromFile();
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
			if (visitCountFile.exists()) {
				visitCount = objectMapper.readValue(visitCountFile, Long.class);
			}
		} catch (IOException e) {
			System.err.println("⚠️ Error loading visit count: " + e.getMessage());
		}
	}

	private void saveToFile() {
		try {
			visitCountFile.getParentFile().mkdirs();
			objectMapper.writeValue(visitCountFile, visitCount);
		} catch (IOException e) {
			System.err.println("⚠️ Error saving visit count: " + e.getMessage());
		}
	}
}
