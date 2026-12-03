package giang.kma.webbansach_backend.controller;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.Authentication;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import giang.kma.webbansach_backend.entity.NguoiDung;
import giang.kma.webbansach_backend.security.LoginRequest;
import giang.kma.webbansach_backend.security.jwtResponse;
import giang.kma.webbansach_backend.service.TaikhoanService;
import giang.kma.webbansach_backend.service.UserService;
import giang.kma.webbansach_backend.service.jwtService;
import io.jsonwebtoken.Jwt;

@RestController
@RequestMapping("/tai-khoan")
@CrossOrigin(origins = "*")
public class TaiKhoanController {

    @Autowired
    private TaikhoanService taiKhoanService;
     @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired 
    UserService userService;
    @Autowired 
    jwtService jwtService;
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
    @PostMapping("/dang-nhap")
public ResponseEntity<?> dangNhap(
    //xác thục người dùng bằng tên đặng nhập và mạt khẩu
        @RequestBody LoginRequest loginRequest) {

    try {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                loginRequest.getUsername(),
                                loginRequest.getPassword()
                        )
                );
                // xác thục thành công tạo token
if(authentication.isAuthenticated()){
    final String jwt = jwtService.generateToken(loginRequest.getUsername());
    
    // Lấy danh sách quyền (VD: "ADMIN" hoặc "USER")
    String roles = authentication.getAuthorities().stream()
            .map(GrantedAuthority::getAuthority)
            .collect(Collectors.joining(","));
            
    return ResponseEntity.ok(new jwtResponse(jwt, roles)); // Truyền thêm roles
}

       

    } catch (AuthenticationException e) {

        e.printStackTrace();
    return ResponseEntity.badRequest()
            .body(e.getMessage());
    }
     return ResponseEntity.badRequest()
                .body("xác thục không thành công");
}

}