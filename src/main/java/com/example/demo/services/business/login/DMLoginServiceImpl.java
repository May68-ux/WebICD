package com.example.demo.services.business.login;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dao.DMLoginDAO;
import com.example.demo.exception.ResourceAlreadyExistsException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.DMLogin;

@Service("DMLoginImpl")
public class DMLoginServiceImpl implements DMLoginService{

	private final DMLoginDAO dao;
	
	private final PasswordEncoder passwordEncoder;

	public DMLoginServiceImpl(DMLoginDAO dao, PasswordEncoder passwordEncoder) {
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
	    // Kiểm tra id đã tồn tại chưa
	    if (entity.getId() != null && dao.existsById(entity.getId())) {
	        throw new ResourceAlreadyExistsException("ID '" + entity.getId() + "' already exists.");
	    }

	    // Mã hóa mật khẩu trước khi lưu
	    entity.setPass(passwordEncoder.encode(entity.getPass()));
	    
	    return dao.save(entity);
	}
	
	
	@Override
	public void update(DMLogin entity) {
	    DMLogin existDMLogin = dao.findById(entity.getId())
	        .orElseThrow(() -> new ResourceNotFoundException("DMLogin with ID " + entity.getId() + " not found."));

	    // Nếu mật khẩu mới không trùng với mật khẩu cũ
	    if (!passwordEncoder.matches(entity.getPass(), existDMLogin.getPass())) {
	        entity.setPass(passwordEncoder.encode(entity.getPass()));
	    } else {
	        // Không thay đổi pass → giữ nguyên bản cũ
	        entity.setPass(existDMLogin.getPass());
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
