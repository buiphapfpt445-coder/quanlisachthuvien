import java.util.Scanner;
// Lớp cha: chứa các thông tin chung của mọi loại sách
public class Sach {
    protected String maSach;
    protected int ngay;
    protected int thang;
    protected int nam;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    // Nhập thông tin chung
    public void nhap(Scanner sc) {
        System.out.print("Mã sách: ");
        maSach = sc.nextLine();
        System.out.print("Ngày nhập (ngày): ");
        ngay = Integer.parseInt(sc.nextLine());
        System.out.print("Ngày nhập (tháng): ");
        thang = Integer.parseInt(sc.nextLine());
        System.out.print("Ngày nhập (năm): ");
        nam = Integer.parseInt(sc.nextLine());
        System.out.print("Đơn giá: ");
        donGia = Double.parseDouble(sc.nextLine());
        System.out.print("Số lượng: ");
        soLuong = Integer.parseInt(sc.nextLine());
        System.out.print("Nhà xuất bản: ");
        nhaXuatBan = sc.nextLine();
    }

    // Tính thành tiền (các lớp con sẽ viết lại theo cách riêng)
    public double thanhTien() {
        return soLuong * donGia;
    }

    // Xuất thông tin chung
    public void xuat() {
        System.out.println("Mã sách: " + maSach);
        System.out.println("Ngày nhập: " + ngay + "/" + thang + "/" + nam);
        System.out.println("Đơn giá: " + donGia);
        System.out.println("Số lượng: " + soLuong);
        System.out.println("Nhà xuất bản: " + nhaXuatBan);
    }

    public double getDonGia() {
        return donGia;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }
}
