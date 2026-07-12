# 📦 INFORMASI PROJECT - Smart Expense Tracker

File ini berisi ringkasan informasi project untuk di-attach ke GPT saat generate buku tutorial.

---

## PROJECT OVERVIEW

**Nama**: Smart Expense Tracker  
**Versi**: 1.0.0  
**Jenis**: Aplikasi Desktop (Java Swing)  
**Tujuan**: Manajemen keuangan pribadi dengan fitur validasi saldo dan export  
**Status**: Production Ready  

---

## TECH STACK LENGKAP

### Core Technologies:
- **Java**: 17 (LTS)
- **GUI**: Java Swing + FlatLaf 3.2.5
- **Database**: SQLite 3.42.0.0 (embedded, offline-first)
- **Build Tool**: Maven 3.6+

### Libraries:
- **com.formdev:flatlaf:3.2.5** - Modern Look & Feel theme
- **org.xerial:sqlite-jdbc:3.42.0.0** - SQLite JDBC driver
- **com.itextpdf:itextpdf:5.5.13.3** - PDF generation
- **org.apache.poi:poi-ooxml:5.2.3** - Excel export
- **com.toedter:jcalendar:1.4** - Date picker component
- **org.junit.jupiter:junit-jupiter:5.10.0** - Testing

---

## FITUR LENGKAP

### 1. Authentication & Security
- ✅ Login dengan username & password
- ✅ Register akun baru
- ✅ Password hashing (SHA-256 + unique salt)
- ✅ Account lockout: 5x failed attempts = 15 menit lock
- ✅ Session management: 30 menit timeout
- ✅ SQL injection prevention (PreparedStatements)

### 2. Transaction Management
- ✅ Add Income (5 kategori)
- ✅ Add Expense (8 kategori)
- ✅ View all transactions
- ✅ Delete transaction (dengan konfirmasi)
- ✅ Full input validation

**Income Categories**:
- Gaji (Salary)
- Freelance
- Investasi (Investment)
- Hadiah (Gift)
- Lainnya (Other)

**Expense Categories**:
- Makanan (Food)
- Transportasi (Transport)
- Hiburan (Entertainment)
- Tagihan (Bills)
- Belanja (Shopping)
- Kesehatan (Health)
- Pendidikan (Education)
- Lainnya (Other)

### 3. Balance Validation ⭐ FITUR UNGGULAN
- ✅ **BLOKIR** pengeluaran jika > saldo tersedia
- ✅ **WARNING** untuk pengeluaran > 80% saldo
- ✅ Real-time balance calculation
- ✅ Prevent negative balance
- ✅ User-friendly error messages

**Logic**:
```
IF expense > balance:
    BLOCK transaction
    Show error: "Saldo tidak cukup"
ELSE IF expense > balance * 0.8:
    Show warning: "Pengeluaran besar"
    Ask confirmation
ELSE:
    Save transaction
```

### 4. Dashboard
- ✅ Summary cards dengan modern design
- ✅ Balance, Income, Expense, Transaction Count
- ✅ Recent 10 transactions table
- ✅ Quick action buttons
- ✅ Real-time data update


### 5. Search & Filter
- ✅ Search by title (case-insensitive, partial match)
- ✅ Filter by category
- ✅ Filter by date range (from-to)
- ✅ Filter by type (income/expense)
- ✅ Sort: Amount, Date, Title (asc/desc)
- ✅ Clear filters

### 6. Reports & Export
- ✅ Generate report untuk periode tertentu
- ✅ Quick filters: Bulan Ini, Bulan Lalu, Tahun Ini, 30 Hari Terakhir
- ✅ Export to PDF (format profesional)
- ✅ Export to Excel (3 sheets)

**PDF Export**:
- Header dengan info user & periode
- Summary table (Income, Expense, Balance)
- Category breakdown dengan persentase
- Transaction list lengkap
- Footer dengan timestamp

**Excel Export**:
- Sheet 1: Ringkasan (summary)
- Sheet 2: Rincian Kategori (category breakdown)
- Sheet 3: Daftar Transaksi (all transactions)

