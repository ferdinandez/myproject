# 🚀 Cara Menjalankan Smart Expense Tracker

Panduan lengkap untuk menjalankan aplikasi Smart Expense Tracker.

## 🆕 FITUR BARU: Export Laporan!

✅ **Export ke PDF** - Laporan lengkap dengan format profesional  
✅ **Export ke Excel** - Tiga sheet: Ringkasan, Kategori, Transaksi  
✅ **Laporan Interaktif** - Pilih periode custom dan generate laporan

## 📋 Prasyarat

Sebelum menjalankan aplikasi, pastikan Anda memiliki:

- ✅ **Java 17 atau lebih tinggi**
- ✅ **Maven 3.6+** (jika ingin build dari source)
- ✅ **Windows 10 atau lebih baru**
- ✅ **MySQL Server** (XAMPP recommended) atau **phpMyAdmin**
- ✅ **Database `smart_expense_tracker` sudah dibuat dan di-setup**

### ⚠️ PENTING: Setup Database Dulu!

Aplikasi sekarang menggunakan **MySQL** bukan SQLite. Sebelum menjalankan aplikasi:

1. **Install XAMPP** (jika belum):
   - Download: https://www.apachefriends.org/download.html
   - Install dan start MySQL service

2. **Setup Database**:
   - Lihat panduan lengkap: **`SETUP_MYSQL.md`**
   - Atau quick setup:
     - Buka phpMyAdmin (http://localhost/phpmyadmin)
     - Buat database: `smart_expense_tracker`
     - Import file: `src/main/resources/database/schema.sql`

3. **Konfigurasi Koneksi**:
   - Edit file: `src/main/resources/database/db.properties`
   - Default XAMPP:
     ```properties
     db.host=localhost
     db.port=3306
     db.name=smart_expense_tracker
     db.username=root
     db.password=
     ```

### Cek Versi Java

Buka Command Prompt atau Terminal, lalu ketik:

```bash
java -version
```

Harusnya muncul output seperti:
```
java version "17.0.x" atau lebih tinggi
```

Jika belum terinstall atau versi di bawah 17, download dari: https://www.oracle.com/java/technologies/downloads/

---

## 🎯 Metode 1: Jalankan JAR yang Sudah Jadi (TERCEPAT)

Ini cara paling mudah dan cepat!

### Langkah-langkah:

1. **Buka Command Prompt / Terminal**
   - Tekan `Win + R`
   - Ketik `cmd` lalu Enter

2. **Masuk ke Folder Project**
   ```bash
   cd C:\Users\User\Documents\javaEx
   ```

3. **Jalankan Aplikasi**
   ```bash
   java -jar target\smart-expense-tracker-1.0.0-jar-with-dependencies.jar
   ```

4. **Aplikasi Akan Terbuka!**
   - Window login akan muncul
   - Login dengan:
     - Username: `admin`
     - Password: `admin123`

### One-Liner (Copy-Paste):
```bash
cd C:\Users\User\Documents\javaEx && java -jar target\smart-expense-tracker-1.0.0-jar-with-dependencies.jar
```

---

## 🔨 Metode 2: Build dan Jalankan dari Source

Jika Anda ingin compile ulang atau ada perubahan code:

### Langkah-langkah:

1. **Buka Command Prompt**
   ```bash
   cd C:\Users\User\Documents\javaEx
   ```

2. **Build Project** (Compile + Package)
   ```bash
   mvn clean package -DskipTests
   ```
   
   Tunggu sampai muncul pesan `BUILD SUCCESS`

3. **Jalankan Aplikasi**
   ```bash
   java -jar target\smart-expense-tracker-1.0.0-jar-with-dependencies.jar
   ```

### One-Liner (Build + Run):
```bash
cd C:\Users\User\Documents\javaEx && mvn clean package -DskipTests && java -jar target\smart-expense-tracker-1.0.0-jar-with-dependencies.jar
```

---

## ⚡ Metode 3: Compile Saja (Untuk Development)

Jika Anda sedang mengembangkan dan ingin compile tanpa package:

```bash
# Masuk folder project
cd C:\Users\User\Documents\javaEx

# Compile saja
mvn clean compile

# Atau jalankan dengan Maven
mvn exec:java -Dexec.mainClass="com.expensetracker.Main"
```

---

## 🔑 Login Default

Setelah aplikasi terbuka:

- **Username**: `admin`
- **Password**: `admin123`

---

## 📱 Quick Start Guide

### 1️⃣ Login
- Masukkan username: `admin`
- Masukkan password: `admin123`
- Klik **"Masuk"** atau tekan `Enter`

### 2️⃣ Dashboard
Anda akan melihat:
- 💰 **Saldo Total**
- 📈 **Total Pemasukan**
- 📉 **Total Pengeluaran**
- 📝 **Jumlah Transaksi**
- Tabel 10 transaksi terbaru

### 3️⃣ Tambah Transaksi
- Klik tombol hijau **"➕ Tambah Pemasukan"** atau
- Klik tombol merah **"➖ Tambah Pengeluaran"**
- Isi form:
  - **Judul**: Nama transaksi (wajib)
  - **Kategori**: Pilih dari dropdown (wajib)
  - **Jumlah**: Masukkan nominal dalam Rupiah (wajib)
  - **Tanggal**: Pilih tanggal (wajib)
  - **Deskripsi**: Catatan tambahan (opsional)
- Klik **"Simpan"**

### 4️⃣ Lihat Riwayat
- Klik **"📊 Lihat Semua Transaksi"**
- Gunakan fitur pencarian:
  - Cari berdasarkan **Judul**
  - Filter berdasarkan **Kategori**
  - Filter berdasarkan **Rentang Tanggal**
  - Urutkan berdasarkan **Jumlah**, **Tanggal**, atau **Judul**
- Klik **"🔍 Cari"** untuk menerapkan filter
- Klik **"Bersihkan"** untuk reset filter

### 5️⃣ Generate Laporan (BARU!)
- Klik **"📈 Laporan"** dari dashboard
- Pilih **Periode Laporan**:
  - Dari Tanggal
  - Sampai Tanggal  
- Klik **"📈 Generate Laporan"**
- Lihat laporan lengkap dengan:
  - Ringkasan keuangan
  - Rincian per kategori
  - Daftar transaksi
- **Export Options:**
  - **📄 Export ke PDF** - Laporan format profesional
  - **📊 Export ke Excel** - File .xlsx dengan 3 sheet

### 6️⃣ Hapus Transaksi
- Di layar Riwayat Transaksi
- Klik pada transaksi yang ingin dihapus
- Klik tombol **"🗑 Hapus"**
- Konfirmasi penghapusan

### 7️⃣ Keluar
- Klik tombol **"Keluar"** di dashboard
- Konfirmasi logout

---

## 📂 Lokasi File Penting

### Aplikasi JAR
```
C:\Users\User\Documents\javaEx\target\smart-expense-tracker-1.0.0-jar-with-dependencies.jar
```

### Database
Database otomatis terkoneksi ke MySQL di:
```
Host: localhost (atau setting di db.properties)
Port: 3306
Database: smart_expense_tracker
```

Untuk melihat data via phpMyAdmin:
```
http://localhost/phpmyadmin
```

### Source Code
```
C:\Users\User\Documents\javaEx\src\main\java\com\expensetracker\
```

---

## 🐛 Troubleshooting

### ❌ Error: "java is not recognized"

**Solusi:** Java belum terinstall atau belum ada di PATH

1. Install Java 17: https://www.oracle.com/java/technologies/downloads/
2. Set JAVA_HOME environment variable
3. Restart Command Prompt

### ❌ Error: "Cannot find JAR file"

**Solusi:** Build aplikasi terlebih dahulu

```bash
cd C:\Users\User\Documents\javaEx
mvn clean package -DskipTests
```

### ❌ Error: "Database locked" atau aplikasi tidak bisa di-compile

**Solusi:** Ada aplikasi yang masih berjalan

1. Tutup aplikasi Smart Expense Tracker yang sedang berjalan
2. Atau kill process Java:
   ```bash
   tasklist | findstr java
   taskkill /F /PID <nomor_pid>
   ```
3. Coba compile lagi

### ❌ Error: "Cannot connect to database"

**Solusi:** MySQL tidak running atau konfigurasi salah

1. Pastikan MySQL service running:
   - XAMPP: Start MySQL dari XAMPP Control Panel
   - Windows Services: MySQL service harus running
2. Cek konfigurasi di `src/main/resources/database/db.properties`
3. Test koneksi di phpMyAdmin (http://localhost/phpmyadmin)
4. Lihat panduan lengkap di `SETUP_MYSQL.md`

### ❌ Error: "Access denied for user 'root'@'localhost'"

**Solusi:** Password MySQL salah

1. Cek password MySQL Anda
2. Update file `src/main/resources/database/db.properties`:
   ```properties
   db.password=your_mysql_password
   ```
3. Rebuild aplikasi:
   ```bash
   mvn clean package -DskipTests
   ```

### ❌ Error: "Unknown database 'smart_expense_tracker'"

**Solusi:** Database belum dibuat

1. Buka phpMyAdmin
2. Buat database: `smart_expense_tracker`
3. Import schema dari: `src/main/resources/database/schema.sql`
4. Lihat `SETUP_MYSQL.md` untuk panduan lengkap

### ❌ Error: "Communications link failure"

**Solusi:** MySQL tidak bisa diakses

1. Cek MySQL service status
2. Cek port di `db.properties` (default: 3306)
3. Restart MySQL service
4. Cek firewall tidak block port 3306

### ❌ Tidak Bisa Login

**Solusi:**

- Gunakan kredensial default: `admin` / `admin123`
- Jika akun terkunci, tunggu 15 menit
- Atau reset database (lihat di atas)

### ❌ Aplikasi Crash saat Dibuka

**Solusi:**

1. Cek versi Java: `java -version` (harus 17+)
2. Rebuild aplikasi:
   ```bash
   mvn clean package -DskipTests
   ```
3. Hapus folder target dan build ulang:
   ```bash
   rmdir /s /q target
   mvn clean package -DskipTests
   ```

---

## 💡 Tips & Trik

### Shortcut Keyboard

- **Login Screen**: Tekan `Enter` untuk login
- **Dashboard**: Tombol aksi cepat dengan mouse

### Menutup Aplikasi

Cara 1: Klik tombol **"Keluar"** di dashboard
Cara 2: Klik tombol `X` di pojok kanan atas window
Cara 3: Tekan `Alt + F4`

### Membuat Shortcut Desktop

1. Buat file `run.bat` dengan isi:
   ```batch
   @echo off
   cd C:\Users\User\Documents\javaEx
   java -jar target\smart-expense-tracker-1.0.0-jar-with-dependencies.jar
   ```

2. Buat shortcut dari file `run.bat` ke desktop

3. (Opsional) Ganti icon shortcut dengan icon keuangan

---

## 🎨 Fitur Aplikasi

### ✨ Fitur Utama
- 📱 **Dashboard Modern** dengan summary cards
- 💰 **Manajemen Transaksi** (Income/Expense)
- 🔍 **Pencarian & Filter** advanced
- 📊 **Riwayat Transaksi** dengan sorting
- 📈 **Laporan Keuangan** interaktif
- 📄 **Export ke PDF** format profesional
- 📊 **Export ke Excel** dengan multiple sheets
- 🔐 **Keamanan** dengan enkripsi password

### 📊 Format Laporan

#### PDF Export Features:
- ✅ Header dengan informasi pengguna & periode
- ✅ Ringkasan keuangan (Pemasukan, Pengeluaran, Saldo)
- ✅ Tabel rincian per kategori dengan persentase
- ✅ Daftar semua transaksi dalam periode
- ✅ Format profesional dengan border dan styling
- ✅ Footer dengan timestamp generation

#### Excel Export Features:
- ✅ **Sheet 1: Ringkasan** - Info umum dan total keuangan
- ✅ **Sheet 2: Rincian Kategori** - Breakdown per kategori dengan %
- ✅ **Sheet 3: Daftar Transaksi** - Semua transaksi detail
- ✅ Auto-sized columns dan professional formatting
- ✅ Currency formatting untuk Rupiah
- ✅ Percentage formatting untuk breakdown

### Kategori Pemasukan
- 💼 Gaji
- 💻 Freelance
- 📈 Investasi
- 🎁 Hadiah
- 📦 Lainnya

### Kategori Pengeluaran
- 🍔 Makanan
- 🚗 Transportasi
- 🎮 Hiburan
- 💡 Tagihan
- 🛍️ Belanja
- 🏥 Kesehatan
- 📚 Pendidikan
- 📦 Lainnya

---

## 🔒 Fitur Keamanan

- ✅ Password dienkripsi dengan SHA-256
- ✅ Akun terkunci setelah 5x gagal login (15 menit)
- ✅ Session timeout 30 menit
- ✅ Proteksi SQL injection

---

## ⚙️ Command Reference

### Development Commands

```bash
# Compile saja
mvn clean compile

# Compile + Run tests
mvn clean test

# Compile + Package JAR
mvn clean package

# Package tanpa test (lebih cepat)
mvn clean package -DskipTests

# Run dengan Maven
mvn exec:java -Dexec.mainClass="com.expensetracker.Main"

# Clean target folder
mvn clean
```

### Quick Commands

```bash
# Build cepat
mvn package -DskipTests

# Run
java -jar target\smart-expense-tracker-1.0.0-jar-with-dependencies.jar

# Build + Run (one command)
mvn clean package -DskipTests && java -jar target\smart-expense-tracker-1.0.0-jar-with-dependencies.jar
```

---

## 📊 Aturan Validasi

Saat menginput transaksi:

- **Judul**: 1-200 karakter (wajib)
- **Jumlah**: 0.01 - 999,999,999.99 (max 2 desimal, wajib)
- **Tanggal**: Tidak boleh di masa depan (wajib)
- **Deskripsi**: Max 1000 karakter (opsional)

---

## 📞 Bantuan

Jika masih mengalami masalah:

1. Cek dokumentasi lengkap: `README.md`
2. Cek ringkasan project: `PROJECT_SUMMARY.md`
3. Review kode di folder `src/main/java/`

---

## 🎓 Untuk Presentasi

### Demo Flow:

1. **Jalankan aplikasi** → Tunjukkan splash screen
2. **Login** → Demo autentikasi
3. **Dashboard** → Tunjukkan summary cards modern
4. **Tambah Pemasukan** → Demo form transaksi
5. **Tambah Pengeluaran** → Demo validasi
6. **Lihat Riwayat** → Demo pencarian & filter
7. **Sort Data** → Demo pengurutan
8. **Hapus Transaksi** → Demo konfirmasi delete
9. **Logout** → Demo keamanan session

---

**Selamat Menggunakan Smart Expense Tracker! 💰**

**Version:** 1.0.0  
**Last Updated:** June 15, 2026  
**Status:** ✅ Production Ready

---

Dibuat dengan ❤️ oleh Ferdinand Wahyudha

## 🆕 FITUR BARU: Laporan Export

### 📊 Cara Generate Laporan

1. **Buka Laporan**
   ```
   Dashboard → Klik tombol "📈 Laporan"
   ```

2. **Pilih Periode**
   - Dari Tanggal: Pilih tanggal mulai
   - Sampai Tanggal: Pilih tanggal akhir
   - Default: Awal bulan ini sampai hari ini

3. **Generate Laporan**
   ```
   Klik "📈 Generate Laporan"
   ```

4. **Lihat Hasil**
   - Ringkasan keuangan lengkap
   - Breakdown per kategori dengan persentase
   - Daftar transaksi terbaru

### 📄 Export ke PDF

1. **Generate laporan** terlebih dahulu
2. **Klik "📄 Export ke PDF"**
3. **Pilih lokasi** dan nama file
4. **File PDF siap!** dengan:
   - Header profesional dengan logo
   - Tabel ringkasan keuangan
   - Breakdown kategori dengan persentase
   - Daftar lengkap transaksi
   - Footer dengan timestamp

### 📊 Export ke Excel

1. **Generate laporan** terlebih dahulu  
2. **Klik "📊 Export ke Excel"**
3. **Pilih lokasi** dan nama file
4. **File Excel dengan 3 sheet:**
   - **Sheet 1: Ringkasan** - Info umum & total
   - **Sheet 2: Rincian Kategori** - Breakdown dengan %
   - **Sheet 3: Daftar Transaksi** - Semua detail

### 💡 Tips Laporan

- **Default Period**: Otomatis set awal bulan sampai hari ini
- **Custom Period**: Bisa pilih periode apapun
- **File Naming**: Auto-generate nama file dengan tanggal
- **Format Support**: PDF untuk presentasi, Excel untuk analisis
- **Data Complete**: Semua data sesuai filter yang dipilih

---

## 🎓 Update Demo Flow Presentasi

### Demo Flow dengan Fitur Laporan Baru:

1. **Jalankan aplikasi** → Splash screen modern
2. **Login** → Autentikasi aman (admin/admin123)
3. **Dashboard** → Summary cards real-time
4. **Tambah Data Sample**:
   - Tambah 2-3 pemasukan berbeda kategori
   - Tambah 3-4 pengeluaran berbeda kategori
5. **Demo Laporan** → **⭐ HIGHLIGHT UTAMA ⭐**:
   - Klik tombol "📈 Laporan"
   - Show periode selector
   - Generate laporan → tunjukkan hasil
   - Export PDF → buka file hasil
   - Export Excel → buka 3 sheets
6. **Demo Riwayat** → Search, filter, sort
7. **Demo Delete** → Konfirmasi hapus
8. **Logout** → Session security

### ⭐ Selling Points untuk Presentasi:

1. **"Tidak Cuma Input Data"** - Ada analisis dan laporan
2. **"Export Profesional"** - PDF rapih, Excel multi-sheet  
3. **"Ready for Business"** - Format laporan standar industri
4. **"Complete Package"** - Input, analisis, export semua ada
5. **"User Friendly"** - Modern UI, mudah digunakan

---

**Aplikasi Smart Expense Tracker sekarang LENGKAP dengan fitur export laporan profesional!** 🎉
