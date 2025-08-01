package com.example.demo.services.application;

import com.example.demo.dto.RecruitmentInfo;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecruitmentService {

    private final ObjectMapper objectMapper;
    private final File recruitmentFile;

    public RecruitmentService(ObjectMapper objectMapper, @Value("${recruitment.json-path}") String recruitmentJsonPath) {
        this.objectMapper = objectMapper;
        this.recruitmentFile = new File(recruitmentJsonPath);
    }

    public List<RecruitmentInfo> getRecruitments() {
        try {
            if (!recruitmentFile.exists()) {
                return new ArrayList<>();
            }
            return objectMapper.readValue(recruitmentFile, new TypeReference<List<RecruitmentInfo>>() {});
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public RecruitmentInfo getRecruitmentById(Integer id) {
        return getRecruitments().stream()
                .filter(r -> r.getId() != null && r.getId().equals(id))
                .findFirst()
                .orElse(new RecruitmentInfo());
    }

    public void saveOrUpdateRecruitment(RecruitmentInfo recruitment) {
        List<RecruitmentInfo> recruitments = getRecruitments();
        if (recruitment.getId() == null || recruitment.getId() == 0) {
            int newId = recruitments.stream()
                    .mapToInt(r -> r.getId() != null ? r.getId() : 0)
                    .max()
                    .orElse(0) + 1;
            recruitment.setId(newId);
            recruitments.add(recruitment);
        } else {
            recruitments = recruitments.stream()
                    .map(r -> r.getId().equals(recruitment.getId()) ? recruitment : r)
                    .collect(Collectors.toList());
        }

        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(recruitmentFile, recruitments);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteRecruitmentById(Integer id) {
        List<RecruitmentInfo> updatedList = getRecruitments().stream()
                .filter(r -> !r.getId().equals(id))
                .collect(Collectors.toList());
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(recruitmentFile, updatedList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
