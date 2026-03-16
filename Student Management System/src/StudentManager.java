import java.util.ArrayList;
import java.util.Collections;

class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();
    // Add student
    public void addStudent(Student student) {
        students.add(student);
    }
    // remove student by id
    public void removeStudent(int id) {
        Student toRemove = findStudent(id);
        if (toRemove != null) {
            students.remove(toRemove);
        }
    }
    // find student by id
    public Student findStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    // update student
    public void updateStudent(int id, String newName, int newAge, double newGrade) {
        Student student = findStudent(id);
        if (student != null) {
            student.setName(newName);
            student.setAge(newAge);
            student.setGrade(newGrade);
            System.out.println("Дані студента з ID " + id + " успішно оновлено.");
        } else {
            System.out.println("Помилка: студента з ID " + id + " не знайдено.");
        }
    }
    // sort grade
    public void sortByGrade() {
        Collections.sort (students, (s1, s2) -> Double.compare(s2.getGrade(), s1.getGrade()));
    }
    // print all student
    public void printAll() {
        for (Student s : students) {
           System.out.println(s);
        }
    }
}
