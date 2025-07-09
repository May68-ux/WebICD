package com.example.demo.services.business.login;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.dao.DMRoleAuthorizationDAO;
import com.example.demo.exception.InvalidInputException;
import com.example.demo.exception.ResourceAlreadyExistsException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.DMRoleAuthorization;

@Service
public class DMRoleAuthorizationServiceImpl implements DMRoleAuthorizationService {

	private DMRoleAuthorizationDAO dao;

	public DMRoleAuthorizationServiceImpl(DMRoleAuthorizationDAO dao) {
		this.dao = dao;
	}

	@Override
	public List<DMRoleAuthorization> findAll() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}

	@Override
	public DMRoleAuthorization findByID(String id) {
		Optional<DMRoleAuthorization> dmRoleAuth = dao.findById(id);

		return dmRoleAuth.orElse(new DMRoleAuthorization());
	}

	@Override
	public DMRoleAuthorization create(DMRoleAuthorization entity) {

		if (entity.getId() != null && dao.existsById(entity.getId())) {
			throw new ResourceAlreadyExistsException("Authorization with ID " + entity.getId() + " already exists.");
		}
		return dao.save(entity);
	}

	@Override
	public void update(DMRoleAuthorization entity) {
		
		if (entity.getId() == null) {
			throw new InvalidInputException("ID must not be null when updating a role.");
		}

		boolean exists = dao.existsById(entity.getId());
		if (!exists) {
			throw new ResourceNotFoundException("Authorization with ID " + entity.getId() + " does not exist.");
		}

		dao.save(entity);
	}

	@Override
	public void delete(DMRoleAuthorization entity) {
		// TODO Auto-generated method stub
		dao.delete(entity);
	}

	@Override
	public boolean existsById(String id) {
		// TODO Auto-generated method stub
		return dao.existsById(id);
	}

}
