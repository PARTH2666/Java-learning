public class Inheritance {

    public static void main(String[] args) {

        Dog d = new Dog("Bob", 2);
        d.speak();
        System.out.println(d.getAge() + d.getname());
    }
}

class Animal {
    private String name;
    private int age;

    String getname() {
        return name;
    }

    int getAge() {
        return age;
    }

    void setName(String name) {
        this.name = name;
    }

    void setAge(int age) {
        this.age = age;
    }

    void speak() {
        System.out.println("...");
    }
}

class Dog extends Animal {

    Dog(String name, int age) {
        setName(name);
        setAge(age);
    }

    @Override
    void speak() {
        System.out.println("Barkkkkkk!");
    }

}