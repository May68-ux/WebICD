package com.example.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.DMLoaiCont;

public interface DMLoaiContDAO extends JpaRepository<DMLoaiCont, String>{

	@Query("SELECT l FROM DMLoaiCont l WHERE l.maSo LIKE LOWER(CONCAT('%', :keyword, '%')) "
			+ "OR LOWER(l.ISO) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	List<DMLoaiCont> searchByKeyword(@Param("keyword") String keyword);

}
