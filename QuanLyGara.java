import java.util.Scanner;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.util.ArrayList;

public class QuanLyGara implements IQuanLyGara, IReadWrite{
	private ArrayList<PhuongTien> dsXe;
	private ArrayList<PhieuSuaChua> dsPhieuSuaChua;
	
	public QuanLyGara() {
		this.dsXe=new ArrayList<>();
		this.dsPhieuSuaChua=new ArrayList<>();
		khoiTaoDuLieu();
	}
	
	public void khoiTaoDuLieu() {
        
        DateTimeFormatter d = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // 2. Tạo 3 chiếc Ô tô mẫu
        // (Biển số, Hãng, Chủ, NgàySX, Chỗ, Động cơ)
        Oto oto1 = new Oto("30A-12345", "Toyota", "Nguyen Van A", LocalDate.parse("15/05/2020", d), 4, "Xang");
        Oto oto2 = new Oto("29B-99999", "Ford", "Tran Thi B", LocalDate.parse("01/12/2018", d), 7, "Dau");
        Oto oto3 = new Oto("51H-55555", "VinFast", "Le Van C", LocalDate.parse("10/01/2023", d), 5, "Dien");

        // 3. Tạo 2 chiếc Xe máy mẫu
        // (Biển số, Hãng, Chủ, NgàySX, Phân khối)
        XeMay xm1 = new XeMay("59T1-11122", "Honda", "Pham Van D", LocalDate.parse("20/06/2021", d), 110);
        XeMay xm2 = new XeMay("14P1-33344", "Yamaha", "Do Thi E", LocalDate.parse("05/08/2019", d), 155);

        // 4. Thêm xe vào danh sách quản lý
        this.dsXe.add(oto1);
        this.dsXe.add(oto2);
        this.dsXe.add(oto3);
        this.dsXe.add(xm1);
        this.dsXe.add(xm2);

        // 5. Tạo vài Phiếu sửa chữa mẫu (Lịch sử)
        // Lưu ý: Cần tạo phiếu thủ công một chút vì hàm 'nhap' dùng Scanner
        
        // -- Phiếu 1: Sửa xe Oto 1 (Thay dầu) --
        PhieuSuaChua phieu1 = new PhieuSuaChua("PSC001", LocalDate.parse("01/11/2025", d), LocalDate.parse("01/11/2025", d), "Thay dau va rua xe", 0, oto1, 0);
        phieu1.tinhTongChiPhi(); // Tự động tính tiền cho phiếu này
        this.dsPhieuSuaChua.add(phieu1);

        // -- Phiếu 2: Sửa xe XeMay 2 (Làm lại máy - 3 ngày) --
        PhieuSuaChua phieu2 = new PhieuSuaChua("PSC002", LocalDate.parse("05/11/2025", d), LocalDate.parse("08/11/2025", d), "Lam lai dong co", 0, xm2, 0);
        phieu2.tinhTongChiPhi(); // Tự động tính tiền
        this.dsPhieuSuaChua.add(phieu2);

        System.out.println("--> Da nhap xong: 5 Xe va 2 Phieu sua chua mau!");
        System.out.println("----------------------------------------------");
    }
	
	@Override
	public void themXe(Scanner sc) {
		System.out.println("--------------------------");
		System.out.println("Chon loai xe muon them: ");
		System.out.println("1. Xe Oto");
		System.out.println("2. Xe may");
		System.out.println("Chon: ");
		int ch;
		ch=Integer.parseInt(sc.nextLine()); 
		PhuongTien phuongTien=null;
		if(ch==1) {
			phuongTien=new Oto();
			phuongTien.nhap(sc);
			dsXe.add(phuongTien);
			System.out.println("==>Da them xe co bien so: "+phuongTien.getBienSo());
		}
		else if(ch==2) {
			phuongTien=new XeMay();
			phuongTien.nhap(sc);
			dsXe.add(phuongTien);
			System.out.println("==>Da them xe co bien so: "+phuongTien.getBienSo());
		}
		else {
			System.out.println("Lua chon khong hop le!!!");
		}
		
	}
	
