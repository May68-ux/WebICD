//package com.example.demo.controller.admin;
//
//import com.example.demo.dto.RecruitmentFormWrapper;
//import com.example.demo.dto.RecruitmentInfo;
//import com.example.demo.services.application.RecruitmentService;
//
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.servlet.mvc.support.RedirectAttributes;
//
//import java.util.List;
//
//@Controller
//@RequestMapping("/cms-user/recruitment-cms")
//public class RecruitmentCMSController {
//
//    private final RecruitmentService recruitmentService;
//
//    public RecruitmentCMSController(RecruitmentService recruitmentService) {
//        this.recruitmentService = recruitmentService;
//    }
//
//    // Hiển thị form quản trị
//    @GetMapping
//    @PreAuthorize("hasRole('ADMIN')")
//    public String showRecruitmentCMS(Model model) {
//        if (!model.containsAttribute("recruitmentFormWrapper")) {
//            List<RecruitmentInfo> list = recruitmentService.getRecruitments();
//            model.addAttribute("recruitmentFormWrapper", new RecruitmentFormWrapper(list));
//        }
//        return "cms-user/recruitment-cms";
//    }
//
//    // Xử lý khi lưu
//    @PostMapping
//    @PreAuthorize("hasRole('ADMIN')")
//    public String updateRecruitments(@ModelAttribute("recruitmentFormWrapper") RecruitmentFormWrapper wrapper,
//                                     RedirectAttributes redirectAttributes) {
//        try {
//            List<RecruitmentInfo> recruitments = wrapper.getRecruitments();
//
//            // Lọc bỏ dòng rỗng không có titleKey
//            List<RecruitmentInfo> valid = recruitments.stream()
//                    .filter(r -> r.getTitleKey() != null && !r.getTitleKey().isBlank())
//                    .toList();
//
//            boolean success = recruitmentService.saveRecruitments(valid);
//            if (success) {
//                redirectAttributes.addFlashAttribute("success", "Lưu thành công!");
//            } else {
//                redirectAttributes.addFlashAttribute("error", "Lỗi khi lưu file recruitment.json!");
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            redirectAttributes.addFlashAttribute("error", "Lỗi trong quá trình xử lý!");
//        }
//
//        return "redirect:/cms-user/recruitment-cms";
//    }
//}
