package com.example.demo.services.business.dropOffRegistration;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.dao.DMCangDAO;
import com.example.demo.exception.InvalidInputException;
import com.example.demo.exception.ResourceAlreadyExistsException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.DMCang;

@Service
public class DMCangServiceImpl implements DMCangService {

	private DMCangDAO dao;

	public DMCangServiceImpl(DMCangDAO dao) {
		this.dao = dao;
	}

	@Override
	public List<DMCang> findAll() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}

	@Override
	public DMCang findByID(String id) {
		Optional<DMCang> dmCangOptional = dao.findById(id);
		return dmCangOptional.orElse(new DMCang());
	}

	@Override
	public DMCang create(DMCang entity) {
		if (entity.getMaCang() != null && existsById(entity.getMaCang())) {
			throw new ResourceAlreadyExistsException("MaCang with" + entity.getMaCang() + " already exists.");
		}
		return dao.save(entity);
	}

	@Override
	public void update(DMCang entity) {
		if (entity.getMaCang() == null) {
			throw new InvalidInputException("MaCang must not be null when updating a Cang.");
		}
		boolean exists = dao.existsById(entity.getMaCang());
		if (!exists) {
			throw new ResourceNotFoundException("MaCang with " + entity.getMaCang() + "does not exist.");
		}
		dao.save(entity);
	}

	@Override
	public void delete(DMCang entity) {
		// TODO Auto-generated method stub
		dao.delete(entity);
	}

	@Override
	public boolean existsById(String id) {
		// TODO Auto-generated method stub
		return dao.existsById(id);
	}

	@Override
	public List<DMCang> searchByKeyword(String keyword) {
		return dao.searchByKeyword(keyword);
	}

	@Override
	public List<DMCang> findTop10ByOrderByMaCangAsc() {
		// TODO Auto-generated method stub
		return dao.findTop10ByOrderByMaCangAsc();
	}

	
}
