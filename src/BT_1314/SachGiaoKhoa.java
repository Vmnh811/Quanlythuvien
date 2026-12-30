package BT_1314;

import java.util.Scanner;

public class SachGiaoKhoa extends SACH {
    private String tinhTrang; 

    public SachGiaoKhoa() {
    }

    
    public String getTinhTrang() {
		return tinhTrang;
	}


	public void setTinhTrang(String tinhTrang) {
		this.tinhTrang = tinhTrang;
	}


	public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan, String ngayNhap, double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach, nhaXuatBan, ngayNhap, donGia, soLuong);
        this.tinhTrang = tinhTrang;
    }

    @Override
    public void nhapThongTin() {
        super.nhapThongTin();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tình trạng (Mới/Cũ): ");
        tinhTrang = sc.nextLine();
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("Mới")) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.printf(" | Tình trạng: %s | Thành tiền: %.2f\n", tinhTrang, tinhThanhTien());
    }
}
