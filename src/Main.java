import java.util.HashMap;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Map<Integer, String> students = new HashMap<>();


        manager.addStudent(students, 1, "Alice");
        manager.addStudent(students, 3, "Bob");


        manager.addStudent(students, -2, "John");


        manager.addStudent(students, 4, "");


        manager.addStudent(null, 5, "Chris");


        manager.sortStudents(students);


        manager.searchStudent(students, 1);
        manager.searchStudent(students, 10);


        manager.removeStudent(students, 3);
        manager.removeStudent(students, 10);


        manager.findStudentWithHighestId(students);
        manager.findStudentWithLowestId(students);
    }
}