package Part1;

public enum StudentType {
    REGULAR("Sinh viên chính quy"),
    PART_TIME("Sinh viên vừa học vừa làm"),
    INTERNATIONAL("Sinh viên quốc tế");

    private final String description;

    StudentType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    // Hàm bổ trợ kiểm tra tên hợp lệ (Không số, không ký tự đặc biệt)
    public static boolean isValidName(String name) {
        return name != null && name.matches("^[\\p{L} ]+$");
    }
}