package com.example.demo.services.business.dropOffRegistration;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.dao.DMHangTauDAO;
import com.example.demo.exception.InvalidInputException;
import com.example.demo.exception.ResourceAlreadyExistsException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.DMHangTau;

@Service
public class DMHangTauServiceImpl implements DMHangTauService{
	
	private DMHangTauDAO dao;

	public DMHangTauServiceImpl(DMHangTauDAO dao) {
		this.dao = dao;
	}

	@Override
	public List<DMHangTau> findAll() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}

	@Override
	public DMHangTau findByID(String id) {
		Optional<DMHangTau> DMHangTauOptional = dao.findById(id);
		return DMHangTauOptional.orElse(new DMHangTau());
	}

	@Override
	public DMHangTau create(DMHangTau entity) {
		if (entity.getMaHT() != null && existsById(entity.getMaHT())) {
			throw new ResourceAlreadyExistsException("MaHT with" + entity.getMaHT() + " already exists.");
		}
		return dao.save(entity);
	}

	@Override
	public void update(DMHangTau entity) {
		if (entity.getMaHT() == null) {
			throw new InvalidInputException("MaHT must not be null when updating a HangTau.");
		}
		boolean exists = dao.existsById(entity.getMaHT());
		if (!exists) {
			throw new ResourceNotFoundException("MaHT with " + entity.getMaHT() + "does not exist.");
		}
		dao.save(entity);
	}

	@Override
	public void delete(DMHangTau entity) {
		// TODO Auto-generated method stub
		dao.delete(entity);
	}

	@Override
	public boolean existsById(String id) {
		// TODO Auto-generated method stub
		return dao.existsById(id);
	}

}
