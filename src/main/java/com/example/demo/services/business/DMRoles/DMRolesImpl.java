package com.example.demo.services.business.DMRoles;

import java.util.List;
import java.util.Optional;


import com.example.demo.dao.DMRolesDAO;
import com.example.demo.exception.AlreadyExistsException;
import com.example.demo.model.DMRoles;

import jakarta.persistence.EntityNotFoundException;

public class DMRolesImpl implements DMRolesService {

	private final DMRolesDAO dao;

	public DMRolesImpl(DMRolesDAO dao) {
		this.dao = dao;
	}

	@Override
	public List<DMRoles> findAll() {
		return dao.findAll();
	}

	@Override
	public DMRoles findByID(Integer id) {
		Optional<DMRoles> dmRolesOptional = dao.findById(id);

		return dmRolesOptional.orElse(new DMRoles());
	}

	@Override
	public DMRoles create(DMRoles entity) {
	    if (entity.getId() != null && dao.existsById(entity.getId())) {
	    	throw new AlreadyExistsException("Role with ID " + entity.getId() + " already exists.");
	    }
	    return dao.save(entity);
	}


	@Override
	public void update(DMRoles entity) {
	    if (entity.getId() == null) {
	        throw new IllegalArgumentException("ID must not be null when updating a role.");
	    }

	    boolean exists = dao.existsById(entity.getId());
	    if (!exists) {
	        throw new EntityNotFoundException("Role with ID " + entity.getId() + " does not exist.");
	    }

	    dao.save(entity); // Cập nhật nếu ID hợp lệ
	}


	@Override
	public void delete(DMRoles entity) {
		// TODO Auto-generated method stub
		dao.delete(entity);
	}

	@Override
	public boolean existsById(Integer id) {
		return dao.existsById(id);
	}

}
