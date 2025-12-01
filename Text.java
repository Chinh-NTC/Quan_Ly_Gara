import java.util.Scanner;

public class Text {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        QuanLyGara ql = new QuanLyGara();
                
        int choice = -1;

        do {
            System.out.println("\n========== QUAN LY GARA OTO & XE MAY ==========");
            System.out.println("1. Them xe moi vao gara (Oto / Xe May)");
            System.out.println("2. Hien thi danh sach xe dang co");
            System.out.println("3. Xoa xe khoi gara");
            System.out.println("-----------------------------------------------");
            System.out.println("4. TAO PHIEU SUA CHUA (Tinh tien & Luu lich su)");
            System.out.println("5. Hien thi lich su cac phieu sua chua");
            System.out.println("-----------------------------------------------");
            System.out.println("6. Xem Tong Doanh Thu");
            System.out.println("7. GHI FILE");
            System.out.println("8. ĐỌC FILE");
            System.out.println("0. Thoat chuong trinh");
            System.out.println("===============================================");
            System.out.print("Moi ban chon chuc nang: ");

            // Bắt lỗi nhập chữ thay vì số
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap mot CON SO!");
                choice = -1; // Gán giá trị sai để vòng lặp tiếp tục
            }

            switch (choice) {
                case 1:
                	
                    ql.themXe(sc);
                    break;
                case 2:
                    ql.hienThiDanhSach();
                    break;
                case 3:
                    ql.xoa(sc);
                    break;
                case 4:
                    ql.taoPhieuSuaChua(sc);
                    break;
                case 5:
                    ql.hienThiLichSuSuaChua();
                    break;
                case 6:
                    double tongDoanhThu = ql.tongDoanhThu();
                    System.out.printf("==> TONG DOANH THU HIEN TAI: %,.0f VNĐ\n", tongDoanhThu);
                    break;
                case 7: 
                    ql.writeData();
                    break;
                case 8:
                    ql.readData();
                    break;
                case 0:
                    System.out.println("Cam on ban da su dung phan mem. Tam biet!");
                    break;
                default:
                    System.out.println("Chuc nang khong ton tai. Vui long chon lai !");
            }
        } while (choice != 0);

        sc.close();
    }
}