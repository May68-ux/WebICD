package com.example.demo.services.business.DMLogin;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dao.DMLoginDAO;
import com.example.demo.model.DMLogin;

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
	    DMLogin existDMLogin = dao.findById(entity.getId()).orElse(null);
	    if(existDMLogin != null) {
	        // Nếu mật khẩu mới không khớp với mật khẩu cũ (so sánh bằng passwordEncoder.matches)
	        if(!passwordEncoder.matches(entity.getPass(), existDMLogin.getPass())) {
	            entity.setPass(passwordEncoder.encode(entity.getPass()));
	        } else {
	            // Mật khẩu không thay đổi, giữ nguyên pass hashed cũ
	            entity.setPass(existDMLogin.getPass());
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
