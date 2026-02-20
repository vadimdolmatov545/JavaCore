package lesson6.homework2026;

public class Cat extends Animal {

    protected final String type;

    public Cat(String name, String color, int age, int swimDistance, int runDistance, String type){
        super(name, color, age, swimDistance, runDistance);
        this.type = type;
    }

    @Override
    public void swim() {
        if (swimDistance > 0){
            System.out.println( " кот " + name + " не умеет плавать");
        }

    }

    @Override
    public void run() {
        if (runDistance <= 200){
            System.out.println(" кот " + name +" пробежал " + runDistance + " метров ");
        } else System.out.println( " Кот не может бежать более 200 метров");

    }

    @Override
    public String toString() {
        return "Cat{" +
                "type='" + type + '\'' +
                ", name='" + name + '\'' +
                ", color='" + color + '\'' +
                ", age=" + age +
                ", swimDistance=" + swimDistance +
                ", runDistance=" + runDistance +
                '}';
    }
}
