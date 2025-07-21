package com.example.demo.validation;

import org.springframework.stereotype.Component;
import org.springframework.validation.BindingResult;
import com.example.demo.model.HaBaiCT;

@Component
public class HaBaiCTValidator {

	private static final int MAX_TARE = 5000;

	public void validate(HaBaiCT haBaiCT, BindingResult result) {
		Integer tare = haBaiCT.getTare();
		Integer vgm = haBaiCT.getVGM();
		Integer mgw = haBaiCT.getMGW();

		// Kiểm tra Tare
		if (tare == null || tare <= 0) {
			result.rejectValue("Tare", "error.Tare", "Tare phải lớn hơn 0 kg.");
		} else if (tare > MAX_TARE) {
			result.rejectValue("Tare", "error.Tare", "Tare không được vượt quá " + MAX_TARE + " kg.");
		}

		// Kiểm tra VGM
		if (vgm == null || vgm <= 0) {
			result.rejectValue("VGM", "error.VGM", "VGM phải lớn hơn 0 kg.");
		}

		// Kiểm tra MGW = Tare + VGM
		if (tare != null && vgm != null) {
			int expectedMGW = tare + vgm;
			if (mgw == null) {
				result.rejectValue("MGW", "error.MGW", "MGW không được để trống.");
			} else if (!mgw.equals(expectedMGW)) {
				result.rejectValue("MGW", "error.MGW", "MGW phải bằng Tare + VGM = " + expectedMGW + " kg.");
			}
		}
	}
}
