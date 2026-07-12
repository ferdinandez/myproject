# 🗄️ Setup MySQL Database untuk Smart Expense Tracker

Panduan lengkap untuk setup database MySQL menggunakan phpMyAdmin atau command line.

---

## 📋 Prasyarat

Sebelum mulai, pastikan Anda sudah install:

- ✅ **XAMPP** (termasuk MySQL dan phpMyAdmin)
  - Download: https://www.apachefriends.org/download.html
- ✅ **MySQL Workbench** (opsional, untuk GUI)
- ✅ Atau **MySQL Server standalone**

---

## 🚀 Metode 1: Setup dengan phpMyAdmin (RECOMMENDED)

### Langkah 1: Jalankan XAMPP

1. Buka **XAMPP Control Panel**
2. Start **Apache** (untuk phpMyAdmin)
3. Start **MySQL** (untuk database server)

```
[Apache]  [Start]  → Running
[MySQL]   [Start]  → Running
```

### Langkah 2: Buka phpMyAdmin

1. Buka browser
2. Akses: `http://localhost/phpmyadmin`
3. Login (default biasanya tanpa password)

### Langkah 3: Buat Database Baru

1. Klik tab **"Databases"** di atas
2. Di bagian "Create database":
   - **Database name**: `smart_expense_tracker`
   - **Collation**: `utf8mb4_unicode_ci`
3. Klik **"Create"**

### Langkah 4: Import Schema

**Option A: Copy-Paste SQL**

1. Klik database **`smart_expense_tracker`** di sidebar kiri
2. Klik tab **"SQL"** di atas
3. Copy seluruh isi file `src/main/resources/database/schema.sql`
4. Paste ke text area
5. Klik **"Go"** di bawah

**Option B: Import File**

1. Klik database **`smart_expense_tracker`** di sidebar kiri
2. Klik tab **"Import"**
3. Klik **"Choose File"**
4. Pilih file `src/main/resources/database/schema.sql`
5. Klik **"Go"** di bawah

### Langkah 5: Verifikasi

Setelah import berhasil, Anda akan melihat 4 tabel:

- ✅ **users** (dengan 1 row: admin user)
- ✅ **transactions** (kosong)
- ✅ **budgets** (kosong)
- ✅ **savings_targets** (kosong)

Klik tabel **users**, lalu tab **"Browse"** untuk melihat admin user.

### Langkah 6: Konfigurasi Aplikasi

Edit file `src/main/resources/database/db.properties`:

```properties
# Default XAMPP configuration
db.host=localhost
db.port=3306
db.name=smart_expense_tracker
db.username=root
db.password=
```

**Jika MySQL Anda pakai password:**
```properties
db.password=your_mysql_password
```

---

## 🖥️ Metode 2: Setup dengan MySQL Command Line

### Langkah 1: Buka MySQL Command Line

**Windows:**
```bash
# Jika XAMPP
cd C:\xampp\mysql\bin
mysql -u root -p

# Jika MySQL standalone
mysql -u root -p
```

**Masukkan password MySQL** (kosong jika tidak ada password)

### Langkah 2: Buat Database

```sql
CREATE DATABASE smart_expense_tracker 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

USE smart_expense_tracker;
```

### Langkah 3: Import Schema

**Option A: Source command**
```sql
SOURCE C:/Users/User/Documents/javaEx/src/main/resources/database/schema.sql;
```

**Option B: Copy-paste SQL**
- Copy isi file `schema.sql`
- Paste ke command line
- Enter

### Langkah 4: Verifikasi

```sql
-- Lihat semua tabel
SHOW TABLES;

-- Lihat struktur tabel users
DESCRIBE users;

-- Lihat admin user
SELECT * FROM users;

-- Exit
EXIT;
```

---

## 🔒 Setup User & Privileges (Production)

Untuk keamanan production, buat user khusus:

```sql
-- Buat user baru
CREATE USER 'expense_app'@'localhost' IDENTIFIED BY 'password_kuat_123';

-- Berikan privileges
GRANT ALL PRIVILEGES ON smart_expense_tracker.* TO 'expense_app'@'localhost';

-- Refresh privileges
FLUSH PRIVILEGES;
```

Update `db.properties`:
```properties
db.username=expense_app
db.password=password_kuat_123
```

---

## ⚙️ Konfigurasi Database

### File: `src/main/resources/database/db.properties`

```properties
# ========================================
# MySQL Database Configuration
# ========================================

# Basic connection settings
db.host=localhost          # Hostname (biasanya localhost)
db.port=3306              # Port (default MySQL: 3306)
db.name=smart_expense_tracker  # Database name
db.username=root          # MySQL username
db.password=              # MySQL password (kosong untuk XAMPP default)

# Connection pool settings (optional, untuk future enhancement)
db.pool.minSize=5
db.pool.maxSize=20
db.pool.timeout=30000
```

