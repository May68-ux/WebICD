package com.example.demo.model;


import com.example.demo.model.id.DMSoPhieu_HB_Key;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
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
@IdClass(DMSoPhieu_HB_Key.class)
public class DMSoPhieu_HB {
	
	
	@Id
    @Column(name = "\"MaKH\"", length = 20, nullable = false)
    private String maKH;
	
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"KhachHangJS\"", referencedColumnName = "\"MaKH\"", insertable = false, updatable = false)
	private DMKhachHang khachHang;
	
	@Id
	@Column(name = "\"Nam\"", columnDefinition = "int")
	Integer nam;
	
	@Id
	@Column(name = "\"Thang\"", columnDefinition = "tinyint")
	Integer thang;
	
	@Column(name = "\"SoCuoi\"", columnDefinition = "int")
	Integer soCuoi;

}
