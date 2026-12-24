# Soal 1:
Output : A,C ,D, E
kenapa B tidak Tercetak? Karna terdapat kesalahan input pada index array setelah print A, index array hanya mencapai 2 tetapi Di tulis 3, makanya catch bekerja dan mengeluarkan output C 

# Soal 2:
1. ArithmeticException
2. NullPointerException
3. NumberFormatException
4. ArrayIndexOfBoundsException

# Soal 3:
1. Kesalahan Pertama:
Exception e telah menghandle catch jadi inputmismatchexception tidak akan digunakan, Solusinya bisa membalik kode. jadi, inputmismatchexception berada di atas exception e tetapi hal ini hanya akan menjalankan bagian catch inputmismatchexception di karnakan sudah di handle oleh inputmismatchexception
2. Kesalahan Kedua:
tidak memberikan break pada catch setelah program selesai, Solusi nya bisa di tambahkan break supaya program tidak loop

# Soal 4:
ketika jumlah < 0:
Output:
Terjadi Kesalahan: Jumlah Penarikan Harus lebih dari 0

ketika jumlah > Saldo:
Output:
Terjadi Kesalahan: Saldo tidak Mencukupi
# Soal 5:
- ketika benar inputnya:
Masukan Angka 1: 4
Masukan Angka 2: 2
Hasil Dari 4 / 2 = 2
Proses Pengecheckan selesai

- Ketika user menginput huruf:
Masukan Angka 1: dsa
ERROR!!! Input sebuah Angka!
Proses Pengecheckan selesai

- ketika user menginput 0 di penyebut
Masukan Angka 1: 2
Masukan Angka 2: 0
Penyebut dilarang 0!!
Proses Pengecheckan selesai