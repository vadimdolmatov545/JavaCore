package lesson6.homework;

public class Test {
    public static void main(String[] args) {

        Cat cat = new Cat("Борис",201,1);
        Cat cat1 = new Cat("Антон",199,1);
        Dog dog = new Dog("Альф",500,10);

        System.out.println("---------Cat section----------");
        cat.printInfo();
        cat.swimCat();
        cat.runCat();

        cat1.swimCat();
        cat1.runCat();


        System.out.println("---------Dog section----------");
        dog.printInfo();
        dog.swimDog();
        dog.runDog();
    }
}
