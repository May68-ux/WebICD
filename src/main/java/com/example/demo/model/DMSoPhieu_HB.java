package com.example.demo.model;


import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "\"tblDMSoPhieu_HB\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DMSoPhieu_HB {
	
	
	@Id
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"MaKH\"", referencedColumnName = "\"MaKH\"")
	private DMKhachHang maKH;
	
	
	@Column(name = "\"Nam\"", columnDefinition = "int")
	Integer nam;
	
	@Column(name = "\"Thang\"", columnDefinition = "tinyint")
	Integer thang;
	
	@Column(name = "\"SoCuoi\"", columnDefinition = "int")
	Integer soCuoi;

}
