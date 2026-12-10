package btt10_12;

import java.util.Scanner;

public abstract class Sach implements IThanhtien {
    protected String masach;
    protected double dongia;
    protected int soluong;
    protected String nhaxuatban;

    public Sach() {
    }

    public String getMaSach() {
        return masach;
    }

    public Sach(String masach, double dongia, int soluong, String nhaxuatban) {
        this.masach = masach;
        this.dongia = dongia;
        this.soluong = soluong;
        this.nhaxuatban = nhaxuatban;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhập mã sách: ");
        masach = sc.nextLine();
        System.out.print("Nhập đơn giá: ");
        dongia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhập số lượng: ");
        soluong = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập nhà xuất bản: ");
        nhaxuatban = sc.nextLine();
    }

    public void xuat() {
        System.out.print("Mã: " + masach + " | Đơn giá: " + dongia + " | SL: " + soluong + " | NXB: " + nhaxuatban);
    }
}
