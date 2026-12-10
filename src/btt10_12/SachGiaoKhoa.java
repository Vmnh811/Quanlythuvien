package btt10_12;

import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhtrang;

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String masach, double dongia, int soluong, String nhaxuatban, String tinhtrang) {
        super(masach, dongia, soluong, nhaxuatban);
        this.tinhtrang = tinhtrang;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhập tình trạng (moi / cu): ");
        tinhtrang = sc.nextLine();
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println(" | Tình trạng: " + tinhtrang + " | Thành tiền: " + tinhThanhTien());
    }

    @Override
    public double tinhThanhTien() {
        if (tinhtrang.equals("moi")) {
            return soluong * dongia;
        } else {
            return soluong * dongia * 0.5;
        }
    }
}
