class Student {
    String name;
    int marks;

    Student(String n, int m) {
        name = n;
        marks = m;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

public class jvm {
    public static void main(String[] args) {

        Student s1 = new Student("pravalika", 90);
        Student s2 = new Student("nikhil", 85);

        s1.display();
        s2.display();
    }
}

