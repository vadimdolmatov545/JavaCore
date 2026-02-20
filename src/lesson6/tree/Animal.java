package lesson6.tree;

public abstract class Animal {

    protected  int maxRunDistance;
    protected  int maxJumpHeight;
    protected  int maxSwimDistance;

    private static int count;

    public static int getCount(){
        return count;
    }


    public Animal(int maxRunDistance,int maxJumpHeight,int maxSwimDistance){
        this.maxRunDistance = maxRunDistance;
        this.maxJumpHeight = maxJumpHeight;
        this.maxSwimDistance = maxSwimDistance;
        count++;
    }

    public  abstract boolean run(int distance);
    public  abstract boolean swim(int distance);
    public  abstract boolean jump(int height);

    private void printInfo(){
        System.out.println(this);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + '{' +
                "maxRunDistance=" + maxRunDistance +
                ", maxJumpHeight=" + maxJumpHeight +
                ", maxSwimDistance=" + maxSwimDistance +
                '}';
    }
}
