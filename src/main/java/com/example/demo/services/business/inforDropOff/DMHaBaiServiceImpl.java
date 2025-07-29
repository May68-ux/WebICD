package com.example.demo.services.business.inforDropOff;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.dao.DMHaBaiDAO;
import com.example.demo.exception.InvalidInputException;
import com.example.demo.exception.ResourceAlreadyExistsException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.DMHaBai;
import com.example.demo.model.HaBaiCT;
import com.example.demo.model.id.HaBaiCT_Key;

@Service
public class DMHaBaiServiceImpl implements DMHaBaiService {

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
		// Sinh ID theo quy luật nếu ID chưa có hoặc null
		if (entity.getId() == null || entity.getId().isEmpty()) {
			entity.setId(generateId(entity.getKhachHang().getMaKH(), entity.getNgayHT()));
		} else if (existsById(entity.getId())) {
			throw new ResourceAlreadyExistsException("ID with " + entity.getId() + " already exists.");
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
		String id = entity.getId();
		softDelete(id);
	}

	@Override
	public boolean existsById(String id) {
		// TODO Auto-generated method stub
		return dao.existsById(id);
	}

	public String generateId(String maKH, LocalDateTime ngayHT) {
		String prefix = maKH + "-" + ngayHT.format(DateTimeFormatter.ofPattern("yyyyMM")) + "-";

		Pageable pageable = PageRequest.of(0, 1);
		List<String> lastIds = dao.findTopByIdPrefix(prefix, pageable);

		int nextSeq = 1;
		if (!lastIds.isEmpty()) {
			String lastId = lastIds.get(0);
			String seqStr = lastId.substring(lastId.lastIndexOf("-") + 1);
			try {
				nextSeq = Integer.parseInt(seqStr) + 1;
			} catch (NumberFormatException e) {
				nextSeq = 1;
			}
		}

		String newSeq = String.format("%03d", nextSeq);
		return prefix + newSeq;
	}

	@Override
	public void softDelete(String id) {
		DMHaBai entity = dao.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy DMHaBai với ID: " + id));
		entity.setTrangThai(false); // tắt trạng thái thay vì xóa thật
		dao.save(entity);
	}

}
