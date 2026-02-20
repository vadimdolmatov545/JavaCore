package lesson6.homework2026;

public abstract class Animal {


    protected int maxSwimDistance;
    protected int maxRunDistance;

    protected int count;

    public Animal(int maxSwimDistance, int maxRunDistance){
        this.maxSwimDistance = maxSwimDistance;
        this.maxRunDistance = maxRunDistance;
        count++;
    }

    public abstract boolean swim(int distance);


    public abstract boolean run(int distance);

    public void printInfo(){
        System.out.println(this);

    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() +
                "{" +
                ", maxSwimDistance=" + maxSwimDistance +
                ", maxRunDistance=" + maxRunDistance +
                '}';
    }
}
