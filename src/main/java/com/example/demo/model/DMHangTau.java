package com.example.demo.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "\"tblDMHangTau\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DMHangTau {
	
	@Id
	@Column(name = "\"MaHT\"", length = 3, nullable = false)
	String maHT;
	
	@Column(name = "\"TenHT\"", length = 50, nullable = false, columnDefinition = "nvarchar(50)")
	String tenHT;

}
