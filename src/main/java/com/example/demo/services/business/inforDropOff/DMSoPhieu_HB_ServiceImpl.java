package com.example.demo.services.business.inforDropOff;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.dao.DMSoPhieu_HBDAO;
import com.example.demo.exception.ResourceAlreadyExistsException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.DMSoPhieu_HB;
import com.example.demo.model.id.DMSoPhieu_HB_Key;

@Service
public class DMSoPhieu_HB_ServiceImpl implements DMSoPhieu_HB_Service{
	private DMSoPhieu_HBDAO dao;

	public DMSoPhieu_HB_ServiceImpl(DMSoPhieu_HBDAO dao) {
		this.dao = dao;
	}
	
	@Override
	public List<DMSoPhieu_HB> findAll() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}


	@Override
	public DMSoPhieu_HB findByID(DMSoPhieu_HB_Key key) {
		Optional<DMSoPhieu_HB> optional = dao.findById(key);
		return optional.orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phiếu hạ với ID: " + key));
	}

	@Override
	public DMSoPhieu_HB create(DMSoPhieu_HB entity) {
		DMSoPhieu_HB_Key key = new DMSoPhieu_HB_Key(entity.getMaKH(), entity.getNam(), entity.getThang());
		if (dao.existsById(key)) {
			throw new ResourceAlreadyExistsException("Phiếu hạ với ID đã tồn tại: " + key);
		}
		return dao.save(entity);
	}

	@Override
	public void update(DMSoPhieu_HB entity) {
		DMSoPhieu_HB_Key key = new DMSoPhieu_HB_Key(entity.getMaKH(), entity.getNam(), entity.getThang());
		if (!dao.existsById(key)) {
			throw new ResourceNotFoundException("Không tìm thấy phiếu hạ để cập nhật với ID: " + key);
		}
		dao.save(entity);
	}

	@Override
	public void delete(DMSoPhieu_HB entity) {
		DMSoPhieu_HB_Key key = new DMSoPhieu_HB_Key(entity.getMaKH(), entity.getNam(), entity.getThang());
		if (!dao.existsById(key)) {
			throw new ResourceNotFoundException("Không tìm thấy phiếu hạ để xóa với ID: " + key);
		}
		dao.delete(entity);
	}

	@Override
	public boolean existsById(DMSoPhieu_HB_Key key) {
		return dao.existsById(key);
	}


}
