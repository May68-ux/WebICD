package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "\"tblDMLoaiCont\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DMLoaiCont {
	
	@Id
	@Column(name = "\"MaSo\"", length = 4, nullable = false)
	String maSo;
	
	@Column(name = "\"ISO\"", length = 4, nullable = false)
	String ISO;
	
	@Column(name = "\"KichThuoc\"", nullable = false)
	Integer kichThuoc;
	
	@Column(name = "\"GhiChu\"", length = 50, columnDefinition = "nvarchar(50)")
	String ghiChu;

}
