# To-Do App

> **Repo Tugas Sekolah**
> Repo ini berisi pekerjaan tugas sekolah dan dikelola terutama untuk pembelajaran, bukan untuk penggunaan produksi.

## Deskripsi

Aplikasi Android daftar tugas ini dibuat untuk tugas sekolah.
Aplikasi ini memakai Android, Java, dan Gradle, dengan modul utama di folder `app/`.
File `settings.gradle.kts` menuliskan nama proyek "To-Do List App" dan memuat modul `:app`.

## Isi Proyek

- `app/`: modul Android aplikasi. Konfigurasinya ada di `app/build.gradle.kts` dan kode sumbernya di `app/src/main/java/com/example/to_dolistapp/`.
- UI: file activity `MainActivity.java` dan `AddTaskActivity.java`, serta file adapter `TaskAdapter.java`, di folder `ui/`. Salinannya juga ada di `data/ui/`.
- Data: file `Task.java`, `TaskDao.java`, `AppDatabase.java`, dan `TaskRepository.java` di folder `data/`. Salinannya juga ada di `data/data/`.
- ViewModel: `TaskViewModel.java` dan `taskviewmodelfactory.java` di folder `viewmodel/`. Salinannya juga ada di `data/viewmodel/`.
- Layout dan resource: `activity_main.xml`, `add_task_activity.xml`, dan `item_task.xml` di `app/src/main/res/layout/`. Selain itu ada `AndroidManifest.xml`, `values/`, `drawable/`, dan ikon `mipmap-*/` di `app/src/main/res/`.
- Gradle: `gradlew`, `gradlew.bat`, `gradle/wrapper/`, `gradle/libs.versions.toml`, `build.gradle.kts` di root, `settings.gradle.kts`, dan `gradle.properties`.
- `app/build.gradle.kts` mencantumkan antara lain dependensi AndroidX AppCompat, Material, RecyclerView, Room, dan lifecycle-viewmodel.
- Test: `ExampleUnitTest.java` di `app/src/test/` dan `ExampleInstrumentedTest.java` di `app/src/androidTest/`.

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

Build membutuhkan Android SDK dan Gradle wrapper yang sudah tersedia di repo ini. Di `app/build.gradle.kts`, versi source Java yang tertulis adalah Java 11.

Jalankan build lewat Gradle wrapper:

```bash
./gradlew assembleDebug
```

Proyek ini juga dapat dibuka di Android Studio dari folder root repo ini. Modul `:app` sudah dimuat lewat `settings.gradle.kts`.

## Lisensi

Proyek ini dilisensikan di bawah MIT License. Lihat file [LICENSE](LICENSE).
