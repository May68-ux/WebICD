package com.example.demo.services.business.dropOffRegistration;

import java.util.List;

import com.example.demo.model.DMLoaiCont;
import com.example.demo.services.business.CrudService;

public interface DMLoaiContService extends CrudService<DMLoaiCont, String>{

	List<DMLoaiCont> searchByKeyword(String trim);

}
