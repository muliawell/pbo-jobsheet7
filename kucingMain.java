public class kucingMain { // Deklarasi kelas utama
    public static void main(String[] args) { // Method utama

        // Membuat objek dari child class menggunakan constructor tanpa parameter
        kucing kucing1 = new kucing(); // Membuat objek kucing1
        kucing1.infoHewan(); // Memanggil method infoHewan pada kucing1

        System.out.println(); // Mencetak baris kosong

        // Membuat objek dari child class menggunakan constructor berparameter
        kucing kucing2 = new kucing("Milo", "Persia", 2, "Putih"); // Membuat objek kucing2 dengan parameter
        kucing2.infoHewan(); // Memanggil method infoHewan pada kucing1 (seharusnya kucing2 jika ingin menampilkan info kucing2)

        System.out.println(); // Mencetak baris kosong

    } 
} 