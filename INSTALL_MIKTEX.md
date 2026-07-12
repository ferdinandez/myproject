# 📥 CARA INSTALL MiKTeX

MiKTeX adalah LaTeX distribution untuk Windows yang dibutuhkan Pandoc untuk generate PDF.

---

## 🚀 Quick Install Steps

### Step 1: Download MiKTeX

**Link Download**: https://miktex.org/download

**Pilih**:
- **"Download Basic MiKTeX Installer"** (64-bit)
- File size: ~200MB
- File name: `basic-miktex-24.1-x64.exe` (atau versi terbaru)

### Step 2: Run Installer

1. **Double-click** file yang sudah didownload
2. **User Account Control** akan muncul → Click **"Yes"**
3. Installer akan terbuka

### Step 3: Installation Wizard

**Screen 1: License Agreement**
- Read the license
- Click **"I accept the license agreement"**
- Click **"Next"**

**Screen 2: Install Scope**
- Pilih: **"Install MiKTeX for anyone who uses this computer"** (Recommended)
- Atau: "Install MiKTeX only for me" (jika tidak punya admin rights)
- Click **"Next"**

**Screen 3: Installation Directory**
- Default: `C:\Program Files\MiKTeX`
- **Jangan ganti**, biarkan default
- Click **"Next"**

**Screen 4: Settings** ⭐ **PENTING!**
- **"Install missing packages on-the-fly"**: Pilih **"Yes"** ✅
  - Ini sangat penting! MiKTeX akan auto-download packages yang dibutuhkan
- **"Paper size"**: Pilih **"A4"**
- Click **"Next"**

**Screen 5: Review**
- Review settings
- Click **"Start"**

### Step 4: Installation Process

- Wait 5-10 menit
- Progress bar akan jalan
- MiKTeX akan:
  1. Extract files
  2. Install packages
  3. Configure system
  4. Create shortcuts

### Step 5: Finish

- Click **"Close"** atau **"Finish"**
- **PENTING**: Restart Command Prompt!

---

## ✅ Verify Installation

Buka **Command Prompt** baru (harus baru!) dan test:

```bash
pdflatex --version
```

**Expected output**:
```
pdfTeX 3.141592653-2.6-1.40.25 (MiKTeX 24.1)
...
```

Jika muncul version info → **Install berhasil!** ✅

---

## 🔧 Setelah Install MiKTeX

### Update MiKTeX (Recommended)

1. Buka **MiKTeX Console** (cari di Start Menu)
2. Click tab **"Updates"**
3. Click **"Check for updates"**
4. Jika ada updates, click **"Update now"**
5. Wait sampai selesai

### Install Additional Packages (Optional tapi Recommended)

Untuk ensure PDF generation smooth, install packages ini:

Buka **Command Prompt** dan run:

```bash
mpm --install=xelatex
mpm --install=geometry
mpm --install=hyperref
mpm --install=fontspec
```

Atau biarkan auto-install saat convert (karena kita set "on-the-fly: Yes")

---

## 🎯 Setelah Install Selesai

Sekarang Anda siap convert Markdown ke PDF!

### Option 1: Gunakan Script Batch (Easiest)
```
Double-click: convert_to_pdf.bat
```

### Option 2: Manual Command
```bash
cd C:\Users\User\Documents\javaEx

pandoc BUKU_TUTORIAL_COMPLETE.md -o Buku_Tutorial.pdf --pdf-engine=xelatex --toc --toc-depth=3 -V geometry:margin=1in -V fontsize=11pt -V documentclass=report -V lang=id
```

---

## ⚠️ Troubleshooting

### Problem: "pdflatex not found" setelah install

**Solution**:
1. **Restart Command Prompt** (HARUS restart!)
2. Atau restart komputer
3. Check PATH environment variable:
   ```bash
   echo %PATH%
   ```
   Should contain: `C:\Program Files\MiKTeX\miktex\bin\x64\`

### Problem: Installation Error

**Solution**:
1. Close semua aplikasi
2. Run installer **as Administrator**:
   - Right-click installer
   - Click "Run as administrator"
3. Try again

### Problem: "Package XYZ not found" saat convert

**Solution**:
- Normal! MiKTeX akan auto-download
- Pastikan internet connection aktif
- Dialog akan muncul → Click **"Install"**
- Wait sampai download selesai
- Conversion akan continue

### Problem: Installer Download Lambat

**Solution**:
- Gunakan **TinyTeX** sebagai alternative (lebih kecil ~100MB):
  1. Download: https://yihui.org/tinytex/
  2. Extract ke `C:\TinyTeX`
  3. Add to PATH: `C:\TinyTeX\bin\windows\`

---

## 📊 Disk Space Requirements

- **Basic Installation**: ~400MB
- **With common packages**: ~600MB
- **Full installation** (jika install semua): ~2GB

**Recommendation**: Basic installation sudah cukup!

---

## 🎉 Next Steps

Setelah MiKTeX terinstall:

1. ✅ Restart Command Prompt
2. ✅ Test: `pdflatex --version`
3. ✅ Double-click: **`convert_to_pdf.bat`**
4. ✅ Wait 30-60 detik
5. ✅ PDF akan otomatis terbuka!

---

## 💡 Tips

- **First conversion** akan lambat (download packages)
- **Second conversion** onwards akan cepat
- Keep MiKTeX updated via **MiKTeX Console**
- Jangan khawatir kalau ada popup "Install package?" → Click **Yes/Install**

---

**Download Link Lagi**: https://miktex.org/download

**Klik tombol besar**: "Download Basic MiKTeX Installer"

Good luck! 🚀
