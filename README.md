# MoveTrack — Dashboard (XML + Kotlin)

Starter project Android Studio untuk dashboard aplikasi MoveTrack.

## Teknologi
- Kotlin
- Android Views + XML
- Material Components
- Minimum SDK 23
- JDK 17

## Cara membuka
1. Ekstrak ZIP.
2. Buka Android Studio.
3. Pilih **Open** lalu pilih folder `MoveTrack_XML_Kotlin` (folder yang berisi `settings.gradle.kts`).
4. Tunggu Gradle Sync selesai.
5. Jalankan aplikasi pada emulator atau perangkat Android.

## Isi dashboard
- Header MoveTrack dengan tanggal otomatis.
- Empat ringkasan: jumlah aktivitas, total durasi, rata-rata durasi, dan aktivitas yang paling sering dicatat.
- Grafik batang aktivitas mingguan (visual simulasi).
- Daftar tiga aktivitas terbaru (simulasi).
- Tombol Add Activity dan See all dengan placeholder Toast.

## Catatan penting
Angka, grafik, dan aktivitas pada dashboard masih data simulasi agar tampilan dapat langsung dilihat. Belum terhubung ke Room Database dan belum mengimplementasikan halaman daftar/form/detail. Fitur tersebut dapat ditambahkan bertahap pada tahap berikutnya.

Sesuai pilihan, project ini menggunakan XML + Kotlin (Android Views), bukan Jetpack Compose seperti teknologi yang diwajibkan pada dokumen UAS.
