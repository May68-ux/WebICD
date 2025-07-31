package com.example.demo.services.application;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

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

@Service
public class ExcelImportService {

	private final DMLoaiContDAO loaiContDao;
	private final DMHangTauDAO hangTauDao;
	private final DMCangDAO cangDao;
	private final DMTauDAO tauDao;
	private final HaBaiCTService haBaiCTService;
	private final DMHaBaiService haBaiService;
	private final DMKhachHangService khachHangService;

	private static final Logger logger = LoggerFactory.getLogger(ExcelImportService.class);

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
			Set<String> seen = new HashSet<>();

			for (Row row : sheet) {
				if (row.getRowNum() == 0)
					continue;

				String maSo = getCellValueAsString(row.getCell(0));
				String iso = getCellValueAsString(row.getCell(1));
				Integer kichThuoc = getCellValueAsInteger(row.getCell(2));
				String ghiChu = getCellValueAsString(row.getCell(3));

				if (maSo == null || iso == null || kichThuoc == null)
					continue;

				if (!seen.add(maSo)) {
					logger.warn("Trùng mã số DMLoaiCont trong file: {}", maSo);
					continue;
				}

				if (loaiContDao.existsById(maSo)) {
					logger.warn("Dữ liệu DMLoaiCont đã tồn tại trong DB: {}", maSo);
					continue;
				}

				items.add(new DMLoaiCont(maSo, iso, kichThuoc, ghiChu));
			}

