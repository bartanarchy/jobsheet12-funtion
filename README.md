## QUESTION CAFE 
1. Apakah fungsi tanpa parameter selalu harus bertipe void?
2. Apakah daftar menu pada program kafe dapat ditampilkan tanpa menggunakan fungsi
Menu()? Modifikasi kode program tersebut untuk dapat menampilkan daftar menu
tanpa menggunakan fungsi!
3. Jelaskan keuntungan menggunakan fungsi Menu() dibandingkan menulis semua
perintah penampilan menu langsung di dalam fungsi main.
4. Uraikan secara singkat alur eksekusi program ketika fungsi Menu() dipanggil dari main
(mulai dari program dijalankan sampai daftar menu tampil di layar).

## ANSWER CAFE 
1. A function without parameters does not have to be void; it can still return a value.

2. Yes, it can. We can simply write the System.out.println statements directly inside the main() function.

3. The code looks cleaner and simpler, so we don’t need to repeat many println statements.

4. A. The program is started by the JVM.
   B. The JVM finds and runs the main() function.
   C. Inside main(), the line Menu(); is executed.
   D. The program “jumps” to the Menu() function.
   E. All System.out.println() statements inside Menu() are executed one by one.
   F. After finishing, execution returns back to main().

## QUESTION CAFE    
1. Apakah kegunaan parameter di dalam fungsi?
2. Jelaskan mengapa pada percobaan ini fungsi Menu() menggunakan parameter
namaPelanggan dan isMember?
3. Apakah parameter sama dengan variabel? Jelaskan.
4. Jelaskan bagaimana cara kerja parameter isMember pada fungsi Menu(). Apa
perbedaan output ketika isMember bernilai true dan ketika false?
5. Apa yang akan terjadi jika memanggil fungsi Menu() tanpa menyertakan parameter
namaPelanggan dan isMember?
6. Modifikasi kode di atas dengan menambahkan parameter baru kodePromo (String).
Jika kodePromo adalah "DISKON50", tampilkan berikan diskon 50%. Jika kodePromo
adalah "DISKON30", tampilkan berikan diskon 30%. Jika tidak ada kode promo yang
berlaku, tampilkan kode invalid.
7. Berdasarkan fungsi Menu() di atas, jika nama pelanggan adalah "Budi", pelanggan
tersebut member, dan menggunakan kode promo "DISKON30", tuliskan satu baris
perintah pemanggilan fungsi menu yang benar.
8. Menurut Anda, apakah penggunaan parameter namaPelanggan dan isMember
pada fungsi Menu() membuat program lebih mudah dibaca dan dikembangkan
dibandingkan jika nilai-nilai tersebut ditulis langsung di dalam fungsi tanpa parameter?
Jelaskan alasan Anda.

## ANSWER CAFE
1. Parameters are used to pass values ​​into functions so that the function can work with different data
2. Because the function needs to know the customer's name and whether he is a member or not, so that the output can be adjusted
3. Yeah its quite simmilar but parameters use to recieve value when the function called
4. If isMember is true, the program displays the member discount information. If false, the section is not displayed
5. It will be arror because function need a parameters and the value must be given
8. Yes, because values like the customer’s name and member status can be changed without editing the function itself. The program becomes cleaner and easier to reuse

## QUESTION TOTAL HARGA
1. Jelaskan secara singkat kapan suatu fungsi membutuhkan nilai kembalian (return
value) dan kapan fungsi tidak perlu mengembalikan nilai. Berikan minimal satu contoh
dari program kafe pada Percobaan 3 untuk masing-masing kasus.
2. Fungsi hitungTotalHargaNoAbsen saat ini mengembalikan total harga berdasarkan
pilihanMenu dan jumlahPesanan. Sebutkan tipe data nilai kembalian dan dua
buah parameter yang digunakan fungsi tersebut. Jelaskan arti masing-masing
parameter dalam konteks program kafe.
3. Modifikasi kode di atas sehingga fungsi hitungTotalHargaNoAbsen dapat menerima
kodePromo. Jika kodePromo adalah "DISKON50", maka mendapat diskon 50% dari
totalHarga dan tampilkan diskon. Jika kodePromo adalah "DISKON30", maka
mendapat diskon 30% dari totalHarga dan tampilkan diskon. Jika tidak ada kode
promo yang berlaku, tampilkan kode invalid dan tidak ada pengurangan total harga
totalHarga.
4. Modifikasi kode di atas sehingga bisa memilih beberapa jenis menu berbeda serta
menampilkan total keseluruhan pesanan. Bagaimana memodifikasi program sehingga
pengguna dapat: memesan lebih dari satu jenis menu (misalnya menu 1 dan 3
sekaligus), dan menampilkan total keseluruhan pesanan (gabungan dari semua jenis
menu)?

