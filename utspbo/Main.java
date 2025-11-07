// Class Kendaraan
class Kendaraan {
    String platNomor;
    String jenis;
    
    // Constructor
    Kendaraan(String platNomor, String jenis) {
        this.platNomor = platNomor;
        this.jenis = jenis;
    }
    
    // Method untuk menampilkan info kendaraan
    void tampilkanInfo() {
        System.out.println("Plat Nomor: " + platNomor);
        System.out.println("Jenis: " + jenis);
    }
}

// Class Parkiran
class Parkiran {
    String namaLokasi;
    int kapasitas;
    int terisi;
    
    // Constructor
    Parkiran(String namaLokasi, int kapasitas) {
        this.namaLokasi = namaLokasi;
        this.kapasitas = kapasitas;
        this.terisi = 0;
    }
    
    // Method untuk parkir kendaraan
    void parkirKendaraan(Kendaraan kendaraan) {
        if (terisi < kapasitas) {
            terisi++;
            System.out.println("\n=== KENDARAAN MASUK ===");
            kendaraan.tampilkanInfo();
            System.out.println("Berhasil parkir di " + namaLokasi);
            System.out.println("Slot terisi: " + terisi + "/" + kapasitas);
        } else {
            System.out.println("\nMaaf, parkiran penuh!");
        }
    }
    
    // Method untuk kendaraan keluar
    void keluarKendaraan() {
        if (terisi > 0) {
            terisi--;
            System.out.println("\n=== KENDARAAN KELUAR ===");
            System.out.println("Kendaraan keluar dari " + namaLokasi);
            System.out.println("Slot terisi: " + terisi + "/" + kapasitas);
        } else {
            System.out.println("\nTidak ada kendaraan di parkiran");
        }
    }
    
    // Method untuk cek status parkiran
    void cekStatus() {
        System.out.println("\n=== STATUS PARKIRAN ===");
        System.out.println("Lokasi: " + namaLokasi);
        System.out.println("Kapasitas: " + kapasitas);
        System.out.println("Terisi: " + terisi);
        System.out.println("Tersedia: " + (kapasitas - terisi));
    }
}

// Class Main untuk menjalankan program
public class Main {
    public static void main(String[] args) {
        // Membuat object parkiran
        Parkiran parkiranMall = new Parkiran("Mall Surabaya", 5);
        
        // Cek status awal
        parkiranMall.cekStatus();
        
        // Membuat object kendaraan dan parkir
        Kendaraan mobil1 = new Kendaraan("L 1234 AB", "Mobil");
        parkiranMall.parkirKendaraan(mobil1);
        
        Kendaraan motor1 = new Kendaraan("L 5678 CD", "Motor");
        parkiranMall.parkirKendaraan(motor1);
        
        Kendaraan mobil2 = new Kendaraan("L 9012 EF", "Mobil");
        parkiranMall.parkirKendaraan(mobil2);
        
        // Cek status setelah ada kendaraan masuk
        parkiranMall.cekStatus();
        
        // Kendaraan keluar
        parkiranMall.keluarKendaraan();
        parkiranMall.keluarKendaraan();
        
        // Cek status akhir
        parkiranMall.cekStatus();
    }
}