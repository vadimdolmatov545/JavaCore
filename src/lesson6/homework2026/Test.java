package lesson6.homework2026;

import java.util.Random;

public class Test {
    public static void main(String[] args) {

        Animal [] participants = prepareParticipants();
        playGame(participants);

    }

    private static Animal[] prepareParticipants(){
        return new Animal[] {
                new Cat(),
                new Dog(),
                new Cat(500 , 200),
                new Dog(100 , 400)
        };
    }

    private static void playGame(Animal [] participants) {
        Random random = new Random();

        for (Animal participant : participants) {
            participant.printInfo();
            System.out.println(participant.run(random.nextInt(500)));
            System.out.println(participant.swim(random.nextInt(100)));
            System.out.println();

        }
        System.out.println(Dog.getCount());
        System.out.println(Cat.getCount());
    }

}
