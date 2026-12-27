# Primbon Jawa: Weton & Kalender Jawa — APK Aja

Aplikasi Android offline untuk melihat **weton (hari pasaran), neptu, wuku**, menghitung weton dari tanggal lahir, cek **weton jodoh**, dan melihat **kalender bulanan berlabel pasaran**. Tanpa iklan, tanpa pelacakan, tanpa izin apa pun. Dibuat oleh [APK Aja](https://apkaja.com/apk/weton/).

## Fitur

- **Hari ini**: weton (mis. *Minggu Pon*), rincian neptu (neptu hari + neptu pasaran), wuku dan hari ke-berapa dalam wuku.
- **Cek weton kelahiran**: pilih tanggal (hari/bulan/tahun, 1940–2027) → weton, neptu, wuku, hari ke-berapa dalam wuku, dan tanggal lengkap.
- **Weton jodoh**: pilih dua tanggal lahir → jumlah neptu, hasil (Pegat, Ratu, Jodoh, Topo, Tinari, Padu, Sujanan, Pesthi) dan artinya menurut primbon.
- **Kalender**: grid bulanan dengan label pasaran (Lg, Ph, Pn, Wg, Kl), tombol bulan sebelum/berikutnya, tanggal hari ini disorot.
- **Offline penuh**, **tanpa izin**, ukuran APK ±49 KB.

## Patokan perhitungan (terverifikasi)

| Bagian | Patokan |
|---|---|
| Hari | Senin 4, Selasa 3, Rabu 7, Kamis 8, Jumat 6, Sabtu 9, Minggu 5 |
| Pasaran | Legi 5, Pahing 9, Pon 7, Wage 4, Kliwon 8 |
| Siklus pasaran | 5 hari; 2026-12-27 = Minggu Pon, 2026-12-01 = Selasa Pahing, 1945-08-17 = Jumat Legi |
| Wuku | 30 wuku × 7 hari (siklus 210 hari), tiap wuku mulai hari Minggu; 2026-12-27 = awal wuku Julungwangi (ke-9, hari 1) |
| Weton jodoh | (neptu 1 + neptu 2) mod 8 → 1 Pegat, 2 Ratu, 3 Jodoh, 4 Topo, 5 Tinari, 6 Padu, 7 Sujanan, 0 Pesthi |

Cek silang: **13 Januari 2027 = Rabu Kliwon, wuku Galungan hari ke-4** (Galungan) dan **23 Januari 2027 = Sabtu Kliwon, wuku Kuningan hari ke-7** (Kuningan) — cocok dengan kalender Bali/pawukon dan Almanak 2027.

Hasil interpretasi weton jodoh mengikuti primbon yang umum beredar (pola bagi-8). Sebagian sumber memakai susunan lain, dan seluruh isi aplikasi ini adalah pengetahuan budaya & hiburan — bukan ramalan pasti.

## Unduh

APK resmi hanya dirilis lewat **GitHub Releases** repositori ini:

- [Rilis terbaru](../../releases/latest) — `apkaja-weton-1.0.0.apk` + `.sha256`
- Halaman informasi & tautan: https://apkaja.com/apk/weton/

```bash
sha256sum apkaja-weton-1.0.0.apk
```

## Kompatibilitas

| | |
|---|---|
| Paket | `com.apkaja.weton` |
| Versi | 1.0.0 (versionCode 1) |
| Android minimal | 7.0 (API 24) |
| Target SDK | 35 (Android 15) |
| Lisensi | MIT |
| Izin | tidak ada |
| Ukuran APK | ±49 KB |

## Struktur proyek

```
AndroidManifest.xml
app.json
res/values/strings.xml
res/layout/date_row.xml              pemilih tanggal (NumberPicker hari/bulan/tahun)
res/mipmap-*/ic_launcher.png
src/com/apkaja/weton/MainActivity.java
src/com/apkaja/weton/WetonCalc.java  mesin kalender murni-Java (tanpa dependensi Android)
src/com/apkaja/weton/DateRow.java
```

`WetonCalc.java` tidak bergantung pada API Android sehingga bisa diuji di JVM desktop: `daysFromCivil` (algoritma kalender sipil), `weekday`, `pasaran`, `wuku`, `neptu`, `jodohIndex`.

## English

**Primbon Jawa: Weton & Kalender Jawa** is an offline Android app for the Javanese 5-day pasaran cycle and 210-day pawukon: today's weton/neptu/wuku, weton lookup for any birth date, weton-compatibility ("jodoh") calculation and a month calendar labelled with pasaran days. No ads, no permissions, no network. For cultural learning & entertainment only.

## Lisensi

[MIT](LICENSE) © 2026 APK Aja (apkaja.com)