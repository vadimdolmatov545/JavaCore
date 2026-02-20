package lesson5.cat;

public class catTest {
    public static void main(String[] args) {
        Cat cat1 = new Cat("Kot","white",2);


        Cat cat2 = new Cat();
        cat2.setName ("Boris");
        cat2.setColor ("black");
        cat2.setAge (16);

        System.out.println(cat1.getName());
        System.out.println(cat2.getName());
        cat2.meow();

        Cat cat3 = cat2;
        cat3.setAge(100);
        System.out.println(cat2.getAge());
    }
}
