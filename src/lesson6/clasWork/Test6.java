package lesson6.clasWork;

public class Test6 {

    public static void main(String[] args){
        Cat cat1 = new Cat("Marsik","Black",1);
        Cat cat2 = new Cat("Marsik","Black",1);

        System.out.println("Cat1 =  Cat2" + (cat1 == cat2));
        System.out.println("cat1.equals(cat2)" + (cat1.equals(cat2)));

        Dog dog = new Dog("Alf","White",2,"Spaniel");



        System.out.println("------CAt section-------");
        cat1.printInfo();
        cat1.play();
        cat1.sleep();
        cat1.voice();

        System.out.println("-------Dog section-------");
        dog.printInfo();
        dog.voice();
        System.out.println(dog.getType());

//        System.out.println("-------Animal section-------");
//        Animal animal = new Animal("smth","red",22);
//        animal.printInfo();
    }

}
