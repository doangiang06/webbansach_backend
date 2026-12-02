package giang.kma.webbansach_backend.controller;

import giang.kma.webbansach_backend.entity.TheLoai;
import giang.kma.webbansach_backend.service.TheLoaiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/the-loai")
@CrossOrigin(origins = "http://localhost:3000")
public class TheLoaiController {

    @Autowired
    private TheLoaiService theLoaiService;

    // ===== Ai cũng xem được =====
    @GetMapping
    public ResponseEntity<?> getAll() {
        return theLoaiService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        return theLoaiService.getById(id);
    }

    // ===== Chỉ ADMIN =====
    @PostMapping
    public ResponseEntity<?> save(@RequestBody TheLoai theLoai) {
        return theLoaiService.save(theLoai);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody TheLoai theLoai) {
        return theLoaiService.update(id, theLoai);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) {
        return theLoaiService.delete(id);
    }
}