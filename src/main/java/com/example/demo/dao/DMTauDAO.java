package com.example.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.DMTau;

public interface DMTauDAO extends JpaRepository<DMTau, String>{


	@Query("SELECT l FROM DMTau l WHERE l.maTau LIKE LOWER(CONCAT('%', :keyword, '%')) "
			+ "OR LOWER(l.tenTau) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	List<DMTau> searchByKeyword(@Param("keyword") String keyword);

	List<DMTau> findTop10ByOrderByMaTauAsc();

}
