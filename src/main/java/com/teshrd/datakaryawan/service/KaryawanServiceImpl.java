package com.teshrd.datakaryawan.service;

import com.teshrd.datakaryawan.entity.Karyawan;
import com.teshrd.datakaryawan.repository.KaryawanRepository;

import java.util.List;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class KaryawanServiceImpl implements KaryawanService {
    @Autowired
    private KaryawanRepository karyawanRepository;

    @Override
    public Karyawan saveKaryawan(Karyawan karyawan) {
        return karyawanRepository.save(karyawan);
    }

    @Override
    public List<Karyawan> fetchKaryawanList(String nikPrimary, String nama) {
        if ((nikPrimary != null && !nikPrimary.isEmpty()) && (nama != null && !nama.isEmpty())) {
            return karyawanRepository.findByNikPrimaryAndNamaContainingIgnoreCase(Long.valueOf(nikPrimary), nama);
        }

        if (nikPrimary != null && !nikPrimary.isEmpty()) {
            return karyawanRepository.findByNikPrimary(Long.valueOf(nikPrimary));
        }

        if (nama != null && !nama.isEmpty()) {
            return karyawanRepository.findByNamaContainingIgnoreCase(nama);
        }

        return karyawanRepository.findAll();
    }

    @Override
    public Karyawan fetchKaryawanByNik(Long nikPrimary) {
        return karyawanRepository.findById(nikPrimary).get();
    }

    @Override
    public Karyawan updateKaryawan(Karyawan karyawan, Long nikPrimary) {
        Karyawan karDB = karyawanRepository.findById(nikPrimary).get();

        if (Objects.nonNull(karyawan.getNama()) && !"".equalsIgnoreCase(karyawan.getNama())) {
            karDB.setNama(karyawan.getNama());
        }

        if (Objects.nonNull(karyawan.getJenisKelamin()) && !"".equalsIgnoreCase(karyawan.getJenisKelamin())) {
            karDB.setJenisKelamin(karyawan.getJenisKelamin());
        }

        if (Objects.nonNull(karyawan.getTanggalLahir())) {
            karDB.setTanggalLahir(karyawan.getTanggalLahir());
        }

        if (Objects.nonNull(karyawan.getAlamat()) && !"".equalsIgnoreCase(karyawan.getAlamat())) {
            karDB.setAlamat(karyawan.getAlamat());
        }

        if (Objects.nonNull(karyawan.getNegara()) && !"".equalsIgnoreCase(karyawan.getNegara())) {
            karDB.setNegara(karyawan.getNegara());
        }

        return karyawanRepository.save(karDB);
    }

    @Override
    public void deleteKaryawanByNik(Long nikPrimary) {
        karyawanRepository.deleteById(nikPrimary);
    }
}
