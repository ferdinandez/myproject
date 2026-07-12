# 📚 PROMPT UNTUK GENERATE BUKU TUTORIAL

Copy-paste prompt di bawah ini ke ChatGPT/GPT untuk generate buku tutorial lengkap.

---

## PROMPT UTAMA:

```
Saya ingin membuat buku tutorial lengkap dalam format Markdown untuk project Tugas Besar saya. 
Buatkan buku tutorial dengan struktur berikut:

## SPESIFIKASI BUKU:
- Format: Markdown (siap convert ke PDF)
- Target: 60-80 halaman
- Style: Professional, akademis, step-by-step tutorial
- Audience: Mahasiswa/developer pemula yang ingin replikasi project

## STRUKTUR BUKU YANG DIINGINKAN:

### COVER & INFO
- Judul: Smart Expense Tracker - Buku Tutorial Lengkap
- Subtitle: Aplikasi Manajemen Keuangan Desktop dengan Java Swing
- Author: Ferdinand Wahyudha
- Include: Nama institusi, NPM, Program studi (placeholder)

### BAB 1: PENDAHULUAN (5-7 halaman)
- Latar belakang (mengapa aplikasi ini penting)
- Permasalahan yang dihadapi pengguna
- Batasan masalah/scope project
- Tujuan pengembangan
- Manfaat aplikasi
- Target pengguna

### BAB 2: LANDASAN TEORI (8-10 halaman)
- Penjelasan Java & Swing
- Database SQLite
- Design Patterns (DAO, MVC, Singleton)
- Algoritma (Sequential Search, Sorting)
- UI/UX Principles

### BAB 3: ANALISIS & PERANCANGAN (10-12 halaman)
- Analisis kebutuhan fungsional & non-fungsional
- Use Case Diagram (deskripsi textual)
- Activity Diagram untuk flow utama (deskripsi)
- Database schema dengan ERD
- Arsitektur aplikasi (layer architecture)
- Mockup UI (deskripsi)

### BAB 4: SETUP DEVELOPMENT ENVIRONMENT (12-15 halaman)
#### 4.1 Prerequisites & Tools
- Java JDK 17+ (link download, cara install, verify)
- Maven (download, install, setup PATH, verify)
- IDE: VS Code atau Eclipse (pilih salah satu, full setup)
- Git (install, konfigurasi, basic commands)

#### 4.2 Setup VS Code (jika dipilih)
- Install VS Code
- Install Extension Pack for Java
- Install Maven for Java extension
- Konfigurasi settings.json
- Verify workspace setup

#### 4.3 Setup Eclipse (alternatif)
- Download Eclipse IDE for Java Developers
- Install dan konfigurasi
- Setup Maven integration
- Verify installation

#### 4.4 Database Setup
- SQLite: cara install (atau pakai embedded)
- DB Browser for SQLite (optional tool)
- Verify koneksi database

#### 4.5 Verifikasi Lengkap
- Test Java version
- Test Maven
- Test compile simple program
- Troubleshooting common issues


### BAB 5: IMPLEMENTASI STEP-BY-STEP (20-25 halaman)
#### 5.1 Setup Project
- Create Maven project
- Struktur folder project
- pom.xml dependencies lengkap (tempel kode)
- Penjelasan setiap dependency

#### 5.2 Database Layer
- Schema SQL (tempel lengkap)
- Penjelasan setiap tabel dan kolom
- DatabaseManager.java (tempel kode + penjelasan)
- Connection handling & error handling

#### 5.3 Model Layer
- User.java (tempel kode + penjelasan)
- Transaction.java (tempel kode + penjelasan)
- TransactionType enum
- Budget & SavingsTarget models

#### 5.4 DAO Layer
- Penjelasan DAO pattern
- UserDAO.java (tempel kode penting: CRUD methods)
- TransactionDAO.java (tempel kode penting)
- Penjelasan PreparedStatement untuk SQL injection prevention

#### 5.5 Service Layer
- AuthenticationService.java (tempel kode: login, register, validation)
- TransactionService.java (tempel kode: CRUD, balance calculation)
- ReportService.java
- ExportService.java (PDF & Excel export)

#### 5.6 UI Layer
- LoginFrame.java (tempel kode + screenshot layout)
- DashboardFrame.java (tempel kode + screenshot)
- TransactionDialog.java (tempel kode)
- HistoryFrame.java
- ReportFrame.java

#### 5.7 Utility Classes
- PasswordUtil.java (SHA-256 hashing)
- ValidationUtil.java
- DateUtil.java

### BAB 6: FITUR UNGGULAN (8-10 halaman)
#### 6.1 Security Features
- Password hashing dengan SHA-256 + salt
- Account lockout mechanism (5x failed = 15 min lock)
- Session management
- SQL injection prevention

#### 6.2 Balance Validation (HIGHLIGHT!)
- Penjelasan logic: tidak bisa pengeluaran > saldo
- Code snippet validation
- Screenshot error message saat saldo tidak cukup
- Screenshot warning untuk pengeluaran besar

#### 6.3 Export Features
- PDF generation dengan iText
- Excel export dengan Apache POI
- Format report (tunjukkan contoh output)

#### 6.4 Modern UI/UX
- Gradient backgrounds
- Shadow effects
- Hover animations
- Color scheme explanation

### BAB 7: BUILD & RUN (5-6 halaman)
#### 7.1 Compile & Package
```bash
mvn clean compile
mvn clean package -DskipTests
```

#### 7.2 Run Aplikasi
```bash
java -jar target/smart-expense-tracker-1.0.0-jar-with-dependencies.jar
```

#### 7.3 Testing
- Login test (admin/admin123)
- Add transaction test
- Balance validation test
- Export test

#### 7.4 Troubleshooting
- Common errors dan solusinya
- Database connection issues
- Build failures
- Runtime errors


### BAB 8: GITHUB REPOSITORY (4-5 halaman)
#### 8.1 Link Repository
```
https://github.com/[username]/smart-expense-tracker
```

#### 8.2 Struktur Repository
- Penjelasan struktur folder
- File-file penting
- README.md overview

#### 8.3 Cara Clone & Setup
```bash
git clone https://github.com/[username]/smart-expense-tracker.git
cd smart-expense-tracker
mvn clean install
```

#### 8.4 Cara Kontribusi
- Fork repository
- Create branch
- Commit changes
- Pull request

#### 8.5 Screenshot Aplikasi
- Login screen (dengan caption)
- Dashboard dengan data (dengan caption)
- Add transaction dialog (dengan caption)
- History/search page (dengan caption)
- Report page (dengan caption)
- PDF export result (dengan caption)
- Excel export result (dengan caption)
- Error message validation (dengan caption)

### BAB 9: USER GUIDE (5-6 halaman)
#### 9.1 Instalasi
- Download JAR
- Verify Java installed
- Run aplikasi

#### 9.2 First Time Setup
- Login dengan admin/admin123
- Ganti password (recommended)
- Create user baru

#### 9.3 Daily Usage
- Login
- Add income transaction
- Add expense transaction
- View dashboard
- Search & filter
- Generate report
- Export to PDF/Excel
- Logout

#### 9.4 Tips & Best Practices
- Catat transaksi setiap hari
- Review report mingguan
- Set budget target
- Backup data regular

### BAB 10: PENUTUP (3-4 halaman)
#### 10.1 Kesimpulan
- Summary fitur yang berhasil diimplementasikan
- Pencapaian tujuan project
- Lessons learned

#### 10.2 Kelebihan Aplikasi
- User-friendly interface
- Offline-first (tidak butuh internet)
- Balance validation (anti-minus)
- Export features (PDF & Excel)
- Modern & stylish UI
- Security features
- Open source

#### 10.3 Keterbatasan
- Single-user (local database)
- Belum ada budget management UI
- Belum ada recurring transactions
- Belum ada multi-currency support

#### 10.4 Saran Pengembangan Future
- Web-based version dengan REST API
- Mobile app (Flutter/React Native)
- Cloud sync feature
- Budget management UI
- Savings goals with progress tracker
- Chart visualizations (pie chart, bar chart)
- Bill payment reminders
- Bank account integration
- Multi-currency support
- Advanced analytics & ML predictions

### LAMPIRAN
#### Lampiran A: Kode Program Penting
- DatabaseManager.java (full code)
- AuthenticationService.java (full code)
- TransactionService.java (full code)
- DashboardFrame.java (full code)

#### Lampiran B: Database Schema
- SQL schema lengkap
- ERD diagram (textual/ascii art)
- Sample data

#### Lampiran C: Configuration Files
- pom.xml lengkap
- db.properties (jika ada)

#### Lampiran D: Troubleshooting Guide
- Tabel error messages & solusi
- FAQ



## INFORMASI PROJECT YANG HARUS INCLUDED:

### Tech Stack:
- Java 17
- Java Swing + FlatLaf 3.2.5 (modern theme)
- SQLite 3.42.0.0
- Maven (build tool)
- iText 5.5.13.3 (PDF export)
- Apache POI 5.2.3 (Excel export)
- JCalendar 1.4 (date picker)

### Fitur Utama:
1. **Authentication System**
   - Login/Register dengan password hashing (SHA-256 + salt)
   - Account lockout (5x failed attempts = 15 min lock)
   - Session management (30 min timeout)

2. **Transaction Management**
   - Add Income (5 categories: Gaji, Freelance, Investasi, Hadiah, Lainnya)
   - Add Expense (8 categories: Makanan, Transportasi, Hiburan, Tagihan, Belanja, Kesehatan, Pendidikan, Lainnya)
   - Edit & Delete transactions
   - Validation: amount, date, title, description

3. **Balance Validation** ⭐ FITUR UNGGULAN
   - BLOKIR pengeluaran jika melebihi saldo tersedia
   - Warning untuk pengeluaran > 80% saldo
   - Auto-calculate balance real-time
   - Prevent negative balance

4. **Dashboard**
   - Summary cards: Balance, Income, Expense, Transaction Count
   - Recent 10 transactions table
   - Modern UI dengan gradient & shadow effects
   - Quick action buttons

5. **History & Search**
   - View all transactions
   - Search by title (case-insensitive)
   - Filter by category
   - Filter by date range
   - Sort by amount, date, title (ascending/descending)

6. **Report & Export**
   - Generate report dengan date range
   - Quick filters: Bulan Ini, Bulan Lalu, Tahun Ini, 30 Hari Terakhir
   - Export to PDF (format profesional)
   - Export to Excel (3 sheets: Ringkasan, Kategori, Transaksi)

7. **Modern UI/UX** ⭐ FITUR UNGGULAN
   - Multi-layer shadow effects (3D depth)
   - Gradient backgrounds
   - Smooth hover animations
   - Glossy shine effects
   - Professional color palette
   - Indonesian language UI

### Database Schema:
```sql
-- 4 Tabel Utama:
users (id, username, password_hash, salt, created_at, last_login, failed_login_attempts, account_locked_until, theme_preference)

