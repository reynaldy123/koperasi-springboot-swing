package com.koperasi.app;
import com.koperasi.app.entity.Pinjaman;
import com.koperasi.app.service.PinjamanService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/pinjaman")
public class PinjamanApi {
 private final PinjamanService service;
 public PinjamanApi(PinjamanService service){this.service=service;}
 @GetMapping public List<Pinjaman> semua(){return service.semua();}
 @GetMapping("/search") public List<Pinjaman> cari(@RequestParam(defaultValue="") String q){return service.cari(q);}
 @PostMapping public Pinjaman tambah(@RequestBody Pinjaman p){return service.simpan(p);}
 @PutMapping("/{id}") public Pinjaman edit(@PathVariable String id,@RequestBody Pinjaman p){p.setNoPinjaman(id);return service.simpan(p);}
 @DeleteMapping("/{id}") public void hapus(@PathVariable String id){service.hapus(id);}
}
