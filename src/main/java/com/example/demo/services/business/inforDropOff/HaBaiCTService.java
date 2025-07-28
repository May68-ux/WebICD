package com.example.demo.services.business.inforDropOff;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.query.Param;

import com.example.demo.model.HaBaiCT;
import com.example.demo.model.id.HaBaiCT_Key;
import com.example.demo.services.business.CrudService;

public interface HaBaiCTService extends CrudService<HaBaiCT, HaBaiCT_Key> {
//	List<HaBaiCT> findByKhachHangMaKH(String maKH);

	// Lấy tất cả bản ghi chưa xóa
	List<HaBaiCT> findAllActive();

	// Lấy bản ghi theo khóa chính nếu chưa xóa
	Optional<HaBaiCT> findActiveById(@Param("id") String id, @Param("soCont") String soCont);

	// Lấy bản ghi theo mã khách hàng chưa xóa
	List<HaBaiCT> findByKhachHangMaKH(@Param("maKH") String maKH);

	void softDelete(HaBaiCT_Key key);
}
