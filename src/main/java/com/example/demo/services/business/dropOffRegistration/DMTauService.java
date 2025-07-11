package com.example.demo.services.business.dropOffRegistration;

import java.util.List;

import com.example.demo.model.DMTau;
import com.example.demo.services.business.CrudService;

public interface DMTauService extends CrudService<DMTau, String>{
	List<DMTau> searchByKeyword(String trim);
	
	List<DMTau> findTop10ByOrderByMaTauAsc();


}
