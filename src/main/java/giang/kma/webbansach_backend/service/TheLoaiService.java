package giang.kma.webbansach_backend.service;

import giang.kma.webbansach_backend.entity.TheLoai;
import org.springframework.http.ResponseEntity;

public interface TheLoaiService {
    ResponseEntity<?> getAll();
    ResponseEntity<?> getById(int id);
    ResponseEntity<?> save(TheLoai theLoai);
    ResponseEntity<?> update(int id, TheLoai theLoai);
    ResponseEntity<?> delete(int id);
}