transactions (id, user_id, title, type, category, amount, description, date, created_at, updated_at)

budgets (id, user_id, category, limit_amount, period_start, period_end, created_at)

savings_targets (id, user_id, name, target_amount, current_amount, deadline, created_at)
```

### Arsitektur:
- **Layered Architecture** (MVC Pattern)
- Presentation Layer: UI (Swing)
- Business Logic Layer: Services
- Data Access Layer: DAOs
- Database Layer: SQLite

### Design Patterns:
- Singleton (DatabaseManager, ThemeManager)
- DAO Pattern (Data Access Objects)
- MVC Pattern (Model-View-Controller)
- Factory Pattern (untuk export services)

### Algoritma:
- Sequential Search: O(n) untuk search transaksi
- Sorting: Bubble Sort (educational) & Collections.sort() (production)
- Balance Calculation: O(n) sum of income - expenses
- Category Breakdown: HashMap aggregation



## CONTOH CODE YANG HARUS DI-INCLUDE:

### 1. pom.xml (dependencies penting):
```xml
<dependencies>
    <dependency>
        <groupId>org.xerial</groupId>
        <artifactId>sqlite-jdbc</artifactId>
        <version>3.42.0.0</version>
    </dependency>
    <dependency>
        <groupId>com.formdev</groupId>
        <artifactId>flatlaf</artifactId>
        <version>3.2.5</version>
    </dependency>
    <dependency>
        <groupId>com.itextpdf</groupId>
        <artifactId>itextpdf</artifactId>
        <version>5.5.13.3</version>
    </dependency>
    <dependency>
        <groupId>org.apache.poi</groupId>
        <artifactId>poi-ooxml</artifactId>
        <version>5.2.3</version>
    </dependency>
