package com.example.demo.model;

import java.time.LocalDateTime;

import com.example.demo.model.id.HaBaiCT_Key;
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
@Table(name = "\"tblHaBaiCT\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
@IdClass(HaBaiCT_Key.class)
public class HaBaiCT {
	
	@Id
	@Column(name = "\"id\"", length = 40, nullable = false)
	String id;
	
	@JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"id\"", referencedColumnName = "\"id\"", insertable = false, updatable = false)
	private DMHaBai haBai;
	
	@Id
	@Column(name = "\"SoCont\"", length = 11, nullable = false)
	String soCont;
	
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"MaHT\"", referencedColumnName = "\"MaHT\"")
	private DMHangTau hangTau;
	
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"LoaiCont\"", referencedColumnName = "\"MaSo\"")
	private DMLoaiCont loaiCont;
	
	
	@Column(name = "\"MGW\"", nullable = false)
	Integer MGW;
	
	@Column(name = "\"Tare\"", nullable = false)
	Integer Tare;
	
	@Column(name = "\"VGM\"", nullable = false)
	Integer VGM;
	
	@Column(name = "\"Booking\"", length = 20, nullable = false)
	String booking;
	
	@Column(name = "\"LoaiHang\"", length = 50, nullable = false, columnDefinition = "nvarchar(50)")
	String loaiHang;
	
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"Tau\"", referencedColumnName = "\"MaTau\"")
	private DMTau tau;
	
	@Column(name = "\"Chuyen\"", length = 10, nullable = false)
	String chuyen;
	
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"CangDich\"", referencedColumnName = "\"MaCang\"")
	private DMCang cangDich;
	
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "\"CangCT\"", referencedColumnName = "\"MaCang\"")
	private DMCang cangCT;

	
	@Column(name = "\"Seal\"", length = 20)
	String seal;
	
	@Column(name = "\"IDNhap\"", length = 20)
	String idNhap;
	
	@Column(name = "\"NgayHa\"")
	LocalDateTime ngayHa;
	
	@Column(name = "\"DaGetIn\"")
	Boolean daGetin;
	
	
	
	

}
