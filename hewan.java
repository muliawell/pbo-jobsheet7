public class hewan { // deklarasi kelas hewan
    String nama; // atribut nama
    String jenis; // atribut jenis
    int umur; // atribut umur

    public hewan () { // konstruktor tanpa parameter
        nama = "Tidak diketahui"; // inisialisasi nama
        jenis = "Tidak diketahui"; // inisialisasi jenis
        umur = 0; // inisialisasi umur
    }

    public hewan (String nama, String jenis, int umur) { // konstruktor dengan parameter
        this.nama = nama;
        this.jenis = jenis;
        this.umur = umur; 
    }
    public void infoHewan() { // method untuk menampilkan info hewan
        System.out.println("===== Informasi Hewan ====="); 
        System.out.println("Nama: " + nama); 
        System.out.println("Jenis: " + jenis); 
        System.out.println("Umur: " + umur + " tahun");
    }
}
