package Part3;

import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();
        int choice;

        do {
            System.out.println("\n===== MENU QUẢN LÝ NHÂN VIÊN =====");
            System.out.println("1. Thêm nhân viên");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Tìm nhân viên theo mã");
            System.out.println("4. Cập nhật lương theo mã");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhập ID: "); String id = scanner.nextLine();
                    System.out.print("Nhập tên: "); String name = scanner.nextLine();
                    System.out.print("Nhập lương: "); double salary = scanner.nextDouble();
                    service.addEmployee(new Employee(id, name, salary));
                    pressEnterToContinue();
                    break;

                case 2:
                    service.displayAll();
                    pressEnterToContinue();
                    break;

                case 3:
                    System.out.print("Nhập mã NV cần tìm: ");
                    String findId = scanner.nextLine();
                    Employee emp = service.findById(findId);
                    if (emp != null) System.out.println("Kết quả: " + emp);
                    else System.out.println("Không tìm thấy nhân viên!");
                    pressEnterToContinue();
                    break;

                case 4:
                    System.out.print("Nhập mã NV cần cập nhật: ");
                    String upId = scanner.nextLine();
                    System.out.print("Nhập lương mới: ");
                    double newSalary = scanner.nextDouble();
                    if (service.updateSalary(upId, newSalary)) {
                        System.out.println("Cập nhật thành công!");
                    } else {
                        System.out.println("Thất bại: Không tìm thấy mã nhân viên!");
                    }
                    pressEnterToContinue();
                    break;

                case 0:
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
                    pressEnterToContinue();
            }
        } while (choice != 0);
    }

    public static void pressEnterToContinue() {
        String messagePrompt = "\nNhấn Enter để tiếp tục...";
        System.out.println(messagePrompt);
        scanner.nextLine();
    }
}