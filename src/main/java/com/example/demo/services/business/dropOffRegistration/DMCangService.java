package com.example.demo.services.business.dropOffRegistration;

import java.util.List;

import com.example.demo.model.DMCang;
import com.example.demo.services.business.CrudService;

public interface DMCangService extends CrudService<DMCang, String>{

	List<DMCang> searchByKeyword(String trim);
	
	List<DMCang> findTop10ByOrderByMaCangAsc();



}
