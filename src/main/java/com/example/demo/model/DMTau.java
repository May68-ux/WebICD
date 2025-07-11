package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "\"tblDMTau\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DMTau {
	
	@Id
	@Column(name = "\"MaTau\"", length = 20, nullable = false)
	String maTau;
	
	@Column(name = "\"TenTau\"", length = 50, nullable = false, columnDefinition = "nvarchar(50)")
	String tenTau;
	
	@JsonProperty("CSign")
	@Column(name = "\"CSign\"", length = 10)
	String CSign;
}
