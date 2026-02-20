package lesson5.homework;

public class Employee {
    private String name;
    private String surname;
    private String lastname;
    private String post;
    private String email;
    private int numberPhone;
    private int salary;
    private int age;




    public Employee(String name,String surname,String lastname,String post,
                    String email, int numberPhone,int salary, int age){
        this.name = name;
        this.lastname = lastname;
        this.surname = surname;
        this.post = post;
        this.email = email;
        this.numberPhone = numberPhone;
        this.salary = salary;
        this.age = age;


    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getNumberPhone() {
        return numberPhone;
    }

    public void setNumberPhone(int numberPhone) {
        this.numberPhone = numberPhone;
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



    public void info(){

        System.out.println(this);

//        System.out.println("ФИО сотрудника :" + name + " " + surname + " " +
//                lastname + " .");
//        System.out.println( "должность : " + post + " email : " + email);
//        System.out.println("номер телефона :" + numberPhone + " зп : " + salary
//                + " руб." + " возраст : " + age);

    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", lastname='" + lastname + '\'' +
                ", post='" + post + '\'' +
                ", email='" + email + '\'' +
                ", numberPhone=" + numberPhone +
                ", salary=" + salary +
                ", age=" + age +
                '}';
    }
}
