package qlsv;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        int choice;

        do {
            showMenu();
            choice = inputInt("Chon chuc nang: ");

            switch (choice) {
                case 1:
                    nhapSinhVien(manager);
                    break;
                case 2:
                    suaSinhVien(manager);
                    break;
                case 3:
                    xoaSinhVien(manager);
                    break;
                case 4:
                    timTheoMa(manager);
                    break;
                case 5:
                    timTheoTen(manager);
                    break;
                case 6:
                    manager.sortByGpaDesc();
                    break;
                case 7:
                    manager.printAll();
                    break;
                case 8:
                    manager.saveToFile();
                    break;
                case 9:
                    manager.loadFromFile();
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh. Bye!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (choice != 0);
    }

    private static void showMenu() {
        System.out.println("\n=========== CHUONG TRINH QUAN LY SINH VIEN ===========");
        System.out.println("1. Them sinh vien");
        System.out.println("2. Sua thong tin sinh vien");
        System.out.println("3. Xoa sinh vien");
        System.out.println("4. Tim sinh vien theo ma");
        System.out.println("5. Tim sinh vien theo ten");
        System.out.println("6. Sap xep danh sach theo GPA giam dan");
        System.out.println("7. Hien thi tat ca sinh vien");
        System.out.println("8. Luu danh sach ra file");
        System.out.println("9. Doc danh sach tu file");
        System.out.println("0. Thoat");
        System.out.println("======================================================");
    }

    private static int inputInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                int n = Integer.parseInt(sc.nextLine());
                return n;
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen hop le!");
            }
        }
    }

    private static double inputDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                double d = Double.parseDouble(sc.nextLine());
                return d;
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so thuc hop le!");
            }
        }
    }

    private static void nhapSinhVien(StudentManager manager) {
        System.out.println("--- Nhap thong tin sinh vien ---");
        System.out.print("Ma sinh vien: ");
        String id = sc.nextLine();
        System.out.print("Ho ten: ");
        String name = sc.nextLine();
        int age = inputInt("Tuoi: ");
        double gpa = inputDouble("Diem GPA: ");
        System.out.print("Email: ");
        String email = sc.nextLine();

        Student s = new Student(id, name, age, gpa, email);
        manager.addStudent(s);
    }

    private static void suaSinhVien(StudentManager manager) {
        System.out.print("Nhap ma sinh vien can sua: ");
        String id = sc.nextLine();
        System.out.println("--- Nhap thong tin moi ---");
        System.out.print("Ho ten: ");
        String name = sc.nextLine();
        int age = inputInt("Tuoi: ");
        double gpa = inputDouble("Diem GPA: ");
        System.out.print("Email: ");
        String email = sc.nextLine();

        Student newInfo = new Student(id, name, age, gpa, email);
        manager.updateStudent(id, newInfo);
    }

    private static void xoaSinhVien(StudentManager manager) {
        System.out.print("Nhap ma sinh vien can xoa: ");
        String id = sc.nextLine();
        manager.deleteStudent(id);
    }

    private static void timTheoMa(StudentManager manager) {
        System.out.print("Nhap ma sinh vien: ");
        String id = sc.nextLine();
        Student s = manager.findById(id);
        if (s == null) {
            System.out.println("❌ Khong tim thay sinh vien.");
        } else {
            System.out.println("Thong tin sinh vien:");
            System.out.printf("%-10s %-20s %-5s %-5s %-25s%n",
                    "MaSV", "Ho ten", "Tuoi", "GPA", "Email");
            System.out.println("------------------------------------------------------------------");
            System.out.println(s);
        }
    }

    private static void timTheoTen(StudentManager manager) {
        System.out.print("Nhap ten hoac tu khoa: ");
        String name = sc.nextLine();
        manager.searchByName(name);
    }
}
