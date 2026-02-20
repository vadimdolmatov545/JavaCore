package lesson6.clasWork;

public class Dog extends Animal {

    private final String type;


    public Dog (String name, String color, int age, String type) {
        super(name, color, age);
        this.type = type;
    }

    public void voice(){

         System.out.println(" Bark! ");
    }

    public String getType(){

        return type;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "type='" + type + '\'' +
                ", name='" + name + '\'' +
                ", color='" + color + '\'' +
                ", age=" + age +
                '}';
    }
}

