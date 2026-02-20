package lesson6.homework2026;

public class Dog extends Animal {

    protected final String type;

    public Dog(String name, String color, int age, int swimDistance, int runDistance, String type){
        super(name, color, age, swimDistance, runDistance);
        this.type = type;
    }

    @Override
    public void swim() {
        if (swimDistance <= 0){
            System.out.println(" Собака " + name + " проплыла " + swimDistance + " метров");
        } else
            System.out.println(" Собака " + name + " не может проплыть более 10 метров ");


    }

    @Override
    public void run() {
        if (runDistance <= 500){
            System.out.println(" Собака " + name + " пробежала " + runDistance + " метров");
        } else
            System.out.println(" Собака " + name + " не может пробежать более 500 метров ");

    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "type='" + type + '\'' +
                ", name='" + name + '\'' +
                ", color='" + color + '\'' +
                ", age=" + age +
                ", swimDistance=" + swimDistance +
                ", runDistance=" + runDistance +
                '}';
    }
}
