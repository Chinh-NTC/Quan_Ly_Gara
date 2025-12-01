import java.util.Scanner;
import java.time.LocalDate;

public class XeMay extends PhuongTien{
	private int dungTichXiLanh;
	
	public XeMay() {
		super();
	}

	public XeMay(String bienSo, String hangXe, String chuSoHuu, LocalDate ngaySanXuat, int dungTichXiLanh) {
		super(bienSo, hangXe, chuSoHuu, ngaySanXuat);
		this.dungTichXiLanh=dungTichXiLanh;
	}

	public int getDungTichXiLanh() {
		return dungTichXiLanh;
	}

	public void setDungTichXiLanh(int dungTichXiLanh) {
		if(dungTichXiLanh>0)
			this.dungTichXiLanh = dungTichXiLanh;
	}

	public void nhap(Scanner sc) {
		super.nhap(sc);
		while(true) {
	        try {
	            System.out.print("Nhap dung tich xi lanh (phai > 0): ");
	            int dungTich = Integer.parseInt(sc.nextLine());
	            
	            if (dungTich > 0) {
	                this.dungTichXiLanh = dungTich;
	                break; 
	            } else {
	                System.out.println("Loi: Dung tich phai la so duong! Vui long nhap lai.");
	            }
	        } catch (NumberFormatException e) { // Bắt lỗi nếu gõ "abcd"
	            System.out.println("Loi: Vui long nhap mot con so!");
	        }
	    }
	}
	
	public void xuat() {
        System.out.println("--- XE MAY ---");
        super.xuat();
        System.out.println("Dung tich xi lanh: " + dungTichXiLanh);
    }
	
	@Override
	public double tinhChiPhiPhuTung() {
        if(this.dungTichXiLanh > 150) {
            return 500000;
        } else {
            return 300000;
        }
    }
}
	
