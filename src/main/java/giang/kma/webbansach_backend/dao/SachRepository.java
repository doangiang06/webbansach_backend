package giang.kma.webbansach_backend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import giang.kma.webbansach_backend.entity.Sach;



@RepositoryRestResource(path = "sach")
public interface SachRepository extends JpaRepository<Sach, Integer> {

    Page<Sach> findByTenSachContaining(
            @RequestParam("tenSach") String tenSach,
            Pageable pageable);
             Page<Sach> findByDanhSachTheLoai_MaTheLoai(
            @RequestParam("maTheLoai") int maTheLoai,
            Pageable pageable);
              Page<Sach> findByTenSachContainingAndDanhSachTheLoai_MaTheLoai(@RequestParam("tenSach") String tenSach,
            @RequestParam("maTheLoai") int maTheLoai,
            Pageable pageable);
            // Kiểm tra có sách nào thuộc thể loại này không (dùng khi xóa TheLoai)
boolean existsByDanhSachTheLoai_MaTheLoai(int maTheLoai);

// Đếm số sách thuộc thể loại (để báo cho user biết)
long countByDanhSachTheLoai_MaTheLoai(int maTheLoai);
}