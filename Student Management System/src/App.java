import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
       Scanner scanner = new Scanner(System.in);
       StudentManager manager = new StudentManager();
       int choice;
       
        do {
        System.out.println("\n1. Add Student");
        System.out.println("\n2. Remove Student");
        System.out.println("\n3. Find Student");
        System.out.println("\n4. Update Student");
        System.out.println("\n5. Sort Student by Grade");
        System.out.println("\n0. Exit");
         
        choice = scanner.nextInt();

            switch (choice) {
                case 1: {
                    System.out.println("Name: ");
                    String name = scanner.next();
                    System.out.println("Age: ");
                    int age = scanner.nextInt();
                    System.out.println("Grade: ");
                    double grade = scanner.nextDouble();
                    System.out.println("ID: ");
                    int id = scanner.nextInt();
                    manager.addStudent(new Student(name, age, grade, id));
                    System.out.println("Student append");
                    break;
                }
                case 2: {
                    System.out.println("Enter your id: ");
                    int id = scanner.nextInt();
                    manager.removeStudent(id);
                    break;
                }
                case 3: {
                    System.out.println("Enter your id: ");
                    int id = scanner.nextInt();
                    Student found = manager.findStudent(id);
                    if (found != null) {
                        System.out.println(found);
                    } else {
                        System.out.println("Студента не знайдено!");
                    }
                    break;
                }
                case 4: {
                    System.out.println("Enter id: ");
                    int id = scanner.nextInt();
                    System.out.println("New name: ");
                    String name = scanner.next();
                    System.out.println("New age: ");
                    int age = scanner.nextInt();
                    System.out.println("New grade: ");
                    double grade = scanner.nextDouble();
                    manager.updateStudent(id, name, age, grade);
                    break;
                }
                case 5: 
                    manager.sortByGrade();
                    manager.printAll();
                    break;
                case 0:
                    System.out.println("До побачення!");
                    break;
            }
        } while (choice != 0);
    }
}
