package lesson5.cat;

public class Ketty {

    private String name;

    private int age;

    private String color;

    public  Ketty (String name,int age,String color){
        this.name = name;
        this.age = age;
        this.color = color;
    }

    public void jump() {
        System.out.println(name + " подпрыгнул");
    }

    public void info(){
        System.out.println("Меня зовут " + name);
    }

    public  void Meow(){
        System.out.println(BuildMessage());
    }

    private String BuildMessage(){
        return "Его имя " + name;
    }



}
