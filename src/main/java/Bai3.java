import java.util.Arrays;
import java.util.Scanner;

public class Bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] bienSo = new String[100];
        int n = 0;
        int choice;

        do {
            System.out.println("\n*************** QUAN LY BIEN SO XE ***************");
            System.out.println("1. Them cac bien so xe");
            System.out.println("2. Hien thi danh sach bien so xe");
            System.out.println("3. Tim kiem bien so xe");
            System.out.println("4. Tim bien so xe theo ma tinh");
            System.out.println("5. Sap xep bien so xe tang dan");
            System.out.println("6. Thoat");
            System.out.print("Lua chon cua ban: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Nhap so luong bien so xe: ");
                    int m = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < m; i++) {
                        String bs;
                        do {
                            System.out.print("Nhap bien so xe: ");
                            bs = sc.nextLine();

                            if (!bs.matches("\\d{2}[A-Z]-\\d{3}\\.\\d{2}")) {
                                System.out.println("Bien so khong dung dinh dang (VD: 30F-123.45)");
                            }

                        } while (!bs.matches("\\d{2}[A-Z]-\\d{3}\\.\\d{2}"));

                        bienSo[n++] = bs;
                    }
                    break;

                case 2:
                    System.out.println("Danh sach bien so xe:");
                    for (int i = 0; i < n; i++) {
                        System.out.println((i + 1) + ". " + bienSo[i]);
                    }
                    break;

                case 3:
                    System.out.print("Nhap bien so can tim: ");
                    String search = sc.nextLine();

                    boolean found = false;

                    for (int i = 0; i < n; i++) {
                        if (bienSo[i].equalsIgnoreCase(search)) {
                            System.out.println("Tim thay: " + bienSo[i]);
                            found = true;
                        }
                    }

                    if (!found)
                        System.out.println("Khong tim thay bien so.");
                    break;

                case 4:
                    System.out.print("Nhap ma tinh (VD 30, 29, 51...): ");
                    String maTinh = sc.nextLine();

                    System.out.println("Bien so thuoc tinh " + maTinh + ":");

                    boolean check = false;

                    for (int i = 0; i < n; i++) {
                        if (bienSo[i].startsWith(maTinh)) {
                            System.out.println(bienSo[i]);
                            check = true;
                        }
                    }

                    if (!check)
                        System.out.println("Khong co bien so thuoc ma tinh nay.");
                    break;

                case 5:
                    Arrays.sort(bienSo, 0, n);
                    System.out.println("Da sap xep tang dan.");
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
