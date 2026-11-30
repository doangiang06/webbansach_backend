package giang.kma.webbansach_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import giang.kma.webbansach_backend.entity.NguoiDung;
import giang.kma.webbansach_backend.service.TaikhoanService;

@RestController
@RequestMapping("/tai-khoan")
@CrossOrigin(origins = "http://localhost:3000")
public class TaiKhoanController {

    @Autowired
    private TaikhoanService taiKhoanService;

    @PostMapping("/dang-ky")
    public ResponseEntity<?> dangKyNguoiDung(@Validated @RequestBody NguoiDung nguoiDung) {
        return taiKhoanService.dangKyNguoiDung(nguoiDung);
    }

    @GetMapping("/kich-hoat")
    public ResponseEntity<?> kichHoatTaiKhoan(
            @RequestParam String email,
            @RequestParam String maKichHoat) {
        return taiKhoanService.kichHoatTaiKhoan(email, maKichHoat);
    }
}