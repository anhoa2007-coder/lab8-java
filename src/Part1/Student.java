package Part1;
import java.util.Objects;

public class Student {
    private String id;
    private String name;
    private StudentType type;

    public Student(String id, String name, StudentType type) {
        this.id = Objects.requireNonNull(id, "ID không được null");
        this.type = Objects.requireNonNull(type, "Loại SV không được null");
        
        if (!StudentType.isValidName(name)) {
            throw new IllegalArgumentException("Tên '" + name + "' chứa ký tự lạ!");
        }
        this.name = name;
    }

    // Các Getter giữ nguyên...
    @Override
    public String toString() {
        return String.format("ID: %-7s | Tên: %-15s | %s", id, name, type.getDescription());
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public StudentType getType() { return type; }
}