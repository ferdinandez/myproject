# 🔧 Troubleshooting: "Database schema initialization failed"

## Error yang Muncul:
```
Failed to start application: Database schema initialization failed
```

---

## ✅ Solusi Step-by-Step

### Step 1: Cek MySQL Running

**Pakai XAMPP:**
1. Buka **XAMPP Control Panel**
2. Pastikan **MySQL** statusnya **Running** (hijau)
3. Jika belum, klik **Start** pada MySQL

**Cek via Command:**
```bash
# Cek MySQL service
net start | findstr MySQL

# Atau coba ping MySQL
mysql -u root -p -e "SELECT 1"
```

---

### Step 2: Buat Database Manual

1. **Buka phpMyAdmin**: http://localhost/phpmyadmin
2. **Klik tab "Databases"**
3. **Buat database baru:**
   - Database name: `smart_expense_tracker`
   - Collation: `utf8mb4_unicode_ci`
4. **Klik "Create"**

**Atau via MySQL Command Line:**
```sql
mysql -u root -p
CREATE DATABASE smart_expense_tracker CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
EXIT;
```

---

### Step 3: Cek Konfigurasi Database

Edit file: `src/main/resources/database/db.properties`

**Untuk XAMPP default (tanpa password):**
```properties
db.host=localhost
db.port=3306
db.name=smart_expense_tracker
db.username=root
db.password=
```

**Jika MySQL pakai password:**
```properties
db.host=localhost
db.port=3306
db.name=smart_expense_tracker
db.username=root
db.password=YOUR_PASSWORD_HERE
```

---

### Step 4: Test Koneksi MySQL

**Test via Command Line:**
```bash
# Windows
mysql -u root -p -h localhost

# Ketik password (atau Enter jika kosong)
# Jika berhasil login, koneksi OK!
```

**Test via phpMyAdmin:**
- Buka: http://localhost/phpmyadmin
- Jika bisa login → MySQL running ✅
- Jika error → MySQL tidak running ❌

---

### Step 5: Rebuild dan Jalankan Ulang

```bash
# Masuk ke folder project
cd C:\Users\User\Documents\javaEx

# Rebuild aplikasi
mvn clean package -DskipTests

# Jalankan lagi
java -jar target\smart-expense-tracker-1.0.0-jar-with-dependencies.jar
```

---

## 🐛 Error Spesifik Lainnya

### Error: "Communications link failure"
**Artinya:** Tidak bisa connect ke MySQL server

**Solusi:**
1. MySQL service tidak running → Start MySQL di XAMPP
2. Port salah → Cek port di `my.ini` (default 3306)
3. Firewall block → Disable firewall atau allow port 3306

```bash
# Cek port MySQL
netstat -an | findstr 3306
```

---

### Error: "Access denied for user 'root'@'localhost'"
**Artinya:** Username atau password salah

**Solusi:**
1. Cek password MySQL Anda
2. Update `db.properties` dengan password yang benar
3. Atau reset password MySQL:

```sql
# Login MySQL sebagai admin
mysql -u root

# Reset password
ALTER USER 'root'@'localhost' IDENTIFIED BY 'new_password';
FLUSH PRIVILEGES;
```

Lalu update `db.properties`:
```properties
db.password=new_password
```

---

### Error: "Unknown database 'smart_expense_tracker'"
**Artinya:** Database belum dibuat

**Solusi:** Buat database manual (lihat Step 2 di atas)

---

### Error: "Table 'users' doesn't exist"
**Artinya:** Schema belum di-import

**Solusi:**
1. Buka phpMyAdmin → Database `smart_expense_tracker`
2. Tab "SQL"
3. Copy-paste isi file `src/main/resources/database/schema.sql`
4. Klik "Go"

---

### Error: "Port 3306 already in use"
**Artinya:** Port MySQL bentrok dengan aplikasi lain

**Solusi:**
1. **Matikan aplikasi yang pakai port 3306:**
   ```bash
   netstat -ano | findstr :3306
   taskkill /PID <PID_NUMBER> /F
   ```

2. **Atau ganti port MySQL:**
   - XAMPP: Config → my.ini → cari `port=3306` → ganti ke `3307`
   - Restart MySQL
   - Update `db.properties`:
     ```properties
     db.port=3307
     ```

---

## 🎯 Quick Fix (Paling Umum)

**Untuk 90% kasus, masalahnya adalah MySQL belum running!**

```bash
# 1. Buka XAMPP Control Panel
# 2. Klik Start pada MySQL
# 3. Tunggu sampai hijau
# 4. Jalankan aplikasi lagi
```

---

## 🔍 Debug Mode

Jika masih error, jalankan dengan debug untuk lihat detail:

```bash
# Jalankan dengan logging
java -jar target\smart-expense-tracker-1.0.0-jar-with-dependencies.jar > app.log 2>&1

# Buka app.log untuk lihat error detail
type app.log
```

---

## ✅ Checklist Troubleshooting

Sebelum jalankan aplikasi, pastikan:

- [ ] XAMPP terinstall
- [ ] MySQL service running (hijau di XAMPP)
- [ ] Database `smart_expense_tracker` sudah dibuat
- [ ] File `db.properties` konfigurasi benar
- [ ] Password MySQL sesuai (kosong untuk default XAMPP)
- [ ] Port 3306 tidak bentrok
- [ ] phpMyAdmin bisa diakses (http://localhost/phpmyadmin)
- [ ] Aplikasi sudah di-rebuild setelah edit config

---

## 🆘 Masih Error?

### Opsi 1: Fresh Install MySQL

1. **Uninstall MySQL** dan XAMPP
2. **Restart komputer**
3. **Install XAMPP terbaru**
4. **Start MySQL**
5. **Setup database dari awal**

### Opsi 2: Gunakan SQLite (Rollback)

Jika MySQL terlalu ribet, bisa rollback ke SQLite:

1. Checkout commit sebelum migrasi MySQL
2. Atau minta saya revert ke SQLite

### Opsi 3: Remote Database

Gunakan database cloud (free tier):
- **FreeSQLDatabase.com**
- **db4free.net**
- **Clever Cloud**

Update `db.properties` dengan remote credentials.

---

## 📞 Contact

Jika semua solusi di atas sudah dicoba tapi masih error:

1. Screenshot error lengkap
2. Copy error message dari console
3. Share log file
4. Jelaskan step mana yang error

---

**Tips:** 99% masalah database adalah karena MySQL service tidak running! 
Selalu cek XAMPP Control Panel dulu sebelum troubleshoot lainnya.
