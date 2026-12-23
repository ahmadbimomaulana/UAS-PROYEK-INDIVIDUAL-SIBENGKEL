# SIBengkel - Bengkel Servis Motor (Java Swing + JDBC + MySQL)
## Menjalankan
1. Pasang JDK 17+, MySQL 8, VS Code + Extension Pack for Java.
2. Jalankan `sql/bengkel.sql` di MySQL (database db_bengkel yang lama akan dihapus).
3. Sesuaikan user/password di `db.properties`.
4. Buka folder ini di VS Code, tunggu Maven mengunduh driver, lalu Run `Main.java`.
5. Login: admin / admin123

## Aturan bisnis
| Class | Batas item | Batas ambil | Diskon | Denda inap /unit/hari |
|---|---|---|---|---|
| Reguler | 3 | 3 hari | 0% | - |
| Member | 6 | 7 hari | 10% | - |
| Jasa | - | - | - | Rp5.000 |
| Sparepart | - | - | - | Rp2.000 |

Sparepart mengurangi stok saat servis disimpan; stok bertambah kembali saat servis selesai (motor diambil) atau dibatalkan, mengikuti aturan SIPLab.
SV003 adalah contoh servis terlambat diambil (untuk uji denda).

## Pemetaan class - tabel
Petugas=petugas; Reguler/Member=pelanggan (jenis); Jasa/Sparepart=item_servis (jenis); Servis=servis; DetailServis=detail_servis.

## Cetak PDF
Tombol Cetak, pilih printer "Microsoft Print to PDF".
