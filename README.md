# To-Do App

> **Repo Tugas Sekolah**
> Repo ini berisi pekerjaan tugas sekolah dan dikelola terutama untuk coursework/pembelajaran, bukan untuk penggunaan produksi.

## Deskripsi

Proyek ini adalah aplikasi Android to-do (daftar tugas) untuk tugas sekolah.
Stack yang dipakai adalah Android, Java, dan Gradle, dengan modul utama di folder `app/`.
Nama proyek di `settings.gradle.kts` adalah "To-Do List App" dan modul yang dimuat adalah `:app`.

## Isi Proyek

- `app/` — modul Android aplikasi; konfigurasi di `app/build.gradle.kts`, kode sumber di `app/src/main/java/com/example/to_dolistapp/`.
- UI — file activity dan adapter yang ada di repo: `MainActivity.java`, `AddTaskActivity.java`, dan `TaskAdapter.java` (folder `ui/`, juga terdapat salinan di `data/ui/`).
- Data — file `Task.java`, `TaskDao.java`, `AppDatabase.java`, dan `TaskRepository.java` (folder `data/`, juga terdapat salinan di `data/data/`).
- ViewModel — `TaskViewModel.java` dan `taskviewmodelfactory.java` (folder `viewmodel/`, juga terdapat salinan di `data/viewmodel/`).
- Layout dan resource — `activity_main.xml`, `add_task_activity.xml`, dan `item_task.xml` di `app/src/main/res/layout/`, ditambah `AndroidManifest.xml`, `values/`, `drawable/`, dan ikon `mipmap-*/` di `app/src/main/res/`.
- Gradle — `gradlew`, `gradlew.bat`, `gradle/wrapper/`, `gradle/libs.versions.toml`, `build.gradle.kts` di root, `settings.gradle.kts`, dan `gradle.properties`.
- Dependensi yang tercatat di `app/build.gradle.kts` antara lain AndroidX AppCompat, Material, RecyclerView, Room, dan lifecycle-viewmodel.
- Test — `ExampleUnitTest.java` di `app/src/test/` dan `ExampleInstrumentedTest.java` di `app/src/androidTest/`.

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

Folder `.git` tidak ditampilkan dalam struktur di atas.

## Cara Menjalankan

Prasyarat: Android SDK dan Gradle wrapper yang sudah ada di repo. Di `app/build.gradle.kts`, source Java yang dipakai adalah Java 11.

Build lewat Gradle wrapper:

```bash
./gradlew assembleDebug
```

Proyek juga dapat dibuka di Android Studio dari folder root repo ini; modul `:app` sudah dimuat lewat `settings.gradle.kts`.

## Lisensi

Proyek ini dilisensikan di bawah MIT License. Lihat file [LICENSE](LICENSE).
