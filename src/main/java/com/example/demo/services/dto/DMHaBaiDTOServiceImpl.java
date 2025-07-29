package com.example.demo.services.dto;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.DMHaBai;
import com.example.demo.model.DMKhachHang;
import com.example.demo.model.DMLogin;
import com.example.demo.model.DMHangTau;
import com.example.demo.model.DMLoaiCont;
import com.example.demo.model.DMTau;
import com.example.demo.model.DMCang;
import com.example.demo.model.HaBaiCT;
import com.example.demo.dto.DMHaBaiDTO;
import com.example.demo.dto.HaBaiCTDTO;
import com.example.demo.model.id.HaBaiCT_Key;
import com.example.demo.services.business.dropOffRegistration.DMCangService;
import com.example.demo.services.business.dropOffRegistration.DMHangTauService;
import com.example.demo.services.business.dropOffRegistration.DMLoaiContService;
import com.example.demo.services.business.dropOffRegistration.DMTauService;
import com.example.demo.services.business.inforDropOff.DMHaBaiService;
import com.example.demo.services.business.inforDropOff.HaBaiCTService;
import com.example.demo.services.business.login.DMLoginService;
import com.example.demo.services.business.inforDropOff.DMKhachHangService;

@Service
public class DMHaBaiDTOServiceImpl implements DMHaBaiDTOService {

	private final DMHaBaiService haBaiService;
	private final HaBaiCTService haBaiCTService;

	private final DMKhachHangService khachHangService;
	private final DMLoginService loginService;
	private final DMHangTauService hangTauService;
	private final DMLoaiContService loaiContService;
	private final DMTauService tauService;
	private final DMCangService cangService;

	public DMHaBaiDTOServiceImpl(DMHaBaiService haBaiService, HaBaiCTService haBaiCTService,
			DMKhachHangService khachHangService, DMLoginService loginService, DMHangTauService hangTauService,
			DMLoaiContService loaiContService, DMTauService tauService, DMCangService cangService) {
		this.haBaiService = haBaiService;
		this.haBaiCTService = haBaiCTService;
		this.khachHangService = khachHangService;
		this.loginService = loginService;
		this.hangTauService = hangTauService;
		this.loaiContService = loaiContService;
		this.tauService = tauService;
		this.cangService = cangService;
	}

	@Override
	public List<DMHaBaiDTO> getAll() {
		List<DMHaBai> haBaiList = haBaiService.findAll();
		return haBaiList.stream().map(this::toDTOWithDetails).collect(Collectors.toList());
	}

	@Override
	public List<DMHaBaiDTO> findAll() {
		List<DMHaBai> entities = haBaiService.findAll();

		return entities.stream().map(entity -> {
			DMHaBaiDTO dto = new DMHaBaiDTO();

			dto.setId(entity.getId());
			dto.setMaKH(entity.getKhachHang() != null ? entity.getKhachHang().getMaKH() : null);
			dto.setTenKH(entity.getTenKH());
			dto.setIpClient(entity.getIPClient());
			dto.setUserId(entity.getDmLogin() != null ? entity.getDmLogin().getId() : null);
			dto.setNgayHT(entity.getNgayHT());
			dto.setTrangThai(entity.getTrangThai());

			// ✅ Lấy danh sách HaBaiCT theo ID (có thể đổi sang findAllActive để xem các
			// habaiCT đang active hay đang deleted)
			List<HaBaiCT> ctList = haBaiCTService.findAll().stream().filter(ct -> ct.getId().equals(entity.getId()))
					.toList();

			// ✅ Map sang DTO đầy đủ
			List<HaBaiCTDTO> ctDTOs = ctList.stream().map(ct -> {
				HaBaiCTDTO ctDto = new HaBaiCTDTO();

				ctDto.setId(ct.getId());
				ctDto.setSoCont(ct.getSoCont());
				ctDto.setLoaiHang(ct.getLoaiHang());
				ctDto.setBooking(ct.getBooking());
				ctDto.setVGM(ct.getVGM());
				ctDto.setMGW(ct.getMGW());
				ctDto.setTare(ct.getTare());
				ctDto.setChuyen(ct.getChuyen());
				ctDto.setSeal(ct.getSeal());
				ctDto.setMaHT(ct.getHangTau().getMaHT());
				ctDto.setNgayHa(ct.getNgayHa());
				ctDto.setDaGetin(ct.getDaGetin());
				ctDto.setDeleted(ct.getDeleted());
				ctDto.setLoaiCont(ct.getLoaiCont().getMaSo());
				ctDto.setTau(ct.getTau().getMaTau());
				ctDto.setCangCT(ct.getCangCT());
				ctDto.setCangDich(ct.getCangDich().getMaCang());
				ctDto.setIdNhap(ct.getIdNhap());

				return ctDto;
			}).toList();

			dto.setHaBaiCTs(ctDTOs);

			return dto;
		}).toList();
	}

