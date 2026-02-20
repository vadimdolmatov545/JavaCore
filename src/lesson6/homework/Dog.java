package lesson6.homework;

public class Dog extends Animal {


    public Dog (String name, int run, int swim){
        super(name, run, swim);
    }

   public void runDog(){
       if (run <= 500){
           System.out.println("Собака " + name + " пробежала " + run + " метров." );
       }
       else {
           System.out.println( "Собака " + name + " не может пробежать больше 500 м");
       }
   }




    public void swimDog(){
        if (swim <= 10){
            System.out.println("Собака " + name + " проплыла " + swim + " метров." );
        }
        else {
            System.out.println( "Собака " + name + " не может плыть больше 10 м");
        }
    }





    @Override
    public String toString() {
        return "Dog{" +
                "name='" + name + '\'' +
                ", run=" + run +
                ", swing=" + swim +
                '}';
    }
}
