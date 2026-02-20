package lesson7;

public class Test7 {
    public static void main(String[] args) {
        Cat cat = new Cat("111",100,20);
        Plate plate = new Plate(200);
        plate.info();
        cat.eat(plate);
        plate.info();
        cat.canEat();
    }

}
