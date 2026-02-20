package lesson5.homework;

public class Worker {

    private String name;

    private int salary;

    private int age;

    private String number;

    public Worker (String name,int salary,int age,String number){
        this.name = name;
        this.salary = salary;
        this.age = age;
        this.number = number;
    }

    public String correctAge (){
        if (age < 18){
            return ("Работник не совершеннолетний ");
        }
        return null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {

        this.number = number;
    }

    public void info(){

        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Worker{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                ", age=" + age +
                ", number=" + number +
                '}';
    }
}
