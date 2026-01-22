import java.util.*;

/**
 * LAB 2.2: NỀN TẢNG JAVA (Mảng, Xử lý chuỗi, Thuật toán)
 * Tổng hợp 20 bài tập Java cơ bản
 */
public class Lab2_2_JavaFoundation {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1: bai1_QuanLySinhVien(); break;
                case 2: bai2_DemTanSuatKyTu(); break;
                case 3: bai3_SoArmstrong(); break;
                case 4: bai4_MangConTongLonNhat(); break;
                case 5: bai5_ChuoiPalindrome(); break;
                case 6: bai6_PhanTuXuatHienNhieuNhat(); break;
                case 7: bai7_GopMangLoaiTrung(); break;
                case 8: bai8_KiemTraMatKhauManh(); break;
                case 9: bai9_SapXepMangKhongDungThuVien(); break;
                case 10: bai10_TimSoLonThuHai(); break;
                case 11: bai11_DemSoNguyenToTrongMang(); break;
                case 12: bai12_TinhTongCacChuSo(); break;
                case 13: bai13_ChuanHoaChuoi(); break;
                case 14: bai14_DemSoTuTrongChuoi(); break;
                case 15: bai15_DaoNguocTungTu(); break;
                case 16: bai16_TimCapSoCoTongBangK(); break;
                case 17: bai17_TachSoChanLe(); break;
                case 18: bai18_MaTranTongDuongCheo(); break;
                case 19: bai19_MaTranChuyenVi(); break;
                case 20: bai20_TroChoiDoanSo(); break;
                case 0: 
                    System.out.println("Tạm biệt!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
            System.out.println("\nNhấn Enter để tiếp tục...");
            scanner.nextLine();
        }
    }
    
    private static void showMenu() {
        System.out.println("\n=== LAB 2.2: NỀN TẢNG JAVA ===");
        System.out.println("1. Quản lý sinh viên");
        System.out.println("2. Đếm tần suất ký tự");
        System.out.println("3. Số Armstrong");
        System.out.println("4. Mảng con có tổng lớn nhất");
        System.out.println("5. Chuỗi Palindrome");
        System.out.println("6. Tìm phần tử xuất hiện nhiều nhất");
        System.out.println("7. Gộp 2 mảng và loại trùng");
        System.out.println("8. Kiểm tra mật khẩu mạnh");
        System.out.println("9. Sắp xếp mảng không dùng thư viện");
        System.out.println("10. Tìm số lớn thứ hai");
        System.out.println("11. Đếm số nguyên tố trong mảng");
        System.out.println("12. Tính tổng các chữ số của từng phần tử");
        System.out.println("13. Chuẩn hoá chuỗi");
        System.out.println("14. Đếm số từ trong chuỗi");
        System.out.println("15. Đảo ngược từng từ trong chuỗi");
        System.out.println("16. Tìm cặp số có tổng bằng K");
        System.out.println("17. Tách số chẵn - lẻ");
        System.out.println("18. Ma trận - Tổng đường chéo");
        System.out.println("19. Ma trận chuyển vị");
        System.out.println("20. Trò chơi đoán số");
        System.out.println("0. Thoát");
        System.out.print("Chọn bài tập (0-20): ");
    }
    
    // Bài 1: Quản lý sinh viên
    static class SinhVien {
        String ma, ten;
        double diem;
        
        SinhVien(String ma, String ten, double diem) {
            this.ma = ma;
            this.ten = ten;
            this.diem = diem;
        }
        
        @Override
        public String toString() {
            return String.format("%-10s %-20s %.2f %s", ma, ten, diem, 
                diem >= 5 ? "(Đạt)" : "(Không đạt)");
        }
    }
    
    private static void bai1_QuanLySinhVien() {
        System.out.println("\n=== BÀI 1: QUẢN LÝ SINH VIÊN ===");
        System.out.print("Nhập số lượng sinh viên: ");
        int n = scanner.nextInt();
        scanner.nextLine();
        
        SinhVien[] dsSinhVien = new SinhVien[n];
        double tongDiem = 0;
        
        for (int i = 0; i < n; i++) {
            System.out.println("Sinh viên " + (i + 1) + ":");
            System.out.print("Mã SV: ");
            String ma = scanner.nextLine();
            System.out.print("Tên SV: ");
            String ten = scanner.nextLine();
            System.out.print("Điểm: ");
            double diem = scanner.nextDouble();
            scanner.nextLine();
            
            dsSinhVien[i] = new SinhVien(ma, ten, diem);
            tongDiem += diem;
        }
        
        double diemTrungBinh = tongDiem / n;
        System.out.printf("\nĐiểm trung bình: %.2f\n", diemTrungBinh);
        
        System.out.println("\nDanh sách sinh viên:");
        System.out.println("Mã SV      Tên                  Điểm  Kết quả");
        System.out.println("------------------------------------------------");
        for (SinhVien sv : dsSinhVien) {
            System.out.println(sv);
        }
    }
    
    // Bài 2: Đếm tần suất ký tự
    private static void bai2_DemTanSuatKyTu() {
        System.out.println("\n=== BÀI 2: ĐẾM TẦN SUẤT KÝ TỰ ===");
        System.out.print("Nhập chuỗi: ");
        String str = scanner.nextLine();
        
        Map<Character, Integer> tanSuat = new HashMap<>();
        
        for (char c : str.toCharArray()) {
            tanSuat.put(c, tanSuat.getOrDefault(c, 0) + 1);
        }
        
        System.out.println("\nTần suất xuất hiện của các ký tự:");
        for (Map.Entry<Character, Integer> entry : tanSuat.entrySet()) {
            char kyTu = entry.getKey();
            int soLan = entry.getValue();
            String loaiKyTu = "";
            
            if (Character.isUpperCase(kyTu)) {
                loaiKyTu = " (chữ hoa)";
            } else if (Character.isLowerCase(kyTu)) {
                loaiKyTu = " (chữ thường)";
            } else if (Character.isDigit(kyTu)) {
                loaiKyTu = " (số)";
            } else {
                loaiKyTu = " (ký tự đặc biệt)";
            }
            
            System.out.printf("'%c'%s: %d lần\n", kyTu, loaiKyTu, soLan);
        }
    }
    
    // Bài 3: Số Armstrong
    private static void bai3_SoArmstrong() {
        System.out.println("\n=== BÀI 3: SỐ ARMSTRONG ===");
        System.out.print("Nhập số nguyên n: ");
        int n = scanner.nextInt();
        
        if (kiemTraArmstrong(n)) {
            System.out.println(n + " là số Armstrong");
        } else {
            System.out.println(n + " không phải là số Armstrong");
        }
    }
    
    private static boolean kiemTraArmstrong(int n) {
        String str = String.valueOf(n);
        int soChuSo = str.length();
        int tong = 0;
        int temp = n;
        
        while (temp > 0) {
            int chuSo = temp % 10;
            tong += Math.pow(chuSo, soChuSo);
            temp /= 10;
        }
        
        return tong == n;
    }
    
    // Bài 4: Mảng con có tổng lớn nhất (Kadane's Algorithm)
    private static void bai4_MangConTongLonNhat() {
        System.out.println("\n=== BÀI 4: MẢNG CON CÓ TỔNG LỚN NHẤT ===");
        System.out.print("Nhập số phần tử: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Nhập các phần tử:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        
        int maxSum = arr[0];
        int currentSum = arr[0];
        int start = 0, end = 0, tempStart = 0;
        
        for (int i = 1; i < n; i++) {
            if (currentSum < 0) {
                currentSum = arr[i];
                tempStart = i;
            } else {
                currentSum += arr[i];
            }
            
            if (currentSum > maxSum) {
                maxSum = currentSum;
                start = tempStart;
                end = i;
            }
        }
        
        System.out.printf("Tổng lớn nhất: %d\n", maxSum);
        System.out.print("Mảng con: [");
        for (int i = start; i <= end; i++) {
            System.out.print(arr[i]);
            if (i < end) System.out.print(", ");
        }
        System.out.println("]");
    }
    
    // Bài 5: Chuỗi Palindrome
    private static void bai5_ChuoiPalindrome() {
        System.out.println("\n=== BÀI 5: CHUỖI PALINDROME ===");
        System.out.print("Nhập chuỗi: ");
        String str = scanner.nextLine();
        
        // Loại bỏ khoảng trắng và ký tự đặc biệt, chuyển về chữ thường
        String cleaned = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        
        boolean isPalindrome = true;
        int left = 0, right = cleaned.length() - 1;
        
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }
        
        System.out.println("Chuỗi sau khi xử lý: " + cleaned);
        System.out.println(isPalindrome ? "Là chuỗi Palindrome" : "Không phải chuỗi Palindrome");
    }
    
    // Bài 6: Tìm phần tử xuất hiện nhiều nhất
    private static void bai6_PhanTuXuatHienNhieuNhat() {
        System.out.println("\n=== BÀI 6: TÌM PHẦN TỬ XUẤT HIỆN NHIỀU NHẤT ===");
        System.out.print("Nhập số phần tử: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Nhập các phần tử:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        
        Map<Integer, Integer> tanSuat = new HashMap<>();
        for (int num : arr) {
            tanSuat.put(num, tanSuat.getOrDefault(num, 0) + 1);
        }
        
        int maxCount = 0;
        int mostFrequent = arr[0];
        
        for (Map.Entry<Integer, Integer> entry : tanSuat.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostFrequent = entry.getKey();
            }
        }
        
        System.out.printf("Số xuất hiện nhiều nhất: %d (xuất hiện %d lần)\n", 
                         mostFrequent, maxCount);
    }
    
    // Bài 7: Gộp 2 mảng và loại trùng
    private static void bai7_GopMangLoaiTrung() {
        System.out.println("\n=== BÀI 7: GỘP 2 MẢNG VÀ LOẠI TRÙNG ===");
        
        System.out.print("Nhập số phần tử mảng 1: ");
        int n1 = scanner.nextInt();
        int[] arr1 = new int[n1];
        System.out.println("Nhập các phần tử mảng 1:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = scanner.nextInt();
        }
        
        System.out.print("Nhập số phần tử mảng 2: ");
        int n2 = scanner.nextInt();
        int[] arr2 = new int[n2];
        System.out.println("Nhập các phần tử mảng 2:");
        for (int i = 0; i < n2; i++) {
            arr2[i] = scanner.nextInt();
        }
        
        Set<Integer> uniqueElements = new HashSet<>();
        for (int num : arr1) {
            uniqueElements.add(num);
        }
        for (int num : arr2) {
            uniqueElements.add(num);
        }
        
        System.out.print("Mảng sau khi gộp và loại trùng: ");
        System.out.println(uniqueElements);
    }
    
    // Bài 8: Kiểm tra mật khẩu mạnh
    private static void bai8_KiemTraMatKhauManh() {
        System.out.println("\n=== BÀI 8: KIỂM TRA MẬT KHẨU MẠNH ===");
        System.out.print("Nhập mật khẩu: ");
        String password = scanner.nextLine();
        
        boolean isStrong = kiemTraMatKhauManh(password);
        
        System.out.println(isStrong ? "Mật khẩu mạnh" : "Mật khẩu yếu");
        
        // Hiển thị chi tiết
        System.out.println("\nChi tiết kiểm tra:");
        System.out.println("- Độ dài ≥ 8: " + (password.length() >= 8 ? "✓" : "✗"));
        System.out.println("- Có chữ hoa: " + (password.matches(".*[A-Z].*") ? "✓" : "✗"));
        System.out.println("- Có chữ thường: " + (password.matches(".*[a-z].*") ? "✓" : "✗"));
        System.out.println("- Có số: " + (password.matches(".*[0-9].*") ? "✓" : "✗"));
        System.out.println("- Có ký tự đặc biệt: " + (password.matches(".*[^a-zA-Z0-9].*") ? "✓" : "✗"));
    }
    
    private static boolean kiemTraMatKhauManh(String password) {
        return password.length() >= 8 &&
               password.matches(".*[A-Z].*") &&
               password.matches(".*[a-z].*") &&
               password.matches(".*[0-9].*") &&
               password.matches(".*[^a-zA-Z0-9].*");
    }
    
    // Bài 9: Sắp xếp mảng không dùng thư viện (Bubble Sort)
    private static void bai9_SapXepMangKhongDungThuVien() {
        System.out.println("\n=== BÀI 9: SẮP XẾP MẢNG KHÔNG DÙNG THƯ VIỆN ===");
        System.out.print("Nhập số phần tử: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Nhập các phần tử:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        
        System.out.print("Mảng ban đầu: ");
        inMang(arr);
        
        // Bubble Sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        
        System.out.print("Mảng sau khi sắp xếp: ");
        inMang(arr);
    }
    
    private static void inMang(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
    
    // Bài 10: Tìm số lớn thứ hai
    private static void bai10_TimSoLonThuHai() {
        System.out.println("\n=== BÀI 10: TÌM SỐ LỚN THỨ HAI ===");
        System.out.print("Nhập số phần tử: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Nhập các phần tử:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        
        Set<Integer> uniqueNumbers = new HashSet<>();
        for (int num : arr) {
            uniqueNumbers.add(num);
        }
        
        if (uniqueNumbers.size() < 2) {
            System.out.println("Không tồn tại số lớn thứ hai (mảng có ít hơn 2 giá trị khác nhau)");
            return;
        }
        
        Integer[] sortedUnique = uniqueNumbers.toArray(new Integer[0]);
        Arrays.sort(sortedUnique, Collections.reverseOrder());
        
        System.out.println("Số lớn thứ hai: " + sortedUnique[1]);
    }
    
    // Bài 11: Đếm số nguyên tố trong mảng
    private static void bai11_DemSoNguyenToTrongMang() {
        System.out.println("\n=== BÀI 11: ĐẾM SỐ NGUYÊN TỐ TRONG MẢNG ===");
        System.out.print("Nhập số phần tử: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Nhập các phần tử:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        
        List<Integer> soNguyenTo = new ArrayList<>();
        int dem = 0;
        
        for (int num : arr) {
            if (kiemTraNguyenTo(num)) {
                soNguyenTo.add(num);
                dem++;
            }
        }
        
        System.out.println("Số lượng số nguyên tố: " + dem);
        System.out.println("Danh sách số nguyên tố: " + soNguyenTo);
    }
    
    private static boolean kiemTraNguyenTo(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
    
    // Bài 12: Tính tổng các chữ số của từng phần tử
    private static void bai12_TinhTongCacChuSo() {
        System.out.println("\n=== BÀI 12: TÍNH TỔNG CÁC CHỮ SỐ CỦA TỪNG PHẦN TỬ ===");
        System.out.print("Nhập số phần tử: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Nhập các phần tử:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        
        System.out.println("\nKết quả:");
        for (int num : arr) {
            int tongChuSo = tinhTongChuSo(Math.abs(num));
            System.out.printf("Số %d -> Tổng chữ số: %d\n", num, tongChuSo);
        }
    }
    
    private static int tinhTongChuSo(int n) {
        int tong = 0;
        while (n > 0) {
            tong += n % 10;
            n /= 10;
        }
        return tong;
    }
    
    // Bài 13: Chuẩn hoá chuỗi
    private static void bai13_ChuanHoaChuoi() {
        System.out.println("\n=== BÀI 13: CHUẨN HOÁ CHUỖI ===");
        System.out.print("Nhập chuỗi: ");
        String str = scanner.nextLine();
        
        // Xóa khoảng trắng thừa và tách thành các từ
        String[] words = str.trim().split("\\s+");
        StringBuilder result = new StringBuilder();
        
        for (String word : words) {
            if (!word.isEmpty()) {
                // Viết hoa chữ cái đầu, viết thường các chữ cái còn lại
                String capitalizedWord = word.substring(0, 1).toUpperCase() + 
                                       word.substring(1).toLowerCase();
                result.append(capitalizedWord).append(" ");
            }
        }
        
        String chuanHoa = result.toString().trim();
        System.out.println("Chuỗi gốc: \"" + str + "\"");
        System.out.println("Chuỗi chuẩn hoá: \"" + chuanHoa + "\"");
    }
    
    // Bài 14: Đếm số từ trong chuỗi
    private static void bai14_DemSoTuTrongChuoi() {
        System.out.println("\n=== BÀI 14: ĐẾM SỐ TỪ TRONG CHUỖI ===");
        System.out.print("Nhập chuỗi: ");
        String str = scanner.nextLine();
        
        // Xóa khoảng trắng thừa và tách thành các từ
        String[] words = str.trim().split("\\s+");
        
        // Nếu chuỗi rỗng hoặc chỉ có khoảng trắng
        int soTu = (str.trim().isEmpty()) ? 0 : words.length;
        
        System.out.println("Số từ trong chuỗi: " + soTu);
        if (soTu > 0) {
            System.out.println("Các từ: " + Arrays.toString(words));
        }
    }
    
    // Bài 15: Đảo ngược từng từ trong chuỗi
    private static void bai15_DaoNguocTungTu() {
        System.out.println("\n=== BÀI 15: ĐẢO NGƯỢC TỪNG TỪ TRONG CHUỖI ===");
        System.out.print("Nhập chuỗi: ");
        String str = scanner.nextLine();
        
        String[] words = str.split(" ");
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < words.length; i++) {
            String reversedWord = new StringBuilder(words[i]).reverse().toString();
            result.append(reversedWord);
            if (i < words.length - 1) {
                result.append(" ");
            }
        }
        
        System.out.println("Chuỗi gốc: \"" + str + "\"");
        System.out.println("Chuỗi đảo ngược từng từ: \"" + result.toString() + "\"");
    }
    
    // Bài 16: Tìm cặp số có tổng bằng K
    private static void bai16_TimCapSoCoTongBangK() {
        System.out.println("\n=== BÀI 16: TÌM CẶP SỐ CÓ TỔNG BẰNG K ===");
        System.out.print("Nhập số phần tử: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Nhập các phần tử:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        
        System.out.print("Nhập giá trị K: ");
        int k = scanner.nextInt();
        
        System.out.println("Các cặp số có tổng bằng " + k + ":");
        boolean found = false;
        
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == k) {
                    System.out.printf("(%d, %d) tại vị trí (%d, %d)\n", 
                                    arr[i], arr[j], i, j);
                    found = true;
                }
            }
        }
        
        if (!found) {
            System.out.println("Không tìm thấy cặp số nào có tổng bằng " + k);
        }
    }
    
    // Bài 17: Tách số chẵn - lẻ
    private static void bai17_TachSoChanLe() {
        System.out.println("\n=== BÀI 17: TÁCH SỐ CHẴN - LẺ ===");
        System.out.print("Nhập số phần tử: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Nhập các phần tử:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        
        List<Integer> soChan = new ArrayList<>();
        List<Integer> soLe = new ArrayList<>();
        
        for (int num : arr) {
            if (num % 2 == 0) {
                soChan.add(num);
            } else {
                soLe.add(num);
            }
        }
        
        System.out.println("Mảng số chẵn: " + soChan);
        System.out.println("Mảng số lẻ: " + soLe);
    }
    
    // Bài 18: Ma trận - Tổng đường chéo
    private static void bai18_MaTranTongDuongCheo() {
        System.out.println("\n=== BÀI 18: MA TRẬN - TỔNG ĐƯỜNG CHÉO ===");
        System.out.print("Nhập kích thước ma trận vuông n: ");
        int n = scanner.nextInt();
        int[][] matrix = new int[n][n];
        
        System.out.println("Nhập các phần tử ma trận:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("matrix[%d][%d] = ", i, j);
                matrix[i][j] = scanner.nextInt();
            }
        }
        
        // Tính tổng đường chéo chính và phụ
        int tongDuongCheoChinh = 0;
        int tongDuongCheoPhu = 0;
        
        for (int i = 0; i < n; i++) {
            tongDuongCheoChinh += matrix[i][i];
            tongDuongCheoPhu += matrix[i][n - 1 - i];
        }
        
        System.out.println("\nMa trận:");
        inMaTran(matrix);
        System.out.println("Tổng đường chéo chính: " + tongDuongCheoChinh);
        System.out.println("Tổng đường chéo phụ: " + tongDuongCheoPhu);
    }
    
    // Bài 19: Ma trận chuyển vị
    private static void bai19_MaTranChuyenVi() {
        System.out.println("\n=== BÀI 19: MA TRẬN CHUYỂN VỊ ===");
        System.out.print("Nhập số hàng m: ");
        int m = scanner.nextInt();
        System.out.print("Nhập số cột n: ");
        int n = scanner.nextInt();
        
        int[][] matrix = new int[m][n];
        
        System.out.println("Nhập các phần tử ma trận:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("matrix[%d][%d] = ", i, j);
                matrix[i][j] = scanner.nextInt();
            }
        }
        
        // Tạo ma trận chuyển vị
        int[][] transpose = new int[n][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }
        
        System.out.println("\nMa trận ban đầu (" + m + "x" + n + "):");
        inMaTran(matrix);
        System.out.println("\nMa trận chuyển vị (" + n + "x" + m + "):");
        inMaTran(transpose);
    }
    
    private static void inMaTran(int[][] matrix) {
        for (int[] row : matrix) {
            for (int element : row) {
                System.out.printf("%4d ", element);
            }
            System.out.println();
        }
    }
    
    // Bài 20: Trò chơi đoán số
    private static void bai20_TroChoiDoanSo() {
        System.out.println("\n=== BÀI 20: TRÒ CHƠI ĐOÁN SỐ ===");
        Random random = new Random();
        int soCanDoan = random.nextInt(100) + 1; // Số từ 1-100
        int soLanDoan = 0;
        int maxLanDoan = 7;
        boolean doanDung = false;
        
        System.out.println("Tôi đã nghĩ ra một số từ 1 đến 100.");
        System.out.println("Bạn có " + maxLanDoan + " lần đoán. Hãy thử đoán xem!");
        
        while (soLanDoan < maxLanDoan && !doanDung) {
            soLanDoan++;
            System.out.printf("Lần đoán %d/%d: ", soLanDoan, maxLanDoan);
            int soDoan = scanner.nextInt();
            
            if (soDoan == soCanDoan) {
                doanDung = true;
                System.out.println("🎉 Chúc mừng! Bạn đã đoán đúng!");
                System.out.println("Số cần đoán là: " + soCanDoan);
                System.out.println("Bạn đã đoán đúng trong " + soLanDoan + " lần.");
            } else if (soDoan < soCanDoan) {
                System.out.println("Số bạn đoán nhỏ hơn số tôi nghĩ. Hãy thử số lớn hơn!");
            } else {
                System.out.println("Số bạn đoán lớn hơn số tôi nghĩ. Hãy thử số nhỏ hơn!");
            }
            
            if (!doanDung && soLanDoan < maxLanDoan) {
                System.out.println("Còn lại " + (maxLanDoan - soLanDoan) + " lần đoán.");
            }
        }
        
        if (!doanDung) {
            System.out.println("😞 Hết lượt đoán! Số tôi nghĩ là: " + soCanDoan);
            System.out.println("Chúc bạn may mắn lần sau!");
        }
    }
}