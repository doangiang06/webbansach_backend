package giang.kma.webbansach_backend.security;

public class Endpoints {
    public static final String front_end_host = "http://localhost:3000";

    // ===== GET công khai =====
    public static final String[] PUBLIC_GET_ENDPOINTS = {
        "/sach",
        "/sach/**",
        "/hinh-anh",
        "/hinh-anh/**",
        "/the-loai",         
        "/the-loai/**", 
        "/su-danh-gia",     
        "/su-danh-gia/**",   
        "/nguoi-dung/search/existsByTenDangNhap",
        "/nguoi-dung/search/existsByEmail",
        "/tai-khoan/kich-hoat"
    };

    // ===== POST công khai =====
    public static final String[] PUBLIC_POST_ENDPOINTS = {
        "/tai-khoan/dang-ky",
        "/tai-khoan/dang-nhap"
    };

    // ===== GET chỉ ADMIN =====
    public static final String[] ADMIN_GET_ENDPOINTS = {
        "/nguoi-dung",
        "/nguoi-dung/**"
    };

    // ===== POST chỉ ADMIN =====
    public static final String[] ADMIN_POST_ENDPOINTS = {
        "/sach",
        "/the-loai"           // ← THÊM: tạo thể loại
    };

    // ===== PUT chỉ ADMIN (MỚI) =====
    public static final String[] ADMIN_PUT_ENDPOINTS = {
        "/sach/**",
        "/the-loai/**"        // ← THÊM: sửa thể loại
    };

    // ===== DELETE chỉ ADMIN (MỚI) =====
    public static final String[] ADMIN_DELETE_ENDPOINTS = {
        "/sach/**",
        "/the-loai/**"        // ← THÊM: xóa thể loại
    };
}