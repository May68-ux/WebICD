package com.example.demo.services.application;

import com.example.demo.dto.RecruitmentInfo;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecruitmentService {

	private final ObjectMapper objectMapper;
	private final Path recruitmentJsonPath;

//	public RecruitmentService(ObjectMapper objectMapper) {
//		this.objectMapper = objectMapper;
//		this.recruitmentJsonPath = Paths.get(System.getProperty("user.dir"), "uploads", "recruitment.json");
//	}
	public RecruitmentService(ObjectMapper objectMapper,
			@Value("${recruitment.json-path}") String recruitmentJsonPathStr) throws IOException {
		this.objectMapper = objectMapper;
		this.recruitmentJsonPath = Paths.get(recruitmentJsonPathStr);
		ensureFileExists(this.recruitmentJsonPath);
	}

	private void ensureFileExists(Path path) throws IOException {
		if (!Files.exists(path.getParent())) {
			Files.createDirectories(path.getParent());
		}
		if (!Files.exists(path)) {
			Files.createFile(path);
			Files.writeString(path, "[]"); // Mảng JSON rỗng mặc định
		}
	}

	public List<RecruitmentInfo> getRecruitments() {
		try {
			File file = recruitmentJsonPath.toFile();
			if (!file.exists()) {
				return new ArrayList<>();
			}
			return objectMapper.readValue(file, new TypeReference<List<RecruitmentInfo>>() {
			});
		} catch (IOException e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	public RecruitmentInfo getRecruitmentById(Integer id) {
		return getRecruitments().stream().filter(r -> r.getId() != null && r.getId().equals(id)).findFirst()
				.orElse(new RecruitmentInfo());
	}

	public void saveOrUpdateRecruitment(RecruitmentInfo recruitment) {
		List<RecruitmentInfo> recruitments = getRecruitments();

		if (recruitment.getId() == null || recruitment.getId() == 0) {
			Integer newId = recruitments.stream().filter(r -> r.getId() != null).mapToInt(RecruitmentInfo::getId).max()
					.orElse(0) + 1;
			recruitment.setId(newId);
			recruitments.add(recruitment);
		} else {
			recruitments = recruitments.stream().map(r -> r.getId().equals(recruitment.getId()) ? recruitment : r)
					.collect(Collectors.toList());
		}

		try {
			objectMapper.writerWithDefaultPrettyPrinter().writeValue(recruitmentJsonPath.toFile(), recruitments);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void deleteRecruitmentById(Integer id) {
		List<RecruitmentInfo> recruitments = getRecruitments().stream().filter(r -> !r.getId().equals(id))
				.collect(Collectors.toList());

		try {
			objectMapper.writerWithDefaultPrettyPrinter().writeValue(recruitmentJsonPath.toFile(), recruitments);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
