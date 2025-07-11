package com.example.demo.services.business.dropOffRegistration;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.dao.DMLoaiContDAO;
import com.example.demo.exception.InvalidInputException;
import com.example.demo.exception.ResourceAlreadyExistsException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.DMLoaiCont;

@Service
public class DMLoaiContServiceImpl implements DMLoaiContService{
	
	private DMLoaiContDAO dao;

	public DMLoaiContServiceImpl(DMLoaiContDAO dao) {
		this.dao = dao;
	}
	
	@Override
	public List<DMLoaiCont> findAll() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}

	@Override
	public DMLoaiCont findByID(String id) {
		Optional<DMLoaiCont> DMLoaiContOptional = dao.findById(id);
		return DMLoaiContOptional.orElse(new DMLoaiCont());
	}

	@Override
	public DMLoaiCont create(DMLoaiCont entity) {
		if (entity.getMaSo() != null && existsById(entity.getMaSo())) {
			throw new ResourceAlreadyExistsException("MaSo with" + entity.getMaSo() + " already exists.");
		}
		return dao.save(entity);
	}

	@Override
	public void update(DMLoaiCont entity) {
		if (entity.getMaSo() == null) {
			throw new InvalidInputException("MaSo must not be null when updating a LoaiCont.");
		}
		boolean exists = dao.existsById(entity.getMaSo());
		if (!exists) {
			throw new ResourceNotFoundException("MaSo with " + entity.getMaSo() + "does not exist.");
		}
		dao.save(entity);
	}

	@Override
	public void delete(DMLoaiCont entity) {
		// TODO Auto-generated method stub
		dao.delete(entity);
	}

	@Override
	public boolean existsById(String id) {
		// TODO Auto-generated method stub
		return dao.existsById(id);
	}
	
	@Override
	public List<DMLoaiCont> searchByKeyword(String keyword) {
		return dao.searchByKeyword(keyword);
	}
}
