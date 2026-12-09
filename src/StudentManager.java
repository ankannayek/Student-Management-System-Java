import java.util.ArrayList;

/** Stores student records and performs CRUD operations. */
public final class StudentManager {
    private final ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        if (findIndex(student.getId()) >= 0) {
            throw new IllegalArgumentException("A student with that ID already exists.");
        }
        students.add(student);
    }

    public ArrayList<Student> listStudents() {
        return new ArrayList<>(students);
    }

    public Student findStudent(int id) {
        return students.get(requireIndex(id));
    }

    public void updateStudent(int id, String name, String course) {
        int index = requireIndex(id);
        // Validate the replacement before changing the list.
        Student updatedStudent = new Student(id, name, course);
        students.set(index, updatedStudent);
    }

    public void deleteStudent(int id) {
        students.remove(requireIndex(id));
    }

    private int requireIndex(int id) {
        int index = findIndex(id);
        if (index < 0) {
            throw new IllegalArgumentException("No student found with ID " + id + ".");
        }
        return index;
    }

    private int findIndex(int id) {
        for (int index = 0; index < students.size(); index++) {
            if (students.get(index).getId() == id) {
                return index;
            }
        }
        return -1;
    }
}
