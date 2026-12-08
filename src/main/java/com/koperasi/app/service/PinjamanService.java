package com.koperasi.app.service;
import com.koperasi.app.entity.*;
import com.koperasi.app.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
public class PinjamanService {
 private final PinjamanRepository pinjamanRepo; private final AnggotaRepository anggotaRepo; private final KaryawanRepository karyawanRepo;
 public PinjamanService(PinjamanRepository p, AnggotaRepository a, KaryawanRepository k){pinjamanRepo=p;anggotaRepo=a;karyawanRepo=k;}
 public List<Pinjaman> semua(){return pinjamanRepo.findAll();}
 public List<Pinjaman> cari(String kata){return pinjamanRepo.findByNoPinjamanContainingIgnoreCaseOrNoAnggotaContainingIgnoreCase(kata,kata);}
 @Transactional public Pinjaman simpan(Pinjaman p){
  if(!anggotaRepo.existsById(p.getNoAnggota())) throw new IllegalArgumentException("Nomor anggota tidak ditemukan.");
  if(!karyawanRepo.existsById(p.getAccPetugas())) throw new IllegalArgumentException("NIK petugas tidak ditemukan.");
  return pinjamanRepo.save(p);
 }
 public void hapus(String id){if(!pinjamanRepo.existsById(id))throw new IllegalArgumentException("Data pinjaman tidak ditemukan.");pinjamanRepo.deleteById(id);}
 public List<Anggota> semuaAnggota(){return anggotaRepo.findAll();}
 public List<Karyawan> semuaKaryawan(){return karyawanRepo.findAll();}
}
