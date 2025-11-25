package qlsv;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class StudentManager {
    private List<Student> students = new ArrayList<>();
    private static final String FILE_NAME = "students.txt";

    public void addStudent(Student s) {
        // kiểm tra trùng mã
        if (findById(s.getId()) != null) {
            System.out.println("❌ Ma sinh vien bi trung, vui long nhap ma khac!");
            return;
        }
        students.add(s);
        System.out.println("✅ Them sinh vien thanh cong!");
    }

    public void updateStudent(String id, Student newInfo) {
        Student s = findById(id);
        if (s == null) {
            System.out.println("❌ Khong tim thay sinh vien co ma: " + id);
            return;
        }
        s.setName(newInfo.getName());
        s.setAge(newInfo.getAge());
        s.setGpa(newInfo.getGpa());
        s.setEmail(newInfo.getEmail());
        System.out.println("✅ Cap nhat thong tin thanh cong!");
    }

    public void deleteStudent(String id) {
        Student s = findById(id);
        if (s == null) {
            System.out.println("❌ Khong tim thay sinh vien co ma: " + id);
            return;
        }
        students.remove(s);
        System.out.println("✅ Da xoa sinh vien!");
    }

    public Student findById(String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    public void searchByName(String keyword) {
        keyword = keyword.toLowerCase();
        boolean found = false;
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(keyword)) {
                if (!found) {
                    printHeader();
                    found = true;
                }
                System.out.println(s);
            }
        }
        if (!found) {
            System.out.println("❌ Khong tim thay sinh vien nao phu hop.");
        }
    }

    public void sortByGpaDesc() {
        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return Double.compare(o2.getGpa(), o1.getGpa());
            }
        });
        System.out.println("✅ Da sap xep danh sach theo diem GPA giam dan.");
    }

    public void printAll() {
        if (students.isEmpty()) {
            System.out.println("Danh sach sinh vien dang rong.");
            return;
        }
        printHeader();
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private void printHeader() {
        System.out.printf("%-10s %-20s %-5s %-5s %-25s%n",
                "MaSV", "Ho ten", "Tuoi", "GPA", "Email");
        System.out.println("------------------------------------------------------------------");
    }

    // Luu danh sach ra file text (CSV don gian)
    public void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                String line = s.getId() + "," +
                        s.getName() + "," +
                        s.getAge() + "," +
                        s.getGpa() + "," +
                        s.getEmail();
                bw.write(line);
                bw.newLine();
            }
            System.out.println("✅ Da luu du lieu vao file: " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("❌ Loi ghi file: " + e.getMessage());
        }
    }

    // Doc danh sach tu file
    public void loadFromFile() {
        students.clear();
        File f = new File(FILE_NAME);
        if (!f.exists()) {
            System.out.println("⚠️ Chua co file du lieu (" + FILE_NAME + ").");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                // id,name,age,gpa,email
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    try {
                        String id = parts[0];
                        String name = parts[1];
                        int age = Integer.parseInt(parts[2].trim());
                        double gpa = Double.parseDouble(parts[3].trim());
                        String email = parts[4];
                        students.add(new Student(id, name, age, gpa, email));
                    } catch (NumberFormatException ex) {
                        System.out.println("Dong loi (bo qua): " + line);
                    }
                }
            }
            System.out.println("✅ Da tai du lieu tu file, so sinh vien: " + students.size());
        } catch (IOException e) {
            System.out.println("❌ Loi doc file: " + e.getMessage());
        }
    }
}
