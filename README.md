# Aplikasi CRUD Data Mahasiswa (MVC - Java Swing)

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-blue?style=flat)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?style=flat&logo=apachemaven&logoColor=white)
![Architecture](https://img.shields.io/badge/Pattern-MVC-success?style=flat)

Repositori ini berisi implementasi aplikasi desktop sederhana berbasis **Java Swing** menggunakan pola arsitektur **Model - View - Controller (MVC)** untuk mengelola data mahasiswa (NPM, Nama, dan Kelas). Data disimpan secara sementara di memori (`ArrayList`).

---

## Informasi Praktikum

| Keterangan | Detail |
| :--- | :--- |
| **Nama** | Noven Victory Sirait |
| **NPM** | 51423121 |
| **Kelas** | 4IA13 |
| **Mata Praktikum** | Rekayasa Perangkat Lunak 2 |
| **Materi** | Konsep Model - View - Controller (MVC) |

---

## Struktur Direktori

```text
Pert3_51423121/
├── pom.xml
└── src/
    └── main/
        └── java/
            ├── app/
            │   └── Main.java                 # Entry point aplikasi
            ├── controller/
            │   └── MahasiswaController.java  # Logika CRUD & event listener GUI
            ├── model/
            │   └── ModelMahasiswa.java       # Representasi entitas mahasiswa
            └── view/
                └── MahasiswaView.java        # Antarmuka pengguna (Java Swing)
