public class Student {
    private String name;
    private int age;
    private double grade;
    private int id;

    Student(String name,int age, double grade, int id) {
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public double getGrade() {
        return grade;
    }
    public int getId() {
        return id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setGrade(double grade) {
        this.grade = grade;
    }
    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        
        return "Name: " + name + " age: " + age + " , your grade " + grade + " and your id " + id;
    }
}