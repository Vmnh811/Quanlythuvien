package btt10_12;

import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String masach, double dongia, int soluong, String nhaxuatban, double thue) {
        super(masach, dongia, soluong, nhaxuatban);
        this.thue = thue;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhập tiền thuế: ");
        thue = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println(" | Thuế: " + thue + " | Thành tiền: " + tinhThanhTien());
    }

    @Override
    public double tinhThanhTien() {
        return soluong * dongia + thue;
    }
}
