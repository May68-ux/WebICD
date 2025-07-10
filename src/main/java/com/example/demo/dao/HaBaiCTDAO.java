package com.example.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.HaBaiCT;
import com.example.demo.model.id.HaBaiCT_Key;

public interface HaBaiCTDAO extends JpaRepository<HaBaiCT, HaBaiCT_Key>{
	 
	 @Query("SELECT h FROM HaBaiCT h WHERE h.haBai.khachHang.maKH = :maKH")
	 List<HaBaiCT> findByKhachHangMaKH(@Param("maKH") String maKH);


}
