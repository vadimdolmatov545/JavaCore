package lesson6.homework2026;

public class Dog extends Animal{

    public static final int DEFAULT_MAX_RUN_DISTANCE = 200;
    public static final int DEFAULT_MAX_SWIM_DISTANCE = 150;

    private static int count;

    public static int getCount(){
        return count;
    }



    public Dog(int maxSwimDistance, int maxRunDistance){
        super(maxSwimDistance, maxRunDistance);
        count++;
    }

    public Dog(){
        this(DEFAULT_MAX_RUN_DISTANCE,DEFAULT_MAX_SWIM_DISTANCE);
    }

    @Override
    public boolean run (int distance) {
        if (this.maxRunDistance >= distance) {
            System.out.printf("Собака пробежала дистанцию %d. Max = %d%n",
                    distance, maxRunDistance);
            return true;
        }

        System.out.printf("Собака не смогла пробежать дистанцию %d. Max = %d%n",
                distance, maxRunDistance);
        return false;

    }

    public boolean swim (int distance){
        if (this.maxSwimDistance >= distance){
            System.out.printf("Собака пропылала дистанцию %d. Max = %d%n",
                    distance, maxSwimDistance);
            return true;
        }

        System.out.printf("Собака не смогла проплыть дистанцию %d. Max = %d%n",
                                distance, maxSwimDistance);

        return false;
    }
}
