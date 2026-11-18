import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    static Scanner sc = new Scanner(System.in);
    // Danh sách chứa cả hai loại sách (sách giáo khoa và sách tham khảo)
    static ArrayList<Sach> danhSach = new ArrayList<>();

    // Nhập danh sách sách giáo khoa
    static void nhapGiaoKhoa() {
        System.out.print("Nhập số lượng sách giáo khoa: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= n; i++) {
            System.out.println("--- Sách giáo khoa thứ " + i + " ---");
            SachGiaoKhoa s = new SachGiaoKhoa();
            s.nhap(sc);
            danhSach.add(s);
        }
    }

    // Nhập danh sách sách tham khảo
    static void nhapThamKhao() {
        System.out.print("Nhập số lượng sách tham khảo: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= n; i++) {
            System.out.println("--- Sách tham khảo thứ " + i + " ---");
            SachThamKhao s = new SachThamKhao();
            s.nhap(sc);
            danhSach.add(s);
        }
    }

    // Xuất danh sách tất cả các sách
    static void xuatDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách đang trống.");
            return;
        }
        for (int i = 0; i < danhSach.size(); i++) {
            System.out.println("--- Sách " + (i + 1) + " ---");
            danhSach.get(i).xuat();
        }
    }

    // Tính tổng thành tiền cho từng loại
    static void tongThanhTien() {
        double tongGiaoKhoa = 0;
        double tongThamKhao = 0;
        for (int i = 0; i < danhSach.size(); i++) {
            Sach s = danhSach.get(i);
            if (s instanceof SachGiaoKhoa) {
                tongGiaoKhoa += s.thanhTien();
            } else if (s instanceof SachThamKhao) {
                tongThamKhao += s.thanhTien();
            }
        }
        System.out.printf("Tổng thành tiền sách giáo khoa: %.0f%n", tongGiaoKhoa);
        System.out.printf("Tổng thành tiền sách tham khảo: %.0f%n", tongThamKhao);
    }

    // Tính trung bình cộng đơn giá của các sách tham khảo
    static void trungBinhDonGiaThamKhao() {
        double tong = 0;
        int dem = 0;
        for (int i = 0; i < danhSach.size(); i++) {
            Sach s = danhSach.get(i);
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            System.out.println("Chưa có sách tham khảo.");
        } else {
            System.out.printf("Trung bình cộng đơn giá sách tham khảo: %.0f%n", tong / dem);
        }
    }

    // Xuất các sách giáo khoa của nhà xuất bản X
    static void xuatGiaoKhoaTheoNXB() {
        System.out.print("Nhập nhà xuất bản cần tìm: ");
        String x = sc.nextLine();
        boolean timThay = false;
        for (int i = 0; i < danhSach.size(); i++) {
            Sach s = danhSach.get(i);
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(x)) {
                s.xuat();
                timThay = true;
            }
        }
        if (timThay == false) {
            System.out.println("Không có sách giáo khoa của nhà xuất bản " + x);
        }
    }

    public static void main(String[] args) {
        int chon;
        do {
            System.out.println("\n===== QUẢN LÝ SÁCH THƯ VIỆN =====");
            System.out.println("1. Nhập danh sách sách giáo khoa");
            System.out.println("2. Nhập danh sách sách tham khảo");
            System.out.println("3. Xuất danh sách các loại sách");
            System.out.println("4. Tính tổng thành tiền cho từng loại");
            System.out.println("5. Trung bình cộng đơn giá sách tham khảo");
            System.out.println("6. Xuất sách giáo khoa của nhà xuất bản X");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1: nhapGiaoKhoa(); break;
                case 2: nhapThamKhao(); break;
                case 3: xuatDanhSach(); break;
                case 4: tongThanhTien(); break;
                case 5: trungBinhDonGiaThamKhao(); break;
                case 6: xuatGiaoKhoaTheoNXB(); break;
                case 0: System.out.println("Thoát chương trình."); break;
                default: System.out.println("Chọn sai, nhập lại!");
            }
        } while (chon != 0);
    }
}
