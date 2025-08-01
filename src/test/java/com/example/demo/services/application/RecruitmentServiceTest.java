package com.example.demo.services.application;

import com.example.demo.dto.RecruitmentInfo;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;


import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;


import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class RecruitmentServiceTest {

    private RecruitmentService recruitmentService;

    @TempDir
    Path tempDir;

    private File recruitmentFile;
    
    private static Validator validator;

    @BeforeAll
    static void setUpAll() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @BeforeEach
    void setUp() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        recruitmentFile = tempDir.resolve("recruitment.json").toFile();
        // Tạo file rỗng ban đầu
        if (!recruitmentFile.exists()) recruitmentFile.createNewFile();

        recruitmentService = new RecruitmentService(objectMapper) {
            @Override
            public List<RecruitmentInfo> getRecruitments() {
                try {
                    if (!recruitmentFile.exists() || recruitmentFile.length() == 0)
                        return new ArrayList<>();
                    List<RecruitmentInfo> list = objectMapper.readValue(
                            recruitmentFile,
                            objectMapper.getTypeFactory().constructCollectionType(List.class, RecruitmentInfo.class));
                    return list == null ? new ArrayList<>() : new ArrayList<>(list); // ensure mutable
                } catch (IOException e) {
                    return new ArrayList<>();
                }
            }

            @Override
            public void saveOrUpdateRecruitment(RecruitmentInfo recruitment) {
                List<RecruitmentInfo> list = getRecruitments();
                if (recruitment.getId() == null || recruitment.getId() == 0) {
                    int newId = list.stream().mapToInt(r -> r.getId() != null ? r.getId() : 0).max().orElse(0) + 1;
                    recruitment.setId(newId);
                    list.add(recruitment);
                } else {
                    // chuyển đổi sang mutable list vì .toList() trả về immutable list
                    List<RecruitmentInfo> updated = new ArrayList<>();
                    for (RecruitmentInfo r : list) {
                        if (r.getId().equals(recruitment.getId())) {
                            updated.add(recruitment);
                        } else {
                            updated.add(r);
                        }
                    }
                    list = updated;
                }

                try {
                    objectMapper.writerWithDefaultPrettyPrinter().writeValue(recruitmentFile, list);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void deleteRecruitmentById(Integer id) {
                List<RecruitmentInfo> updated = new ArrayList<>();
                for (RecruitmentInfo r : getRecruitments()) {
                    if (!r.getId().equals(id)) {
                        updated.add(r);
                    }
                }
                try {
                    objectMapper.writerWithDefaultPrettyPrinter().writeValue(recruitmentFile, updated);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        };
    }

    @Test
    void testSaveAndGetRecruitment() {
        RecruitmentInfo info = new RecruitmentInfo(true, "Title", "Desc", "Note", null, "Dev");
        recruitmentService.saveOrUpdateRecruitment(info);

        List<RecruitmentInfo> result = recruitmentService.getRecruitments();
        assertEquals(1, result.size());
        assertEquals("Title", result.get(0).getTitleKey());
    }

    @Test
    void testUpdateRecruitment() {
        RecruitmentInfo info = new RecruitmentInfo(true, "Original", "Desc", "Note", null, "Tester");
        recruitmentService.saveOrUpdateRecruitment(info);

        RecruitmentInfo saved = recruitmentService.getRecruitments().get(0);
        saved.setTitleKey("Updated");
        recruitmentService.saveOrUpdateRecruitment(saved);

        RecruitmentInfo updated = recruitmentService.getRecruitments().get(0);
        assertEquals("Updated", updated.getTitleKey());
    }

    @Test
    void testDeleteRecruitment() {
        RecruitmentInfo info = new RecruitmentInfo(true, "ToDelete", "Desc", "Note", null, "HR");
        recruitmentService.saveOrUpdateRecruitment(info);

        Integer id = recruitmentService.getRecruitments().get(0).getId();
        recruitmentService.deleteRecruitmentById(id);

        List<RecruitmentInfo> result = recruitmentService.getRecruitments();
        assertTrue(result.isEmpty());
        
        
    }
    

    @Test
    void whenPositionIsBlank_thenValidationFails() {
        RecruitmentInfo recruitment = new RecruitmentInfo();
        recruitment.setPosition(""); // blank position
        recruitment.setTitleKey("Valid Title");
        recruitment.setDescription("Valid Description");

        Set<ConstraintViolation<RecruitmentInfo>> violations = validator.validate(recruitment);
        assertFalse(violations.isEmpty());

        boolean found = violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("position"));
        assertTrue(found, "Expected validation error on 'position'");
        
        violations.forEach(v -> System.out.println(v.getPropertyPath() + ": " + v.getMessage()));

    }

    @Test
    void whenTitleIsNull_thenValidationFails() {
        RecruitmentInfo recruitment = new RecruitmentInfo();
        recruitment.setPosition("Developer");
        recruitment.setTitleKey(null); // null title
        recruitment.setDescription("Valid Description");

        Set<ConstraintViolation<RecruitmentInfo>> violations = validator.validate(recruitment);
        assertFalse(violations.isEmpty());

        boolean found = violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("titleKey"));
        assertTrue(found, "Expected validation error on 'titleKey'");
        
        violations.forEach(v -> System.out.println(v.getPropertyPath() + ": " + v.getMessage()));

    }

    @Test
    void whenDescriptionIsEmpty_thenValidationFails() {
        RecruitmentInfo recruitment = new RecruitmentInfo();
        recruitment.setPosition("Developer");
        recruitment.setTitleKey("Title");
        recruitment.setDescription(""); // empty description

        Set<ConstraintViolation<RecruitmentInfo>> violations = validator.validate(recruitment);
        assertFalse(violations.isEmpty());

        boolean found = violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("description"));
        assertTrue(found, "Expected validation error on 'description'");
        
        violations.forEach(v -> System.out.println(v.getPropertyPath() + ": " + v.getMessage()));

    }
    
    @Test
    void whenTitleTooLong_thenValidationFails() {
        RecruitmentInfo recruitment = new RecruitmentInfo();
        recruitment.setPosition("Developer");
        recruitment.setDescription("Valid description");
        recruitment.setTitleKey("A".repeat(300)); // quá 255 ký tự

        Set<ConstraintViolation<RecruitmentInfo>> violations = validator.validate(recruitment);
        assertFalse(violations.isEmpty());
        boolean found = violations.stream()
            .anyMatch(v -> v.getPropertyPath().toString().equals("titleKey") &&
                           v.getMessage().contains("less than 255 characters"));
        assertTrue(found);
        
        violations.forEach(v -> System.out.println(v.getPropertyPath() + ": " + v.getMessage()));

    }

}
