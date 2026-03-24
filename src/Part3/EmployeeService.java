package Part3;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeeService {
    private List<Employee> listEmployees = new ArrayList<>();

    public void addEmployee(Employee emp) {
        listEmployees.add(emp);
        System.out.println("Thêm nhân viên thành công!");
    }

    public void displayAll() {
        if (listEmployees.isEmpty()) {
            System.out.println("Danh sách trống.");
        } else {
            System.out.println("--- Danh sách nhân viên ---");
            listEmployees.stream().forEach(System.out::println);
        }
    }

    public Employee findById(String id) {
        return listEmployees.stream()
                .filter(e -> e.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    // Cập nhật lương theo mã (Sử dụng Stream)
    public boolean updateSalary(String id, double newSalary) {
        Optional<Employee> employee = listEmployees.stream()
                .filter(e -> e.getId().equalsIgnoreCase(id))
                .findFirst();

        if (employee.isPresent()) {
            employee.get().setSalary(newSalary);
            return true;
        }
        return false;
    }
}