### Contoh Konfigurasi Lain:

**XAMPP Default:**
```properties
db.host=localhost
db.port=3306
db.name=smart_expense_tracker
db.username=root
db.password=
```

**XAMPP dengan Password:**
```properties
db.host=localhost
db.port=3306
db.name=smart_expense_tracker
db.username=root
db.password=yourpassword
```

**Remote MySQL Server:**
```properties
db.host=192.168.1.100
db.port=3306
db.name=smart_expense_tracker
db.username=remote_user
db.password=remote_password
```

**MySQL on Different Port:**
```properties
db.host=localhost
db.port=3307
db.name=smart_expense_tracker
db.username=root
db.password=
```

---

## 🧪 Testing Koneksi

### Test 1: Dari phpMyAdmin

1. Buka phpMyAdmin
2. Klik database `smart_expense_tracker`
3. Klik tab "SQL"
4. Jalankan query test:

```sql
-- Test query
SELECT * FROM users WHERE username = 'admin';
```

Hasil harus menampilkan 1 row dengan username "admin".

### Test 2: Dari Aplikasi

1. Build aplikasi:
   ```bash
   mvn clean package -DskipTests
   ```

2. Jalankan aplikasi:
   ```bash
   java -jar target\smart-expense-tracker-1.0.0-jar-with-dependencies.jar
   ```

3. Login dengan:
   - **Username**: `admin`
   - **Password**: `admin123`

4. Jika berhasil login → koneksi berhasil! ✅

---

## 🐛 Troubleshooting

### ❌ Error: "Access denied for user 'root'@'localhost'"

**Solusi:**
1. Cek password MySQL Anda
2. Update `db.properties` dengan password yang benar
3. Atau reset password MySQL:

```sql
-- Di MySQL command line
ALTER USER 'root'@'localhost' IDENTIFIED BY 'new_password';
FLUSH PRIVILEGES;
```

### ❌ Error: "Communications link failure"

**Solusi:**
1. Pastikan MySQL service running:
   - XAMPP: Start MySQL
   - Windows Services: MySQL service harus running
2. Cek port di `db.properties` (default: 3306)
3. Cek firewall tidak block port 3306

### ❌ Error: "Unknown database 'smart_expense_tracker'"

**Solusi:**
1. Database belum dibuat
2. Buat database manual di phpMyAdmin atau command line:
   ```sql
   CREATE DATABASE smart_expense_tracker;
   ```
3. Import schema.sql

### ❌ Error: "Table 'users' doesn't exist"

**Solusi:**
1. Schema belum di-import
2. Import ulang file `schema.sql`
3. Atau jalankan aplikasi sekali (auto-create tables)

### ❌ XAMPP MySQL tidak bisa start

**Solusi:**
1. Port 3306 sudah dipakai aplikasi lain
2. Ganti port MySQL di XAMPP:
   - Klik "Config" → "my.ini"
   - Cari `port=3306`
   - Ganti ke port lain (misal: `port=3307`)
   - Restart MySQL
   - Update `db.properties` dengan port baru

### ❌ Error: "Driver not found"

**Solusi:**
1. Pastikan MySQL dependency ada di pom.xml
2. Rebuild aplikasi:
   ```bash
   mvn clean package -DskipTests
   ```

---

## 📊 Database Schema Overview

### Tabel: users
Menyimpan informasi akun pengguna

| Column | Type | Description |
|--------|------|-------------|
| id | INT | Primary key, auto increment |
| username | VARCHAR(50) | Username unik |
| password_hash | VARCHAR(255) | Hash SHA-256 password |
| salt | VARCHAR(255) | Salt untuk hashing |
| created_at | TIMESTAMP | Waktu pembuatan akun |
| last_login | TIMESTAMP | Login terakhir |
| failed_login_attempts | INT | Jumlah gagal login |
| account_locked_until | TIMESTAMP | Waktu lock akun |
| theme_preference | VARCHAR(10) | Theme (light/dark) |

### Tabel: transactions
Menyimpan transaksi pemasukan dan pengeluaran

| Column | Type | Description |
|--------|------|-------------|
| id | INT | Primary key |
| user_id | INT | Foreign key ke users |
| title | VARCHAR(200) | Judul transaksi |
| type | VARCHAR(10) | 'income' atau 'expense' |
| category | VARCHAR(50) | Kategori transaksi |
| amount | DECIMAL(12,2) | Jumlah uang |
| description | TEXT | Deskripsi (opsional) |
| date | DATE | Tanggal transaksi |
| created_at | TIMESTAMP | Waktu dibuat |
| updated_at | TIMESTAMP | Waktu diupdate |

