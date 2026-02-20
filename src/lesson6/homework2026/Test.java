package lesson6.homework2026;

import lesson6.homework.Cat;
import lesson6.homework.Dog;

public class Test {
    public static void main(String[] args) {

        Cat cat = new Cat("Barsik",300,400);
        Dog dog = new Dog("Bim",300,400);
        Dog dog1 = new Dog("m",100,200);

        System.out.println("----------------Cat section-------------");
        cat.runCat();
        cat.printInfo();
        cat.swimCat();
        System.out.println("----------------Dog section-------------");
        dog.runDog();
        dog.swimDog();
        dog1.swimDog();
    }


}
