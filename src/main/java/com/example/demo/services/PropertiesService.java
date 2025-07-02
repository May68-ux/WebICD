//package com.example.demo.services;
//
//import com.example.demo.model.RecruitmentInfo;
//import org.springframework.stereotype.Service;
//
//import java.io.*;
//import java.nio.charset.StandardCharsets;
//import java.nio.file.*;
//import java.util.*;
//import java.util.stream.Collectors;
//
//@Service("propertiesService")
//public class PropertiesService {
//
//    private final Path filePath;
//
//    public PropertiesService() {
//        this.filePath = Paths.get(System.getProperty("user.dir"), "uploads", "manages.properties");
//    }
//
//    /**
//     * Load danh sách RecruitmentInfo từ file properties (key theo kiểu recruitment.1.title,...)
//     */
//    public List<RecruitmentInfo> loadRecruitmentInfos() throws IOException {
//        Properties props = new Properties();
//
//        if (!Files.exists(filePath)) {
//            return List.of();
//        }
//
//        try (InputStream in = Files.newInputStream(filePath)) {
//            props.load(new InputStreamReader(in, StandardCharsets.UTF_8));
//        }
//
//        // Lấy tất cả key recruitment.*
//        Map<String, String> map = props.entrySet().stream()
//                .filter(e -> e.getKey().toString().startsWith("recruitment."))
//                .collect(Collectors.toMap(
//                        e -> e.getKey().toString(),
//                        e -> e.getValue().toString()
//                ));
//
//        // Xác định số lượng tin tuyển dụng theo số lớn nhất trong các key recruitment.{index}.title
//        Set<Integer> indices = new HashSet<>();
//        for (String key : map.keySet()) {
//            // key dạng recruitment.{index}.title
//            String[] parts = key.split("\\.");
//            if (parts.length == 3) {
//                try {
//                    indices.add(Integer.parseInt(parts[1]));
//                } catch (NumberFormatException ignored) {}
//            }
//        }
//
//        List<RecruitmentInfo> result = new ArrayList<>();
//        for (Integer idx : indices) {
//            String prefix = "recruitment." + idx + ".";
//            String title = map.getOrDefault(prefix + "title", "");
//            String description = map.getOrDefault(prefix + "description", "");
//            String note = map.getOrDefault(prefix + "note", "");
//            // Giả sử nếu có description thì active=true, không thì false
//            boolean active = !description.isEmpty();
//
//            RecruitmentInfo info = new RecruitmentInfo();
//            info.setActive(active);
//            info.setTitleKey(title);         // Lưu value thực
//            info.setDescriptionKey(description);
//            info.setNoteKey(note);
//            result.add(info);
//        }
//
//        // Sắp xếp theo idx tăng dần (nếu cần)
//        result.sort(Comparator.comparing(info -> {
//            // Lấy số index từ titleKey, giả sử recruitment.{idx}.title => idx
//            // Nếu không parse được, cho về 0
//            try {
//                String t = info.getTitleKey();
//                // Bỏ qua nếu titleKey ko chứa index
//                // Thực ra titleKey là giá trị, không còn dạng key nữa rồi, nên bỏ qua sắp xếp ở đây hoặc giữ nguyên
//                return 0;
//            } catch (Exception e) {
//                return 0;
//            }
//        }));
//
//        return result;
//    }
//    
// // Lưu List<RecruitmentInfo> ra .properties
//    public void saveRecruitmentInfos(List<RecruitmentInfo> recruitments) throws IOException {
//        Properties props = new Properties();
//        if (Files.exists(filePath)) {
//            try (InputStream in = Files.newInputStream(filePath)) {
//                props.load(new InputStreamReader(in, StandardCharsets.UTF_8));
//            }
//        }
//        props.keySet().removeIf(k -> k.toString().startsWith("recruitment."));
//        for (int i = 0; i < recruitments.size(); i++) {
//            int id = i + 1;
//            RecruitmentInfo r = recruitments.get(i);
//            props.setProperty("recruitment." + id + ".title", r.getTitleKey());
//            props.setProperty("recruitment." + id + ".description", r.getDescriptionKey());
//            props.setProperty("recruitment." + id + ".note", r.getNoteKey());
//        }
//        try (OutputStream out = Files.newOutputStream(filePath)) {
//            props.store(new OutputStreamWriter(out, StandardCharsets.UTF_8), "Recruitment updated");
//        }
//    }
//}
