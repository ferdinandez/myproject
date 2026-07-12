# Smart Expense Tracker

![Version](https://img.shields.io/badge/version-1.0.0-blue)
![Java](https://img.shields.io/badge/Java-17-orange)
![License](https://img.shields.io/badge/license-MIT-green)

Desktop application untuk membantu mencatat dan mengelola pemasukan serta pengeluaran dengan fitur budget alerts, savings targets, dan analisis keuangan otomatis.

## 🎯 Fitur Utama

### Core Features
- ✅ **User Authentication** - Login/logout dengan session management
- 📊 **Dashboard** - Overview finansial real-time dengan charts
- 💰 **Income Management** - Catat pemasukan dengan kategori
- 💸 **Expense Management** - Catat pengeluaran dengan validasi
- 🔍 **Advanced Search** - Cari transaksi by nama, kategori, atau tanggal
- 📈 **Financial Reports** - Laporan lengkap dengan visualisasi

### Smart Features
- 🤖 **Auto Category Analysis** - Analisis pengeluaran per kategori
- 🎯 **Savings Targets** - Set dan track target tabungan
- ⚠️ **Budget Alerts** - Notifikasi saat spending mendekati/melebihi budget
- 🌙 **Dark Mode** - Theme light/dark mode support
- 📊 **Charts & Visualizations** - Pie chart dan grafik interaktif

## 🛠️ Tech Stack

- **Language:** Java 17
- **GUI:** Java Swing + FlatLaf (Modern theme)
- **Database:** MySQL 8.0+ (via phpMyAdmin)
- **Build Tool:** Maven
- **Libraries:**
  - MySQL Connector/J 8.2.0
  - FlatLaf 3.2.5 (Modern UI theme)
  - JFreeChart 1.5.4 (Charts)
  - JCalendar 1.4 (Date picker)
  - iText 5.5.13 (PDF export)
  - Apache POI 5.2.3 (Excel export)

## 📋 Requirements

- Java Runtime Environment (JRE) 17 or higher
- **MySQL Server 8.0+** or **XAMPP** (includes MySQL + phpMyAdmin)
- Windows 10 or later
- Minimum 4GB RAM
- 500MB disk space (including MySQL)

## 🚀 Installation & Setup

### 1. Setup MySQL Database

**⚠️ PENTING: Setup database dulu sebelum menjalankan aplikasi!**

**Quick Setup (5 menit):**
```bash
# 1. Install XAMPP dari https://www.apachefriends.org/
# 2. Start Apache & MySQL di XAMPP Control Panel
# 3. Buka http://localhost/phpmyadmin
# 4. Create database: smart_expense_tracker
# 5. Import file: src/main/resources/database/schema.sql
```

**Panduan lengkap:** Lihat [SETUP_MYSQL.md](SETUP_MYSQL.md) atau [QUICK_START_MYSQL.md](QUICK_START_MYSQL.md)

### 2. Configure Database Connection

Edit file `src/main/resources/database/db.properties`:

```properties
# Default XAMPP configuration
db.host=localhost
db.port=3306
db.name=smart_expense_tracker
db.username=root
db.password=
```

### 3. Clone Repository
```bash
git clone https://github.com/yourusername/smart-expense-tracker.git
cd smart-expense-tracker
```

### 4. Build with Maven
```bash
mvn clean package -DskipTests
```

### 5. Run Application
```bash
java -jar target/smart-expense-tracker-1.0.0-jar-with-dependencies.jar
```

**Atau gunakan Maven:**
```bash
mvn exec:java -Dexec.mainClass="com.expensetracker.Main"
```

## 📁 Project Structure

```
smart-expense-tracker/
├── src/
│   ├── main/
│   │   ├── java/com/expensetracker/
│   │   │   ├── Main.java
│   │   │   ├── model/          # Entity classes
│   │   │   ├── dao/            # Data Access Objects
│   │   │   ├── service/        # Business logic
│   │   │   ├── ui/             # Swing UI components
│   │   │   └── util/           # Utility classes
│   │   └── resources/
│   │       └── database/
│   │           └── schema.sql
│   └── test/
│       └── java/
├── pom.xml
└── README.md
```

## 🔐 Default Login

**Username:** `admin`  
**Password:** `admin123`

⚠️ **Penting:** Segera ganti password setelah login pertama!

## 💡 Usage Guide

### 1. Login
Masukkan username dan password untuk akses aplikasi.

### 2. Dashboard
- Lihat saldo, total income, total expense
- Chart pengeluaran per kategori
- 10 transaksi terakhir

### 3. Add Transaction
- Klik "Add Income" atau "Add Expense"
- Isi form: Nama, Kategori, Amount, Tanggal, Deskripsi
- Klik Save

### 4. Search & Filter
- Buka History screen
- Gunakan search box untuk filter by nama atau kategori
- Pilih date range untuk filter by tanggal

### 5. Reports
- Buka Reports screen
- Pilih date range
- Klik "Generate Report"
- Lihat breakdown per kategori dengan chart

### 6. Budget Management
- Set budget limit per kategori
- Aplikasi akan alert saat spending mencapai 80% dan 100%

### 7. Savings Targets
- Create savings goal dengan target amount dan deadline
- Track progress secara visual

## 🧪 Testing

Run unit tests:
```bash
mvn test
```

Run with coverage:
```bash
mvn clean test jacoco:report
```

## 📊 Database Schema

### Tables
- **users** - User accounts
- **transactions** - Income and expense records
- **budgets** - Budget limits per category
- **savings_targets** - Savings goals

Database file location: `~/.smart-expense-tracker/database.db`

## 🐛 Known Issues

- None currently

## 🔮 Future Enhancements

- Export reports to PDF and Excel
- Multi-user support with different accounts
- Cloud synchronization
- Mobile companion app
- Recurring transactions
- Bill payment reminders

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👨‍💻 Author

**Ferdinand Wahyudha**

## 📞 Support

For issues and questions, please create an issue in the GitHub repository.

---

**Made with ❤️ for managing personal finances better**
