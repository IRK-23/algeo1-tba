[![Tenggat Waktu Tugas Besar](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/M53Bs6Dv)

# 🧮 Aljabar Linier dan Geometri – Tugas Besar 1: Kalkulator Matriks

## 📘 Deskripsi Proyek

**Algeo1-TBA** merupakan proyek **Kalkulator Matriks** yang dikembangkan sebagai bagian dari **Tugas Besar 1 Mata Kuliah Aljabar Linier dan Geometri (Algeo)** tahun ajaran **2025/2026**.  
Proyek ini menerapkan berbagai operasi dasar dan lanjutan pada matriks, seperti perhitungan **determinan**, **invers**, **SPL**, **interpolasi**, dan **regresi linear**.

Aplikasi dapat dijalankan melalui **Command Line Interface (CLI)** maupun **Graphical User Interface (GUI)** berbasis **JavaFX**, serta menggunakan sistem build **Maven** untuk pengelolaan dependensi dan kompilasi proyek.

---

## 🧩 Daftar Isi

- [Fitur](#-fitur)
- [Kebutuhan Sistem](#-kebutuhan-sistem)
- [Instalasi](#-instalasi)
- [Struktur Proyek](#-struktur-proyek)
- [Cara Menjalankan Program](#-cara-menjalankan-program)
- [Penjelasan Modul](#-penjelasan-modul)
- [Menggunakan sebagai Library](#-menggunakan-sebagai-library)
- [Troubleshooting](#-troubleshooting)
- [Kontributor](#-kontributor)
- [Lisensi](#-lisensi)

---

## ✨ Fitur

### 🔢 Operasi Matriks Lengkap
- Menghitung **determinan matriks**
- Menghitung **invers matriks**
- Menyelesaikan **Sistem Persamaan Linear (SPL)**
- Melakukan **interpolasi polinomial**
- Melakukan **regresi linear berganda**

### 🖥️ Dua Mode Penggunaan
- CLI (default)
- GUI menggunakan JavaFX

### 🧩 Desain Modular
- Setiap operasi diimplementasikan dalam kelas solver terpisah  
- Dapat digunakan ulang (reusable) sebagai library di proyek lain

### 📄 Dokumentasi Lengkap
- Laporan Tugas Besar tersedia di `/docs/Laporan Tugas Besar 1 TBA.pdf`

---

## ⚙️ Kebutuhan Sistem

- **Java:** versi 17 atau lebih baru  
  📥 [Unduh Oracle JDK 17](https://www.oracle.com/java/technologies/downloads)
- **Maven:** versi 3.2.5 atau lebih baru (disarankan 3.6.3+)  
  📥 [Unduh Apache Maven](https://dlcdn.apache.org/maven/maven-3/3.9.11/binaries/apache-maven-3.9.11-bin.zip)

---

## 💻 Instalasi

### 🪟 Windows
1. Instal **Java 17+** dan **Maven**.  
2. Tambahkan direktori `apache-maven-<versi>/bin` ke dalam **PATH**.  
   🔗 [Panduan Menambahkan PATH](https://www.youtube.com/watch?v=pGRw1bgb1gU)

### 🐧 Linux
```bash
sudo apt update
sudo apt install openjdk-17-jdk -y
sudo apt install maven -y
```

### 🍏 macOS
```bash
brew install openjdk@17
brew install maven
```

---

## 🧱 Struktur Proyek

```
algeo1-tba/
├── .github/                     # Konfigurasi GitHub Actions / Workflow
├── .vscode/                     # Pengaturan editor VS Code
├── bin/                         # Hasil kompilasi atau file JAR untuk submission
├── docs/
│   └── Laporan Tugas Besar 1 TBA.pdf
├── src/
│   ├── main/
│   │   ├── java/algeo/
│   │   │   ├── App.java               # Titik masuk utama program
│   │   │   ├── Input.java             # Pengelolaan input untuk CLI dan GUI
│   │   │   └── modules/matrix/        # Modul perhitungan matriks
│   │   │       ├── Matrix.java
│   │   │       ├── SPLSolver.java
│   │   │       ├── DeterminanSolver.java
│   │   │       ├── InverseSolver.java
│   │   │       ├── InterpolasiSolver.java
│   │   │       └── RegresiSolver.java
│   │   └── resources/ui/         # Layout antarmuka GUI (JavaFX)
│   │       ├── Determinan.fxml
│   │       ├── Inverse.fxml
│   │       ├── Interpolasi.fxml
│   │       ├── Spl.fxml
│   │       ├── SaveForm.fxml
│   │       └── Menu.fxml
│   └── test/                          # Pengujian test case
├── target/                            # Output hasil build Maven
└── README.md
```

---

## 🚀 Cara Menjalankan Program

### 1️⃣ Kompilasi dan Build
Untuk mengompilasi sekaligus membuat file `.jar`:
```bash
mvn clean package
```

Hasilnya akan tersimpan di:
```
target/matrix-calculator-1.0-SNAPSHOT.jar
```

Untuk hanya mengompilasi tanpa membuat `.jar`:
```bash
mvn clean compile
```

---

### 2️⃣ Menjalankan Program

#### ▶️ Mode CLI
```bash
mvn exec:java
```

#### 🖥️ Mode GUI
1. Aktifkan bagian kode GUI dengan menghapus komentar pada `App.java`.  
2. Jalankan:
   ```bash
   mvn clean javafx:run
   ```

---

## 🧠 Penjelasan Modul

| Modul | File | Deskripsi |
|--------|------|------------|
| **Matrix.java** | Struktur data dan fungsi dasar matriks |
| **SPLSolver.java** | Penyelesaian Sistem Persamaan Linear (Metode Gauss, Gauss-Jordan, dll) |
| **DeterminanSolver.java** | Menghitung determinan matriks |
| **InverseSolver.java** | Menghitung invers matriks |
| **InterpolasiSolver.java** | Interpolasi polinomial dan Interpolasi Berzier Kubik |
| **RegresiSolver.java** | Regresi linear berganda |
| **Input.java** | Pengelolaan input |
| **.fxml Files** | Layout tampilan GUI dengan JavaFX |

---

## 📦 Menggunakan sebagai Library

1. Jalankan:
   ```bash
   mvn clean package
   ```
2. Salin file `.jar` dari folder `target/` ke dalam folder `bin/` atau `lib/` proyek lain.
3. Masuk ke folden bin: (opsional)
   ```bash
   cd bin/
   ```
4. Jalankan:
   ```bash
    java -cp matrix-calculator-1.0-SNAPSHOT.jar algeo.App
   ```
   Atau jika tidak masuk ke folder bin, jalankan:
   ```bash
    java -cp bin/matrix-calculator-1.0-SNAPSHOT.jar algeo.App
   ```
   file `.jar` sudah tersedia secara default di folder `bin/` dengan nama file 
   ```bash
   matrix-calculator-1.0-SNAPSHOT.jar
   ```
---

## 🧰 Troubleshooting

| Masalah | Penyebab | Solusi |
|----------|-----------|--------|
| `mvn: command not found` | Maven belum ditambahkan ke PATH | Tambahkan `apache-maven-<versi>/bin` ke PATH |
| `UnsupportedClassVersionError` | Versi Java terlalu rendah | Instal Java 17 atau lebih baru |
| GUI tidak muncul | Kode GUI belum diaktifkan | Hapus komentar bagian JavaFX di `App.java` |
| Kompilasi gagal | Kesalahan konfigurasi Maven | Jalankan `mvn clean compile` dan cek dependensi |

---

## 👥 Kontributor

| No | Nama Lengkap              | NIM        |
|----|----------------------------|------------|
| 1  | Geraldo Artemius          | 13524005   |
| 2  | Mikhael Andrian Yonatan   | 13524051   |
| 3  | Junior Natra Situmorang   | 13524055   |

---

## 📄 Lisensi

Proyek ini bersifat **open source** dan dirilis di bawah lisensi **MIT License**.  
Siapa pun bebas untuk menggunakan, memodifikasi, dan mengembangkan proyek ini,  
selama tetap memberikan atribusi kepada pengembang asli.

