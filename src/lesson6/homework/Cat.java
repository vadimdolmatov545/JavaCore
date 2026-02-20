package lesson6.homework;

public class Cat extends Animal{
    public Cat(String name,int run,int swim){

        super(name,run,swim);

    }

    public void runCat(){
        if (run <= 200){
            System.out.println("Кот " + name + " пробежал " + run + " метров." );
        }
        else {
            System.out.println( "Кот " + name + " не может пробежать больше 200 м");
        }
    }




    public void swimCat(){
        if (swim >= 0)
            System.out.println( "Кот " + name + " не умеет плавать");

    }


    @Override
    public String toString() {
        return "Cat{" +
                "name='" + name + '\'' +
                ", run=" + run +
                ", swim=" + swim +
                '}';
    }
}
