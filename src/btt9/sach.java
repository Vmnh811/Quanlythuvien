package btt9;
import java.util.ArrayList;
import java.util.Scanner;

public class sach {
    protected String masach;
    protected double dongia;
    protected int soluong;
    protected String nhaxuatban;

    public sach() {
    }

    public sach(String masach, double dongia, int soluong, String nhaxuatban) {
        this.masach = masach;
        this.dongia = dongia;
        this.soluong = soluong;
        this.nhaxuatban = nhaxuatban;
    }
    public double getdongia() {
        return dongia;
    }
    public String getnhaxuatban() {
        return nhaxuatban;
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
    public double tinhThanhTien() {
        return 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<sachgiaokhoa> dsSGK = new ArrayList<>();
        ArrayList<sachthamkhao> dsSTK = new ArrayList<>();
        int tiepTuc;
        System.out.println(" Sách Giáo Khoa");
        do {
            sachgiaokhoa sgk = new sachgiaokhoa();
            sgk.nhap(sc);
            dsSGK.add(sgk);

            System.out.print("Nhập tiếp sách giáo khoa? (1: Có / 0: Không): ");
            tiepTuc = Integer.parseInt(sc.nextLine());
        } while (tiepTuc == 1);

        System.out.println(" Sách tham khảo");
        do {
            sachthamkhao stk = new sachthamkhao();
            stk.nhap(sc);
            dsSTK.add(stk);

            System.out.print("Nhập tiếp Sách tham khảo? (1: Có / 0: Không): ");
            tiepTuc = Integer.parseInt(sc.nextLine());
        } while (tiepTuc == 1);

        System.out.println(" Danh sách sách giáo khoa");
        for (int i = 0; i < dsSGK.size(); i++) {
            dsSGK.get(i).xuat();
        }

        System.out.println(" Danh sách sách tham khảo");
        for (int i = 0; i < dsSTK.size(); i++) {
            dsSTK.get(i).xuat();
        }
        double tongTienSGK = 0;
        for (int i = 0; i < dsSGK.size(); i++) {
            tongTienSGK += dsSGK.get(i).tinhThanhTien();
        }
        double tongTienSTK = 0;
        for (int i = 0; i < dsSTK.size(); i++) {
            tongTienSTK += dsSTK.get(i).tinhThanhTien();
        }
        System.out.println("\nTổng thành tiền sách giáo khoa: " + tongTienSGK);
        System.out.println("Tổng thành tiền sách tham khảo: " + tongTienSTK);

        double tongDonGiaSTK = 0;
        for (int i = 0; i < dsSTK.size(); i++) {
            tongDonGiaSTK += dsSTK.get(i).getdongia();
        }
        if (dsSTK.size() > 0) {
            double trungBinh = tongDonGiaSTK / dsSTK.size();
            System.out.println("Trung bình cộng đơn giá sách tham khảo: " + trungBinh);
        } else {
            System.out.println("Không có sách tham khảo để tính trung bình.");
        }

        System.out.print("Nhập tên nhà xuất bản X cần tìm: ");
        String x = sc.nextLine();

        System.out.println("Sách của nhà xuất bản  " + x + " ===");
        int dem = 0;
        for (int i = 0; i < dsSGK.size(); i++) {
            sachgiaokhoa sgk = dsSGK.get(i);
            if (sgk.getnhaxuatban().equals(x)) {
                sgk.xuat();
                dem++;
            }
        }

        if (dem == 0) {
            System.out.println("Không có sách giáo khoa nào của nhà xuất bản này.");
        }
        sc.close();
    }
}
