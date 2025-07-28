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
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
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
	@Pattern(regexp = "^[A-Z]{4}\\d{7}$", message = "Số Cont phải có định dạng 4 chữ cái đầu tiên và 7 chữ số sau cùng")
	@NotBlank(message = "Số Cont không được để trống")
	String soCont;

	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "\"MaHT\"", referencedColumnName = "\"MaHT\"")
	@NotNull(message = "Hãng tàu không được để trống")
	private DMHangTau hangTau;

	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "\"LoaiCont\"", referencedColumnName = "\"MaSo\"")
	@NotNull(message = "Loại cont không được để trống")
	private DMLoaiCont loaiCont;

	@Column(name = "\"MGW\"", nullable = false)
	@NotNull(message = "MGW không được để trống")
	@Min(value = 0, message = "MGW phải lớn hơn hoặc bằng 0")
	Integer MGW;

	@Column(name = "\"Tare\"", nullable = false)
	@NotNull(message = "Tare không được để trống")
	@Min(value = 0, message = "Tare phải lớn hơn hoặc bằng 0")
	Integer Tare;

	@Column(name = "\"VGM\"", nullable = false)
	@NotNull(message = "VGM không được để trống")
	@Min(value = 0, message = "VGM phải lớn hơn hoặc bằng 0")
	Integer VGM;

	@Column(name = "\"Booking\"", length = 20, nullable = false)
	@NotBlank(message = "Booking không được để trống")
	String booking;

	@Column(name = "\"LoaiHang\"", length = 50, nullable = false, columnDefinition = "nvarchar(50)")
	@NotBlank(message = "Loại hàng không được để trống")
	String loaiHang;

	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "\"Tau\"", referencedColumnName = "\"MaTau\"")
	@NotNull(message = "Tàu không được để trống")
	private DMTau tau;

	@Column(name = "\"Chuyen\"", length = 10, nullable = false)
	@NotBlank(message = "Chuyến không được để trống")
	String chuyen;

	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "\"CangDich\"", referencedColumnName = "\"MaCang\"")
	@NotNull(message = "Cảng đích không được để trống")
	private DMCang cangDich;

	@Column(name = "\"CangCT\"", nullable = false, columnDefinition = "nvarchar(50)")
	@NotBlank(message = "Cảng chuyển tải không được để trống")
	private String cangCT;

	@Column(name = "\"Seal\"", length = 20)
	String seal;

	@Column(name = "\"IDNhap\"", length = 20)
	String idNhap;

	@Column(name = "\"NgayHa\"")
	LocalDateTime ngayHa;

	@Column(name = "\"DaGetIn\"")
	Boolean daGetin;

	@Column(name = "Deleted", nullable = false, columnDefinition = "bit default 0")
	private Boolean deleted;

}
