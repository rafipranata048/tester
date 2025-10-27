package com.model;

import java.util.ArrayList;
import java.util.List;

public class nota {
    private String namaPelanggan;
    private List<Pesanan> daftarPesanan = new ArrayList<>();

    public nota(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }

    public void tambahPesanan(Pesanan pesanan) {
        daftarPesanan.add(pesanan);
    }

    public double hitungTotal() {
        double total = 0;
            for (Pesanan p : daftarPesanan) {
                total += p.hitungSubtotal();
            }

        if (total > 100000) {
            double diskon = total * 0.10; // 10% diskon
            total -= diskon;
            System.out.println(">> Diskon 10% diterapkan (Rp" + diskon + ")");
         }
        return total;

    }

    public void tampilkanNota() {
        System.out.println("\n===== NOTA PEMESANAN MAKANAN =====");
        System.out.println("Nama Pelanggan : " + namaPelanggan);
        System.out.println("----------------------------------");
        for (Pesanan p : daftarPesanan) {
            System.out.println(p);
        }
        System.out.println("----------------------------------");
        System.out.println("Total Pembayaran : Rp" + hitungTotal());
        System.out.println("Terima kasih telah memesan!");
    }
}
