package com.koperasi.app.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "pinjaman")
public class Pinjaman {
    @Id @Column(name = "nopinjaman", length = 10)
    private String noPinjaman;
    @Column(name = "noanggota", nullable = false, length = 10)
    private String noAnggota;
    @Column(name = "tglpinjaman", nullable = false)
    private LocalDate tglPinjaman;
    @Column(name = "pokokpinjaman", nullable = false, precision = 18, scale = 2)
    private BigDecimal pokokPinjaman;
    @Column(name = "bungapinjaman", nullable = false, precision = 16, scale = 0)
    private BigDecimal bungaPinjaman;
    @Column(name = "lamapinjaman", nullable = false)
    private Integer lamaPinjaman;
    @Column(name = "angsurpokok", nullable = false, precision = 18, scale = 2)
    private BigDecimal angsurPokok;
    @Column(name = "angsurbunga", nullable = false, precision = 16, scale = 2)
    private BigDecimal angsurBunga;
    @Column(name = "accpetugas", nullable = false, length = 10)
    private String accPetugas;

    public String getNoPinjaman(){return noPinjaman;} public void setNoPinjaman(String v){noPinjaman=v;}
    public String getNoAnggota(){return noAnggota;} public void setNoAnggota(String v){noAnggota=v;}
    public LocalDate getTglPinjaman(){return tglPinjaman;} public void setTglPinjaman(LocalDate v){tglPinjaman=v;}
    public BigDecimal getPokokPinjaman(){return pokokPinjaman;} public void setPokokPinjaman(BigDecimal v){pokokPinjaman=v;}
    public BigDecimal getBungaPinjaman(){return bungaPinjaman;} public void setBungaPinjaman(BigDecimal v){bungaPinjaman=v;}
    public Integer getLamaPinjaman(){return lamaPinjaman;} public void setLamaPinjaman(Integer v){lamaPinjaman=v;}
    public BigDecimal getAngsurPokok(){return angsurPokok;} public void setAngsurPokok(BigDecimal v){angsurPokok=v;}
    public BigDecimal getAngsurBunga(){return angsurBunga;} public void setAngsurBunga(BigDecimal v){angsurBunga=v;}
    public String getAccPetugas(){return accPetugas;} public void setAccPetugas(String v){accPetugas=v;}
}
