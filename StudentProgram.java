class Student {

    String name;
    int age;
    String course;

    
    public Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println();
    }
}

public class StudentProgram {

    public static void main(String[] args) {

        System.out.println("Student Information");
        System.out.println("-------------------");

        
        Student student1 = new Student("Apple Sebios", 20, "BSIT");
        Student student2 = new Student("Wakwak Santos", 21, "BSCS");

        
        student1.displayInfo();
        student2.displayInfo();
    }
}
