package com.example.demo.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DMHaBaiDTO {
	private String id;
    private String maKH;
    private String tenKH;
    private String ipClient;
    private String userId;
    private LocalDateTime ngayHT;
    private Boolean trangThai;
    private List<HaBaiCTDTO> haBaiCTs;
}
