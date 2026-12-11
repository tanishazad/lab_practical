package lab58_60;

public class StudentRecord {
    int id;
    String name;
    double marks;

    public StudentRecord(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toCSV() {
        return id + "," + name + "," + marks;
    }

    public static StudentRecord fromCSV(String line) {
        String[] parts = line.split(",");
        return new StudentRecord(Integer.parseInt(parts[0]), parts[1], Double.parseDouble(parts[2]));
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Marks: %.2f", id, name, marks);
    }
}
