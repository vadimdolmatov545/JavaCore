package lesson5.cat;

public class Cat {
    private String name;
    private String color;
    private int age;

    public  Cat(String name, String color,int age){
        this.name = name;
        this.color = color;
        this.age = age;
    }

    public Cat (String name){
        this(name, "red", 1);

    }

    public Cat (){
        this("Arik");
    }

    public void meow() {

        System.out.println(buildMeowMessage());
    }


    private String buildMeowMessage() {

        return name + " said 'Meow!'";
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
}