</dependencies>
```

### 2. DatabaseManager.java (koneksi database):
```java
public class DatabaseManager {
    private static DatabaseManager instance;
    private Connection connection;
    private String dbPath;
    
    private DatabaseManager() {
        Path appDir = Paths.get(System.getProperty("user.home"), ".smart-expense-tracker");
        dbPath = appDir.resolve("smart_expense_tracker.db").toString();
        Class.forName("org.sqlite.JDBC");
    }
    
    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            String url = "jdbc:sqlite:" + dbPath;
            connection = DriverManager.getConnection(url);
        }
        return connection;
    }
}
```

### 3. Balance Validation Logic (TransactionDialog.java):
```java
if (transactionType.equals("expense")) {
    double currentBalance = transactionService.getBalance(currentUser.getId());
    
    if (amount > currentBalance) {
        // BLOKIR - Saldo tidak cukup
        JOptionPane.showMessageDialog(this,
            String.format("❌ TRANSAKSI DITOLAK!\n\n" +
                "Saldo tersedia: Rp %,.0f\n" +
                "Pengeluaran: Rp %,.0f\n" +
                "Kekurangan: Rp %,.0f",
                currentBalance, amount, amount - currentBalance),
            "Saldo Tidak Cukup",
            JOptionPane.ERROR_MESSAGE
        );
        return; // STOP
    }
}
```

### 4. Password Hashing (PasswordUtil.java):
```java
public static String hashPassword(String password, String salt) {
    try {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(salt.getBytes());
        byte[] hashedPassword = md.digest(password.getBytes());
        
        StringBuilder sb = new StringBuilder();
        for (byte b : hashedPassword) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    } catch (NoSuchAlgorithmException e) {
        throw new RuntimeException("Error hashing password", e);
    }
}
```

### 5. Modern UI Card dengan Shadow (DashboardFrame.java):
```java
private JPanel createModernCard(String title, String value, Color accentColor) {
    JPanel card = new JPanel(new BorderLayout()) {
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, VALUE_ANTIALIAS_ON);
            
            // Shadow effect
            g2d.setColor(new Color(0, 0, 0, 15));
            g2d.fillRoundRect(2, 4, getWidth()-2, getHeight()-2, 12, 12);
            
            // Gradient background
            GradientPaint gp = new GradientPaint(0, 0, CARD_BG, 0, getHeight(), accentColor);
            g2d.setPaint(gp);
            g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
        }
    };
    return card;
}
```

## STYLE PENULISAN:
- Gunakan bahasa Indonesia yang baku tapi tidak kaku
- Jelaskan konsep dengan analogi sederhana
- Setiap code snippet harus ada penjelasan
- Screenshot (placeholder dengan caption detail)
- Step-by-step yang jelas dengan numbering
- Highlight fitur unggulan dengan emoji/icon
- Include tips & best practices
- Troubleshooting untuk common issues

## OUTPUT FORMAT:
- Markdown dengan heading hierarchy yang benar
- Code blocks dengan syntax highlighting label (```java, ```sql, ```bash)
- Table untuk perbandingan
- Quote blocks untuk tips/warning
- Numbered lists untuk step-by-step
- Bullet lists untuk features
- Include \newpage untuk page breaks (PDF conversion)