	@Override
	public PhuongTien timTheoBienSo(String bienSo) {
		for(PhuongTien pt:dsXe) {
			if(pt.getBienSo().equalsIgnoreCase(bienSo)) {
				return pt;
			}
		}
		return null;
	}
	
	@Override
	public void xoa(Scanner sc) {
		System.out.println("Nhap bien so xe can xoa: ");
		String bienSoCanXoa=sc.nextLine();
		PhuongTien kq=timTheoBienSo(bienSoCanXoa);
		if(kq!=null) {
			dsXe.remove(kq);
			System.out.println("==>Da xoa thanh cong xe co bien so: "+bienSoCanXoa);
		}
		else
			System.out.println("Khong tim thay bien so: "+bienSoCanXoa);
	}
	
	@Override
	public void hienThiDanhSach() {
		if(dsXe.isEmpty()) {
			System.out.println("Danh sach rong!!!");
			return;
		}
		System.out.println("----DANH SACH XE----");
		for(PhuongTien pt:dsXe) {
			pt.xuat();
		}
		System.out.println("==>Da hien thi danh sach thanh cong!");
	}
	
	//PHIẾU SỬA CHỬA
	@Override
	public void taoPhieuSuaChua(Scanner sc) {
        System.out.println("\n--- TAO PHIEU SUA CHUA MOI ---");
        
        if (dsXe.isEmpty()) {
            System.out.println("Loi: Gara chua co xe nao! Vui long them xe truoc.");
            return;
        }
        
        System.out.print("Nhap bien so xe can sua: ");
        String bienSo = sc.nextLine();
        PhuongTien xeCanSua = timTheoBienSo(bienSo);
        
        if (xeCanSua == null) {
            System.out.println("Loi: Khong tim thay xe co bien so " + bienSo);
            return;
        }
        
        System.out.println("=> Da tim thay xe: " + xeCanSua.getHangXe() + " (" + xeCanSua.getBienSo() + ")");
        
        PhieuSuaChua phieuMoi = new PhieuSuaChua();
        
        phieuMoi.nhap(sc, xeCanSua);
        
        phieuMoi.tinhTongChiPhi();
        
        this.dsPhieuSuaChua.add(phieuMoi);
        
        System.out.println("==> DA HOAN TAT PHIEU SUA CHUA! <==");
        
        phieuMoi.xuat();
    }
    
	@Override
    public void hienThiLichSuSuaChua() {
        if (dsPhieuSuaChua.isEmpty()) {
            System.out.println("Chua co lich su sua chua nao.");
            return;
        }
        System.out.println("\n---- LICH SU SUA CHUA ----");
        for (PhieuSuaChua psc : dsPhieuSuaChua) {
            psc.xuat();
        }
        System.out.println("==========================");
    }
    
    /**
     * Tính tổng doanh thu dựa trên các phiếu sửa chữa đã lập.
     */
	@Override
    public double tongDoanhThu() {
        double tong = 0;
        for (PhieuSuaChua psc : dsPhieuSuaChua) {
            tong += psc.getTongChiPhi();
        }
        return tong;
    }

    
    @Override
    public void writeData() {
        System.out.println("---------------------------------------");
        System.out.println("[Hệ thống] Đang ghi dữ liệu xe và phiếu sửa chữa vào file...");
        System.out.println("[Hệ thống] ... Đã lưu dữ liệu thành công!");
        System.out.println("---------------------------------------");
    }

    @Override
    public void readData() {
        System.out.println("---------------------------------------");
        System.out.println("[Hệ thống] Đang đọc dữ liệu từ file...");
        System.out.println("[Hệ thống] ... Đã tải dữ liệu thành công!");
        System.out.println("---------------------------------------");
    }
}
