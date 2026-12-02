package giang.kma.webbansach_backend.service.impl;

import giang.kma.webbansach_backend.dao.SachRepository;
import giang.kma.webbansach_backend.dao.TheLoaiRepository;
import giang.kma.webbansach_backend.entity.TheLoai;
import giang.kma.webbansach_backend.service.TheLoaiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheLoaiServiceImpl implements TheLoaiService {

    @Autowired
    private TheLoaiRepository theLoaiRepository;

    @Autowired
    private SachRepository sachRepository;

    @Override
    public ResponseEntity<?> getAll() {
        List<TheLoai> list = theLoaiRepository.findAll();
        return ResponseEntity.ok(list);
    }

    @Override
    public ResponseEntity<?> getById(int id) {
        if (!theLoaiRepository.existsById(id)) {
            return ResponseEntity.badRequest().body("Thể loại không tồn tại!");
        }
        return ResponseEntity.ok(theLoaiRepository.findById(id).get());
    }

    @Override
    public ResponseEntity<?> save(TheLoai theLoai) {
        if (theLoai.getTenTheLoai() == null || theLoai.getTenTheLoai().isBlank()) {
            return ResponseEntity.badRequest().body("Tên thể loại không được để trống!");
        }
        if (theLoaiRepository.existsByTenTheLoai(theLoai.getTenTheLoai().trim())) {
            return ResponseEntity.badRequest().body("Thể loại này đã tồn tại!");
        }
        TheLoai newTL = new TheLoai();
        newTL.setTenTheLoai(theLoai.getTenTheLoai().trim());
        TheLoai saved = theLoaiRepository.save(newTL);
        return ResponseEntity.ok(saved);
    }

    @Override
    public ResponseEntity<?> update(int id, TheLoai theLoai) {
        if (!theLoaiRepository.existsById(id)) {
            return ResponseEntity.badRequest().body("Thể loại không tồn tại!");
        }
        if (theLoai.getTenTheLoai() == null || theLoai.getTenTheLoai().isBlank()) {
            return ResponseEntity.badRequest().body("Tên thể loại không được để trống!");
        }
        TheLoai existing = theLoaiRepository.findById(id).get();
        existing.setTenTheLoai(theLoai.getTenTheLoai().trim());
        return ResponseEntity.ok(theLoaiRepository.save(existing));
    }

    @Override
    public ResponseEntity<?> delete(int id) {
        if (!theLoaiRepository.existsById(id)) {
            return ResponseEntity.badRequest().body("Thể loại không tồn tại!");
        }
        // Vì TheLoai <-> Sach là ManyToMany, kiểm tra xem còn sách nào không
        long count = sachRepository.countByDanhSachTheLoai_MaTheLoai(id);
        if (count > 0) {
            return ResponseEntity.badRequest()
                .body("Không thể xóa: vẫn còn " + count + " sách thuộc thể loại này!");
        }
        theLoaiRepository.deleteById(id);
        return ResponseEntity.ok("Xóa thể loại thành công!");
    }
}