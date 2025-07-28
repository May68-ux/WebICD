package com.example.demo.services.business.inforDropOff;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.dao.HaBaiCTDAO;
import com.example.demo.exception.ResourceAlreadyExistsException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.HaBaiCT;
import com.example.demo.model.id.HaBaiCT_Key;

@Service
public class HaBaiCTServiceImpl implements HaBaiCTService {

	private HaBaiCTDAO dao;

	public HaBaiCTServiceImpl(HaBaiCTDAO dao) {
		this.dao = dao;
	}

	@Override
	public List<HaBaiCT> findAll() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}

	@Override
	public HaBaiCT findByID(HaBaiCT_Key key) {
		Optional<HaBaiCT> optional = dao.findById(key);
		return optional.orElseThrow(
				() -> new ResourceNotFoundException("Không tìm thấy thông tin hạ bãi chi tiết với ID: " + key));
	}

	@Override
	public HaBaiCT create(HaBaiCT entity) {
		HaBaiCT_Key key = new HaBaiCT_Key(entity.getId(), entity.getSoCont());
		if (dao.existsById(key)) {
			throw new ResourceAlreadyExistsException("Thông tin hạ bãi chi tiết với ID đã tồn tại: " + key);
		}
		return dao.save(entity);
	}

	@Override
	public void update(HaBaiCT entity) {
		HaBaiCT_Key key = new HaBaiCT_Key(entity.getId(), entity.getSoCont());
		if (!dao.existsById(key)) {
			throw new ResourceNotFoundException("Không tìm thấy thông tin hạ bãi chi tiết để cập nhật với ID: " + key);
		}
		dao.save(entity);
	}

//	@Override
//	public void delete(HaBaiCT entity) {
//		HaBaiCT_Key key = new HaBaiCT_Key(entity.getId(), entity.getSoCont());
//		if (!dao.existsById(key)) {
//			throw new ResourceNotFoundException("Không tìm thấy thông tin hạ bãi chi tiết để xóa với ID: " + key);
//		}
//		dao.delete(entity);
//	}
	@Override
	public void delete(HaBaiCT entity) {
		HaBaiCT_Key key = new HaBaiCT_Key(entity.getId(), entity.getSoCont());
		softDelete(key);
	}

	@Override
	public boolean existsById(HaBaiCT_Key key) {
		return dao.existsById(key);
	}

	@Override
	public List<HaBaiCT> findByKhachHangMaKH(String maKH) {
		List<HaBaiCT> ct = dao.findByKhachHangMaKH(maKH);
		System.out.println(ct);
		return dao.findByKhachHangMaKH(maKH);
	}

	@Override
	public List<HaBaiCT> findAllActive() {
		return dao.findAllActive();
	}

	@Override
	public Optional<HaBaiCT> findActiveById(String id, String soCont) {
		return dao.findActiveById(id, soCont);
	}

	@Override
	public void softDelete(HaBaiCT_Key key) {
		HaBaiCT entity = dao.findById(key)
				.orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy để xóa với ID: " + key));
		entity.setDeleted(true);
		dao.save(entity);
	}

}
