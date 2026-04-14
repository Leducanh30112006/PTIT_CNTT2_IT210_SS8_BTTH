package com.ra.ptit_cntt2_it210_ss8_btvn_btth;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BookingDto {
    @NotBlank(message = "Họ tên bệnh nhân không được để trống")
    private String patientName;

    @Min(value = 0, message = "Tuổi phải từ 0 trở lên")
    private Integer age;

    @NotNull(message = "Mã khoa không được để trống")
    @MedCode
    private String departmentCode;

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }
}
