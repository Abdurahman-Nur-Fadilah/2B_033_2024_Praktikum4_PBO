import java.util.ArrayList;
import java.util.List;

public class ManajemenKaryawan extends Karyawan {
    private String departemen;
    private List<Karyawan> daftarKaryawan;

    // Constructor: gunakan super
    public ManajemenKaryawan(String nama, int umur, String posisi, String departemen) {
        super(nama, umur, posisi);
        this.departemen = departemen;
        this.daftarKaryawan = new ArrayList<>();
    }

    // Jika ingin manager default (tanpa data awal)
    public ManajemenKaryawan() {
        super("Manager Utama", 40, "Manager");
        this.departemen = "Umum";
        this.daftarKaryawan = new ArrayList<>();
    }

    public void tambahKaryawan(Karyawan karyawan) {
        daftarKaryawan.add(karyawan);
    }

    public void tampilkanSemuaKaryawan() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Belum ada karyawan yang terdaftar di departemen " + departemen);
            return;
        }

        System.out.println("Daftar Karyawan di Departemen " + departemen + ":");
        for (Karyawan k : daftarKaryawan) {
            k.tampilkanInfo(); // polymorphism: bisa Karyawan atau subclass lain
        }
    }

    public void ubahJabatan(String nama, String jabatanBaru) {
        boolean ditemukan = false;
        for (Karyawan k : daftarKaryawan) {
            if (k.getNama().equalsIgnoreCase(nama)) {
                k.setPosisi(jabatanBaru);
                System.out.println("Jabatan " + nama + " telah diubah menjadi " + jabatanBaru);
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Karyawan dengan nama '" + nama + "' tidak ditemukan.");
        }
    }

    public void tampilkanKaryawanByJabatan(String jabatan) {
        boolean ditemukan = false;
        System.out.println("Karyawan dengan jabatan: " + jabatan);
        for (Karyawan k : daftarKaryawan) {
            if (k.getPosisi().equalsIgnoreCase(jabatan)) {
                k.tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            System.out.println("Tidak ada karyawan dengan jabatan tersebut.");
        }
    }

    // Override method tampilkanInfo dari Karyawan
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo(); // panggil versi induk
        System.out.println("Departemen    : " + departemen);
        System.out.println("Jumlah Bawahan: " + daftarKaryawan.size());
        System.out.println("=============================");
    }
}
