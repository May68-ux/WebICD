package com.example.demo.services.business.inforDropOff;

import java.util.List;

import com.example.demo.model.HaBaiCT;
import com.example.demo.model.id.HaBaiCT_Key;
import com.example.demo.services.business.CrudService;

public interface HaBaiCTService extends CrudService<HaBaiCT, HaBaiCT_Key>{
	List<HaBaiCT> findByKhachHangMaKH(String maKH);

}
