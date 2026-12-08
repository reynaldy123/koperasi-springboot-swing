package com.koperasi.app.entity;
import jakarta.persistence.*;
@Entity @Table(name="karyawan")
public class Karyawan {
 @Id @Column(name="nik") private String nik;
 @Column(name="nama") private String nama;
 public String getNik(){return nik;} public String getNama(){return nama;}
 @Override public String toString(){return nik+" - "+nama;}
}
