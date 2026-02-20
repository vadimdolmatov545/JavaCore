package lesson6.homework2026;

public class Cat extends Animal{

    public static final int DEFAULT_MAX_RUN_DISTANCE = 200;
    public static final int DEFAULT_MAX_SWIM_DISTANCE = 150;




    private static int count;

    public static int getCount(){
        return count;

    }



    public Cat(int maxSwimDistance, int maxRunDistance){
        super(maxSwimDistance, maxRunDistance);
        count++;
    }

    public Cat(){
        this(DEFAULT_MAX_RUN_DISTANCE, DEFAULT_MAX_SWIM_DISTANCE);

    }

    @Override
    public boolean run (int distance) {
        if (this.maxRunDistance >= distance) {
            System.out.printf("Кот пробежал дистанцию %d. Max = %d%n",
                    distance, maxRunDistance);
            return true;
        }

        System.out.printf("Кот не смог пробежать дистанцию %d. Max = %d%n",
                distance, maxRunDistance);
        return false;

    }

    public boolean swim (int distance){

        System.out.println("Коты не умеют плавать.");

        return false;
    }
}
