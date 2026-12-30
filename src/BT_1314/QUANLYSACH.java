package BT_1314;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

public class QUANLYSACH {
	private ArrayList<SACH> list = new ArrayList<>();

	// 1. Thêm vào danh sách
	public void themSach(SACH s) {
		list.add(s);
	}

	// 2. Hiển thị danh sách
	public void hienThiDanhSach() {
		if (list.isEmpty()) {
			System.out.println("Danh sách sách đang trống!");
			return;
		}
		System.out.println("\n--- DANH SÁCH SÁCH TRONG THƯ VIỆN ---");
		for (SACH s : list) {
			s.hienThiThongTin();
		}
	}

	// 3. Tìm kiếm sách theo mã sách
	public SACH timKiemTheoMa(String ma) {
		for (SACH s : list) {
			if (s.maSach.equalsIgnoreCase(ma)) {
				return s;
			}
		}
		return null;
	}

	// 4. Xóa sách theo mã sách
	public boolean xoaTheoMa(String ma) {
		SACH s = timKiemTheoMa(ma);
		if (s != null) {
			list.remove(s);
			return true;
		}
		return false;
	}

	// 5. Cập nhật thông tin sách theo mã sách
	public boolean capNhatTheoMa(String ma) {
		SACH s = timKiemTheoMa(ma);
		if (s != null) {
			System.out.println("Nhập thông tin mới cho sách có mã " + ma + ":");
			s.nhapThongTin();
			return true;
		}
		return false;
	}

	// 6. Tính tổng thành tiền của tất cả sách
	public double tinhTongThanhTien() {
		double tong = 0;
		for (SACH s : list) {
			tong += s.tinhThanhTien();
		}
		return tong;
	}

	// 7. Thống kê số lượng từng loại sách
	public void thongKeSoLuong() {
		int demSGK = 0;
		int demSTK = 0;
		for (SACH s : list) {
			if (s instanceof SachGiaoKhoa) {
				demSGK += s.soLuong;
			} else if (s instanceof SachThamKhao) {
				demSTK += s.soLuong;
			}
		}
		System.out.println("Tổng số lượng Sách Giáo Khoa: " + demSGK);
		System.out.println("Tổng số lượng Sách Tham Khảo: " + demSTK);
	}

	// 8. Ghi danh sách sách ra file SACH.txt
	public void ghiFile(String tenFile) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
			for (SACH s : list) {
				if (s instanceof SachGiaoKhoa) {
					SachGiaoKhoa sgk = (SachGiaoKhoa) s;
					bw.write("SGK;" + sgk.maSach + ";" + sgk.tenSach + ";"
							+ sgk.nhaXuatBan + ";" + sgk.ngayNhap + ";"
							+ sgk.donGia + ";" + sgk.soLuong + ";" + sgk.getTinhTrang());
				} else if (s instanceof SachThamKhao) {
					SachThamKhao stk = (SachThamKhao) s;
					bw.write("STK;" + stk.maSach + ";" + stk.tenSach + ";"
							+ stk.nhaXuatBan + ";" + stk.ngayNhap + ";"
							+ stk.donGia + ";" + stk.soLuong + ";" + stk.getThue());
				}
				bw.newLine();
			}
			System.out.println("Ghi dữ liệu vào file " + tenFile + " thành công!");
		} catch (Exception e) {
			System.out.println("Lỗi ghi file: " + e.getMessage());
		}
	}

	// 9. Đọc danh sách sách từ file SACH.txt
	public void docFile(String tenFile) {
		File f = new File(tenFile);
		if (!f.exists()) {
			System.out.println("File " + tenFile + " chưa tồn tại!");
			return;
		}
		list.clear();
		try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
			String line;
			while ((line = br.readLine()) != null) {
				String[] parts = line.split(";");
				if (parts.length == 8) {
					String loai = parts[0];
					String ma = parts[1];
					String ten = parts[2];
					String nxb = parts[3];
					String ngay = parts[4];
					double gia = Double.parseDouble(parts[5]);
					int sl = Integer.parseInt(parts[6]);

					if (loai.equals("SGK")) {
						String tinhTrang = parts[7];
						list.add(new SachGiaoKhoa(ma, ten, nxb, ngay, gia, sl, tinhTrang));
					} else if (loai.equals("STK")) {
						double thue = Double.parseDouble(parts[7]);
						list.add(new SachThamKhao(ma, ten, nxb, ngay, gia, sl, thue));
					}
				}
			}
			System.out.println("Đọc dữ liệu từ file " + tenFile + " thành công!");
		} catch (Exception e) {
			System.out.println("Lỗi đọc file: " + e.getMessage());
		}
	}
}
