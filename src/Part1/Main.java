package Part1;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Student> studentList = new ArrayList<>();

        // Nạp dữ liệu an toàn
        safeAdd(studentList, "SV001", "Nguyễn Văn A", StudentType.REGULAR);
        safeAdd(studentList, "SV002", "Trần Thị B", StudentType.PART_TIME);
        safeAdd(studentList, "SV001", "Trùng Mã", StudentType.REGULAR); // Sẽ bị chặn
        safeAdd(studentList, "SV003", "Admin123", StudentType.INTERNATIONAL); // Sẽ bị chặn

        System.out.println("\n=== THỐNG KÊ NHANH ===");
        // Đếm chỉ với 1 dòng code!
        Map<StudentType, Long> stats = studentList.stream()
            .collect(Collectors.groupingBy(Student::getType, Collectors.counting()));

        stats.forEach((type, count) -> 
            System.out.println(type.getDescription() + ": " + count));
    }

    public static void safeAdd(List<Student> list, String id, String name, StudentType type) {
        try {
            // Kiểm tra trùng mã (Dùng Stream để tìm cực nhanh)
            if (list.stream().anyMatch(s -> s.getId().equalsIgnoreCase(id))) {
                System.out.println("❌ Lỗi: Trùng mã " + id);
                return;
            }
            list.add(new Student(id, name, type));
            System.out.println("✅ Đã thêm: " + name);
        } catch (Exception e) {
            System.out.println("❌ Chặn dữ liệu lỗi: " + e.getMessage());
        }
    }
}