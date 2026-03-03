Jawaban Pertanyaan 3.2.3

1.  **Apakah class yang dibuat array of object harus selalu memiliki atribut dan method?**
    - **Jawab:** Tidak wajib memiliki keduanya secara bersamaan. Sebuah class bisa hanya berisi atribut (sebagai penampung data) atau hanya method. Namun, agar berguna dalam OOP, biasanya class memiliki atribut untuk menyimpan status dan method untuk perilaku objek tersebut.
2.  **Apa yang dilakukan oleh `Mahasiswa[] arrayOfMahasiswa = new Mahasiswa[3];`?**
    - **Jawab:** Baris ini mendeklarasikan dan mengalokasikan memori untuk array bernama `arrayOfMahasiswa` yang dapat menampung 3 referensi (alamat) objek dari class `Mahasiswa`. Perlu dicatat objeknya sendiri belum dibuat.
3.  **Apakah class Mahasiswa memiliki konstruktor?**
    - **Jawab:** Ya, secara otomatis Java menyediakan _default constructor_ (tanpa parameter) jika kita tidak menulisnya secara manual. Itulah mengapa `new Mahasiswa()` bisa dipanggil.
4.  **Apa fungsi kode pada poin nomor 4 (instansiasi & pengisian)?**
    - **Jawab:** Kode tersebut melakukan instansiasi objek `Mahasiswa` pada indeks ke-0 dan memberikan nilai langsung ke setiap atribut (`nim`, `nama`, `kelas`, `ipk`) milik objek pada indeks tersebut.
5.  **Mengapa class Mahasiswa dan MahasiswaDemo dipisahkan?**
    - **Jawab:** Untuk menerapkan konsep **Separation of Concerns**. Class `Mahasiswa` berfungsi sebagai cetak biru (model) data, sedangkan `MahasiswaDemo` berfungsi sebagai penggerak utama (driver/logic) untuk menjalankan program.

### Jawaban Pertanyaan 3.3.3

2.  **Mengapa kode `myArrayOfMahasiswa[0].nim = "..."` menyebabkan error?**
    - **Jawab:** Karena array baru saja dibuat ukurannya, tetapi elemen pada indeks ke-0 masih bernilai `null`. Kita harus melakukan instansiasi objek terlebih dahulu dengan `myArrayOfMahasiswa[0] = new Mahasiswa();` sebelum mengisi atributnya.

### Jawaban Pertanyaan 3.4.3

1.  **Apakah suatu class dapat memiliki lebih dari 1 constructor?**
    - **Jawab:** Ya, ini disebut
      **Constructor Overloading**. Contoh:
      `java
    public Matakuliah() { } // Default constructor
    public Matakuliah(String k, String n) { this.kode = k; this.nama = n; } // Berparameter
    `