	@Override
	public DMHaBaiDTO findByID(String id) {
		DMHaBai entity = haBaiService.findByID(id);
		if (entity == null || entity.getId() == null) {
			throw new ResourceNotFoundException("Không tìm thấy HaBai với ID: " + id);
		}

		DMHaBaiDTO dto = new DMHaBaiDTO();
		dto.setId(entity.getId());
		dto.setMaKH(entity.getKhachHang() != null ? entity.getKhachHang().getMaKH() : null);
		dto.setTenKH(entity.getTenKH());
		dto.setIpClient(entity.getIPClient());
		dto.setUserId(entity.getDmLogin() != null ? entity.getDmLogin().getId() : null);
		dto.setNgayHT(entity.getNgayHT());
		dto.setTrangThai(entity.getTrangThai());

		// ✅ Lấy danh sách HaBaiCT theo ID
		List<HaBaiCT> ctList = haBaiCTService.findAllActive().stream().filter(ct -> ct.getId().equals(entity.getId()))
				.toList();

		List<HaBaiCTDTO> ctDTOs = ctList.stream().map(ct -> {
			HaBaiCTDTO ctDto = new HaBaiCTDTO();

			ctDto.setId(ct.getId());
			ctDto.setSoCont(ct.getSoCont());
			ctDto.setLoaiHang(ct.getLoaiHang());
			ctDto.setBooking(ct.getBooking());
			ctDto.setVGM(ct.getVGM());
			ctDto.setMGW(ct.getMGW());
			ctDto.setTare(ct.getTare());
			ctDto.setChuyen(ct.getChuyen());
			ctDto.setSeal(ct.getSeal());
			ctDto.setMaHT(ct.getHangTau().getMaHT());
			ctDto.setNgayHa(ct.getNgayHa());
			ctDto.setDaGetin(ct.getDaGetin());
			ctDto.setDeleted(ct.getDeleted());
			ctDto.setLoaiCont(ct.getLoaiCont().getMaSo());
			ctDto.setTau(ct.getTau().getMaTau());
			ctDto.setCangCT(ct.getCangCT());
			ctDto.setCangDich(ct.getCangDich().getMaCang());
			ctDto.setIdNhap(ct.getIdNhap());

			return ctDto;
		}).toList();

		dto.setHaBaiCTs(ctDTOs);

		return dto;
	}

	@Override
	public DMHaBaiDTO saveOrUpdate(DMHaBaiDTO dto) {
		DMHaBai entity = toEntity(dto);

		// Tạo hoặc cập nhật DMHaBai
		DMHaBai saved = haBaiService.existsById(entity.getId()) ? updateEntity(entity) : haBaiService.create(entity);

		// Lưu hoặc cập nhật HaBaiCT
		if (dto.getHaBaiCTs() != null) {
			for (HaBaiCTDTO ctDTO : dto.getHaBaiCTs()) {
				HaBaiCT_Key key = new HaBaiCT_Key(saved.getId(), ctDTO.getSoCont());

				HaBaiCT ctEntity;
				if (haBaiCTService.existsById(key)) {
					// Cập nhật
					ctEntity = haBaiCTService.findByID(key);
				} else {
					// Tạo mới
					ctEntity = new HaBaiCT();
					ctEntity.setId(saved.getId());
					ctEntity.setSoCont(ctDTO.getSoCont());
				}

				// Gán dữ liệu DTO vào entity
				mapHaBaiCTDTOtoEntity(ctDTO, ctEntity);

				// Gọi đúng phương thức theo ngữ cảnh
				if (haBaiCTService.existsById(key)) {
					haBaiCTService.update(ctEntity);
				} else {
					haBaiCTService.create(ctEntity);
				}
			}
		}

		return findByID(saved.getId());
	}

	private DMHaBai updateEntity(DMHaBai entity) {
		haBaiService.update(entity);
		return haBaiService.findByID(entity.getId());
	}

	@Override
	public void delete(String id) {
		DMHaBai haBai = haBaiService.findByID(id);
		if (haBai != null) {
			List<HaBaiCT> chiTiets = haBaiCTService.findByKhachHangMaKH(id);
			for (HaBaiCT ct : chiTiets) {
				haBaiCTService.delete(ct);
			}
			haBaiService.delete(haBai);
		} else {
			throw new ResourceNotFoundException("Không tìm thấy DMHaBai để xóa với id: " + id);
		}
	}

	private DMHaBaiDTO toDTOWithDetails(DMHaBai entity) {
		DMHaBaiDTO dto = new DMHaBaiDTO();
		dto.setId(entity.getId());
		dto.setMaKH(entity.getKhachHang() != null ? entity.getKhachHang().getMaKH() : null);
		dto.setTenKH(entity.getTenKH());
		dto.setIpClient(entity.getIPClient());
		dto.setUserId(entity.getDmLogin() != null ? entity.getDmLogin().getId() : null);
		dto.setNgayHT(entity.getNgayHT());
		dto.setTrangThai(entity.getTrangThai());

		List<HaBaiCT> chiTiets = haBaiCTService.findByKhachHangMaKH(entity.getId());
		List<HaBaiCTDTO> ctDTOs = chiTiets.stream().map(this::toHaBaiCTDTO).collect(Collectors.toList());
		dto.setHaBaiCTs(ctDTOs);
		return dto;
	}

