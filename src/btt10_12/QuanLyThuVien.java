package btt10_12;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyThuVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhsach = new ArrayList<>();
        int chon;

        do {
            System.out.println("\n========= MENU QUẢN LÝ THƯ VIỆN =========");
            System.out.println("1. Thêm sách mới");
            System.out.println("2. Xuất danh sách & Tính tổng tiền");
            System.out.println("3. Sửa thông tin sách theo mã");
            System.out.println("4. Xóa sách theo mã");
            System.out.println("0. Thoát chương trình");
            System.out.print("Chọn chức năng (0-4): ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1: // THÊM SÁCH
                    System.out.print("Chọn loại (1 - Sách giáo khoa / 2 - Sách tham khảo): ");
                    int loai = Integer.parseInt(sc.nextLine());
                    Sach s = (loai == 1) ? new SachGiaoKhoa() : new SachThamKhao();
                    s.nhap(sc);
                    danhsach.add(s);
                    System.out.println("=> Đã thêm sách thành công!");
                    break;

                case 2: // XUẤT & TÍNH TỔNG TIỀN
                    System.out.println("\n--- DANH SÁCH SÁCH ---");
                    double tongTien = 0;
                    for (int i = 0; i < danhsach.size(); i++) {
                        danhsach.get(i).xuat();
                        tongTien += danhsach.get(i).tinhThanhTien();
                    }
                    System.out.println("=> TỔNG TIỀN THƯ VIỆN: " + tongTien);
                    break;

                case 3: // SỬA SÁCH THEO MÃ
                    System.out.print("Nhập mã sách cần sửa: ");
                    String maSua = sc.nextLine();
                    boolean timThaySua = false;
                    
                    for (int i = 0; i < danhsach.size(); i++) {
                        if (danhsach.get(i).getMaSach().equals(maSua)) {
                            System.out.println("Nhập lại thông tin mới cho sách này:");
                            danhsach.get(i).nhap(sc); // Gọi lại hàm nhập để ghi đè thông tin mới
                            timThaySua = true;
                            System.out.println("=> Đã cập nhật thành công!");
                            break;
                        }
                    }
                    if (!timThaySua) {
                        System.out.println("=> Không tìm thấy mã sách này!");
                    }
                    break;

                case 4: // XÓA SÁCH THEO MÃ
                    System.out.print("Nhập mã sách cần xóa: ");
                    String maXoa = sc.nextLine();
                    boolean timThayXoa = false;
                    
                    for (int i = 0; i < danhsach.size(); i++) {
                        if (danhsach.get(i).getMaSach().equals(maXoa)) {
                            danhsach.remove(i); // Xóa phần tử tại vị trí i
                            timThayXoa = true;
                            System.out.println("=> Đã xóa sách thành công!");
                            break;
                        }
                    }
                    if (!timThayXoa) {
                        System.out.println("=> Không tìm thấy mã sách này!");
                    }
                    break;

                case 0:
                    System.out.println("Đã thoát chương trình!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
            }
        } while (chon != 0);

        sc.close();
    }
}
