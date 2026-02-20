package lesson6.lesson6;

public class Test6 {

    public static void main(String[] args) {
        Dog dog = new Dog("Alf","black",3,"sheepdog");
        Cat cat = new Cat("Barsik","red",2);

        System.out.println("--- Cat Section ---");
        cat.printInfo();
        cat.play();
        cat.sleep();
        cat.voice();

        System.out.println("--- Dog Section ---");
        dog.printInfo();
        System.out.println(dog.getType());

        System.out.println("--- Animal Section ---");
//        Animal animal = new Animal("ss","red",21);
    }

}