			loaiContDao.saveAll(items);
		} catch (Exception e) {
			throw new RuntimeException("Lỗi khi import DMLoaiCont: " + e.getMessage(), e);
		}
	}

	public void importDMHangTauFromExcel(MultipartFile file) {
		try (InputStream is = file.getInputStream(); Workbook workbook = new XSSFWorkbook(is)) {
			Sheet sheet = workbook.getSheet("DMHangTau");
			if (sheet == null)
				throw new RuntimeException("Không tìm thấy sheet DMHangTau");

			List<DMHangTau> items = new ArrayList<>();
			Set<String> seen = new HashSet<>();

			for (Row row : sheet) {
				if (row.getRowNum() == 0)
					continue;

				String maHT = getCellValueAsString(row.getCell(0));
				String tenHT = getCellValueAsString(row.getCell(1));
				if (maHT == null || tenHT == null)
					continue;

				if (!seen.add(maHT)) {
					logger.warn("Trùng mã hãng tàu trong file: {}", maHT);
					continue;
				}

				if (hangTauDao.existsById(maHT)) {
					logger.warn("Hãng tàu đã tồn tại: {}", maHT);
					continue;
				}

				items.add(new DMHangTau(maHT, tenHT));
			}

			hangTauDao.saveAll(items);
		} catch (Exception e) {
			throw new RuntimeException("Lỗi khi import DMHangTau: " + e.getMessage(), e);
		}
	}

	public void importDMCangFromExcel(MultipartFile file) {
		try (InputStream is = file.getInputStream(); Workbook workbook = new XSSFWorkbook(is)) {
			Sheet sheet = workbook.getSheet("DMCang");
			if (sheet == null)
				throw new RuntimeException("Không tìm thấy sheet DMCang");

			List<DMCang> items = new ArrayList();
			Set<String> seen = new HashSet<>();

			for (Row row : sheet) {
				if (row.getRowNum() == 0)
					continue;

				String maCang = getCellValueAsString(row.getCell(0));
				String tenCang = getCellValueAsString(row.getCell(1));
				String unLocode = getCellValueAsString(row.getCell(2));
				if (maCang == null || tenCang == null)
					continue;

				if (!seen.add(maCang)) {
					logger.warn("Trùng mã cảng trong file: {}", maCang);
					continue;
				}

				if (cangDao.existsById(maCang)) {
					logger.warn("Cảng đã tồn tại trong DB: {}", maCang);
					continue;
				}

				items.add(new DMCang(maCang, tenCang, unLocode));
			}

			cangDao.saveAll(items);
		} catch (Exception e) {
			throw new RuntimeException("Lỗi khi import DMCang: " + e.getMessage(), e);
		}
	}

	public void importDMTauFromExcel(MultipartFile file) {
		try (InputStream is = file.getInputStream(); Workbook workbook = new XSSFWorkbook(is)) {
			Sheet sheet = workbook.getSheet("DMTau");
			if (sheet == null)
				throw new RuntimeException("Không tìm thấy sheet DMTau");

			List<DMTau> items = new ArrayList<>();
			Set<String> seen = new HashSet<>();

			for (Row row : sheet) {
				if (row.getRowNum() == 0)
					continue;

				String maTau = getCellValueAsString(row.getCell(0));
				String tenTau = getCellValueAsString(row.getCell(1));
				String cSign = getCellValueAsString(row.getCell(2));
				if (maTau == null || tenTau == null)
					continue;

				if (!seen.add(maTau)) {
					logger.warn("Trùng mã tàu trong file: {}", maTau);
					continue;
				}

				if (tauDao.existsById(maTau)) {
					logger.warn("Tàu đã tồn tại trong DB: {}", maTau);
					continue;
				}

				items.add(new DMTau(maTau, tenTau, cSign));
			}

			tauDao.saveAll(items);
		} catch (Exception e) {
			throw new RuntimeException("Lỗi khi import DMTau: " + e.getMessage(), e);
		}
	}

	public void importHaBaiCTFromExcel(MultipartFile file, DMLogin currentUser, HttpServletRequest request) {
		try (InputStream is = file.getInputStream(); Workbook workbook = new XSSFWorkbook(is)) {
			Sheet sheet = workbook.getSheet("Tempalte");
			if (sheet == null)
				throw new RuntimeException("Không tìm thấy sheet HaBaiCT");

			// Tạo DMHaBai
			String ipClient = getClientIp(request);
			DMHaBai haBai = new DMHaBai();
			haBai.setNgayHT(LocalDateTime.now());
			haBai.setIPClient(ipClient);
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

			Set<String> seenConts = new HashSet<>();

			for (Row row : sheet) {
				if (row.getRowNum() == 0)
					continue;

				try {
					String soCont = getCellValueAsString(row.getCell(1));
					if (soCont == null)
						continue;

					// Kiểm tra trùng container trong file
					if (!seenConts.add(soCont)) {
						logger.warn("Container bị trùng trong file: {}", soCont);
						// Bạn có thể quyết định có tiếp tục xử lý hay không, ở đây vẫn tiếp tục
					}

					HaBaiCT_Key key = new HaBaiCT_Key(haBai.getId(), soCont);
					if (haBaiCTService.existsById(key)) {
						// Container đã tồn tại với haBai này
						logger.warn(
								"HaBaiCT đã tồn tại trong DB với soCont='{}' và HaBai.id='{}'. Tạo HaBai mới để tạo bản ghi mới.",
								soCont, haBai.getId());

						// Tạo HaBai mới (với cùng KhachHang, IPClient, ... nhưng id khác)
						DMHaBai newHaBai = new DMHaBai();
						newHaBai.setNgayHT(LocalDateTime.now());
						newHaBai.setIPClient(haBai.getIPClient());
						newHaBai.setDmLogin(currentUser);
						newHaBai.setKhachHang(haBai.getKhachHang());
						newHaBai.setTenKH(haBai.getTenKH());
						newHaBai.setTrangThai(true);
						String newId = generateNextId(haBai.getKhachHang().getMaKH(), newHaBai.getNgayHT());
						newHaBai.setId(newId);
						haBaiService.create(newHaBai);

						// Cập nhật haBai reference sang bản mới
						haBai = newHaBai;
						key = new HaBaiCT_Key(haBai.getId(), soCont);
						logger.warn("Key HaBai mới: " + key);
					}

					HaBaiCT item = new HaBaiCT();

					String maHT = getCellValueAsString(row.getCell(0));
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
					item.setHangTau(hangTauDao.findById(maHT).orElse(null));
					item.setLoaiCont(loaiContDao.findById(loaiCont).orElse(null));
					item.setTau(tauDao.findById(maTau).orElse(null));
					item.setCangDich(cangDao.findById(maCang).orElse(null));

					haBaiCTService.create(item);

				} catch (Exception ex) {
					logger.error("Lỗi tại dòng {}: {}", row.getRowNum(), ex.getMessage(), ex);
				}
			}

		} catch (Exception e) {
			throw new RuntimeException("Lỗi khi import HaBaiCT từ Excel: " + e.getMessage(), e);
		}
	}

	public String getClientIp(HttpServletRequest request) {
	    String ip = request.getHeader("X-Forwarded-For");
	    if (ip != null && !ip.isEmpty() && !"unknown".equalsIgnoreCase(ip)) {
	        // X-Forwarded-For có thể chứa nhiều IP, lấy IP đầu tiên
	        return ip.split(",")[0].trim();
	    }
	    ip = request.getHeader("Proxy-Client-IP");
	    if (ip != null && !ip.isEmpty() && !"unknown".equalsIgnoreCase(ip)) {
	        return ip;
	    }
	    ip = request.getHeader("WL-Proxy-Client-IP");
	    if (ip != null && !ip.isEmpty() && !"unknown".equalsIgnoreCase(ip)) {
	        return ip;
	    }
	    return request.getRemoteAddr();
	}


	private String getCellValueAsString(Cell cell) {
		if (cell == null)
			return null;
		return switch (cell.getCellType()) {
		case STRING -> cell.getStringCellValue().trim();
		case NUMERIC -> String.valueOf((int) cell.getNumericCellValue()).trim();
		case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
		default -> null;
		};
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

	private String generateNextId(String maKH, LocalDateTime ngayHT) {
		String prefix = maKH + "-" + String.format("%tY%<tm", ngayHT);
		List<DMHaBai> all = haBaiService.findAll();
		long maxSuffix = all.stream().filter(Objects::nonNull).map(DMHaBai::getId)
				.filter(id -> id != null && id.startsWith(prefix)).map(id -> id.substring(prefix.length() + 1))
				.mapToLong(s -> {
					try {
						return Long.parseLong(s);
					} catch (NumberFormatException e) {
						return 0;
					}
				}).max().orElse(0);
		return prefix + "-" + String.format("%03d", maxSuffix + 1);
	}
}
