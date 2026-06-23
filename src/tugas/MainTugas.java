package tugas;

// Nama : Khairul Tamami
// NPM  : 2410010130

public class MainTugas {

    public static void main(String[] args) {

        String[] mataKuliah = {
            "Pemrograman Java",
            "Basis Data",
            "Kecerdasan Buatan"
        };

        System.out.println("Daftar Mata Kuliah:");

        for (String mk : mataKuliah) {
            System.out.println("- " + mk);
        }

        KelasKuliah kelas = new KelasKuliah();

        kelas.tambahMahasiswa(new Mahasiswa("Andi", "2310010131", 85));
        kelas.tambahMahasiswa(new Mahasiswa("Budi", "2310010132", 70));
        kelas.tambahMahasiswa(new Mahasiswa("Citra", "2310010133", 55));
        kelas.tambahMahasiswa(new Mahasiswa("Dina", "2310010134", 90));
        kelas.tambahMahasiswa(new Mahasiswa("Eko", "2310010135", 60));

        System.out.println("\nData Mahasiswa:");
        kelas.tampilkanSemua();

        System.out.println("\nRata-rata : " + kelas.hitungRataRata());
        System.out.println("Jumlah Lulus : " + kelas.jumlahLulus());

        kelas.tambahMahasiswa(
            new Mahasiswa("Fajar", "2310010136", 88)
        );

        System.out.println(
            "\nJumlah Mahasiswa Terbaru : "
            + kelas.jumlahMahasiswa()
        );
    }
}