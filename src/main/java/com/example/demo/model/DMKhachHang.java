package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "\"tblDMKhachHang\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DMKhachHang {
	
	@Id
	@Column(name = "\"MaKH\"", length = 20, nullable = false)
	String maKH;
	
	@Column(name = "\"TenCT\"", length = 50, nullable = false, columnDefinition = "nvarchar(50)")
	String tenCT;
	
	@Column(name = "\"DiaChi\"", length = 100, columnDefinition = "nvarchar(100)")
	String diaChi;
	
	@Column(name = "\"MST\"", length = 20)
	String MST;
	
	@Column(name = "\"LienHe\"", length = 	50, columnDefinition = "nvarchar(50)")
	String lienHe;
	
	@Column(name = "\"DienThoai\"", length = 50)
	@JsonIgnore
	String dienThoai;
	
	@Column(name = "\"Email\"", length = 50, columnDefinition = "nvarchar(50)")
	@JsonIgnore
	String email;
	
	@Column(name = "\"TrangThai\"")
	Integer trangThai;
}
