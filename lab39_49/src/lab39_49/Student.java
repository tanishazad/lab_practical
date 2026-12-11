package lab39_49;

public class Student {
    int id;
    String name;
    String course;
    double marks;

    public Student(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return String.format("Student{id=%d, name='%s', course='%s', marks=%.2f}", id, name, course, marks);
    }
}