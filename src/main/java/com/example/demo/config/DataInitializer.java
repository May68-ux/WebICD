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

@Configuration
public class DataInitializer {
	
	private final DMKhachHangService khachHangService;

	public DataInitializer(DMKhachHangService khachHangService) {
		this.khachHangService = khachHangService;
	}

	@Bean
	@Order(1)
	public CommandLineRunner initSystemRoles(DMRolesDAO roleDao) {
		return args -> {
			for (RoleEnum roleEnum : RoleEnum.values()) {
				if (!roleDao.existsById(roleEnum.getId())) {
					DMRoles role = new DMRoles();
					role.setId(roleEnum.getId());
					role.setRoleName(roleEnum.getName());
					roleDao.save(role);
					System.out.printf("✅ Role '%s' created.\n", roleEnum.getName());
				}
			}
		};
	}

	@Bean
	@Order(2)
	public CommandLineRunner initAdminUser(DMLoginDAO dao, PasswordEncoder passwordEncoder) {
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

				// Trường mặc định cần có để tránh lỗi
				admin.setTwoFactorEnabled(false);
				admin.setLockoutEnabled(false);
				admin.setAccessFailedCount(0);
				
				DMKhachHang newKH = khachHangService.findByID("3702670794") ;
				admin.setKhachHang(newKH);

				// Các trường nullable (có thể để trống hoặc gán giá trị mặc định)
				admin.setEmailConfirmed("false");
				admin.setSecurityStamp("init"); // có thể random UUID nếu muốn
				admin.setPhoneNumber("0926265490");
				admin.setPhoneNumberConfirmed("false");

				dao.save(admin);
				System.out.println("✅ Admin user created: admin123 / 123456");
			} else {
				System.out.println("ℹ️ Admin user already exists, skipping creation.");
			}
		};
	}

}
