package ra.presentation;

import ra.entity.Cat;
import ra.entity.Dog;
import ra.entity.Pet;

import java.util.Scanner;

public class PetManagement {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Pet[] pets = new Pet[100];
        int count = 0;

        int choice;

        do {

            System.out.println("\n************* QUẢN LÝ THÚ CƯNG *************");
            System.out.println("1. Hiển thị danh sách thú cưng");
            System.out.println("2. Thêm thú cưng");
            System.out.println("3. Gọi tiếng kêu");
            System.out.println("4. Xóa thú cưng");
            System.out.println("5. Tìm thú cưng theo tên");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn: ");

            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:

                    if (count == 0) {
                        System.out.println("Danh sách rỗng!");
                    } else {
                        for (int i = 0; i < count; i++) {
                            pets[i].displayData();
                        }
                    }

                    break;

                case 2:

                    System.out.println("1. Thêm Dog");
                    System.out.println("2. Thêm Cat");
                    System.out.print("Lựa chọn: ");

                    int type = Integer.parseInt(scanner.nextLine());

                    if (type == 1) {

                        pets[count] = new Dog();
                        pets[count].inputData(scanner);
                        count++;

                    } else if (type == 2) {

                        pets[count] = new Cat();
                        pets[count].inputData(scanner);
                        count++;

                    } else {

                        System.out.println("Không hợp lệ!");

                    }

                    break;

                case 3:

                    if (count == 0) {

                        System.out.println("Không có thú cưng.");

                    } else {

                        for (int i = 0; i < count; i++) {

                            pets[i].displayData();

                            System.out.print("Tiếng kêu: ");

                            pets[i].speak();

                            System.out.println();

                        }

                    }

                    break;

                case 4:

                    System.out.print("Nhập mã thú cưng cần xóa: ");

                    String deleteId = scanner.nextLine();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {

                        if (pets[i].getPetId().equals(deleteId)) {

                            for (int j = i; j < count - 1; j++) {

                                pets[j] = pets[j + 1];

                            }

                            pets[count - 1] = null;

                            count--;

                            found = true;

                            System.out.println("Đã xóa.");

                            break;

                        }

                    }

                    if (!found) {

                        System.out.println("Không tìm thấy mã.");

                    }

                    break;

                case 5:

                    System.out.print("Nhập tên cần tìm: ");

                    String name = scanner.nextLine();

                    int total = 0;

                    for (int i = 0; i < count; i++) {

                        if (pets[i].getPetName().toLowerCase()
                                .contains(name.toLowerCase())) {

                            pets[i].displayData();

                            total++;

                        }

                    }

                    System.out.println("Tìm thấy " + total + " thú cưng.");

                    break;

                case 6:

                    System.out.println("Thoát chương trình.");

                    break;

                default:

                    System.out.println("Lựa chọn không hợp lệ.");

            }

        } while (choice != 6);

        scanner.close();

    }

}