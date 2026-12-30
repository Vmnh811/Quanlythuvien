package BT_1314;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		QUANLYSACH ql = new QUANLYSACH();
		String tenFile = "SACH.txt";
		int chon = 0;

		do {
			System.out.println("\n========= QUẢN LÝ SÁCH THƯ VIỆN =========");
			System.out.println("1. Thêm Sách Giáo Khoa");
			System.out.println("2. Thêm Sách Tham Khảo");
			System.out.println("3. Hiển thị danh sách sách");
			System.out.println("4. Tìm kiếm sách theo mã");
			System.out.println("5. Xóa sách theo mã");
			System.out.println("6. Cập nhật thông tin sách theo mã");
			System.out.println("7. Tính tổng thành tiền tất cả sách");
			System.out.println("8. Thống kê số lượng theo từng loại sách");
			System.out.println("9. Ghi danh sách ra file (" + tenFile + ")");
			System.out.println("10. Đọc danh sách từ file (" + tenFile + ")");
			System.out.println("0. Thoát chương trình");
			System.out.print("=> Mời bạn chọn chức năng: ");

			try {
				chon = Integer.parseInt(sc.nextLine());
			} catch (NumberFormatException e) {
				chon = -1;
			}

			switch (chon) {
				case 1:
					SachGiaoKhoa sgk = new SachGiaoKhoa();
					sgk.nhapThongTin();
					ql.themSach(sgk);
					System.out.println("-> Đã thêm Sách Giáo Khoa!");
					break;

				case 2:
					SachThamKhao stk = new SachThamKhao();
					stk.nhapThongTin();
					ql.themSach(stk);
					System.out.println("-> Đã thêm Sách Tham Khảo!");
					break;

				case 3:
					ql.hienThiDanhSach();
					break;

				case 4:
					System.out.print("Nhập mã sách cần tìm: ");
					String maTim = sc.nextLine();
					SACH kq = ql.timKiemTheoMa(maTim);
					if (kq != null) {
						System.out.println("Tìm thấy sách:");
						kq.hienThiThongTin();
					} else {
						System.out.println("Không tìm thấy sách có mã: " + maTim);
					}
					break;

				case 5:
					System.out.print("Nhập mã sách cần xóa: ");
					String maXoa = sc.nextLine();
					if (ql.xoaTheoMa(maXoa)) {
						System.out.println("-> Xóa thành công!");
					} else {
						System.out.println("Không tìm thấy mã sách để xóa.");
					}
					break;

				case 6:
					System.out.print("Nhập mã sách cần cập nhật: ");
					String maSua = sc.nextLine();
					if (ql.capNhatTheoMa(maSua)) {
						System.out.println("-> Cập nhật thành công!");
					} else {
						System.out.println("Không tìm thấy mã sách để cập nhật.");
					}
					break;

				case 7:
					System.out.printf("Tổng thành tiền của tất cả sách: %.2f VNĐ\n", ql.tinhTongThanhTien());
					break;

				case 8:
					ql.thongKeSoLuong();
					break;

				case 9:
					ql.ghiFile(tenFile);
					break;

				case 10:
					ql.docFile(tenFile);
					break;

				case 0:
					System.out.println("Đã thoát chương trình!");
					break;

				default:
					System.out.println("Lựa chọn không hợp lệ, vui lòng nhập từ 0 đến 10!");
			}
		} while (chon != 0);

		sc.close();
	}
}
