package service;

import entity.PhongBan;
import java.util.List;

public interface PhongBanService {
    List<PhongBan> getAll();

    boolean them(PhongBan phongBan);

    boolean sua(PhongBan phongBan);

    boolean xoa(String maPb);
}
