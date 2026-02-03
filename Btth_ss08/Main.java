package Btth_ss08;

import java.util.Scanner;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Student[] list = new Student[100];
    static int count = 0;

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("===== QUAN LY DIEM SINH VIEN =====");
            System.out.println("1. Nhap danh sach sinh vien");
            System.out.println("2. Hien thi danh sach sinh vien");
            System.out.println("3. Tim kiem sinh vien theo hoc luc");
            System.out.println("4. Sap xep theo hoc luc giam dan");
            System.out.println("5. Thoat");
            System.out.print("Chon chuc nang: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    nhapDanhSach();
                    break;
                case 2:
                    hienThi();
                    break;
                case 3:
                    timTheoHocLuc();
                    break;
                case 4:
                    sapXepGiamDan();
                    break;
                case 5:
                    System.out.println("Thoat chuong trinh");
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
            }
        } while (choice != 5);
    }

    static void nhapDanhSach() {
        System.out.print("Nhap so luong sinh vien: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            Student s = new Student();
            String id;
            boolean isValid;
            do {
                System.out.print("Nhap ma sinh vien (SVxxx): ");
                id = sc.nextLine();
                isValid = true;

                if (!id.startsWith("SV") || id.length() != 5) {
                    isValid = false;
                } else {
                    for (int j = 2; j < 5; j++) {
                        if (!Character.isDigit(id.charAt(j))) {
                            isValid = false;
                            break;
                        }
                    }
                }
                if (!isValid) {
                    System.out.println("Ma sinh vien khong hop le! Vui long nhap lai");
                }
            } while (!isValid);
            s.setId(id);

            System.out.print("Nhap ho ten: ");
            s.setName(sc.nextLine());

            System.out.print("Nhap diem trung binh: ");
            s.setScore(Double.parseDouble(sc.nextLine()));
            list[count++] = s;
        }

        System.out.println("Them sinh vien thanh cong\n");
    }


    static void hienThi() {
        for (int i = 0; i < count; i++) {
            System.out.println(list[i]);
        }
    }

    static void timTheoHocLuc() {
        System.out.print("Nhap hoc luc can tim: ");
        String key = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (list[i].getRank().equalsIgnoreCase(key)) {
                System.out.println(list[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong co sinh vien hoc luc " + key);
        }
    }

    static void sapXepGiamDan() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (list[i].getScore() < list[j].getScore()) {
                    Student temp = list[i];
                    list[i] = list[j];
                    list[j] = temp;
                }
            }
        }
        System.out.println("Da sap xep hoc luc sinh vien giam dan");
    }
}
