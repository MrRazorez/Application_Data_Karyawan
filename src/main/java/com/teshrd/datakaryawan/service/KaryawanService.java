package com.teshrd.datakaryawan.service;

import com.teshrd.datakaryawan.entity.Karyawan;
import java.util.List;

public interface KaryawanService {
    Karyawan saveKaryawan(Karyawan karyawan);
    List<Karyawan> fetchKaryawanList(String nikPrimary, String nama);
    Karyawan fetchKaryawanByNik(Long nikPrimary);
    Karyawan updateKaryawan(Karyawan karyawan, Long nikPrimary);
    void deleteKaryawanByNik(Long nikPrimary);
}