public class kucing extends hewan { // deklarasi kelas kucing yang turunan dari hewan
    String warnaBulu; // atribut warnaBulu

    public kucing() { // konstruktor tanpa parameter
        super(); // memanggil konstruktor induk
        warnaBulu = "Tidak diketahui"; // inisialisasi warnaBulu
    }
    public kucing(String nama, String jenis, int umur, String warnaBulu) { // konstruktor dengan parameter
        super(nama, jenis, umur); // memanggil konstruktor induk dengan parameter
        this.warnaBulu = warnaBulu; // inisialisasi warnaBulu dengan parameter
    }
    public void infoHewan() { // method untuk menampilkan info hewan
        System.out.println("===== Informasi Kucing ====="); 
        System.out.println("Nama       : " + nama); 
        System.out.println("Jenis      : " + jenis); 
        System.out.println("Umur       : " + umur + " tahun"); 
        System.out.println("Warna Bulu : " + warnaBulu); 
    } 
} 
