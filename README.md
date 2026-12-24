# SauceDemo Automation Testing — TestNG, Assertions & Data-Driven Testing

Project ini merupakan implementasi automated testing pada website [SauceDemo](https://www.saucedemo.com/) menggunakan **Java**, **Maven**, **Selenium WebDriver**, **TestNG**, dan **Apache POI** untuk memenuhi assignment Quality Assurance Bootcamp (Dibimbing) pada materi *Test Runner dan Data-Driven Testing*.

## Tools & Dependencies
- **Java** (Target Compiler: Java 17)
- **Maven** (`maven-surefire-plugin` terintegrasi dengan `testng.xml`)
- **Selenium WebDriver** `4.27.0`
- **TestNG** `7.10.2`
- **Apache POI** (`poi` & `poi-ooxml` `5.3.0`) untuk membaca test data dari file Excel (`.xlsx`)

## Struktur Project
```text
saucedemo-testng/
├── pom.xml
├── testng.xml
└── src/
    └── test/
        ├── java/
        │   └── com/qa/bootcamp/
        │       ├── tests/
        │       │   └── LoginTest.java
        │       └── utils/
        │           └── ExcelUtils.java
        └── resources/
            └── testdata/
                └── login-data.xlsx
```

## Cakupan Pengujian

### 1. Hard Assert (`testLoginHardAssert`)
Menguji proses login dengan akun valid (`standard_user`), kemudian memvalidasi bahwa URL mengarah ke halaman `inventory.html` dan judul halaman menampilkan teks `"Products"` menggunakan `org.testng.Assert`.

### 2. Soft Assert (`testLoginSoftAssert`)
Menguji proses login dengan akun valid, kemudian melakukan beberapa validasi secara bersamaan dalam satu test case menggunakan `org.testng.asserts.SoftAssert` (validasi URL, judul halaman `"Products"`, dan tampilan ikon keranjang `shopping_cart_link`), yang diakhiri dengan pemanggilan `softAssert.assertAll()`.

### Perbedaan Hard Assert dan Soft Assert
- **Hard Assert** akan langsung menghentikan eksekusi test method pada baris pertama yang mengalami kegagalan, sehingga validasi di bawahnya tidak dijalankan. Pada `testLoginHardAssert`, jika validasi URL `inventory.html` gagal, pengecekan judul halaman `"Products"` tidak akan dilanjutkan karena prasyarat login tidak terpenuhi.
- **Soft Assert** tetap melanjutkan seluruh proses validasi hingga akhir test method meskipun terdapat validasi yang gagal di tengah jalan. Seluruh kegagalan dikumpulkan dan baru dievaluasi sekaligus saat `softAssert.assertAll()` dipanggil. Pada `testLoginSoftAssert`, seluruh elemen UI (URL, judul halaman, dan ikon keranjang) tetap diperiksa sehingga semua temuan dapat terlihat dalam satu kali eksekusi.

### 3. Data-Driven Testing (`testLoginDataDriven`)
Menggunakan `@DataProvider(name = "loginData")` yang membaca data skenario login secara dinamis dari `src/test/resources/testdata/login-data.xlsx` melalui class `ExcelUtils` (tanpa hardcoded test data). Satu method pengujian dijalankan berulang sesuai seluruh kombinasi baris data pada Excel (skenario login valid dan invalid) dengan validasi yang menyesuaikan kolom `expectedResult`.

## Cara Menjalankan Test Suite

### Melalui IntelliJ IDEA
1. Clone repository ini dan buka sebagai project Maven di IntelliJ IDEA.
2. Tunggu proses *Reload Maven* selesai hingga seluruh dependency terunduh.
3. Klik kanan file `testng.xml` pada root project, lalu pilih **Run '...\testng.xml'**.

### Melalui Terminal (Maven)
```bash
mvn test
```

## Hasil Eksekusi
Seluruh test case pada `SauceDemo Login Test Suite` berhasil dijalankan dengan hasil:
- **Total tests run:** 8
- **Passes:** 8
- **Failures:** 0
- **Skips:** 0