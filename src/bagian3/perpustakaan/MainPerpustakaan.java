package bagian3.perpustakaan;

public class MainPerpustakaan {

    public static void main(String[] args) {

        Perpustakaan perpus = new Perpustakaan();

        perpus.tambahBuku(new Buku("Laskar Pelangi", "Andrea Hirata", 2005));
        perpus.tambahBuku(new Buku("Bumi Manusia", "Pramoedya", 1980));
        perpus.tambahBuku(new Buku("Negeri 5 Menara", "Ahmad Fuadi", 2009));

        perpus.tampilkanKoleksi();

        perpus.pinjamBuku("Bumi Manusia");
        perpus.kembalikanBuku("Bumi Manusia");

        System.out.println("\nCari Penulis:");
        perpus.cariPenulis("Andrea Hirata");

        System.out.println("\nJumlah tersedia : " + perpus.jumlahTersedia());
    }
}