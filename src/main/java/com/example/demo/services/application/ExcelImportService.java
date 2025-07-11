package com.example.demo.services.application;

import com.example.demo.dao.DMCangDAO;
import com.example.demo.dao.DMHangTauDAO;
import com.example.demo.dao.DMLoaiContDAO;
import com.example.demo.dao.DMTauDAO;
import com.example.demo.model.DMCang;
import com.example.demo.model.DMHangTau;
import com.example.demo.model.DMLoaiCont;
import com.example.demo.model.DMTau;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class ExcelImportService {

	private DMLoaiContDAO loaiContDao;
	private DMHangTauDAO hangTauDao;
	private DMCangDAO cangDao;
	private DMTauDAO tauDao;

	public ExcelImportService(DMLoaiContDAO loaiContDao, DMHangTauDAO hangTauDao, DMCangDAO cangDao, DMTauDAO tauDao) {
		super();
		this.loaiContDao = loaiContDao;
		this.hangTauDao = hangTauDao;
		this.cangDao = cangDao;
		this.tauDao = tauDao;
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
