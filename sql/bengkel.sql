DROP DATABASE IF EXISTS db_bengkel;
CREATE DATABASE db_bengkel; USE db_bengkel;
CREATE TABLE petugas(id INT AUTO_INCREMENT PRIMARY KEY, username VARCHAR(30) UNIQUE NOT NULL, password VARCHAR(60) NOT NULL, nama VARCHAR(60) NOT NULL) ENGINE=InnoDB;
CREATE TABLE pelanggan(id INT AUTO_INCREMENT PRIMARY KEY, kode VARCHAR(10) UNIQUE NOT NULL, nama VARCHAR(60) NOT NULL, no_hp VARCHAR(15) NOT NULL, info VARCHAR(30) NOT NULL, jenis ENUM('Reguler','Member') NOT NULL) ENGINE=InnoDB;
CREATE TABLE item_servis(id INT AUTO_INCREMENT PRIMARY KEY, kode VARCHAR(10) UNIQUE NOT NULL, nama VARCHAR(60) NOT NULL, stok INT NOT NULL, harga INT NOT NULL, jenis ENUM('Jasa','Sparepart') NOT NULL) ENGINE=InnoDB;
CREATE TABLE servis(id INT AUTO_INCREMENT PRIMARY KEY, no_servis VARCHAR(20) UNIQUE NOT NULL, tanggal DATE NOT NULL, pelanggan_id INT NOT NULL, petugas_id INT NOT NULL, status VARCHAR(10) NOT NULL,
  FOREIGN KEY(pelanggan_id) REFERENCES pelanggan(id), FOREIGN KEY(petugas_id) REFERENCES petugas(id)) ENGINE=InnoDB;
CREATE TABLE detail_servis(id INT AUTO_INCREMENT PRIMARY KEY, servis_id INT NOT NULL, item_id INT NOT NULL, jumlah INT NOT NULL, biaya DECIMAL(12,2) NOT NULL, denda DECIMAL(12,2) NOT NULL DEFAULT 0, tgl_ambil DATE NULL,
  FOREIGN KEY(servis_id) REFERENCES servis(id), FOREIGN KEY(item_id) REFERENCES item_servis(id)) ENGINE=InnoDB;
INSERT INTO petugas VALUES(1,'admin','admin123','Admin Bengkel');
INSERT INTO pelanggan(kode,nama,no_hp,info,jenis) VALUES('P01','Budi Santoso','081234567801','K 1234 AB','Reguler'),('P02','Siti Aminah','081234567802','M-002','Member'),('P03','Andi Wijaya','081234567803','K 5678 CD','Reguler'),('P04','Dewi Lestari','081234567804','M-004','Member'),('P05','Rudi Hartono','081234567805','K 9012 EF','Reguler');
INSERT INTO item_servis(kode,nama,stok,harga,jenis) VALUES('J01','Servis Ringan',0,50000,'Jasa'),('J02','Jasa Ganti Oli',0,15000,'Jasa'),('J03','Servis CVT',0,70000,'Jasa'),('J04','Tune Up',0,80000,'Jasa'),('J05','Jasa Ganti Ban',0,20000,'Jasa'),('S01','Oli Mesin 1L',20,55000,'Sparepart'),('S02','Busi',30,25000,'Sparepart'),('S03','Kampas Rem',15,45000,'Sparepart'),('S04','V-Belt',10,120000,'Sparepart'),('S05','Ban Luar',8,210000,'Sparepart');
INSERT INTO servis VALUES(1,'SV001','2026-12-01',1,1,'SELESAI'),(2,'SV002','2026-12-05',2,1,'SELESAI'),(3,'SV003','2026-12-10',3,1,'PROSES');
INSERT INTO detail_servis(servis_id,item_id,jumlah,biaya,denda,tgl_ambil) VALUES(1,1,1,50000,0,'2026-12-02'),(1,6,1,55000,0,'2026-12-02'),(2,3,1,63000,0,'2026-12-06'),(2,9,1,108000,0,'2026-12-06'),(3,2,1,15000,0,NULL);