## ANSWER TOTAL HARGA
1. A function needs a return value when we want the result to be used again in the program
   A function does NOT need a return value when it only shows something or does a process without needing to send back data
2. Return type: int
   it returns the total price as a number
Parameter 1: pilihanMenu (int)
   the menu number chosen by the customer
Parameter 2: banyakItem (int)
   how many items (portions) the customer orders
4. A.Use a loop so the user can pick more than one menu
   B. Add each subtotal to a final total
   C. Stop when the user enters “0”

## QUESTION PENGUNJUNG CAFE
1. Jelaskan mengapa penulisan parameter di praktikum 4 ditulis dengan String...
namaPengunjung!
2. Modifikasi method daftarPengunjung menggunakan for-each loop.
3. Bisakah menggunakan dua tipe data varaargs dalam satu fungsi? Jelaskan jawaban
Anda berdasarkan aturan varargs di Java, dan berikan contohnya!
4. Jelaskan apa yang terjadi jika fungsi daftarPengunjung dipanggil tanpa argumen.
Apakah program akan error saat kompilasi, error saat dijalankan, atau tetap berjalan?
Jika tetap berjalan, bagaimana output yang dihasilkan?

## ANSWER PENGUNJUNG CAFE
1. Because String... (varArgs) allows the function to receive any number of names
It can accept 1 name, 3 names, or even 10 names without changing the function
3. no we cant because a function can only have one varArgs parameter.
And it must be at the end of the parameter list
4. It just prints the title, but no names, because the varArgs array is empty

## QUESTION HITUNG BALOK
1. Sebutkan tahapan dan urutan eksekusi program pada Percobaan 5, mulai dari program
dijalankan hingga menampilkan luas persegi panjang dan volume balok!
2. Tuliskan output yang dihasilkan program HitungBalokNoAbsen jika pengguna
memasukkan panjang = 4, lebar = 3, dan tinggi = 5. Jelaskan secara singkat alur
jalannya program sampai output tersebut muncul.
3. Apakah output dari program di bawah ini kemudian jelaskan alur jalannya program
tersebut!
4. Pada saat apakah fungsi yang kita buat harus menggunakan parameter atau tidak?
Pada saat apakah fungsi yang kita buat harus memiliki nilai kembalian atau tidak?
Jelaskan!
5. Jelaskan kapan sebuah fungsi sebaiknya menggunakan parameter dan kapan fungsi
boleh tanpa parameter, dengan mengacu pada fungsi hitungLuas dan hitungVolume
di Percobaan 5.
6. Jelaskan kapan sebuah fungsi sebaiknya memiliki nilai kembalian (return value) dan
kapan tidak perlu memiliki nilai kembalian, dengan mengacu pada fungsi main,
hitungLuas, dan hitungVolume.

## ANSWER HITUNG BALOK
1. -Program starts from main().
   -User enters length, width, height.
   -hitungLuas() is called -> calculates area.
   -hitungVolume() is called -> calls hitungLuas() again -> calculates volume.
   -Program prints the area and volume.
2. main() calls both functions, area is calculated first, then volume, and both results are printed
3. the output will be "1234567"
   -Jumlah(1,1) -> 2
   -Jumlah(2,5) -> 7
   -TampilHinggaKei(7) prints numbers 1 to 7.
4. Use parameters when the function needs input values
   No parameters when everything needed is inside the function
5. -Use parameters when calculating area or volume because the values (p, l, t) change
   -No parameters for simple display-only functions
6. -Return value needed when the result will be used again (ex: area, volume)
   -No return value when the function only prints something7
