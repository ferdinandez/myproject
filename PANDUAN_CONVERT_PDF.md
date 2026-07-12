# 📄 Panduan Convert Markdown ke PDF

Panduan lengkap untuk convert file `BUKU_TUTORIAL_COMPLETE.md` menjadi PDF.

---

## Metode 1: Pandoc (Recommended - Paling Profesional)

### Step 1: Install Pandoc

**Windows:**

1. Download installer dari: https://pandoc.org/installing.html
2. Pilih: **Windows installer (64-bit)**
3. Run installer `pandoc-X.XX-windows-x86_64.msi`
4. Follow wizard instalasi (default settings OK)
5. Restart Command Prompt setelah install

**Verify Installation:**
```bash
pandoc --version
```

### Step 2: Install LaTeX (Required untuk PDF)

Pandoc butuh LaTeX engine untuk generate PDF. Pilih salah satu:

**Option A: MiKTeX (Recommended untuk Windows)**

1. Download dari: https://miktex.org/download
2. Download **Basic MiKTeX Installer** (~200MB)
3. Run installer
4. Pilih "Install missing packages on-the-fly: **Yes**"
5. Instalasi akan memakan waktu 10-15 menit
6. Restart Command Prompt

**Option B: Tiny TeX (Lebih kecil ~100MB)**

```bash
# Install via command line
curl -o tinytex.zip https://yihui.org/tinytex/TinyTeX-1.zip
unzip tinytex.zip
# Atau download manual dari: https://yihui.org/tinytex/
```

**Verify LaTeX Installation:**
```bash
pdflatex --version
```

### Step 3: Convert Markdown ke PDF

Buka Command Prompt di folder project:

```bash
cd C:\Users\User\Documents\javaEx
```

**Basic Conversion:**
```bash
pandoc BUKU_TUTORIAL_COMPLETE.md -o Buku_Tutorial.pdf
```

**Advanced Conversion (dengan options):**
```bash
pandoc BUKU_TUTORIAL_COMPLETE.md -o Buku_Tutorial.pdf ^
  --pdf-engine=xelatex ^
  --toc ^
  --toc-depth=3 ^
  -V geometry:margin=1in ^
  -V fontsize=11pt ^
  -V documentclass=report ^
  -V lang=id
```

