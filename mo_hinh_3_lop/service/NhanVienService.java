package service;

import entity.NhanVien;
import java.util.List;

public interface NhanVienService {
    List<NhanVien> getAll();

    boolean them(NhanVien nhanVien);

    boolean sua(NhanVien nhanVien);

    boolean xoa(String maNv);
}
