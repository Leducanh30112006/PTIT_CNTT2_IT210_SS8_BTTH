package com.ra.ptit_cntt2_it210_ss8_btvn_btth;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MedCodeValidator.class)
public @interface MedCode {
    String message() default "Mã khoa phải bắt đầu bằng 'MED_'";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
