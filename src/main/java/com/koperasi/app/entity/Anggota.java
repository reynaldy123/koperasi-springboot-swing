package com.koperasi.app.entity;
import jakarta.persistence.*;
@Entity @Table(name="anggota")
public class Anggota {
 @Id @Column(name="noanggota") private String noAnggota;
 @Column(name="nama") private String nama;
 public String getNoAnggota(){return noAnggota;} public String getNama(){return nama;}
 @Override public String toString(){return noAnggota+" - "+nama;}
}
