package com.main;

import com.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.*;

public class AplikasiNota {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Daftar menu makanan & minuman
        List<Menu> daftarMenu = new ArrayList<>();
        daftarMenu.add(new Menu("Nasi Goreng", 25000));
        daftarMenu.add(new Menu("Mie Ayam", 20000));
        daftarMenu.add(new Menu("Ayam Bakar", 30000));
        daftarMenu.add(new Menu("Es Teh", 5000));
        daftarMenu.add(new Menu("Jus Jeruk", 8000));
        daftarMenu.add(new Menu("Sate Ayam", 35000));
        daftarMenu.add(new Menu("Kopi Hitam", 10000));

        System.out.print("Masukkan nama pelanggan: ");
        String nama = input.nextLine();
        nota nota = new nota(nama);

        boolean lanjut = true;
        while (lanjut) {
            System.out.println("\n=== MENU MAKANAN & MINUMAN ===");
            for (int i = 0; i < daftarMenu.size(); i++) {
                System.out.println((i + 1) + ". " + daftarMenu.get(i));
            }

            System.out.print("Pilih menu (nomor): ");
            int pilihan = input.nextInt();
            System.out.print("Masukkan jumlah: ");
            int jumlah = input.nextInt();

            Menu menuDipilih = daftarMenu.get(pilihan - 1);
            nota.tambahPesanan(new Pesanan(menuDipilih, jumlah));

            System.out.print("Tambah pesanan lagi? (y/n): ");
            String jawaban = input.next();
            lanjut = jawaban.equalsIgnoreCase("y");
        }

        nota.tampilkanNota();
        input.close();
    }
}
