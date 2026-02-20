package lesson6.lesson6;

public class Dog extends Animal {

    private String type;

    public Dog(String name, String color, int age, String type) {
        super(name, color, age);
        this.type = type;
    }

    public  void printInfo(){
//        String info = String.format("Name: %s color: %s age: %d", name, color, age );
//        System.out.println(info);
        System.out.println(toString());
    }


    public String getType() {
        return type;
    }

    public void voice () {
        System.out.println("gaw");
    }

//    public String toString() {
//        return "Dog{" +
//                "name='" + name + '\'' +
//                ", color='" + getColor() + '\'' +
//                ", age=" + age +
//                '}';
//    }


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
