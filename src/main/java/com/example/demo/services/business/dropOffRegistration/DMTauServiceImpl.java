package com.example.demo.services.business.dropOffRegistration;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.dao.DMTauDAO;
import com.example.demo.exception.InvalidInputException;
import com.example.demo.exception.ResourceAlreadyExistsException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.DMTau;

@Service
public class DMTauServiceImpl implements DMTauService {

	private DMTauDAO dao;

	public DMTauServiceImpl(DMTauDAO dao) {
		this.dao = dao;
	}

	@Override
	public List<DMTau> findAll() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}

	@Override
	public DMTau findByID(String id) {
		Optional<DMTau> DMTauOptional = dao.findById(id);
		return DMTauOptional.orElse(new DMTau());
	}

	@Override
	public DMTau create(DMTau entity) {
		if (entity.getMaTau() != null && existsById(entity.getMaTau())) {
			throw new ResourceAlreadyExistsException("MaTau with" + entity.getMaTau() + " already exists.");
		}
		return dao.save(entity);
	}

	@Override
	public void update(DMTau entity) {
		if (entity.getMaTau() == null) {
			throw new InvalidInputException("MaTau must not be null when updating a Cang.");
		}
		boolean exists = dao.existsById(entity.getMaTau());
		if (!exists) {
			throw new ResourceNotFoundException("MaTau with " + entity.getMaTau() + "does not exist.");
		}
		dao.save(entity);
	}

	@Override
	public void delete(DMTau entity) {
		// TODO Auto-generated method stub
		dao.delete(entity);
	}

	@Override
	public boolean existsById(String id) {
		// TODO Auto-generated method stub
		return dao.existsById(id);
	}

	@Override
	public List<DMTau> searchByKeyword(String keyword) {
		return dao.searchByKeyword(keyword);
	}

	@Override
	public List<DMTau> findTop10ByOrderByMaTauAsc() {
		// TODO Auto-generated method stub
		return dao.findTop10ByOrderByMaTauAsc();
	}

}
