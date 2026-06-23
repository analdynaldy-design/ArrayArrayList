package bagian2.arraylist;

import java.util.ArrayList;

public class LatihanArrayListMandiri {
    public static void main(String[] args) {

        ArrayList<String> belanja = new ArrayList<>();

        belanja.add("Beras");
        belanja.add("Gula");
        belanja.add("Minyak");
        belanja.add("Telur");

        belanja.remove(1);

        System.out.println("Daftar Belanja:");
        System.out.println(belanja);
        System.out.println("Jumlah akhir : " + belanja.size());

        ArrayList<Integer> angka = new ArrayList<>();

        angka.add(70);
        angka.add(95);
        angka.add(60);
        angka.add(88);
        angka.add(75);

        int max = angka.get(0);

        for (int n : angka) {
            if (n > max) {
                max = n;
            }
        }

        System.out.println("\nNilai terbesar : " + max);

        ArrayList<String> nama = new ArrayList<>();

        nama.add("Andi");
        nama.add("Budi");
        nama.add("Ayu");
        nama.add("Citra");
        nama.add("Adit");
        nama.add("Doni");

        System.out.println("\nNama diawali A:");

        for (String n : nama) {
            if (n.startsWith("A")) {
                System.out.println(n);
            }
        }
    }
}