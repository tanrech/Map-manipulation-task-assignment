import java.util.Map;
import java.util.TreeMap;

public class StudentManager {
    public void addStudent(Map<Integer, String> students, int studentId, String name) {
        try {
            if (students == null) {
                throw new NullPointerException("Student map is null");
            }
            if (studentId <= 0) {
                throw new IllegalArgumentException("Student ID cannot be negative or zero!");
            }
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Student name cannot be empty!");
            }

            students.put(studentId, name);
            System.out.println("Student added: ID = " + studentId + ", Name = " + name);

        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Add operation attempted.");
        }
    }

    public void sortStudents(Map<Integer, String> students) {
        try {
            if (students == null) {
                throw new NullPointerException("Student map is null");
            }
            TreeMap<Integer, String> sorted = new TreeMap<>(students);
            System.out.println("Students sorted by ID: " + sorted);

        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void searchStudent(Map<Integer, String> students, int studentId) {
        try {
            if (students == null) {
                throw new NullPointerException("Student map is null");
            }
            if (students.containsKey(studentId)) {
                System.out.println("Student found: ID = " + studentId +
                        ", Name = " + students.get(studentId));
            } else {
                System.out.println("Student not found.");
            }
        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void removeStudent(Map<Integer, String> students, int studentId) {
        try {
            if (students == null) {
                throw new NullPointerException("Student map is null");
            }
            if (students.remove(studentId) != null) {
                System.out.println("Student removed with ID: " + studentId);
            } else {
                System.out.println("Student not found.");
            }
        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void findStudentWithHighestId(Map<Integer, String> students) {
        try {
            if (students == null || students.isEmpty()) {
                throw new IllegalArgumentException("No students available");
            }
            int maxId = new TreeMap<>(students).lastKey();
            System.out.println("Highest ID Student: ID = " + maxId +
                    ", Name = " + students.get(maxId));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void findStudentWithLowestId(Map<Integer, String> students) {
        try {
            if (students == null || students.isEmpty()) {
                throw new IllegalArgumentException("No students available");
            }
            int minId = new TreeMap<>(students).firstKey();
            System.out.println("Lowest ID Student: ID = " + minId +
                    ", Name = " + students.get(minId));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
