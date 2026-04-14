package com.ra.ptit_cntt2_it210_ss8_btvn_btth;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MedCodeValidator implements ConstraintValidator<MedCode, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }
        return value.startsWith("MED_");
    }
}
