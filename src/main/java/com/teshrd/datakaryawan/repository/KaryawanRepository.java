package com.teshrd.datakaryawan.repository;

import com.teshrd.datakaryawan.entity.Karyawan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
@EnableJpaRepositories
public interface KaryawanRepository extends JpaRepository<Karyawan, Long>{
    List<Karyawan> findByNikPrimaryAndNamaContainingIgnoreCase(Long nikPrimary, String nama);
    List<Karyawan> findByNikPrimary(Long nikPrimary);
    List<Karyawan> findByNamaContainingIgnoreCase(String nama);
}