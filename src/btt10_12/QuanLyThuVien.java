package btt10_12;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyThuVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhsach = new ArrayList<>();
        int tiepTuc;

        System.out.println("=== NHẬP SÁCH VÀO THƯ VIỆN ===");
        do {
            System.out.print("Chọn loại sách muốn nhập (1 - Sách giáo khoa / 2 - Sách tham khảo): ");
            int loai = Integer.parseInt(sc.nextLine());

            Sach s;
            if (loai == 1) {
                s = new SachGiaoKhoa();
            } else {
                s = new SachThamKhao();
            }

            s.nhap(sc);
            danhsach.add(s);

            System.out.print("Bạn có muốn nhập thêm sách nữa không? (1: Có / 0: Không): ");
            tiepTuc = Integer.parseInt(sc.nextLine());
        } while (tiepTuc == 1);

        System.out.println("\n=== DANH SÁCH SÁCH TRONG THƯ VIỆN ===");
        double tongTienThuVien = 0;

        for (int i = 0; i < danhsach.size(); i++) {
            Sach s = danhsach.get(i);
            s.xuat();
            tongTienThuVien += s.tinhThanhTien();
        }

        System.out.println("\n=> TỔNG TIỀN TẤT CẢ CÁC CUỐN SÁCH TRONG THƯ VIỆN: " + tongTienThuVien);
        sc.close();
    }
}
