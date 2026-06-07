package com.teshrd.datakaryawan.controller;

import com.teshrd.datakaryawan.entity.Karyawan;
import com.teshrd.datakaryawan.service.KaryawanService;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;




@RestController
@RequestMapping("/api")
@CrossOrigin
public class KaryawanController {
    @Autowired private KaryawanService karyawanService;

    @PostMapping("/karyawan")
    public Karyawan saveKaryawan(@RequestBody Karyawan karyawan) {
        return karyawanService.saveKaryawan(karyawan);
    }

    @GetMapping("/karyawan")
    public List<Karyawan> fetchKaryawanList(@RequestParam(required = false) String nikPrimary, @RequestParam(required = false) String nama) {
        return karyawanService.fetchKaryawanList(nikPrimary, nama);
    }
    
    @GetMapping("/karyawan/{id}")
    public Karyawan fetchKaryawanByNik(@PathVariable("id") Long nikPrimary) {
        return karyawanService.fetchKaryawanByNik(nikPrimary);
    }

    @PutMapping("/karyawan/{id}")
    public Karyawan updateKaryawan(@RequestBody Karyawan karyawan, @PathVariable("id") Long nikPrimary) {
        return karyawanService.updateKaryawan(karyawan, nikPrimary);
    }
    
    @DeleteMapping("/karyawan/{id}")
    public String deleteKaryawanByNik(@PathVariable("id") Long nikPrimary) {
        karyawanService.deleteKaryawanByNik(nikPrimary);
        return "Deleted Successfully";
    }
}
