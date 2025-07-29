package com.example.demo.services.business.inforDropOff;

import com.example.demo.model.DMHaBai;
import com.example.demo.services.business.CrudService;

public interface DMHaBaiService extends CrudService<DMHaBai, String>{
	void softDelete(String id);
}
