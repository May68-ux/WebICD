package com.example.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.DMCang;

public interface DMCangDAO extends JpaRepository<DMCang, String> {

	@Query("SELECT l FROM DMCang l WHERE l.maCang LIKE LOWER(CONCAT('%', :keyword, '%')) "
			+ "OR LOWER(l.tenCang) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	List<DMCang> searchByKeyword(@Param("keyword") String keyword);

	
	List<DMCang> findTop10ByOrderByMaCangAsc();


}
