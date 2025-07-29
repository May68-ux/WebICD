package com.example.demo.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HaBaiCTDTO {
	private String id;
	private String soCont;
	private String maHT; // Hãng tàu
	private String loaiCont; // Loại container
	private Integer MGW;
	private Integer Tare;
	private Integer VGM;
	private String booking;
	private String loaiHang;
	private String tau;
	private String chuyen;
	private String cangDich;
	private String cangCT;
	private String seal;
	private String idNhap;
	private LocalDateTime ngayHa;
	private Boolean daGetin;
	private Boolean deleted;
}