### Tabel: budgets
Budget limit per kategori (future feature)

### Tabel: savings_targets
Target tabungan (future feature)

---

## 🔐 Default Login

Setelah setup database, gunakan akun default:

- **Username**: `admin`
- **Password**: `admin123`

**⚠️ PENTING untuk Production:**
Ganti password admin setelah login pertama!

---

## 📈 Keuntungan MySQL vs SQLite

| Aspek | SQLite (Lama) | MySQL (Baru) |
|-------|---------------|--------------|
| **Multi-user** | ❌ Tidak | ✅ Ya |
| **Skalabilitas** | Terbatas | Tinggi |
| **Performance** | Bagus untuk single-user | Lebih baik untuk banyak user |
| **Network Access** | ❌ Tidak | ✅ Ya (remote access) |
| **Backup** | Copy file | Dump/Export tools |
| **Concurrent Access** | Terbatas | Sangat baik |
| **phpMyAdmin** | ❌ Tidak | ✅ Ya |
| **Production Ready** | Small apps | Enterprise apps |

---

## 🌐 Remote Access (Optional)

Untuk akses dari komputer lain:

### 1. Edit MySQL Config

File: `C:\xampp\mysql\bin\my.ini` (XAMPP)

```ini
# Cari baris ini:
bind-address = 127.0.0.1

# Ganti jadi:
bind-address = 0.0.0.0
```

### 2. Buat User untuk Remote Access

```sql
CREATE USER 'remote_user'@'%' IDENTIFIED BY 'password123';
GRANT ALL PRIVILEGES ON smart_expense_tracker.* TO 'remote_user'@'%';
FLUSH PRIVILEGES;
```

### 3. Update db.properties di Aplikasi Client

```properties
db.host=192.168.1.100  # IP server MySQL
db.port=3306
db.name=smart_expense_tracker
db.username=remote_user
db.password=password123
```

### 4. Firewall

Pastikan port 3306 dibuka di firewall server.

---

## 💾 Backup & Restore

### Backup Database

**Via phpMyAdmin:**
1. Pilih database `smart_expense_tracker`
2. Tab "Export"
3. Format: SQL
4. Klik "Go"

**Via Command Line:**
```bash
mysqldump -u root -p smart_expense_tracker > backup.sql
```

### Restore Database

**Via phpMyAdmin:**
1. Pilih database
2. Tab "Import"
3. Choose file
4. Klik "Go"

**Via Command Line:**
```bash
mysql -u root -p smart_expense_tracker < backup.sql
```

---

## 📝 Catatan Penting

1. **Password MySQL**: Default XAMPP tidak ada password untuk root. Untuk production, HARUS set password!

2. **Character Set**: Gunakan `utf8mb4_unicode_ci` untuk support emoji dan karakter internasional.

3. **Port**: Default MySQL adalah 3306. Jika bentrok, ganti ke port lain.

4. **Auto-increment**: MySQL gunakan `AUTO_INCREMENT`, beda dengan SQLite yang pakai `AUTOINCREMENT`.

5. **Data Types**: 
   - SQLite `TEXT` → MySQL `VARCHAR` atau `TEXT`
   - SQLite `INTEGER` → MySQL `INT`
   - SQLite `REAL` → MySQL `DECIMAL` (lebih presisi untuk uang)

6. **Foreign Keys**: MySQL dengan InnoDB engine support foreign key constraints.

---

## ✅ Checklist Setup

- [ ] XAMPP terinstall dan MySQL running
- [ ] phpMyAdmin bisa diakses (http://localhost/phpmyadmin)
- [ ] Database `smart_expense_tracker` sudah dibuat
- [ ] Schema.sql sudah di-import
- [ ] 4 tabel terlihat di phpMyAdmin
- [ ] Admin user exists di tabel users
- [ ] File `db.properties` sudah dikonfigurasi dengan benar
- [ ] Aplikasi sudah di-rebuild (`mvn clean package`)
- [ ] Test login berhasil dengan admin/admin123

---

## 🆘 Butuh Bantuan?

### Resources:
- XAMPP Documentation: https://www.apachefriends.org/docs/
- MySQL Documentation: https://dev.mysql.com/doc/
- phpMyAdmin Documentation: https://docs.phpmyadmin.net/

### Common Commands:

```bash
# Check MySQL service status
net start | findstr MySQL

# Start MySQL service
net start MySQL

# Stop MySQL service  
net stop MySQL

# MySQL command line
mysql -u root -p

# Check MySQL version
mysql --version
```

---

**Setup selesai! Database MySQL Anda siap digunakan!** 🎉

Next step: Build dan jalankan aplikasi dengan `mvn clean package -DskipTests`
