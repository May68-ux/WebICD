package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.HaBaiCT;
import com.example.demo.model.id.HaBaiCT_Key;

public interface HaBaiCTDAO extends JpaRepository<HaBaiCT, HaBaiCT_Key>{

}
