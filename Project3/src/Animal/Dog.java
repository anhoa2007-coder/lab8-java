package Animal;

public class Dog extends Animal {
    private String breed;

    public Dog(String name, int age, String color, String breed) {
        super(name, age, color);
        this.breed = breed;
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": Gau Gau!! (woof woof)");
    }

    @Override
    public void eat() {
        System.out.println(name + " dang an xuong ga!");
    }

    public void fetch() {
        System.out.println(name + " dang chay di nhat bong!");
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("  -> Loai: Cho | Giong: " + breed);
    }
}