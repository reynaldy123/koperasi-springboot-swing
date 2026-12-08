package com.koperasi.app.repository;
import com.koperasi.app.entity.Karyawan;
import org.springframework.data.jpa.repository.JpaRepository;
public interface KaryawanRepository extends JpaRepository<Karyawan,String> {}
