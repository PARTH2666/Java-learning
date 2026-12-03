public class SchoolDemo {
    public static void main(String[] args) {
        Student s1 = new Student();      // create an object
        s1.name = "Rahul";               // set its fields with the dot operator
        s1.age = 20;
        s1.marks = 72.5;

        Student s2 = new Student();
        s2.name = "Priya";
        s2.age = 19;
        s2.marks = 88.0;

        s1.introduce();                  // call a method on s1
        s2.introduce();
        System.out.println(s1.hasPassed());    // true
    }
}

class Student {
    String name;
    int age;
    double marks;

    void introduce() {
        System.out.println("Hi, I am " + name + ", age " + age);
    }

    boolean hasPassed() {
        return marks >= 40;
    }
}