package com.example.demo.services.business.inforDropOff;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.dao.DMKhachHangDAO;
import com.example.demo.exception.InvalidInputException;
import com.example.demo.exception.ResourceAlreadyExistsException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.DMKhachHang;

@Service
public class DMKhachHangServiceImpl implements DMKhachHangService{
	
	private DMKhachHangDAO dao;

	public DMKhachHangServiceImpl(DMKhachHangDAO dao) {
		this.dao = dao;
	}
	
	@Override
	public List<DMKhachHang> findAll() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}

	@Override
	public DMKhachHang findByID(String id) {
		Optional<DMKhachHang> DMKhachHangOptional = dao.findById(id);
		return DMKhachHangOptional.orElse(new DMKhachHang());
	}

	@Override
	public DMKhachHang create(DMKhachHang entity) {
		if (entity.getMaKH() != null && existsById(entity.getMaKH())) {
			throw new ResourceAlreadyExistsException("MaKH with" + entity.getMaKH() + " already exists.");
		}
		return dao.save(entity);
	}

	@Override
	public void update(DMKhachHang entity) {
		if (entity.getMaKH() == null) {
			throw new InvalidInputException("MaKH must not be null when updating a KhachHang.");
		}
		boolean exists = dao.existsById(entity.getMaKH());
		if (!exists) {
			throw new ResourceNotFoundException("MaKH with " + entity.getMaKH() + "does not exist.");
		}
		dao.save(entity);
	}

	@Override
	public void delete(DMKhachHang entity) {
		// TODO Auto-generated method stub
		dao.delete(entity);
	}

	@Override
	public boolean existsById(String id) {
		// TODO Auto-generated method stub
		return dao.existsById(id);
	}

}
