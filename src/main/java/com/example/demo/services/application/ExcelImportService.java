package com.example.demo.services.application;

import com.example.demo.dao.DMCangDAO;
import com.example.demo.dao.DMHangTauDAO;
import com.example.demo.dao.DMLoaiContDAO;
import com.example.demo.dao.DMTauDAO;
import com.example.demo.model.DMCang;
import com.example.demo.model.DMHaBai;
import com.example.demo.model.DMHangTau;
import com.example.demo.model.DMLoaiCont;
import com.example.demo.model.DMLogin;
import com.example.demo.model.DMTau;
import com.example.demo.model.HaBaiCT;
import com.example.demo.model.id.HaBaiCT_Key;
import com.example.demo.services.business.inforDropOff.DMHaBaiService;
import com.example.demo.services.business.inforDropOff.DMKhachHangService;
import com.example.demo.services.business.inforDropOff.HaBaiCTService;

import jakarta.servlet.http.HttpServletRequest;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class ExcelImportService {

	private final DMLoaiContDAO loaiContDao;
	private final DMHangTauDAO hangTauDao;
	private final DMCangDAO cangDao;
	private final DMTauDAO tauDao;
	private final HaBaiCTService haBaiCTService;
	private final DMHaBaiService haBaiService;
	private final DMKhachHangService khachHangService;

	public ExcelImportService(DMLoaiContDAO loaiContDao, DMHangTauDAO hangTauDao, DMCangDAO cangDao, DMTauDAO tauDao,
			HaBaiCTService haBaiCTService, DMHaBaiService haBaiService, DMKhachHangService khachHangService) {
		this.loaiContDao = loaiContDao;
		this.hangTauDao = hangTauDao;
		this.cangDao = cangDao;
		this.tauDao = tauDao;
		this.haBaiCTService = haBaiCTService;
		this.haBaiService = haBaiService;
		this.khachHangService = khachHangService;
	}

	public void importDMLoaiContFromExcel(MultipartFile file) {
		try (InputStream is = file.getInputStream(); Workbook workbook = new XSSFWorkbook(is)) {

			Sheet sheet = workbook.getSheet("DMLoaiCont");
			if (sheet == null)
				throw new RuntimeException("Không tìm thấy sheet DMLoaiCont");

			List<DMLoaiCont> items = new ArrayList<>();

			for (Row row : sheet) {
				if (row.getRowNum() == 0)
					continue; // Skip header row

				String maSo = getCellValueAsString(row.getCell(0));
				String iso = getCellValueAsString(row.getCell(1));
				Integer kichThuoc = getCellValueAsInteger(row.getCell(2));
				String ghiChu = getCellValueAsString(row.getCell(3));

				if (maSo == null || iso == null || kichThuoc == null) {
					continue; // Skip nếu thiếu thông tin bắt buộc
				}

				DMLoaiCont item = new DMLoaiCont(maSo, iso, kichThuoc, ghiChu);
				items.add(item);
			}

			loaiContDao.saveAll(items);

		} catch (Exception e) {
			throw new RuntimeException("Lỗi khi import Excel: " + e.getMessage(), e);
		}
	}

	public void importDMHangTauFromExcel(MultipartFile file) {
		try (InputStream is = file.getInputStream(); Workbook workbook = new XSSFWorkbook(is)) {

			Sheet sheet = workbook.getSheet("DMHangTau");
			if (sheet == null)
				throw new RuntimeException("Không tìm thấy sheet DMHangTau");

			List<DMHangTau> items = new ArrayList<>();

			for (Row row : sheet) {
				if (row.getRowNum() == 0)
					continue; // Bỏ qua header

				String maHT = getCellValueAsString(row.getCell(0));
				String tenHT = getCellValueAsString(row.getCell(1));

				if (maHT == null || tenHT == null) {
					continue; // Bỏ qua dòng thiếu dữ liệu
				}

				DMHangTau item = new DMHangTau(maHT, tenHT);
				items.add(item);
			}

			hangTauDao.saveAll(items);

		} catch (Exception e) {
			throw new RuntimeException("Lỗi khi import Excel: " + e.getMessage(), e);
		}
	}

	public void importDMCangFromExcel(MultipartFile file) {
		try (InputStream is = file.getInputStream(); Workbook workbook = new XSSFWorkbook(is)) {

			Sheet sheet = workbook.getSheet("DMCang");
			if (sheet == null)
				throw new RuntimeException("Không tìm thấy sheet DMCang");

			List<DMCang> items = new ArrayList<>();

			for (Row row : sheet) {
				if (row.getRowNum() == 0)
					continue; // Bỏ qua header

				String maCang = getCellValueAsString(row.getCell(0));
				String tenCang = getCellValueAsString(row.getCell(1));
				String unLocode = getCellValueAsString(row.getCell(2));

				if (maCang == null || tenCang == null) {
					continue; // Bỏ qua dòng thiếu thông tin bắt buộc
				}

				DMCang item = new DMCang(maCang, tenCang, unLocode);
				items.add(item);
			}

			cangDao.saveAll(items);

		} catch (Exception e) {
			throw new RuntimeException("Lỗi khi import Excel: " + e.getMessage(), e);
		}
	}

	public void importDMTauFromExcel(MultipartFile file) {
		try (InputStream is = file.getInputStream(); Workbook workbook = new XSSFWorkbook(is)) {

			Sheet sheet = workbook.getSheet("DMTau");
			if (sheet == null)
				throw new RuntimeException("Không tìm thấy sheet DMTau");

			List<DMTau> items = new ArrayList<>();

			for (Row row : sheet) {
				if (row.getRowNum() == 0)
					continue; // Bỏ qua dòng tiêu đề

				String maTau = getCellValueAsString(row.getCell(0));
				String tenTau = getCellValueAsString(row.getCell(1));
				String cSign = getCellValueAsString(row.getCell(2)); // Có thể null

				if (maTau == null || tenTau == null) {
					continue; // Bỏ qua dòng thiếu dữ liệu bắt buộc
				}

				DMTau item = new DMTau(maTau, tenTau, cSign);
				items.add(item);
			}

			tauDao.saveAll(items);

		} catch (Exception e) {
			throw new RuntimeException("Lỗi khi import Excel: " + e.getMessage(), e);
		}
	}

	private String getClientIp(HttpServletRequest request) {
		String ip = request.getHeader("X-Forwarded-For");
		if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getRemoteAddr();
		}
		return ip.equals("0:0:0:0:0:0:0:1") ? "127.0.0.1" : ip;
	}

	private String generateNextId(String maKH, LocalDateTime ngayHT) {
		String prefix = maKH + "-" + String.format("%tY%<tm", ngayHT); // yyyyMM
		List<DMHaBai> all = haBaiService.findAll();
		if (all == null) {
			all = new ArrayList<>();
		}
		long maxSuffix = all.stream().filter(Objects::nonNull).map(DMHaBai::getId).filter(Objects::nonNull)
				.filter(id -> id.startsWith(prefix)).map(id -> id.substring(prefix.length() + 1)).mapToLong(s -> {
					try {
						return Long.parseLong(s);
					} catch (Exception e) {
						return 0;
					}
				}).max().orElse(0);

		String nextSuffix = String.format("%03d", maxSuffix + 1);
		return prefix + "-" + nextSuffix;
	}

	public void importHaBaiCTFromExcel(MultipartFile file, DMLogin currentUser) {
		try (InputStream is = file.getInputStream(); Workbook workbook = new XSSFWorkbook(is)) {
			Sheet sheet = workbook.getSheet("Tempalte");
			if (sheet == null)
				throw new RuntimeException("Không tìm thấy sheet HaBaiCT");

			// 1. Tạo hoặc lấy DMHaBai cho user này
			DMHaBai haBai = new DMHaBai();
			haBai.setNgayHT(LocalDateTime.now());
			haBai.setIPClient("IMPORT"); // nếu không có HttpServletRequest thì hardcode
			haBai.setDmLogin(currentUser);

			if (currentUser.getKhachHang() != null) {
				var kh = khachHangService.findByID(currentUser.getKhachHang().getMaKH());
				haBai.setKhachHang(kh);
				haBai.setTenKH(kh.getTenCT());
				haBai.setTrangThai(true);
				String newId = generateNextId(kh.getMaKH(), haBai.getNgayHT());
				haBai.setId(newId);
				haBaiService.create(haBai);
			} else {
				throw new IllegalArgumentException("Tài khoản chưa liên kết với khách hàng.");
			}

			// 2. Duyệt từng dòng Excel
			for (Row row : sheet) {
				if (row.getRowNum() == 0)
					continue; // Skip header

				try {
					HaBaiCT item = new HaBaiCT();

					String maHT = getCellValueAsString(row.getCell(0));
					String soCont = getCellValueAsString(row.getCell(1));
					String loaiCont = getCellValueAsString(row.getCell(2));
					Integer mgw = getCellValueAsInteger(row.getCell(3));
					Integer tare = getCellValueAsInteger(row.getCell(4));
					Integer vgm = getCellValueAsInteger(row.getCell(5));
					String booking = getCellValueAsString(row.getCell(6));
					String loaiHang = getCellValueAsString(row.getCell(7));
					String maTau = getCellValueAsString(row.getCell(8));
					String chuyen = getCellValueAsString(row.getCell(9));
					String maCang = getCellValueAsString(row.getCell(10));
					String cangCT = getCellValueAsString(row.getCell(11));
					String seal = getCellValueAsString(row.getCell(12));

					if (soCont == null || maHT == null || loaiCont == null)
						continue;

					item.setId(haBai.getId());
					item.setSoCont(soCont);
					item.setMGW(mgw);
					item.setTare(tare);
					item.setVGM(vgm);
					item.setBooking(booking);
					item.setLoaiHang(loaiHang);
					item.setChuyen(chuyen);
					item.setCangCT(cangCT);
					item.setSeal(seal);
//					item.setIdNhap(currentUser.getUserName());
//					item.setNgayHa(LocalDateTime.now());
//					item.setDaGetin(false);

					// Set khóa ngoại nếu có
					item.setHangTau(hangTauDao.findById(maHT).orElse(null));
					item.setLoaiCont(loaiContDao.findById(loaiCont).orElse(null));
					item.setTau(tauDao.findById(maTau).orElse(null));
					item.setCangDich(cangDao.findById(maCang).orElse(null));

					HaBaiCT_Key key = new HaBaiCT_Key(item.getId(), item.getSoCont());
					if (haBaiCTService.existsById(key)) {
						haBaiCTService.update(item);
					} else {
						haBaiCTService.create(item);
					}

				} catch (Exception ex) {
					System.err.println("Lỗi tại dòng " + row.getRowNum() + ": " + ex.getMessage());
				}
			}

		} catch (Exception e) {
			throw new RuntimeException("Lỗi khi import HaBaiCT từ Excel: " + e.getMessage(), e);
		}
	}

	private String getCellValueAsString(Cell cell) {
		if (cell == null)
			return null;
		switch (cell.getCellType()) {
		case STRING:
			return cell.getStringCellValue().trim();
		case NUMERIC:
			return String.valueOf((int) cell.getNumericCellValue()).trim(); // ép về int rồi chuỗi
		case FORMULA:
			return cell.getCellFormula(); // optional
		case BOOLEAN:
			return String.valueOf(cell.getBooleanCellValue()).trim();
		default:
			return null;
		}
	}

	private Integer getCellValueAsInteger(Cell cell) {
		if (cell == null)
			return null;
		return switch (cell.getCellType()) {
		case NUMERIC -> (int) cell.getNumericCellValue();
		case STRING -> {
			try {
				yield Integer.parseInt(cell.getStringCellValue().trim());
			} catch (NumberFormatException e) {
				yield null;
			}
		}
		default -> null;
		};
	}
}
