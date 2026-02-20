package lesson6.homework2026;

public abstract class Animal {

    protected String name;
    protected String color;
    protected int age;
    protected int swimDistance;
    protected int runDistance;

    public Animal(String name,String color,int age,int swimDistance,int runDistance){
        this.name = name;
        this.color = color;
        this.age = age;
        this.swimDistance = swimDistance;
        this.runDistance = runDistance;
    }

    public String getName() {
        return name;

    }

    public String getColor() {
        return color;

    }

    public int getAge() {
        return age;

    }

    public void setName(String name) {
        this.name = name;

    }

    public void setColor(String color) {
        this.color = color;

    }

    public void setAge(int age) {
        this.age = age;

    }

    public int getSwimDistance() {
        return swimDistance;
    }

    public int getRunDistance() {
        return runDistance;
    }

    public void setSwimDistance(int swimDistance) {
        this.swimDistance = swimDistance;
    }

    public void setRunDistance(int runDistance) {
        this.runDistance = runDistance;
    }

    public void printInfo(){
        System.out.println(toString());

    }

    public abstract void swim();

    public abstract void run();


    @Override
    public String toString() {
        return "Animal{" +
                "name='" + name + '\'' +
                ", color='" + color + '\'' +
                ", age=" + age +
                '}';
    }
}
