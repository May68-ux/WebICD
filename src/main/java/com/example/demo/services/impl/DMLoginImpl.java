package com.example.demo.services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dao.DMLoginDAO;
import com.example.demo.model.DMLogin;
import com.example.demo.services.DMLoginService;

@Service("DMLoginImpl")
public class DMLoginImpl implements DMLoginService{

	private final DMLoginDAO dao;
	
	private final PasswordEncoder passwordEncoder;

	public DMLoginImpl(DMLoginDAO dao, PasswordEncoder passwordEncoder) {
		this.dao = dao;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public List<DMLogin> findAll() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}

	@Override
	public DMLogin findByID(String id) {
		Optional<DMLogin> dmLoginOptional = dao.findById(id);
		
		return dmLoginOptional.orElse(new DMLogin());
	}

	@Override
	public DMLogin create(DMLogin entity) {
		//Mã hóa mật khẩu trước khi save
		entity.setPass(passwordEncoder.encode(entity.getPass()));
		
		return dao.save(entity);
	}

	@Override
	public void update(DMLogin entity) {
		//Nếu mật khẩu đã được mã hóa trước đó , không mã hóa lại 
		DMLogin existDMLogin = dao.findById(entity.getId()).orElse(null);
		if(existDMLogin != null) {
			if(!entity.getPass().equals(existDMLogin.getPass())) {
				entity.setPass(passwordEncoder.encode(entity.getPass()));
			}
		}

		dao.save(entity);
	}

	@Override
	public void delete(DMLogin entity) {
		// TODO Auto-generated method stub
		dao.delete(entity);
	}

	@Override
	public boolean existsById(String id) {
		// TODO Auto-generated method stub
		return dao.existsById(id);
	}

	
	
	

	
	
	
	
}
