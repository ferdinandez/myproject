# 📄 CARA CONVERT MARKDOWN KE PDF

## Metode Termudah (Recommended)

### ✅ Gunakan Script Batch yang Sudah Saya Buat

Saya sudah buatkan script `convert_to_pdf.bat` yang akan:
- Auto-detect lokasi Pandoc
- Convert dengan settings optimal
- Auto-buka PDF setelah selesai

**Cara pakai**:
1. Pastikan Pandoc sudah terinstall
2. Double-click file: **`convert_to_pdf.bat`**
3. Tunggu proses selesai
4. PDF akan otomatis terbuka!

---

## 📥 Install Pandoc (Jika Belum)

### Opsi A: Download Installer (Recommended)

1. **Download**: https://github.com/jgm/pandoc/releases/latest
2. Pilih: **`pandoc-X.XX-windows-x86_64.msi`** (cari yang .msi)
3. **Run installer**
4. Follow wizard (default settings OK)
5. **Restart Command Prompt** setelah install

### Opsi B: Gunakan ZIP yang Sudah Didownload

Jika sudah download ZIP sebelumnya:
1. Extract ZIP ke folder: `C:\Pandoc`
2. Add ke PATH:
   - Klik Start → Search "environment"
   - Pilih "Edit system environment variables"
   - Click "Environment Variables"
   - Di "System variables", pilih "Path", click "Edit"
   - Click "New", tambahkan: `C:\Pandoc`
   - Click OK semua
3. Restart Command Prompt

---

## 🔧 Install LaTeX Engine (PENTING!)

Pandoc butuh LaTeX engine untuk generate PDF.

### Install MiKTeX (Recommended)

1. **Download**: https://miktex.org/download
2. Pilih: **"Basic MiKTeX Installer"** (64-bit)
3. **Run installer** (~200MB download)
4. **PENTING**: Pilih **"Yes"** untuk "Install missing packages on-the-fly"
5. Wait 10-15 menit untuk instalasi
6. **Restart Command Prompt**

---

## 🚀 Cara Convert (Manual)

Jika tidak mau pakai script batch, bisa manual dari Command Prompt:

```bash
cd C:\Users\User\Documents\javaEx

pandoc BUKU_TUTORIAL_COMPLETE.md -o Buku_Tutorial.pdf --pdf-engine=xelatex --toc --toc-depth=3 -V geometry:margin=1in -V fontsize=11pt -V documentclass=report -V lang=id
```

---

## 🎯 Quick Steps (Jika Semua Sudah Install)

1. Buka folder: `C:\Users\User\Documents\javaEx`
2. **Double-click**: `convert_to_pdf.bat`
3. Done! PDF akan terbuka otomatis

---

## ⚠️ Troubleshooting

### Error: "pandoc not found"

**Solution**: 
- Install Pandoc (lihat instruksi di atas)
- Atau edit `convert_to_pdf.bat`, ganti line `set PANDOC_CMD=` dengan path lengkap Pandoc Anda

### Error: "pdflatex not found"

**Solution**:
- Install MiKTeX (lihat instruksi di atas)
- Pandoc BUTUH LaTeX engine untuk create PDF

### Error: "Package not found" saat convert

**Solution**:
- MiKTeX akan auto-download packages
- Pastikan internet connection aktif
- Tunggu sampai download selesai

### PDF Terlalu Besar

**Solution**:
```bash
# Compress PDF dengan Ghostscript (jika terinstall)
gs -sDEVICE=pdfwrite -dCompatibilityLevel=1.4 -dPDFSETTINGS=/ebook -dNOPAUSE -dQUIET -dBATCH -sOutputFile=output_compressed.pdf input.pdf
```

---

## 📊 Expected Result

**Input**: BUKU_TUTORIAL_COMPLETE.md (6,847 baris)  
**Output**: Buku_Tutorial_SmartExpenseTracker.pdf (~137-155 halaman)  
**File Size**: ~500KB - 2MB (tergantung screenshots)  
**Time**: 30-60 detik untuk convert

---

## 💡 Tips

1. **Tambah Screenshots**: Replace placeholder `[Screenshot: ...]` dengan `![Alt](path/to/image.png)` untuk menambah halaman
2. **Font Issues**: Kalau emoji tidak muncul, itu normal (PDF tidak support semua emoji)
3. **Preview**: Bisa preview di VS Code dengan extension "Markdown Preview Enhanced"

---

## 🎉 Setelah Convert Berhasil

File PDF siap untuk:
- ✅ Dicetak
- ✅ Disubmit untuk Tugas Besar
- ✅ Dipresentasikan
- ✅ Dibagikan ke teman

---

**Good luck dengan Tugas Besar Anda!** 🚀📚
