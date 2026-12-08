package com.koperasi.app.ui;

import com.koperasi.app.entity.*;
import com.koperasi.app.service.PinjamanService;
import org.springframework.stereotype.Component;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Component
public class PinjamanFrame extends JFrame {
 private final PinjamanService service;
 private final JTextField no= new JTextField(), anggota=new JTextField(), tanggal=new JTextField("2026-12-08"), pokok=new JTextField(), bunga=new JTextField(), lama=new JTextField(), angsurPokok=new JTextField(), angsurBunga=new JTextField(), petugas=new JTextField(), search=new JTextField();
 private final DefaultTableModel model=new DefaultTableModel(new String[]{"No Pinjaman","No Anggota","Tanggal","Pokok Pinjaman","Bunga","Lama","Angsur Pokok","Angsur Bunga","NIK Petugas"},0){public boolean isCellEditable(int r,int c){return false;}};
 private final JTable table=new JTable(model);
 public PinjamanFrame(PinjamanService service){
  this.service=service; setTitle("Aplikasi Koperasi - Data Pinjaman"); setSize(1120,650); setLocationRelativeTo(null); setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  setLayout(new BorderLayout(8,8));
  JLabel heading=new JLabel("DATA PINJAMAN KOPERASI",SwingConstants.CENTER); heading.setFont(new Font("Arial",Font.BOLD,22)); add(heading,BorderLayout.NORTH);
  JPanel center=new JPanel(new BorderLayout(8,8)); center.setBorder(BorderFactory.createEmptyBorder(5,10,10,10));
  JPanel form=new JPanel(new GridLayout(0,4,7,7)); form.setBorder(BorderFactory.createTitledBorder("Form Pinjaman"));
  addField(form,"No Pinjaman",no,null); addField(form,"No Anggota",anggota,()->lookupAnggota()); addField(form,"Tanggal (YYYY-MM-DD)",tanggal,null); addField(form,"Pokok Pinjaman",pokok,null); addField(form,"Bunga Pinjaman",bunga,null); addField(form,"Lama Pinjaman (bulan)",lama,null); addField(form,"Angsuran Pokok",angsurPokok,null); addField(form,"Angsuran Bunga",angsurBunga,null); addField(form,"NIK Petugas",petugas,()->lookupPetugas());
  center.add(form,BorderLayout.NORTH);
  JPanel actions=new JPanel(new FlowLayout(FlowLayout.LEFT));
  JButton tambah=new JButton("Tambah"), edit=new JButton("Edit"), hapus=new JButton("Hapus"), bersih=new JButton("Bersihkan"), cari=new JButton("Search"), refresh=new JButton("Tampilkan Semua");
  actions.add(tambah);actions.add(edit);actions.add(hapus);actions.add(bersih);actions.add(new JLabel("Cari:"));search.setColumns(15);actions.add(search);actions.add(cari);actions.add(refresh);
  center.add(actions,BorderLayout.CENTER);
  table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
  JScrollPane scroll=new JScrollPane(table); center.add(scroll,BorderLayout.SOUTH); add(center,BorderLayout.CENTER);
  tambah.addActionListener(e->simpan(false)); edit.addActionListener(e->simpan(true)); hapus.addActionListener(e->hapus()); bersih.addActionListener(e->bersih()); cari.addActionListener(e->muat(service.cari(search.getText().trim()))); refresh.addActionListener(e->muat(service.semua()));
  table.getSelectionModel().addListSelectionListener(e->{if(!e.getValueIsAdjusting()&&table.getSelectedRow()>=0) isiForm(table.getSelectedRow());});
  muat(service.semua());
 }
 private void addField(JPanel p,String label,JTextField field,Runnable lookup){p.add(new JLabel(label)); JPanel wrap=new JPanel(new BorderLayout(3,0));wrap.add(field,BorderLayout.CENTER);if(lookup!=null){JButton b=new JButton("...");b.addActionListener(e->lookup.run());wrap.add(b,BorderLayout.EAST);}p.add(wrap);}
 private void lookupAnggota(){List<Anggota> data=service.semuaAnggota();if(data.isEmpty()){pesan("Data anggota kosong.");return;}Anggota a=(Anggota)JOptionPane.showInputDialog(this,"Pilih anggota:","Lookup Anggota",JOptionPane.PLAIN_MESSAGE,null,data.toArray(),data.get(0));if(a!=null)anggota.setText(a.getNoAnggota());}
 private void lookupPetugas(){List<Karyawan> data=service.semuaKaryawan();if(data.isEmpty()){pesan("Data karyawan kosong.");return;}Karyawan k=(Karyawan)JOptionPane.showInputDialog(this,"Pilih petugas:","Lookup Petugas",JOptionPane.PLAIN_MESSAGE,null,data.toArray(),data.get(0));if(k!=null)petugas.setText(k.getNik());}
 private Pinjaman ambilForm(){Pinjaman p=new Pinjaman();p.setNoPinjaman(no.getText().trim());p.setNoAnggota(anggota.getText().trim());p.setTglPinjaman(LocalDate.parse(tanggal.getText().trim()));p.setPokokPinjaman(new BigDecimal(pokok.getText().trim()));p.setBungaPinjaman(new BigDecimal(bunga.getText().trim()));p.setLamaPinjaman(Integer.parseInt(lama.getText().trim()));p.setAngsurPokok(new BigDecimal(angsurPokok.getText().trim()));p.setAngsurBunga(new BigDecimal(angsurBunga.getText().trim()));p.setAccPetugas(petugas.getText().trim());return p;}
 private void simpan(boolean edit){try{Pinjaman p=ambilForm();if(p.getNoPinjaman().isBlank())throw new IllegalArgumentException("No pinjaman wajib diisi.");if(edit&&table.getSelectedRow()<0)throw new IllegalArgumentException("Pilih data yang akan diedit dari tabel.");service.simpan(p);pesan(edit?"Data berhasil diubah.":"Data berhasil ditambahkan.");bersih();muat(service.semua());}catch(Exception ex){pesan("Gagal menyimpan: "+(ex.getMessage()==null?"Periksa kembali data.":ex.getMessage()));}}
 private void hapus(){int row=table.getSelectedRow();if(row<0){pesan("Pilih data yang akan dihapus.");return;}String id=model.getValueAt(row,0).toString();if(JOptionPane.showConfirmDialog(this,"Hapus pinjaman "+id+"?","Konfirmasi",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){try{service.hapus(id);pesan("Data berhasil dihapus.");bersih();muat(service.semua());}catch(Exception ex){pesan("Gagal menghapus: "+ex.getMessage());}}}
 private void muat(List<Pinjaman> rows){model.setRowCount(0);for(Pinjaman p:rows)model.addRow(new Object[]{p.getNoPinjaman(),p.getNoAnggota(),p.getTglPinjaman(),p.getPokokPinjaman(),p.getBungaPinjaman(),p.getLamaPinjaman(),p.getAngsurPokok(),p.getAngsurBunga(),p.getAccPetugas()});}
 private void isiForm(int r){no.setText(val(r,0));anggota.setText(val(r,1));tanggal.setText(val(r,2));pokok.setText(val(r,3));bunga.setText(val(r,4));lama.setText(val(r,5));angsurPokok.setText(val(r,6));angsurBunga.setText(val(r,7));petugas.setText(val(r,8));}
 private String val(int r,int c){Object v=model.getValueAt(r,c);return v==null?"":v.toString();}
 private void bersih(){no.setText("");anggota.setText("");tanggal.setText(LocalDate.now().toString());pokok.setText("");bunga.setText("");lama.setText("");angsurPokok.setText("");angsurBunga.setText("");petugas.setText("");table.clearSelection();}
 private void pesan(String s){JOptionPane.showMessageDialog(this,s);}
}
