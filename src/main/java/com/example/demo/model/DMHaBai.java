package com.example.demo.model;

import java.time.LocalDateTime;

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
@Table(name = "\"tblDMHaBai\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DMHaBai {
	
	@Id
	@Column(name = "\"id\"", length = 40, nullable = false)
	String id;
	
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"MaKH\"", referencedColumnName = "\"MaKH\"")
    private DMKhachHang khachHang;
	
	@Column(name = "\"TenKH\"", length = 50, nullable = false, columnDefinition = "nvarchar(50)")
	String tenKH;
	
	@Column(name = "\"IPClient\"", length = 20, nullable = false)
	String IPClient;
	
	@JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"UserID\"", referencedColumnName = "\"id\"")
    private DMLogin dmLogin;
	
	@Column(name = "\"NgayHT\"", nullable = false)
	LocalDateTime ngayHT;
	
	@Column(name = "\"TrangThai\"", nullable = false)
	Boolean trangThai;
}