Buatkan buku tutorial lengkap sesuai struktur di atas!
```

---

## CARA PENGGUNAAN:

1. **Copy semua text dalam kotak "PROMPT UTAMA" di atas**
2. **Paste ke ChatGPT** (gunakan GPT-4 untuk hasil terbaik)
3. **GPT akan generate buku tutorial lengkap** dalam format Markdown
4. **Save output** ke file `.md`
5. **Convert ke PDF** menggunakan:
   - Pandoc: `pandoc buku.md -o buku.pdf --pdf-engine=xelatex`
   - Markdown PDF extension di VS Code
   - Online converter: dillinger.io, markdown-pdf.com
   - Typora: export to PDF

## TIPS:
- Jika output terlalu panjang dan ke-cut, minta GPT continue
- Minta GPT generate per BAB jika perlu
- Review dan edit output sesuai kebutuhan
- Tambahkan screenshot real dari aplikasi Anda
- Ganti placeholder (NPM, nama institusi, dll)

## FILE REFERENSI:
Berikan juga file-file ini ke GPT sebagai referensi jika diperlukan:
- `README.md`
- `PROJECT_SUMMARY.md`
- `CARA_MENJALANKAN.md`
- `PANDUAN_PRESENTASI.md`
- `FITUR_VALIDASI_SALDO.md`
- `UI_STYLISH_UPDATE.md`
