import java.util.Scanner;

// Lớp con: sách tham khảo kế thừa lớp Sach
public class SachThamKhao extends Sach {
    private double thue;

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);   // nhập các thông tin chung của lớp cha
        System.out.print("Thuế: ");
        thue = Double.parseDouble(sc.nextLine());
    }

    // Thành tiền = số lượng * đơn giá + thuế
    @Override
    public double thanhTien() {
        return super.thanhTien() + thue;
    }

    @Override
    public void xuat() {
        System.out.println("Loại: Sách tham khảo");
        super.xuat();
        System.out.println("Thuế: " + thue);
        System.out.printf("Thành tiền: %.0f%n", thanhTien());
    }
}
