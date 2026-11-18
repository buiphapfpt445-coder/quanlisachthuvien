import java.util.Scanner;

// Lớp con: sách giáo khoa kế thừa lớp Sach
public class SachGiaoKhoa extends Sach {
    private String tinhTrang;   // "mới" hoặc "cũ"

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);   // nhập các thông tin chung của lớp cha
        System.out.print("Tình trạng (1. Mới, 2. Cũ): ");
        int chon = Integer.parseInt(sc.nextLine());
        if (chon == 1) {
            tinhTrang = "mới";
        } else {
            tinhTrang = "cũ";
        }
    }

    // Mới: số lượng * đơn giá; Cũ: số lượng * đơn giá * 50%
    @Override
    public double thanhTien() {
        if (tinhTrang.equals("mới")) {
            return super.thanhTien();
        } else {
            return super.thanhTien() * 0.5;
        }
    }

    @Override
    public void xuat() {
        System.out.println("Loại: Sách giáo khoa");
        super.xuat();
        System.out.println("Tình trạng: " + tinhTrang);
        System.out.printf("Thành tiền: %.0f%n", thanhTien());
    }
}
