package com.example.demo.services.dto;

import java.util.List;

import com.example.demo.dto.DMHaBaiDTO;
import com.example.demo.services.business.CrudService;

public interface DMHaBaiDTOService extends CrudService<DMHaBaiDTO, String> {

    // Lấy toàn bộ danh sách DTO (đầy đủ HaBai + HaBaiCT)
    List<DMHaBaiDTO> getAll();

    // Lấy theo ID (kế thừa CrudService nhưng có thể override)
    @Override
    DMHaBaiDTO findByID(String id);

    // Tạo mới hoặc cập nhật DTO HaBai + chi tiết
    DMHaBaiDTO saveOrUpdate(DMHaBaiDTO dto);

    // Xóa theo ID
    void delete(String id);
}
