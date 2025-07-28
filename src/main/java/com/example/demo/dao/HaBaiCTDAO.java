package com.example.demo.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.HaBaiCT;
import com.example.demo.model.id.HaBaiCT_Key;

public interface HaBaiCTDAO extends JpaRepository<HaBaiCT, HaBaiCT_Key> {

//	 @Query("SELECT h FROM HaBaiCT h WHERE h.haBai.khachHang.maKH = :maKH")
//	 List<HaBaiCT> findByKhachHangMaKH(@Param("maKH") String maKH);

	// Lấy tất cả bản ghi chưa xóa
	@Query("SELECT h FROM HaBaiCT h WHERE h.deleted = false")
	List<HaBaiCT> findAllActive();

	// Lấy bản ghi theo khóa chính nếu chưa xóa
	@Query("SELECT h FROM HaBaiCT h WHERE h.id = :id AND h.soCont = :soCont AND h.deleted = false")
	Optional<HaBaiCT> findActiveById(@Param("id") String id, @Param("soCont") String soCont);

	// Lấy bản ghi theo mã khách hàng chưa xóa
	@Query("SELECT h FROM HaBaiCT h WHERE h.haBai.khachHang.maKH = :maKH AND h.deleted = false")
	List<HaBaiCT> findByKhachHangMaKH(@Param("maKH") String maKH);
}
