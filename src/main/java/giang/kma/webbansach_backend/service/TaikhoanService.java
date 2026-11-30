package giang.kma.webbansach_backend.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.stereotype.Service;

import giang.kma.webbansach_backend.dao.NguoiDungRepository;
import giang.kma.webbansach_backend.entity.NguoiDung;
import giang.kma.webbansach_backend.entity.ThongBaoLoi;

@Service 
public class TaikhoanService {
    @Autowired 
    private BCryptPasswordEncoder passwordEncoder;
    @Autowired 
    private NguoiDungRepository nguoiDungRepository;
    @Autowired 
    private EmailService emailService;
    public ResponseEntity<?> dangKyNguoiDung(NguoiDung nguoiDung){
        // kiểm tả tên dang nhậpẫn tòn tại chưa
        if(nguoiDungRepository.existsByTenDangNhap(nguoiDung.getTenDangNhap())){
            return ResponseEntity.badRequest().body(new ThongBaoLoi("Tên đăng nhập đã tồn tại ."));
        }
         // kiểm tra email dang nhậpẫn tòn tại chưa
        if(nguoiDungRepository.existsByEmail(nguoiDung.getEmail())){
            return ResponseEntity.badRequest().body(new ThongBaoLoi("Email đã tồn tại ."));
        }
        // mã hóa mật khẩu
        String encryptPassword = passwordEncoder.encode(nguoiDung.getMatKhau());
        nguoiDung.setMatKhau(encryptPassword);
        // gán và gửi thông tin kích hoạt

         nguoiDung.setMaKichHoat(taoMaKichHoat());
         nguoiDung.setDaKichHoat(false);
        // lưu người dùng vào cơ sở dũ liệu 
        NguoiDung nguoiDung_daDangKy = nguoiDungRepository.save(nguoiDung);
        // gủi email cho người udngf đẻ lích hoạt
        guiEmaiKichHoat(nguoiDung.getEmail(), nguoiDung.getMaKichHoat());
        return ResponseEntity.ok("Đăng ký thành công");

    }
    // tạo đoan text ngàu nhiên
    private String taoMaKichHoat(){
        return UUID.randomUUID().toString();
    }
    private void guiEmaiKichHoat(String email ,String maKichHoat){
        String subject = "Kích hoạt tài khoản của bạn tại WebBanSach";
        String text = "Vui lòng sử dụng mã sau để kích hoạt tài khoản <"+email+">:<br/> <h1>"+maKichHoat+"<h1>";
        emailService.sendMessage("giangdoan417@gmail.com", email, subject, text);
    }


}
