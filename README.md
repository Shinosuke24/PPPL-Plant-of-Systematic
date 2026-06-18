# PPPL Test Automation Suite - Laboratory of Plant Systematic (PAD 2-Lab)

Repository ini berisi kode pengujian otomatis end-to-end (E2E) untuk aplikasi **Laboratory of Plant Systematic (PAD 2-Lab)** menggunakan framework **Java**, **Cucumber (BDD)**, dan **Selenium WebDriver** berbasis **Page Object Model (POM)**.

---

## 1. Penjelasan Singkat SUT (System Under Test)

**Laboratory of Plant Systematic (PAD 2-Lab)** adalah aplikasi berbasis web yang dirancang untuk mengelola akses laboratorium, pengajuan identifikasi tanaman, proyek penelitian, peminjaman alat, dan pencatatan lembur asisten.

### Arsitektur Aplikasi:
*   **Front-End**: Next.js (React), Tailwind CSS, dan komponen UI Shadcn.
*   **Back-End**: Next.js Route Handlers (REST API) di bawah `/api/...`.
*   **Database & ORM**: MySQL Database diakses menggunakan Prisma ORM.
*   **Integrasi Pihak Ketiga**:
    *   **Google OAuth 2.0**: Otentikasi masuk pengguna.
    *   **SMTP Service (N nodemailer)**: Pengiriman notifikasi email otomatis untuk persetujuan pengajuan.

---

## 2. Penjelasan Singkat Test Suite

Test suite ini dirancang menggunakan pendekatan **Behavior-Driven Development (BDD)** dengan sintaks Gherkin. 

### Komponen Pengujian:
*   **Framework Utama**: Java 17+, Cucumber JVM, JUnit Platform.
*   **Browser Automation**: Selenium WebDriver (Chrome Driver).
*   **Pola Desain**: **Page Object Model (POM)** untuk memisahkan logika halaman web (`pages/`) dengan langkah pengujian (`steps/`).
*   **Fitur yang Diuji (5 Fitur Utama)**:
    1.  **Public Navigation Flow** (`public-flow.feature`): Navigasi halaman publik (Home, About, People, Read & Watch, Sign In).
    2.  **Research Request Submission** (`research-request.feature`): Form permohonan penelitian & validasi upload file PDF.
    3.  **Access Control & Redirects** (`authentication-access.feature`): Proteksi rute privat dan pengalihan sesi unauthenticated ke halaman Sign In.
    4.  **Plant Identification Form** (`plant-identification.feature`): Form permohonan identifikasi tumbuhan & validasi upload file.
    5.  **Overtime Request Form** (`overtime-request.feature`): Form pengajuan kerja lembur asisten & validasi lampiran.

---

## 3. Pembagian Tugas Kelompok

Materi dan pengujian ini diselesaikan secara kolaboratif oleh kelompok dengan pembagian tugas sebagai berikut:

*   **Anggota 1**: Desain Test Plan dan penyusunan Test Case dokumen.
*   **Anggota 2**: Implementasi Page Object Model (POM) untuk halaman publik dan proses otentikasi.
*   **Anggota 3**: Implementasi Page Object Model (POM) untuk portal penelitian, identifikasi tanaman, dan kerja lembur.
*   **Anggota 4**: Penulisan skenario Gherkin (Cucumber `.feature` files) dan binding Java Step Definitions.
*   **Anggota 5**: Konfigurasi otomatisasi laporan (HTML report), dokumentasi screenshot kegagalan, dan penyusunan Bug Report.

---

## 4. Struktur Repository

Berikut adalah struktur folder penting dalam repositori ini:

```text
pppl-java-tests/
├── docs/                             # Dokumen Kelengkapan Presentasi/Laporan
│   ├── bug-report-template.md        # Template laporan bug
│   ├── bug-reports.md                # Laporan Bug/Defect yang ditemukan
│   └── test-cases.md                 # Daftar test case lengkap (Gherkin & manual)
├── src/
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── pad2lab/
│       │           ├── driver/       # Konfigurasi Selenium WebDriver
│       │           ├── hooks/        # Cucumber Hooks (Setup, Cleanup, Screenshot)
│       │           ├── pages/        # Page Object Model (POM) Classes
│       │           ├── runners/      # JUnit Test Runner configuration
│       │           ├── steps/        # Cucumber Step Definitions
│       │           └── support/      # Test Config & Test Data Helper
│       └── resources/
│           ├── features/             # Cucumber Feature Files (.feature)
│           ├── files/                # File dummy untuk pengujian upload (PDF, TXT)
│           └── config.properties     # Konfigurasi variabel pengujian (URL, Timeout, dll)
├── pom.xml                           # Konfigurasi dependensi Maven
└── README.md                         # Panduan penggunaan repository
```

---

## 5. Cara Menjalankan Pengujian (Panduan Presentasi)

### Prasyarat:
1.  **Java JDK 17** atau versi di atasnya terinstal.
2.  **Apache Maven 3.x** terinstal.
3.  **Google Chrome** terinstal pada perangkat.
4.  SUT (Aplikasi PAD 2-Lab) sedang berjalan secara lokal di port `3000` (menggunakan `docker compose up -d`).

### Perintah Menjalankan Tes:

#### A. Menjalankan Seluruh Tes (Headless Mode):
Secara default, tes berjalan secara background tanpa memunculkan browser window:
```bash
mvn test
```

#### B. Menjalankan Satu Per Satu Feature (Membuka Browser Chrome):
Jika ingin menunjukkan visualisasi browser Chrome saat berjalan, tambahkan argumen `-Dheadless=false` beserta file feature tujuan:
```bash
# Contoh: Menjalankan Plant Identification saja
mvn test -Dheadless=false -Dcucumber.features=src/test/resources/features/plant-identification.feature
```

#### C. Mode Demo Lambat (Sangat Direkomendasikan untuk Presentasi):
Agar dosen/penonton dapat melihat setiap aksi pengisian form dengan jelas, berikan delay waktu jeda (dalam milidetik, contoh: `-DdemoDelayMs=1000` untuk jeda 1 detik per aksi):
```bash
# Menjalankan Research Request dengan jeda 1 detik per aksi
mvn test -Dheadless=false -DdemoDelayMs=1000 -Dcucumber.features=src/test/resources/features/research-request.feature
```

---

## 6. Laporan Hasil Pengujian & Bug
*   **HTML Report**: Laporan eksekusi tes otomatis berupa grafik dan detail langkah dapat dilihat pada file `target/cucumber-report.html` setelah tes selesai dijalankan.
*   **Screenshot Kegagalan**: Jika terdapat skenario yang gagal, tangkapan layar akan otomatis disimpan di folder `target/screenshots/`.
*   **Bug Reports**: Laporan bug lengkap dapat dilihat pada file [docs/bug-reports.md](docs/bug-reports.md).
