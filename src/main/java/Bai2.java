import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String hoTen = "", email = "", sdt = "", matKhau = "";
        int choice;

        do {
            System.out.println("\n*************** QUAN LY NGUOI DUNG ***************");
            System.out.println("1. Nhap thong tin nguoi dung");
            System.out.println("2. Chuan hoa ho ten");
            System.out.println("3. Kiem tra email hop le");
            System.out.println("4. Kiem tra so dien thoai hop le");
            System.out.println("5. Kiem tra mat khau hop le");
            System.out.println("6. Thoat");
            System.out.print("Lua chon cua ban: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Nhap ho ten: ");
                    hoTen = sc.nextLine();

                    System.out.print("Nhap email: ");
                    email = sc.nextLine();

                    System.out.print("Nhap so dien thoai: ");
                    sdt = sc.nextLine();

                    System.out.print("Nhap mat khau: ");
                    matKhau = sc.nextLine();
                    break;

                case 2:
                    String name = hoTen.trim().toLowerCase();
                    String[] words = name.split("\\s+");
                    StringBuilder result = new StringBuilder();

                    for (String w : words) {
                        result.append(Character.toUpperCase(w.charAt(0)))
                                .append(w.substring(1))
                                .append(" ");
                    }

                    System.out.println("Ho ten sau khi chuan hoa: " + result.toString().trim());
                    break;

                case 3:
                    if (email.matches("^[A-Za-z0-9+_.-]+@(.+)$"))
                        System.out.println("Email hop le");
                    else
                        System.out.println("Email khong hop le");
                    break;

                case 4:
                    if (sdt.matches("^(03|05|07|08|09)[0-9]{8}$"))
                        System.out.println("So dien thoai hop le");
                    else
                        System.out.println("So dien thoai khong hop le");
                    break;

                case 5:
                    if (matKhau.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%!^&*]).{8,}$"))
                        System.out.println("Mat khau hop le");
                    else
                        System.out.println("Mat khau khong hop le");
                    break;

                case 6:
                    System.out.println("Tam biet!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (choice != 6);
    }
}
