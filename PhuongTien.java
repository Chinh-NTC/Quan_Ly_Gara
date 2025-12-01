import java.util.Scanner;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public abstract class PhuongTien implements IBaoHanh{
	protected String bienSo;
	protected String hangXe;
	protected String chuSoHuu;
	protected LocalDate ngaySanXuat;
	
	public PhuongTien() {
		
	}

	public PhuongTien(String bienSo, String hangXe, String chuSoHuu, LocalDate ngaySanXuat) {
		this.bienSo = bienSo;
		this.hangXe = hangXe;
		this.chuSoHuu = chuSoHuu;
		this.ngaySanXuat=ngaySanXuat;
	}
	
	public String getBienSo() {
		return bienSo;
	}

	public void setBienSo(String bienSo) {
		this.bienSo = bienSo;
	}

	public String getHangXe() {
		return hangXe;
	}

	public void setHangXe(String hangXe) {
		this.hangXe = hangXe;
	}

	public String getChuSoHuu() {
		return chuSoHuu;
	}

	public void setChuSoHuu(String chuSoHuu) {
		this.chuSoHuu = chuSoHuu;
	}

	public void nhap(Scanner sc) {
		System.out.println("Nhap bien so xe: ");
		this.bienSo=sc.nextLine();
		System.out.println("Nhap hang xe: ");
		this.hangXe=sc.nextLine();
		System.out.println("Nhap chu so huu xe: ");
		this.chuSoHuu=sc.nextLine();
		while(true) { 
	        try {
	            System.out.print("Nhap ngay san xuat (dd/MM/yyyy): ");
	            String ngayStr = sc.nextLine();
	            DateTimeFormatter d = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	            
	            LocalDate ngayNhap = LocalDate.parse(ngayStr, d);
	            
	            if (ngayNhap.isAfter(LocalDate.now())) {
	                System.out.println("Loi: Ngay san xuat khong the o tuong lai! Vui long nhap lai.");
	            } else {
	                this.ngaySanXuat = ngayNhap;
	                break; 
	            }
	            
	        } catch (DateTimeParseException e) { // Bắt lỗi nếu gõ "abcd" hoặc "30/02/2025"
	            System.out.println("Loi: Dinh dang ngay khong hop le (dd/MM/yyyy). Vui long nhap lai!");
	        }
	    }
	}
	
	public void xuat() {
		System.out.println("Bien so xe: "+bienSo);
		System.out.println("Hang xe: "+hangXe);
		System.out.println("Chu so huu xe: "+chuSoHuu);
		DateTimeFormatter d = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		System.out.println("Ngay san xuat: "+ngaySanXuat.format(d));
	}
	
	@Override
	public boolean kiemTraBaoHanh() {
        // 1. Lấy ngày hết hạn = Ngày sản xuất + 3 năm (Chính sách chung)
        LocalDate ngayHetHan = this.ngaySanXuat.plusYears(3);
        // 2. Lấy ngày hôm nay
        LocalDate homNay = LocalDate.now();
        // 3. Trả về true nếu còn bảo hành
        return homNay.isBefore(ngayHetHan);
	}
	
	public abstract double tinhChiPhiPhuTung();
}
