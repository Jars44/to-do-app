# To-Do App

> **Repo Tugas Sekolah**
>
> Repo ini dibuat untuk keperluan tugas sekolah dan dikelola terutama untuk coursework/pembelajaran, bukan untuk penggunaan produksi.

## Deskripsi

Aplikasi Android daftar tugas ini dibuat untuk tugas sekolah.
Aplikasi ini memakai Android, Java, dan Gradle, dengan modul utama di folder `app/` yang berisi file activity, adapter, data, dan ViewModel.
File `settings.gradle.kts` menuliskan nama proyek "To-Do List App" dan memuat modul `:app`.

## Isi Proyek

- `app/`: modul Android aplikasi. Konfigurasinya ada di `app/build.gradle.kts` dan kode sumbernya di `app/src/main/java/com/example/to_dolistapp/`.
- `ui/`: file activity `MainActivity.java` dan `AddTaskActivity.java`, serta file adapter `TaskAdapter.java`. Salinannya juga ada di `data/ui/`.
- `data/`: file `Task.java`, `TaskDao.java`, `AppDatabase.java`, dan `TaskRepository.java`. Salinannya juga ada di `data/data/`.
- `viewmodel/`: `TaskViewModel.java` dan `taskviewmodelfactory.java`. Salinannya juga ada di `data/viewmodel/`.
- `app/src/main/res/layout/`: berisi `activity_main.xml`, `add_task_activity.xml`, dan `item_task.xml`. Selain itu, `app/src/main/res/` berisi `values/`, `drawable/`, dan ikon `mipmap-*/`, sedangkan `AndroidManifest.xml` ada di `app/src/main/`.
- `gradlew`: wrapper Gradle, bersama `gradlew.bat`, `gradle/wrapper/`, `gradle/libs.versions.toml`, `build.gradle.kts` di root, `settings.gradle.kts`, dan `gradle.properties`.
- `app/build.gradle.kts` mencantumkan antara lain dependensi AndroidX AppCompat, Material, RecyclerView, Room, dan lifecycle-viewmodel.
- `app/src/test/`: berisi `ExampleUnitTest.java`, sedangkan `app/src/androidTest/` berisi `ExampleInstrumentedTest.java`.

## Struktur Proyek

```text
.
├── .github/
│   └── PULL_REQUEST_TEMPLATE.md
├── .gitignore
├── .idea/
├── app/
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   └── src/
├── build.gradle.kts
├── CODE_OF_CONDUCT.md
├── CONTRIBUTING.md
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── gradle.properties
├── gradlew
├── gradlew.bat
├── LICENSE
├── README.md
├── SECURITY.md
└── settings.gradle.kts
```

Struktur di atas tidak menampilkan folder `.git`.

## Cara Menjalankan

Prasyarat: Android SDK, JDK dengan source Java 11 di `app/build.gradle.kts`, dan Gradle wrapper yang sudah tersedia di repo ini.

```bash
./gradlew assembleDebug
```

Proyek ini juga dapat dibuka di Android Studio dari folder root repo ini. Modul `:app` sudah dimuat lewat `settings.gradle.kts`.

## Lisensi

Lisensi proyek ini adalah MIT. Baca berkas [LICENSE](LICENSE) untuk isi lengkapnya.
