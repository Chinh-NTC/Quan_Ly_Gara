import java.util.Scanner;

public interface IQuanLyGara {
	void themXe(Scanner sc);
	PhuongTien timTheoBienSo(String bienSo);
	void xoa(Scanner sc);
    void hienThiDanhSach();
    void taoPhieuSuaChua(Scanner sc);
    void hienThiLichSuSuaChua();
    double tongDoanhThu();
}