**Penjelasan Options:**
- `--pdf-engine=xelatex`: Engine yang support Unicode (untuk Emoji dan karakter Indonesia)
- `--toc`: Generate Table of Contents otomatis
- `--toc-depth=3`: Depth TOC sampai level 3 (###)
- `-V geometry:margin=1in`: Margin 1 inch semua sisi
- `-V fontsize=11pt`: Font size 11pt
- `-V documentclass=report`: Document class untuk buku/laporan
- `-V lang=id`: Bahasa Indonesia

### Step 4: Hasil

File **Buku_Tutorial.pdf** akan dibuat di folder yang sama.

---

## Metode 2: Typora (Easiest - GUI Based)

### Step 1: Install Typora

1. Download dari: https://typora.io/#windows
2. Install (ada trial/paid version)
3. Buka Typora

### Step 2: Export ke PDF

1. **File** → **Open** → Pilih `BUKU_TUTORIAL_COMPLETE.md`
2. **File** → **Export** → **PDF**
3. Pilih lokasi save
4. Done! PDF langsung jadi

**Kelebihan:**
- ✅ Paling mudah (GUI)
- ✅ WYSIWYG preview
- ✅ Tidak perlu install LaTeX terpisah

**Kekurangan:**
- ❌ Butuh license (paid) setelah trial
- ❌ Customization terbatas

---

## Metode 3: VS Code Extension (Medium Difficulty)

### Step 1: Install Extension

1. Buka VS Code
2. Tekan `Ctrl + Shift + X` (Extensions)
3. Search: **"Markdown PDF"**
4. Install extension by **yzane**

### Step 2: Convert

1. Buka file `BUKU_TUTORIAL_COMPLETE.md` di VS Code
2. Tekan `Ctrl + Shift + P`
3. Ketik: **"Markdown PDF: Export (pdf)"**
4. Atau right-click di file → **"Markdown PDF: Export (pdf)"**
5. PDF akan dibuat di folder yang sama

**Kelebihan:**
- ✅ Mudah jika sudah pakai VS Code
- ✅ One-click export
- ✅ Support code syntax highlighting

**Kekurangan:**
- ❌ Formatting kadang tidak perfect
- ❌ Limited customization

---

## Metode 4: Online Converter (No Install)

### Option A: Markdown to PDF

1. Buka: https://www.markdowntopdf.com/
2. Upload file `BUKU_TUTORIAL_COMPLETE.md`
3. Click **"Convert"**
4. Download PDF

### Option B: Dillinger

1. Buka: https://dillinger.io/
2. Copy-paste isi file Markdown
3. Click **"Export as"** → **"PDF"**
4. Download

**Kelebihan:**
- ✅ Tidak perlu install apapun
- ✅ Cepat untuk dokumen kecil

**Kekurangan:**
- ❌ File size limit
- ❌ Butuh internet
- ❌ Privacy concern (upload dokumen ke server)
- ❌ Formatting mungkin tidak sempurna

---

## ⚠️ Troubleshooting

### Problem 1: "pandoc: command not found"

**Solution:**
```bash
# Restart Command Prompt setelah install
# Atau tambah ke PATH manual:
set PATH=%PATH%;C:\Users\[User]\AppData\Local\Pandoc
```

### Problem 2: "pdflatex not found"

**Solution:**
```
Install MiKTeX atau TinyTeX (lihat Step 2 di atas)
Pastikan PATH sudah di-set
```

### Problem 3: LaTeX Error saat Convert

**Solution:**
```bash
# Install missing LaTeX packages
# MiKTeX akan auto-install jika setting "on-the-fly" aktif

# Atau install manual package yang error
# Cari nama package di error message
```

### Problem 4: Emoji Tidak Muncul di PDF

**Solution:**
```bash
# Gunakan XeLaTeX engine (support Unicode)
pandoc file.md -o file.pdf --pdf-engine=xelatex
```

### Problem 5: Formatting Berantakan

**Solution:**
```bash
# Tambah CSS custom atau LaTeX template
pandoc file.md -o file.pdf --css=custom.css
# Atau
pandoc file.md -o file.pdf --template=custom.tex
```

---

## 🎨 Customization (Advanced)

### Custom Styling dengan CSS

Buat file `style.css`:

```css
body {
    font-family: 'Arial', sans-serif;
    line-height: 1.6;
    color: #333;
}

h1 {
    color: #4F46E5;
    border-bottom: 3px solid #4F46E5;
    padding-bottom: 10px;
}

h2 {
    color: #22C55E;
}

code {
    background-color: #f4f4f4;
    padding: 2px 6px;
    border-radius: 3px;
}
```

Convert dengan CSS:
```bash
pandoc BUKU_TUTORIAL_COMPLETE.md -o Buku_Tutorial.pdf --css=style.css
```

### Custom LaTeX Template

Untuk kontrol penuh atas formatting, buat custom LaTeX template.

---

## 📋 Quick Reference

### Pandoc Command Lengkap

```bash
# Basic
pandoc input.md -o output.pdf

# Full customization
pandoc BUKU_TUTORIAL_COMPLETE.md -o Buku_Tutorial.pdf ^
  --pdf-engine=xelatex ^
  --toc ^
  --toc-depth=3 ^
  --number-sections ^
  -V geometry:margin=1in ^
  -V fontsize=11pt ^
  -V documentclass=report ^
  -V papersize=a4 ^
  -V lang=id ^
  -V mainfont="Arial" ^
  --highlight-style=tango
```

### Options Penting

| Option | Deskripsi | Contoh |
|--------|-----------|--------|
| `--pdf-engine` | LaTeX engine | `xelatex`, `pdflatex` |
| `--toc` | Table of Contents | No value |
| `--toc-depth` | TOC depth level | `2`, `3`, `4` |
| `--number-sections` | Number headings | No value |
| `-V geometry` | Page margins | `margin=1in` |
| `-V fontsize` | Font size | `11pt`, `12pt` |
| `-V documentclass` | Document type | `article`, `report`, `book` |
| `-V papersize` | Paper size | `a4`, `letter` |
| `-V lang` | Language | `id`, `en` |
| `--highlight-style` | Code highlight | `tango`, `pygments` |

---

## ✅ Recommended Workflow

**Untuk Kualitas Terbaik:**

1. **Install Pandoc + MiKTeX** (one-time setup)
2. **Isi semua placeholder** di Markdown file
3. **Insert screenshots** (atau gunakan placeholder image)
4. **Run conversion:**
   ```bash
   pandoc BUKU_TUTORIAL_COMPLETE.md -o Buku_Tutorial_SmartExpenseTracker.pdf ^
     --pdf-engine=xelatex ^
     --toc ^
     --toc-depth=3 ^
     -V geometry:margin=1in ^
     -V fontsize=11pt ^
     -V documentclass=report ^
     -V lang=id
   ```
5. **Review PDF** dan perbaiki jika ada issue
6. **Final PDF siap untuk submit!**

---

## 🎯 Final Tips

**Do:**
- ✅ Test conversion lebih awal (jangan tunggu deadline)
- ✅ Keep backup Markdown file
- ✅ Review PDF sebelum submit
- ✅ Check page numbers dan TOC
- ✅ Verify semua screenshots muncul

**Don't:**
- ❌ Convert last minute (bisa ada error)
- ❌ Lupa isi placeholder
- ❌ Skip review hasil PDF
- ❌ Gunakan online converter untuk dokumen penting

---

**Good luck dengan Tugas Besar Anda!** 🚀📚
