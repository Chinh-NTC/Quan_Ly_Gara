import java.util.Scanner;
import java.time.LocalDate;

public class Oto extends PhuongTien{
	private int soChoNgoi;
	private String loaiDongCo;
	
	public Oto() {
		super();
	}

	public Oto(String bienSo, String hangXe, String chuSoHuu, LocalDate ngaySanXuat,int soChoNgoi, String loaiDongCo) {
		super(bienSo, hangXe, chuSoHuu,ngaySanXuat);
		this.soChoNgoi=soChoNgoi;
		this.loaiDongCo=loaiDongCo;
	}

	public int getSoChoNgoi() {
		return soChoNgoi;
	}

	public void setSoChoNgoi(int soChoNgoi) {
		if(soChoNgoi>0)
			this.soChoNgoi = soChoNgoi;
	}

	public String getLoaiDongCo() {
		return loaiDongCo;
	}

	public void setLoaiDongCo(String loaiDongCo) {
		this.loaiDongCo = loaiDongCo;
	}

	public void nhap(Scanner sc) {
		super.nhap(sc);
		while(true) {
	        try {
	            System.out.print("Nhap so cho ngoi (phai > 0): ");
	            int soNgoi = Integer.parseInt(sc.nextLine());
	            
	            if (soNgoi > 0) {
	                this.soChoNgoi = soNgoi;
	                break; 
	            } else {
	                System.out.println("Loi: So cho ngoi phai la so duong! Vui long nhap lai.");
	            }
	        } catch (NumberFormatException e) { // Bắt lỗi nếu gõ "abcd"
	            System.out.println("Loi: Vui long nhap mot con so!");
	        }
	    }
		int ch;
		System.out.println("Chon loai dong co xe oto: ");
		do {
			System.out.println("1. Xang");
			System.out.println("2. Dau");
			System.out.println("3. Dien");
			System.out.println("Nhap lua chon: ");
			ch=Integer.parseInt(sc.nextLine());
			switch(ch) {
				case 1: 
					this.loaiDongCo="Xang";
					break;
				case 2:
					this.loaiDongCo="Dau";
					break;
				case 3:
					this.loaiDongCo="Dien";
					break;
				default:
					System.out.println("Lua chon khong hop le chi co the chon 1,2,3.\n==>Vui long chon lai!!!");
			}
		}while(ch!=1&&ch!=2&&ch!=3);
	}
	
	public void xuat() {
        System.out.println("--- XE OTO ---");
        super.xuat();
        System.out.println("So cho ngoi: " + soChoNgoi);
        System.out.println("Loai dong co: " + loaiDongCo);
    }
	
	@Override
	public double tinhChiPhiPhuTung() {
        // Logic: Máy dầu đắt hơn máy xăng/điện
        if (this.loaiDongCo.equalsIgnoreCase("Dau")) {
            return 1500000; 
        } else {
            return 1000000; 
        }
    }
}
