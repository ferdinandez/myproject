# 🚀 Quick Start: Setup MySQL dalam 5 Menit

Panduan super cepat untuk setup database MySQL.

---

## ⚡ Step 1: Install XAMPP (2 menit)

1. Download XAMPP: https://www.apachefriends.org/download.html
2. Install dengan default settings
3. Buka **XAMPP Control Panel**
4. Klik **Start** pada:
   - ✅ Apache
   - ✅ MySQL

---

## ⚡ Step 2: Buat Database (1 menit)

1. Buka browser → `http://localhost/phpmyadmin`
2. Klik tab **"Databases"**
3. Database name: `smart_expense_tracker`
4. Collation: `utf8mb4_unicode_ci`
5. Klik **"Create"**

---

## ⚡ Step 3: Import Schema (1 menit)

1. Klik database **`smart_expense_tracker`** di sidebar kiri
2. Klik tab **"SQL"**
3. Copy-paste isi file: `src/main/resources/database/schema.sql`
4. Klik **"Go"**
5. Selesai! ✅

Atau gunakan Import:
1. Tab **"Import"** → Choose File
2. Pilih `src/main/resources/database/schema.sql`
3. Klik **"Go"**

---

## ⚡ Step 4: Build & Run (1 menit)

```bash
# Build aplikasi
cd C:\Users\User\Documents\javaEx
mvn clean package -DskipTests

# Jalankan
java -jar target\smart-expense-tracker-1.0.0-jar-with-dependencies.jar
```

**Login:**
- Username: `admin`
- Password: `admin123`

---

## ✅ Done!

Aplikasi sekarang terhubung ke MySQL database di phpMyAdmin!

**Untuk melihat data:**
http://localhost/phpmyadmin → Database: smart_expense_tracker

---

## 🔧 Konfigurasi (Optional)

Edit `src/main/resources/database/db.properties` jika perlu:

```properties
# Default XAMPP (biasanya tidak perlu diubah)
db.host=localhost
db.port=3306
db.name=smart_expense_tracker
db.username=root
db.password=

# Jika MySQL pakai password, isi di sini:
# db.password=your_password
```

---

## 🐛 Error?

### MySQL tidak bisa start di XAMPP?
- Port 3306 bentrok → Ganti port di XAMPP Config
- Atau matikan MySQL service lain yang running

### Cannot connect to database?
- Pastikan MySQL service running di XAMPP
- Cek username/password di `db.properties`

### Unknown database?
- Database belum dibuat → Ulangi Step 2

---

**Butuh detail lebih?** Lihat `SETUP_MYSQL.md`
