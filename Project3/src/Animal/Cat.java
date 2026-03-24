package Animal;

public class Cat extends Animal {
    private boolean isIndoor;

    public Cat(String name, int age, String color, boolean isIndoor) {
        super(name, age, color);
        this.isIndoor = isIndoor;
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": Meoww~ (meo meo)");
    }

    @Override
    public void eat() {
        System.out.println(name + " dang an ca hoi!");
    }

    public void purr() {
        System.out.println(name + " dang keu gu gu de thuong~");
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("  -> Loai: Meo | Song " + (isIndoor ? "trong nha" : "ngoai troi"));
    }
}