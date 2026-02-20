package lesson6.homework;

public abstract class Animal {
    protected String name;
    protected int run;
    protected int swim;
    

    public Animal (String name,int run, int swim){
        this.name = name;
        this.run = run;
        this.swim = swim;
    }

    public void printInfo(){

        System.out.println(toString());
    }

    public String getName() {

        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    public int getRun(){

        return run;
    }

    public void setRun(int run){

        this.run = run;
    }

    public int getSwim(){

        return swim;
    }

    public void setSwim(int swing){

        this.swim = swim;
    }


    @Override
    public String toString() {
        return "Animal{" +
                "name='" + name + '\'' +
                ", run=" + run +
                ", swim=" + swim +
                '}';
    }







}
