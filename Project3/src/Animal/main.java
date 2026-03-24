package Animal;

public class main {
    public main(String[] args) {

        System.out.println("========================================");
        System.out.println("   CHUONG TRINH QUAN LY THU CUNG");
        System.out.println("========================================\n");

        Cat cat1 = new Cat("Mimi", 2, "Trang", true);
        Cat cat2 = new Cat("Tom", 3, "Xam", false);
        Dog dog1 = new Dog("Buddy", 4, "Vang", "Golden Retriever");
        Dog dog2 = new Dog("Rex", 5, "Den", "Labrador");

        Animal[] animals = { cat1, cat2, dog1, dog2 };

        System.out.println("DANH SACH THU CUNG:");
        System.out.println("----------------------------------------");
        for (Animal a : animals) {
            a.showInfo();
            System.out.println();
        }

        System.out.println("AM THANH CUA CAC THU CUNG:");
        System.out.println("----------------------------------------");
        for (Animal a : animals) {
            a.makeSound();
        }

        System.out.println("\nGIO AN:");
        System.out.println("----------------------------------------");
        for (Animal a : animals) {
            a.eat();
        }

        System.out.println("\nHANH DONG DAC BIET:");
        System.out.println("----------------------------------------");
        cat1.purr();
        cat2.purr();
        dog1.fetch();
        dog2.fetch();

        System.out.println("\nGIO NGU:");
        System.out.println("----------------------------------------");
        for (Animal a : animals) {
            a.sleep();
        }

        System.out.println("\n========================================");
        System.out.println("         KET THUC CHUONG TRINH");
        System.out.println("========================================");
    }
}