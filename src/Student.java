/** Represents one student record. */
public final class Student {
    private final int id;
    private final String name;
    private final String course;

    public Student(int id, String name, String course) {
        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be positive.");
        }
        if (name.trim().isEmpty() || course.trim().isEmpty()) {
            throw new IllegalArgumentException("Name and course are required.");
        }
        this.id = id;
        this.name = name.trim();
        this.course = course.trim();
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Course: " + course;
    }
}