### 7. Modern UI/UX ⭐ FITUR UNGGULAN
- ✅ Multi-layer shadow effects (3D depth)
- ✅ Gradient backgrounds
- ✅ Smooth hover animations
- ✅ Glossy shine effects
- ✅ Professional color palette
- ✅ Rounded corners (12px radius)
- ✅ Card-based layout
- ✅ Indonesian language

---

## DATABASE SCHEMA

### Tabel: users
```sql
CREATE TABLE users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT NOT NULL UNIQUE,
    password_hash TEXT NOT NULL,
    salt TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_login TIMESTAMP,
    failed_login_attempts INTEGER DEFAULT 0,
    account_locked_until TIMESTAMP,
    theme_preference TEXT DEFAULT 'light'
);
```

**Default user**: username=`admin`, password=`admin123`

### Tabel: transactions
```sql
CREATE TABLE transactions (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER NOT NULL,
    title TEXT NOT NULL,
    type TEXT NOT NULL CHECK(type IN ('income', 'expense')),
    category TEXT NOT NULL,
    amount REAL NOT NULL CHECK(amount > 0),
    description TEXT,
    date DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
```

### Tabel: budgets
```sql
CREATE TABLE budgets (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER NOT NULL,
    category TEXT NOT NULL,
    limit_amount REAL NOT NULL,
    period_start DATE NOT NULL,
    period_end DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
```
*Service layer ready, UI belum*

### Tabel: savings_targets
```sql
CREATE TABLE savings_targets (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER NOT NULL,
    name TEXT NOT NULL,
    target_amount REAL NOT NULL,
    current_amount REAL DEFAULT 0,
    deadline DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
```
*Service layer ready, UI belum*

**Database Location**: `~/.smart-expense-tracker/smart_expense_tracker.db`

---

## ARSITEKTUR

### Layered Architecture (MVC Pattern)
```
┌─────────────────────────────────┐
│   Presentation Layer (UI)       │
│   Java Swing + FlatLaf          │
└─────────────────────────────────┘
              ↓
┌─────────────────────────────────┐
│   Business Logic Layer          │
│   Services                      │
└─────────────────────────────────┘
              ↓
┌─────────────────────────────────┐
│   Data Access Layer (DAO)       │
│   Database Operations           │
└─────────────────────────────────┘
              ↓
┌─────────────────────────────────┐
│   Database Layer                │
│   SQLite                        │
└─────────────────────────────────┘
```

### Package Structure
```
com.expensetracker/
├── Main.java
├── model/
│   ├── User.java
│   ├── Transaction.java
│   ├── TransactionType.java
│   ├── Budget.java
│   └── SavingsTarget.java
├── dao/
│   ├── UserDAO.java
│   ├── TransactionDAO.java
│   ├── BudgetDAO.java
│   └── SavingsDAO.java
├── service/
│   ├── AuthenticationService.java
│   ├── TransactionService.java
│   ├── SearchService.java
│   ├── SortService.java
│   ├── ReportService.java
│   ├── ExportService.java
│   ├── BudgetService.java
│   └── SavingsService.java
├── ui/
│   ├── LoginFrame.java
│   ├── RegisterFrame.java
│   ├── DashboardFrame.java
│   ├── TransactionDialog.java
│   ├── HistoryFrame.java
│   └── ReportFrame.java
└── util/
    ├── DatabaseManager.java
    ├── PasswordUtil.java
    ├── ValidationUtil.java
    └── DateUtil.java
```

---

## DESIGN PATTERNS

1. **Singleton Pattern**
   - DatabaseManager: Satu instance untuk semua koneksi
   - ThemeManager: Satu instance untuk theme settings

2. **DAO Pattern**
   - Abstraksi database operations
   - Separation of concerns
   - Easy to test & maintain

3. **MVC Pattern**
   - Model: Entity classes
   - View: UI frames
   - Controller: Services

4. **Factory Pattern** (dalam ExportService)
   - Buat PDF exporter
   - Buat Excel exporter

---

## ALGORITMA & KOMPLEKSITAS

### 1. Sequential Search
```java
// Complexity: O(n)
public List<Transaction> searchByTitle(String keyword) {
    for (Transaction t : transactions) {
        if (t.getTitle().contains(keyword)) {
            results.add(t);
        }
    }
}
```

