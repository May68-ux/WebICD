package com.example.demo.services.business.inforDropOff;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.dao.DMHaBaiDAO;
import com.example.demo.exception.InvalidInputException;
import com.example.demo.exception.ResourceAlreadyExistsException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.DMHaBai;

@Service
public class DMHaBaiServiceImpl implements DMHaBaiService{
	
	private DMHaBaiDAO dao;

	public DMHaBaiServiceImpl(DMHaBaiDAO dao) {
		this.dao = dao;
	}
	
	@Override
	public List<DMHaBai> findAll() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}

	@Override
	public DMHaBai findByID(String id) {
		Optional<DMHaBai> DMHaBaiOptional = dao.findById(id);
		return DMHaBaiOptional.orElse(new DMHaBai());
	}

	@Override
	public DMHaBai create(DMHaBai entity) {
		if (entity.getId() != null && existsById(entity.getId())) {
			throw new ResourceAlreadyExistsException("ID with" + entity.getId() + " already exists.");
		}
		return dao.save(entity);
	}

	@Override
	public void update(DMHaBai entity) {
		if (entity.getId() == null) {
			throw new InvalidInputException("ID must not be null when updating a HaBai.");
		}
		boolean exists = dao.existsById(entity.getId());
		if (!exists) {
			throw new ResourceNotFoundException("ID with " + entity.getId() + "does not exist.");
		}
		dao.save(entity);
	}

	@Override
	public void delete(DMHaBai entity) {
		// TODO Auto-generated method stub
		dao.delete(entity);
	}

	@Override
	public boolean existsById(String id) {
		// TODO Auto-generated method stub
		return dao.existsById(id);
	}
}
