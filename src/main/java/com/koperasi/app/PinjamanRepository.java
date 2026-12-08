package com.koperasi.app.repository;
import com.koperasi.app.entity.Pinjaman;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PinjamanRepository extends JpaRepository<Pinjaman,String> {
 List<Pinjaman> findByNoPinjamanContainingIgnoreCaseOrNoAnggotaContainingIgnoreCase(String no, String anggota);
}
