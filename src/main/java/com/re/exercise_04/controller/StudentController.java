package com.re.exercise_04.controller;

import com.re.exercise_04.entity.SinhVien;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class StudentController {

    @GetMapping(value = "/sinhvien", produces = {"application/json", "application/xml"})
    public List<SinhVien> getSinhViens() {
        return Arrays.asList(
                new SinhVien("SV01", "Nguyen Van A", 8.5),
                new SinhVien("SV02", "Tran Thi B", 7.0),
                new SinhVien("SV03", "Le Van C", 9.2)
        );
    }
}
