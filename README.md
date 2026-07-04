# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini merupakan aplikasi sederhana **Sistem Rental Mobil** yang dibuat menggunakan bahasa pemrograman Java sebagai tugas akhir mata kuliah **Pemrograman Berbasis Objek 1**.

## Deskripsi

Aplikasi ini digunakan untuk mengelola proses penyewaan mobil. Program menyediakan beberapa fitur seperti menampilkan daftar mobil, menyewa mobil, mengembalikan mobil, serta menampilkan status ketersediaan mobil.

Program ini dibuat dengan menerapkan konsep-konsep Pemrograman Berbasis Objek (Object Oriented Programming/OOP) seperti **Class, Object, Atribut, Constructor, Mutator, Accessor, Encapsulation, Inheritance, Polymorphism, Seleksi, Perulangan, Input Output Sederhana, Array, dan Error Handling.**

---

# Penjelasan Kode

## 1. Class

Class merupakan blueprint atau cetakan untuk membuat object.

Pada program ini terdapat tiga class yaitu:

- Kendaraan
- Mobil
- RentalMobil

```java
public class Kendaraan {

}

public class Mobil extends Kendaraan {

}

public class RentalMobil {

}
```

---

## 2. Object

Object merupakan hasil instansiasi dari sebuah class.

```java
Mobil[] daftar = new Mobil[3];

daftar[0] = new Mobil("Toyota","DA1234AA","Avanza",350000);
daftar[1] = new Mobil("Honda","DA5678BB","Brio",300000);
daftar[2] = new Mobil("Mitsubishi","DA9012CC","Xpander",400000);
```

---

## 3. Atribut

Atribut merupakan variabel yang dimiliki oleh suatu class.

```java
protected String merk;
protected String platNomor;

private String namaMobil;
private int hargaSewa;
private boolean tersedia;
```

---

## 4. Constructor

Constructor digunakan untuk memberikan nilai awal saat object dibuat.

```java
public Kendaraan(String merk, String platNomor){
    this.merk = merk;
    this.platNomor = platNomor;
}

public Mobil(String merk, String platNomor,
             String namaMobil,
             int hargaSewa){

    super(merk, platNomor);

    this.namaMobil = namaMobil;
    this.hargaSewa = hargaSewa;
    tersedia = true;
}
```

---

## 5. Mutator (Setter)

Method mutator digunakan untuk mengubah nilai atribut.

```java
public void setHargaSewa(int harga){
    hargaSewa = harga;
}
```

---

## 6. Accessor (Getter)

Method accessor digunakan untuk mengambil nilai atribut.

```java
public String getNamaMobil(){
    return namaMobil;
}

public boolean isTersedia(){
    return tersedia;
}
```

---

## 7. Encapsulation

Encapsulation diterapkan dengan membuat atribut bersifat **private** sehingga hanya dapat diakses melalui getter dan setter.

```java
private String namaMobil;
private int hargaSewa;
private boolean tersedia;
```

---

## 8. Inheritance

Class Mobil mewarisi class Kendaraan menggunakan keyword **extends**.

```java
public class Mobil extends Kendaraan{

}
```

---

## 9. Polymorphism

Polymorphism diterapkan menggunakan **Method Overriding**.

```java
@Override
public void tampilInfo(){

    super.tampilInfo();

    System.out.println("Mobil : " + namaMobil);
    System.out.println("Harga : Rp." + hargaSewa);

    if(tersedia){
        System.out.println("Status : Tersedia");
    }else{
        System.out.println("Status : Disewa");
    }
}
```

---

## 10. Seleksi

Program menggunakan percabangan **if-else** dan **switch-case**.

```java
if(daftar[s].isTersedia()){

    daftar[s].sewa();

}else{

    System.out.println("Mobil sedang disewa");

}
```

```java
switch(pilih){

    case 1:
        ...
        break;

    case 2:
        ...
        break;

    default:
        System.out.println("Menu tidak tersedia");

}
```

---

## 11. Perulangan

Program menggunakan perulangan **for** dan **do-while**.

```java
for(int i=0;i<daftar.length;i++){

    daftar[i].tampilInfo();

}
```

```java
do{

    ...

}while(pilih!=4);
```

---

## 12. Input Output Sederhana

Program menggunakan Scanner untuk menerima input dan System.out.println untuk menampilkan output.

```java
Scanner input = new Scanner(System.in);

System.out.print("Pilih : ");
pilih = input.nextInt();

System.out.println("Mobil berhasil disewa.");
```

---

## 13. Array

Program menggunakan array untuk menyimpan daftar mobil.

```java
Mobil[] daftar = new Mobil[3];
```

---

## 14. Error Handling

Program menggunakan try-catch agar tidak terjadi error ketika pengguna memasukkan input yang salah.

```java
try{

    pilih = input.nextInt();

}catch(Exception e){

    System.out.println("Input harus berupa angka.");
    input.nextLine();

}
```

---

# Usulan Nilai

| No | Materi | Nilai |
| :-: | ---------------- | :-: |
| 1 | Class | 5 |
| 2 | Object | 5 |
| 3 | Atribut | 5 |
| 4 | Constructor | 5 |
| 5 | Mutator | 5 |
| 6 | Accessor | 5 |
| 7 | Encapsulation | 5 |
| 8 | Inheritance | 5 |
| 9 | Polymorphism | 10 |
| 10 | Seleksi | 5 |
| 11 | Perulangan | 5 |
| 12 | IO Sederhana | 10 |
| 13 | Array | 15 |
| 14 | Error Handling | 15 |
| | **TOTAL** | **100** |

---

# Pembuat

**Nama :** Fajar Budiman

**NPM :** 2210010475

**Kelas :** 4N Reguler Banjarmasin

**Mata Kuliah :** Pemrograman Berbasis Objek 1

**Program Studi :** Teknik Informatika

**Universitas Islam Kalimantan Muhammad Arsyad Al Banjari Banjarmasin**