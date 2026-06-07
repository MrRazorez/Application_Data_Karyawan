package com.teshrd.datakaryawan.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Karyawan {
    @Id

    @JsonProperty("nikPrimary")
    @Column(nullable = false)
    private Long nikPrimary;

    @JsonProperty("nama")
    @Column(nullable = false)
    private String nama;

    @JsonProperty("jenisKelamin")
    private String jenisKelamin;

    @JsonProperty("tanggalLahir")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate tanggalLahir;

    @JsonProperty("alamat")
    private String alamat;

    @JsonProperty("negara")
    private String negara;
}
