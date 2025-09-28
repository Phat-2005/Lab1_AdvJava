package Task3;

public class Student {
    private String id;
    private String name;
    private double grade;

    // Constructor
    public Student(String id, String name, double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    // Display student info
    @Override
    public String toString() {
        return "Student{" +
                "ID:'" + id + '\'' + ", Name:'" + name + '\'' + ", Grade:" + grade +'}';
    }
}
