package lesson6.homework2;

public class Animal {
    protected String name;
    protected String color;
    protected int age;

    protected static final int  LENGTH = 0;



    public Animal(String name,String color,int age){
        this.name = name;
        this.color = color;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void info(){
        System.out.println(toString());
    }


    public void run(int LENGTH){
        System.out.println(getName() + " пробежал " + LENGTH + " метров.");

    }

    public void swim(int i){
        System.out.println(getName() + " проплыл ");

    }

    @Override
    public String toString() {
        return "Animal{" +
                "name='" + name + '\'' +
                ", color='" + color + '\'' +
                ", age=" + age +
                '}';
    }


}
