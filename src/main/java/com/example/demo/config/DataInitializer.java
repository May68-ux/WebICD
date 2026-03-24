package com.example.demo.config;

import com.example.demo.dao.DMLoginDAO;
import com.example.demo.dao.DMRolesDAO;
import com.example.demo.model.DMKhachHang;
import com.example.demo.model.DMLogin;
import com.example.demo.model.DMRoles;
import com.example.demo.services.business.inforDropOff.DMKhachHangService;
import com.example.demo.utils.RoleEnum;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Khởi tạo dữ liệu mặc định cho hệ thống khi ứng dụng Spring Boot khởi chạy.
 */

@Configuration
public class DataInitializer {

	private final DMKhachHangService khachHangService;

	public DataInitializer(DMKhachHangService khachHangService) {
		this.khachHangService = khachHangService;
	}

	@Bean
	@Order(0)
	CommandLineRunner testDatabaseConnection(DMLoginDAO dao) {
		return args -> {
			long count = dao.count();
			System.out.println("DB Connection OK. Number of users: " + count);
		};
	}

	/**
	 * Tạo danh sách các quyền (roles) hệ thống nếu chưa có.
	 *
	 * @param roleDao DAO tương tác bảng roles
	 * @return CommandLineRunner thực thi sau khi Spring Boot khởi động
	 */
	@Bean
	@Order(1)
	CommandLineRunner initSystemRoles(DMRolesDAO roleDao) {
		return args -> {
			for (RoleEnum roleEnum : RoleEnum.values()) {
				if (!roleDao.existsById(roleEnum.getId())) {
					DMRoles role = new DMRoles();
					role.setId(roleEnum.getId());
					role.setRoleName(roleEnum.getName());
					roleDao.save(role);
					System.out.printf("Role '%s' created.\n", roleEnum.getName());
				}
			}
		};
	}

	/**
	 * Tạo tài khoản admin mặc định nếu chưa tồn tại.
	 *
	 * @param dao             DAO tương tác bảng login
	 * @param passwordEncoder Bean mã hóa mật khẩu
	 * @return CommandLineRunner thực thi sau khi Spring Boot khởi động
	 */
	@Bean
	@Order(2)
	CommandLineRunner initAdminUser(DMLoginDAO dao, PasswordEncoder passwordEncoder) {
		return args -> {
			String adminId = "admin123";
			if (!dao.existsById(adminId)) {
				DMLogin admin = new DMLogin();
				admin.setId(adminId); // đăng nhập
				admin.setUserName("Quản trị hệ thống"); // tên hiển thị
				admin.setPass(passwordEncoder.encode("123456"));
				admin.setNhom(RoleEnum.QUAN_TRI.getId()); // 1 = QuanTri
				admin.setEmail("admin@example.com");
				admin.setStatus(true);

				// Trường mặc định
				admin.setTwoFactorEnabled(false);
				admin.setLockoutEnabled(false);
				admin.setAccessFailedCount(0);

				DMKhachHang newKH = khachHangService.findByID("3702670794");

				if (newKH == null) {
					newKH = new DMKhachHang();
					newKH.setMaKH("3702670794");
					newKH.setTenCT("CÔNG TY TNHH ĐIỆN TỬ THÔNG MINH TCL (VIỆT NAM)");
					// Thiết lập các trường bắt buộc khác nếu có

					// Lưu khách hàng vào DB
					newKH = khachHangService.save(newKH); // hoặc repository.save()
				}
				admin.setKhachHang(newKH);

				// Trường nullable / optional
				admin.setEmailConfirmed("false");
				admin.setSecurityStamp("init");
				admin.setPhoneNumber("0926265490");
				admin.setPhoneNumberConfirmed("false");

				dao.save(admin);
				System.out.println("Admin user created: admin123 / 123456");
			} else {
				System.out.println("Admin user already exists, skipping creation.");
			}
		};
	}

}
