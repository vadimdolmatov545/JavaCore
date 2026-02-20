package lesson6.clasWork;

public class Test62 {
    public static void main(String[] args) {

        Animal cat = new Cat("Marsik","Black",1);
        Animal dog = new Dog("Alf","White",2,"Spaniel");


        ((Cat) cat).sleep();
        System.out.println(cat instanceof Cat);

//        sayVoice(dog);

    }

//    private static void sayVoice(Animal animal) {
//        animal.voice();
//    }

}
