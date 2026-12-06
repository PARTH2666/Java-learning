public class SchoolDemo {
    public static void main(String[] args) {
        Student s1 = new Student("Rahul");      // create an object
       

        // Student s2 = new Student();
        // s2.name = "Priya";
        // s2.age = 19;
        // s2.marks = 88.0;

        s1.introduce();                  // call a method on s1
        // s2.introduce();
        System.out.println(s1.hasPassed());    // true
    }
}

class Student {
    String name;
    int age;
    double marks;

    void introduce() {
        System.out.println("Hi, I am " + name + ", age " + age + ", marks: " + marks);
    }

    boolean hasPassed() {
        return marks >= 40;
    }

    Student(String name, int age, double marks){
       this.name = name;
       this.age = age;
       this.marks = marks;
    }

    Student(String name, int age){
         this(name, age, 75.5);
    }

    Student(String name){
       this(name, 20);
    }
}

