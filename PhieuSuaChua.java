import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class PhieuSuaChua {
	private String maPhieu;
	private LocalDate ngaySua;
	private LocalDate ngayTra;
	private String noiDungSuaChua;
	private int soGioCong;
	private PhuongTien xeSuaChua;
	private double tongChiPhi;
	
	public PhieuSuaChua() {}

	public PhieuSuaChua(String maPhieu, LocalDate ngaySua, LocalDate ngayTra, String noiDungSuaChua, int soGioCong, PhuongTien xeSuaChua, double tongChiPhi) {
		this.maPhieu = maPhieu;
		this.ngaySua = ngaySua;
		this.ngayTra = ngayTra;
		this.noiDungSuaChua = noiDungSuaChua;
		this.soGioCong = soGioCong;
		this.xeSuaChua = xeSuaChua;
		this.tongChiPhi = tongChiPhi;
	}
	
	public void nhap(Scanner sc, PhuongTien xeNao) {
		this.xeSuaChua = xeNao;
		// Nhập mã phiếu
		System.out.println("Nhap ma phieu: ");
		this.maPhieu=sc.nextLine();
		// Nhập ngày sửa
		while(true) { 
	        try {
	            System.out.print("Nhap ngay sua chua (dd/MM/yyyy): ");
	            String ngayStr = sc.nextLine();
	            DateTimeFormatter d = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	            
	            LocalDate ngayNhap = LocalDate.parse(ngayStr, d);
	            
	            if (ngayNhap.isAfter(LocalDate.now())) {
	                System.out.println("Loi: Ngay sua chua khong the o tuong lai! Vui long nhap lai.");
	            } else {
	                this.ngaySua = ngayNhap;
	                break; 
	            }
	            
	        } catch (DateTimeParseException e) { // Bắt lỗi nếu gõ "abcd" hoặc "30/02/2025"
	            System.out.println("Loi: Dinh dang ngay khong hop le (dd/MM/yyyy). Vui long nhap lai!");
	        }
	    }
        
		// Nhập ngày trả
		while (true) {
            try {
                System.out.print("Nhap ngay tra xe (dd/MM/yyyy): ");
                String s = sc.nextLine();
                DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate date = LocalDate.parse(s, f);

                // Kiểm tra logic: Ngày trả phải SAU hoặc BẰNG ngày sửa
                if (date.isBefore(this.ngaySua)) {
                    System.out.println("Lỗi: Ngày trả phải SAU ngày sửa!");
                } else {
                    this.ngayTra = date; // Đúng rồi thì gán
                    break; // Thoát vòng lặp
                }
            } catch (Exception e) {
                System.out.println("Lỗi: Nhập sai định dạng ngày!");
            }
        }

		// Nhập nội dung sửa chữa
        System.out.print("Nhap noi dung sua chua: ");
        this.noiDungSuaChua = sc.nextLine();
		
        // Nhập số giờ công (có kiểm tra lỗi > 0)
        while (this.soGioCong <= 0) {
            try {
                System.out.print("Nhap So Gio Cong Tho Sua Chua (phai > 0): ");
                int gio = Integer.parseInt(sc.nextLine());
                if (gio > 0) {
                    this.soGioCong = gio;
                } else {
                    System.out.println("Loi: So gio phai la so duong!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so!");
            }
        }
	}
	
	
	public void tinhTongChiPhi() {
        System.out.println("\n--- Dang tinh chi phi cho Phieu " + this.maPhieu + " ---");
        
        // 1. Tính số ngày sửa chữa
        long soNgaySua = ChronoUnit.DAYS.between(this.ngaySua, this.ngayTra);
        
        // Logic: Nếu sửa và trả trong cùng 1 ngày (soNgay = 0) thì tính là 1 ngày công
        if (soNgaySua == 0) {
            soNgaySua = 1;
        }
        
        System.out.println("Thoi gian sua chua: " + soNgaySua + " ngay.");

        double chiPhiPhuTung = this.xeSuaChua.tinhChiPhiPhuTung();
        
        final double DON_GIA_NGAY_CONG = 200000; 
        double chiPhiNhanCong = soNgaySua * DON_GIA_NGAY_CONG;
        
        System.out.println("Chi phi phu tung: " + chiPhiPhuTung + " VNĐ");
        System.out.println("Chi phi nhan cong (" + soNgaySua + " ngay): " + chiPhiNhanCong + " VNĐ");

        if (this.xeSuaChua.kiemTraBaoHanh()) {
            System.out.println("=> Xe con bao hanh! (Giam 50% phi phu tung)");
            this.tongChiPhi = (chiPhiPhuTung * 0.5) + chiPhiNhanCong;
        } else {
            System.out.println("=> Xe da het bao hanh. Tinh 100% chi phi.");
            this.tongChiPhi = chiPhiPhuTung + chiPhiNhanCong;
        }
        
        System.out.printf("==> TONG CHI PHI PHIEU: %,.0f VNĐ\n", this.tongChiPhi);
    }

    public void xuat() {
        DateTimeFormatter d = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("\n--- PHIEU SUA CHUA: " + this.maPhieu + " ---");
        System.out.println("Ngay sua: " + this.ngaySua.format(d));
        System.out.println("Ngay tra: " + this.ngayTra.format(d));
        System.out.println("Noi dung: " + this.noiDungSuaChua);
        System.out.println("Thong tin xe duoc sua:");
        this.xeSuaChua.xuat(); 
        System.out.printf("--> Tong chi phi: %,.0f VNĐ\n", this.tongChiPhi);
    }

	public double getTongChiPhi() {
		return tongChiPhi;
	}
    
}
