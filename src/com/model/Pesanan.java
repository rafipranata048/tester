package com.model;


public class Pesanan {
    private Menu menu;
    private int jumlah;

    public Pesanan(Menu menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
    }

    public Menu getMenu() {
        return menu;
    }

    public int getJumlah() {

        return jumlah;
    }

    public double hitungSubtotal() {
        return menu.getHarga() * jumlah;
    }

    @Override
    public String toString() {
        return menu.getNama() + " x" + jumlah + " = Rp" + hitungSubtotal();
    }
}
