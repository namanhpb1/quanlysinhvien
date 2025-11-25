package qlsv;

public class Student {
    private String id;
    private String name;
    private int age;
    private double gpa;
    private String email;

    public Student() {
    }

    public Student(String id, String name, int age, double gpa, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gpa = gpa;
        this.email = email;
    }

    // Getter & Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format("%-10s %-20s %-5d %-5.2f %-25s",
                id, name, age, gpa, email);
    }
}
