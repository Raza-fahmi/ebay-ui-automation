# eBay UI Automation Testing Framework

Repository ini berisi proyek **UI Test Automation** yang dibangun sebagai bagian dari proyek **User Interview Quality Assurance** di **Qibimbing**.

Framework ini dirancang untuk melakukan pengujian fungsional **End-to-End (E2E)** pada platform e-commerce eBay menggunakan praktik terbaik industri dengan pendekatan yang modular, dinamis, dan mudah dipelihara.

---

## 🛠️ Tech Stack & Frameworks

Proyek ini menggunakan teknologi berikut:

* **Language:** Java 17
* **Build Tool:** Gradle
* **Automation Tool:** Selenium WebDriver 4.21.0
* **Testing Framework:** TestNG
* **Design Pattern:** Page Object Model (POM) dengan BasePage Inheritance
* **Reporting Tool:** ExtentReports (Spark Reporter)

---

## 📂 Project Structure

```text
dibimbing-ui-automation/
├── .gitignore
├── build.gradle
├── settings.gradle
└── src/
    ├── main/
    │   └── java/
    │       ├── pages/
    │       │   ├── BasePage.java
    │       │   ├── HomePage.java
    │       │   ├── ProductListPage.java
    │       │   └── SearchResultPage.java
    │       └── utils/
    │           └── ConfigReader.java
    │
    └── test/
        ├── java/
        │   ├── listeners/
        │   │   └── ExtentReportListener.java
        │   └── tests/
        │       ├── BaseTest.java
        │       ├── Scenario1FilterTest.java
        │       └── Scenario2SearchTest.java
        │
        └── resources/
            ├── config.properties
            └── testng.xml
```

### Folder Description

| Folder/File       | Description                              |
| ----------------- | ---------------------------------------- |
| pages             | Menyimpan seluruh Page Object            |
| utils             | Utility classes dan configuration reader |
| tests             | Test cases yang dieksekusi               |
| listeners         | Integrasi otomatis dengan ExtentReports  |
| config.properties | Data test dan konfigurasi runtime        |
| testng.xml        | Test suite runner                        |

---

## 📋 Test Scenarios

### Scenario 1 – Advanced Search Multi-Filter Validation

**Objective:** Memastikan filter pencarian lanjutan diterapkan dengan benar.

#### Steps

1. Buka homepage eBay.
2. Navigasi ke kategori:

    * Electronics
    * Cell Phones & Accessories
3. Akses fitur **Advanced Search**.
4. Isi parameter pencarian secara dinamis:

    * Product Keyword
    * Condition = Used
    * Minimum Price
    * Maximum Price
    * Location = Worldwide
5. Jalankan pencarian.
6. Verifikasi seluruh filter yang diterapkan muncul pada halaman hasil pencarian.

#### Expected Result

Seluruh filter yang dipilih tampil pada filter summary atau filter flyout di halaman hasil pencarian.

---

### Scenario 2 – Search by Category Validation

**Objective:** Memastikan pencarian produk sesuai kategori yang dipilih.

#### Steps

1. Buka homepage eBay.
2. Masukkan keyword pencarian.
3. Pilih kategori dari dropdown.
4. Klik tombol Search.
5. Tunggu halaman hasil pencarian selesai dimuat.
6. Ambil judul produk pertama.
7. Verifikasi judul produk mengandung keyword yang dicari.

#### Expected Result

Produk pertama yang muncul relevan dengan keyword pencarian yang dimasukkan.

---

## ⚙️ Configuration

Framework ini menerapkan prinsip **Data-Driven Testing** sehingga data pengujian dapat diubah tanpa memodifikasi source code.

Buat file berikut:

```text
src/test/resources/config.properties
```

Isi dengan konfigurasi berikut:

```properties
# Browser configuration
browser=chrome

# Application URL
baseUrl=https://www.ebay.com

# Search scenario
searchKeyword=MacBook
searchCategory=Computers/Tablets & Networking

# Filter scenario
filterPriceMin=1000000
filterPriceMax=10000000

# Wait timeout
timeout=10
```

---

## 🚀 Running the Tests

### Windows

```bash
gradlew test
```

### Linux / macOS

```bash
./gradlew test
```

### Run Specific TestNG Suite

```bash
gradlew test --tests "tests.Scenario1FilterTest"
```

---

## 📊 Test Reporting

Framework ini menggunakan **ExtentReports Spark Reporter**.

Setelah test selesai dijalankan, laporan otomatis akan dibuat pada:

```text
reports/ExtentReport.html
```

Buka file tersebut menggunakan browser untuk melihat:

* Test execution summary
* Pass / Fail status
* Execution logs
* Error details
* Stack traces
* Execution duration

---

## 🎯 Key Features

* Page Object Model (POM)
* Reusable BasePage Architecture
* Dynamic Test Data Configuration
* TestNG Execution Framework
* ExtentReports Integration
* Gradle Build Management
* Anti-Hardcoded Test Inputs
* Scalable Test Structure
* Maintainable Automation Framework

---

## 👨‍💻 Author

Created as part of the **Quality Assurance Automation Project** at **Qibimbing** to demonstrate modern UI test automation practices using Selenium WebDriver and TestNG.
