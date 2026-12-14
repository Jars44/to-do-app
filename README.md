# To-Do App

> **Repo Tugas Sekolah**
>
> Repo ini dibuat untuk keperluan tugas sekolah dan dikelola terutama untuk coursework/pembelajaran, bukan untuk penggunaan produksi.

## Deskripsi

Aplikasi Android daftar tugas ini dibuat untuk tugas sekolah, dengan bahasa Java dan build Gradle.
Aplikasi memakai AndroidX dan Room, dengan modul utama di folder `app/` yang berisi layar daftar tugas, layar tambah tugas, adapter, data, dan ViewModel.
File `settings.gradle.kts` menuliskan nama proyek "To-Do List App" dan memuat modul `:app`.

## Isi Proyek

- `app/build.gradle.kts`: konfigurasi modul `:app` dengan namespace dan applicationId `com.example.to_dolistapp`, compileSdk 36, targetSdk 36, minSdk 24, versionCode 1, versionName "1.0", serta source dan target Java 11.
- `app/src/main/AndroidManifest.xml`: mendaftarkan `.data.ui.MainActivity` sebagai activity utama dengan intent MAIN dan kategori LAUNCHER, label aplikasi dari `@string/app_name`, ikon `@mipmap/ic_launcher`, dan tema `@style/Theme.ToDoListApp`.
- `app/src/main/java/com/example/to_dolistapp/ui/MainActivity.java`: layar utama yang memakai layout `activity_main.xml`, memasang RecyclerView `rvTasks` dengan LinearLayoutManager dan TaskAdapter, mengamati LiveData daftar tugas, menyisipkan tugas baru dari hasil AddTaskActivity, dan membuka layar tambah tugas lewat tombol `fabAdd`.
- `app/src/main/java/com/example/to_dolistapp/ui/AddTaskActivity.java`: layar tambah tugas yang memakai layout `add_task_activity.xml`, menuntut field judul `etTitle` terisi, menyediakan field deskripsi `etDesc` dan tombol `btnPickDate` yang membuka DatePickerDialog, lalu mengirim judul, deskripsi, dan datum dueDate sebagai hasil dengan nilai due -1 bila tanggal kosong.
- `app/src/main/java/com/example/to_dolistapp/ui/TaskAdapter.java`: adapter RecyclerView berbasis ListAdapter dan DiffUtil yang mengikat `item_task.xml` ke judul dan tanggal jatuh tempo berformat dd/MM/yyyy, menghubungkan kotak centang `cbDone` ke pembaruan status selesai, tombol `btnMore` ke penghapusan tugas, dan klik item ke onEdit yang saat ini hanya menampilkan pesan bahwa edit belum diimplementasikan.
- `app/src/main/java/com/example/to_dolistapp/data/Task.java`: entitas Room untuk tabel `tasks` dengan primary key `id` autoGenerate, `title` yang wajib diisi, `description`, `dueDate` dalam epoch millis yang boleh kosong, `isDone` yang mulai dari false, dan `createdAt` yang terisi saat tugas dibuat.
- `app/src/main/java/com/example/to_dolistapp/data/TaskDao.java`: DAO Room yang mengambil semua tugas dengan urutan tugas belum selesai lebih dulu lalu tanggal jatuh tempo terdekat, dan menyediakan insert, update, delete, serta deleteCompleted untuk menghapus tugas yang sudah selesai.
- `app/src/main/java/com/example/to_dolistapp/data/AppDatabase.java`: database Room bernama `todo_db` versi 1 dengan entitas Task dan exportSchema false, dibuat satu kali sebagai singleton lewat Room.databaseBuilder.
- `app/src/main/java/com/example/to_dolistapp/data/TaskRepository.java`: jembatan antara TaskViewModel dan TaskDao yang meneruskan insert, update, delete, dan deleteCompleted lewat executor satu thread, lalu mengekspos daftar tugas sebagai LiveData.
- `app/src/main/java/com/example/to_dolistapp/viewmodel/TaskViewModel.java`: AndroidViewModel yang mengekspos LiveData daftar tugas dan meneruskan insert, update, delete, dan deleteCompleted ke repository.
- `app/src/main/res/layout/activity_main.xml`: CoordinatorLayout berisi MaterialToolbar `toolbar`, RecyclerView `rvTasks`, dan FloatingActionButton `fabAdd`.
- `app/src/main/res/layout/add_task_activity.xml`: NestedScrollView berisi toolbar, field `etTitle` dan `etDesc`, tombol `btnPickDate`, dan tombol `btnSave`.
- `app/src/main/res/layout/item_task.xml`: MaterialCardView berisi CheckBox `cbDone`, TextView judul `tvTitle`, TextView tanggal `tvDue`, dan ImageButton `btnMore`.
- `app/src/main/res/`: folder resource yang berisi `values/` dengan `strings.xml` bernilai app_name "To-Do List App", `drawable/`, folder `xml/` berisi `backup_rules.xml` dan `data_extraction_rules.xml`, serta ikon `mipmap-*`.
- `gradle/libs.versions.toml`: katalog versi plugin Android Gradle Plugin 8.13.0, AppCompat 1.7.1, Material 1.13.0, activity 1.11.0, ConstraintLayout 2.2.1, dan RecyclerView 1.4.0.
- `app/build.gradle.kts`: selain dependensi dari katalog versi, berkas ini juga menuliskan Room runtime dan Room compiler 2.6.1, lifecycle-viewmodel-ktx 2.7.0, JUnit 4.13.2 untuk test unit, serta AndroidX JUnit 1.3.0 dan Espresso 3.7.0 untuk test instrumentasi.
- `gradlew`: wrapper Gradle untuk menjalankan build, bersama `gradlew.bat`, berkas di `gradle/wrapper/`, `build.gradle.kts` di root, `settings.gradle.kts` yang memuat modul `:app`, dan `gradle.properties`.
- `app/src/test/`: berisi `ExampleUnitTest.java` untuk test unit, sedangkan `app/src/androidTest/` berisi `ExampleInstrumentedTest.java` untuk test instrumentasi pada perangkat atau emulator.
- `data/ui/`, `data/data/`, dan `data/viewmodel/`: tiga folder salinan di dalam package yang berkas Java di dalamnya masih kosong, sehingga implementasi yang terisi berada di folder `ui/`, `data/`, dan `viewmodel/`.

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

Prasyarat: Android SDK dengan compileSdk 36, JDK dengan source Java 11 di `app/build.gradle.kts`, dan Gradle wrapper yang sudah tersedia di repo ini.

```bash
./gradlew assembleDebug
```

Proyek ini dibuka dari folder root repo di Android Studio, dan `settings.gradle.kts` sudah memuat modul `:app`.

## Lisensi

Lisensi proyek ini adalah MIT. Baca berkas [LICENSE](LICENSE) untuk isi lengkapnya.
