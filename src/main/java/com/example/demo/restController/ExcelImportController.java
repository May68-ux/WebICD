package com.example.demo.restController;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.services.application.ExcelImportService;

@RestController
@RequestMapping("/api/import")
public class ExcelImportController {

    @Autowired
    private ExcelImportService excelImportService;

    @PostMapping("/saveData")
    public ResponseEntity<String> importExcel(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("Vui lòng chọn file Excel");
        }

        excelImportService.importDMLoaiContFromExcel(file);
        excelImportService.importDMCangFromExcel(file);
        excelImportService.importDMHangTauFromExcel(file);
        excelImportService.importDMTauFromExcel(file);
        return ResponseEntity.ok("Import thành công!");
    }
    
    
}

