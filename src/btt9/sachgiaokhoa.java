package btt9;
import java.util.Scanner;

public class sachgiaokhoa extends sach {
    public String tinhtrang;
    public sachgiaokhoa() {
        super();
    }
    public sachgiaokhoa(String masach, double dongia, int soluong, String nhaxuatban, String tinhtrang) {
        super(masach, dongia, soluong, nhaxuatban);
        this.tinhtrang = tinhtrang;
    }
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhập tình trạng (moi / cu): ");
        tinhtrang = sc.nextLine();
    }
    public void xuat() {
        super.xuat();
        System.out.println(" | Tình trạng: " + tinhtrang + " | Thành tiền: " + tinhThanhTien());
    }
    public double tinhThanhTien() {
        if (tinhtrang.equalsIgnoreCase("moi")) {
            return soluong * dongia;
        } else {
            return soluong * dongia * 0.5;
        }
    }
}