### 2. Bubble Sort (Educational)
```java
// Complexity: O(n²)
public void bubbleSort(List<Transaction> list) {
    for (int i = 0; i < n-1; i++) {
        for (int j = 0; j < n-i-1; j++) {
            if (list.get(j).getAmount() > list.get(j+1).getAmount()) {
                swap(j, j+1);
            }
        }
    }
}
```

### 3. Collections.sort() (Production)
```java
// Complexity: O(n log n) - Tim Sort
Collections.sort(transactions, Comparator.comparing(Transaction::getAmount));
```

### 4. Balance Calculation
```java
// Complexity: O(n)
public double getBalance(int userId) {
    double income = getTotalIncome(userId);
    double expense = getTotalExpense(userId);
    return income - expense;
}
```

### 5. Category Breakdown
```java
// Complexity: O(n)
Map<String, Double> breakdown = new HashMap<>();
for (Transaction t : expenses) {
    breakdown.merge(t.getCategory(), t.getAmount(), Double::sum);
}
```

---

## BUILD & RUN COMMANDS

### Build
```bash
# Compile
mvn clean compile

# Package (create JAR with dependencies)
mvn clean package -DskipTests

# Run tests
mvn test
```

### Run
```bash
# Run JAR
java -jar target/smart-expense-tracker-1.0.0-jar-with-dependencies.jar

# Run with Maven
mvn exec:java -Dexec.mainClass="com.expensetracker.Main"
```

### Output
- JAR file: `target/smart-expense-tracker-1.0.0-jar-with-dependencies.jar`
- Size: ~15MB (include all dependencies)
- Database: Auto-created di `~/.smart-expense-tracker/`

---

## COLOR PALETTE

### Primary Colors
- **Indigo**: `#4F46E5` - Primary actions, links
- **Green**: `#22C55E` - Success, income
- **Red**: `#EF4444` - Danger, expense
- **Blue**: `#0EA5E9` - Info, refresh
- **Purple**: `#A855F7` - Statistics
- **Yellow**: `#EAB308` - Warning

### Neutral Colors
- **Background**: `#F9FAFB` - Page background
- **Card**: `#FFFFFF` - Card background
- **Text Primary**: `#111827` - Main text
- **Text Secondary**: `#6B7280` - Secondary text
- **Border**: `#E5E7EB` - Borders

---

## PERFORMANCE

### Startup Time
- Cold start: < 3 seconds
- With data: < 5 seconds

### Database Performance
- 10,000 transactions: < 2 seconds query
- Search: < 1 second
- Report generation: < 3 seconds

### Memory Usage
- Idle: ~50MB
- Active: ~80MB
- Peak: ~120MB

---

## SECURITY FEATURES

1. **Password Hashing**
   - Algorithm: SHA-256
   - Salt: Unique per user
   - Never store plain text

2. **Account Lockout**
   - Max attempts: 5
   - Lockout duration: 15 minutes
   - Auto-reset on success

3. **Session Management**
   - Timeout: 30 minutes
   - Auto-logout on inactivity

4. **SQL Injection Prevention**
   - PreparedStatements
   - Parameter binding
   - Input validation

5. **Input Validation**
   - Amount: 0.01 - 999,999,999.99
   - Title: 1-200 chars
   - Description: Max 1000 chars
   - Date: Not future

---

## TESTING

### Manual Testing Checklist
- [ ] Login dengan kredensial valid
- [ ] Login dengan kredensial invalid (5x untuk test lockout)
- [ ] Register akun baru
- [ ] Add income transaction
- [ ] Add expense dengan saldo cukup
- [ ] Add expense dengan saldo tidak cukup (harus di-blokir)
- [ ] Add expense > 80% saldo (harus warning)
- [ ] Search transactions
- [ ] Filter by category
- [ ] Filter by date range
- [ ] Sort by amount
- [ ] Generate report
- [ ] Export to PDF
- [ ] Export to Excel
- [ ] Delete transaction
- [ ] Logout

---

Gunakan informasi ini sebagai referensi saat generate buku tutorial dengan GPT!
