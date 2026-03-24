package Animal;

public class Animal {
    protected String name;
    protected int age;
    protected String color;

    public Animal(String name, int age, String color) {
        this.name = name;
        this.age = age;
        this.color = color;
    }

    public void eat() {
        System.out.println(name + " dang an...");
    }

    public void sleep() {
        System.out.println(name + " dang ngu...");
    }

    public void makeSound() {
        System.out.println(name + " tao ra am thanh...");
    }

    public void showInfo() {
        System.out.println("Ten: " + name + " | Tuoi: " + age + " | Mau: " + color);
    }

    public String getName() { return name; }
}