	private HaBaiCTDTO toHaBaiCTDTO(HaBaiCT entity) {
		HaBaiCTDTO dto = new HaBaiCTDTO();
		dto.setId(entity.getId());
		dto.setSoCont(entity.getSoCont());
		dto.setMGW(entity.getMGW());
		dto.setTare(entity.getTare());
		dto.setVGM(entity.getVGM());
		dto.setBooking(entity.getBooking());
		dto.setLoaiHang(entity.getLoaiHang());
		dto.setChuyen(entity.getChuyen());
		dto.setCangCT(entity.getCangCT());
		dto.setSeal(entity.getSeal());
		dto.setIdNhap(entity.getIdNhap());
		dto.setNgayHa(entity.getNgayHa());
		dto.setDaGetin(entity.getDaGetin());
		dto.setDeleted(entity.getDeleted());

		dto.setMaHT(entity.getHangTau() != null ? entity.getHangTau().getMaHT() : null);
		dto.setLoaiCont(entity.getLoaiCont() != null ? entity.getLoaiCont().getMaSo() : null);
		dto.setTau(entity.getTau() != null ? entity.getTau().getMaTau() : null);
		dto.setCangDich(entity.getCangDich() != null ? entity.getCangDich().getMaCang() : null);
		return dto;
	}

	private DMHaBai toEntity(DMHaBaiDTO dto) {
		DMHaBai entity = new DMHaBai();
		entity.setId(dto.getId());

		if (dto.getMaKH() != null) {
			DMKhachHang khachHang = khachHangService.findByID(dto.getMaKH());
			if (khachHang == null || khachHang.getMaKH() == null) {
				throw new ResourceNotFoundException("Không tìm thấy khách hàng với MaKH: " + dto.getMaKH());
			}
			entity.setKhachHang(khachHang);
		}

		if (dto.getUserId() != null) {
			DMLogin login = loginService.findByID(dto.getUserId());
			if (login == null || login.getId() == null) {
				throw new ResourceNotFoundException("Không tìm thấy login với id: " + dto.getUserId());
			}
			entity.setDmLogin(login);
		}

		entity.setTenKH(dto.getTenKH());
		entity.setIPClient(dto.getIpClient());
		entity.setNgayHT(dto.getNgayHT());
		entity.setTrangThai(dto.getTrangThai());
		return entity;
	}

	private void mapHaBaiCTDTOtoEntity(HaBaiCTDTO dto, HaBaiCT entity) {
		entity.setId(dto.getId());
		entity.setSoCont(dto.getSoCont());
		entity.setMGW(dto.getMGW());
		entity.setTare(dto.getTare());
		entity.setVGM(dto.getVGM());
		entity.setBooking(dto.getBooking());
		entity.setLoaiHang(dto.getLoaiHang());
		entity.setChuyen(dto.getChuyen());
		entity.setCangCT(dto.getCangCT());
		entity.setSeal(dto.getSeal());
		entity.setIdNhap(dto.getIdNhap());
		entity.setNgayHa(dto.getNgayHa());
		entity.setDaGetin(dto.getDaGetin());
		entity.setDeleted(dto.getDeleted());

		if (dto.getMaHT() != null) {
			DMHangTau hangTau = hangTauService.findByID(dto.getMaHT());
			if (hangTau == null || hangTau.getMaHT() == null) {
				throw new ResourceNotFoundException("Không tìm thấy hãng tàu với mã: " + dto.getMaHT());
			}
			entity.setHangTau(hangTau);
		} else {
			entity.setHangTau(null);
		}

		if (dto.getLoaiCont() != null) {
			DMLoaiCont loaiCont = loaiContService.findByID(dto.getLoaiCont());
			if (loaiCont == null || loaiCont.getMaSo() == null) {
				throw new ResourceNotFoundException("Không tìm thấy loại cont với mã: " + dto.getLoaiCont());
			}
			entity.setLoaiCont(loaiCont);
		} else {
			entity.setLoaiCont(null);
		}

		if (dto.getTau() != null) {
			DMTau tau = tauService.findByID(dto.getTau());
			if (tau == null || tau.getMaTau() == null) {
				throw new ResourceNotFoundException("Không tìm thấy tàu với mã: " + dto.getTau());
			}
			entity.setTau(tau);
		} else {
			entity.setTau(null);
		}

		if (dto.getCangDich() != null) {
			DMCang cang = cangService.findByID(dto.getCangDich());
			if (cang == null || cang.getMaCang() == null) {
				throw new ResourceNotFoundException("Không tìm thấy cảng với mã: " + dto.getCangDich());
			}
			entity.setCangDich(cang);
		} else {
			entity.setCangDich(null);
		}
	}

}
