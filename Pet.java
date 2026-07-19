package ra.entity;

import java.util.Scanner;

public abstract class Pet {

    private String petId;
    private String petName;
    private int age;

    // Constructor không tham số
    public Pet() {
    }

    // Constructor đầy đủ tham số
    public Pet(String petId, String petName, int age) {
        this.petId = petId;
        this.petName = petName;
        this.age = age;
    }

    // Getter Setter
    public String getPetId() {
        return petId;
    }

    public void setPetId(String petId) {
        this.petId = petId;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Nhập dữ liệu
    public void inputData(Scanner scanner) {

        while (true) {
            System.out.print("Nhập mã thú cưng (C001 hoặc D001): ");
            petId = scanner.nextLine();

            if (petId.matches("[CD]\\d{3}")) {
                break;
            } else {
                System.out.println("Mã không hợp lệ!");
            }
        }

        while (true) {
            System.out.print("Nhập tên thú cưng (20-50 ký tự): ");
            petName = scanner.nextLine();

            if (petName.length() >= 20 && petName.length() <= 50) {
                break;
            } else {
                System.out.println("Tên phải từ 20-50 ký tự!");
            }
        }

        while (true) {
            System.out.print("Nhập tuổi: ");
            age = Integer.parseInt(scanner.nextLine());

            if (age > 0) {
                break;
            } else {
                System.out.println("Tuổi phải > 0");
            }
        }
    }

    // Hiển thị
    public void displayData() {

        System.out.println("-------------------------");
        System.out.println("Mã: " + petId);
        System.out.println("Tên: " + petName);
        System.out.println("Tuổi: " + age);

    }

    // Phương thức trừu tượng
    public abstract void speak();

}