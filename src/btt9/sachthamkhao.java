package btt9;

	import java.util.Scanner;
	public class sachthamkhao extends sach {
	    public double thue;
	    public sachthamkhao() {
	        super();
	    }
	    public sachthamkhao(String masach, double dongia, int soluong, String nhaxuatban, double thue) {
	        super(masach, dongia, soluong, nhaxuatban);
	        this.thue = thue;
	    }
	    public void nhap(Scanner sc) {
	        super.nhap(sc); 
	        System.out.print("Nhập tiền thuế: ");
	        thue = Double.parseDouble(sc.nextLine()); 
	    }
	    public void xuat() {
	        super.xuat(); 
	        System.out.println(" | Thuế: " + thue + " | Thành tiền: " + tinhThanhTien());
	    }
	    public double tinhThanhTien() {
	        return soluong * dongia + thue;
	    }
	}
