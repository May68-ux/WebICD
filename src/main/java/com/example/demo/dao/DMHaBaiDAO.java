package com.example.demo.dao;


import com.example.demo.model.DMHaBai;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DMHaBaiDAO extends JpaRepository<DMHaBai, String> {
	@Query("SELECT h.id FROM DMHaBai h WHERE h.id LIKE CONCAT(:prefix, '%') ORDER BY h.id DESC")
	List<String> findTopByIdPrefix(@Param("prefix") String prefix, Pageable pageable);
}
