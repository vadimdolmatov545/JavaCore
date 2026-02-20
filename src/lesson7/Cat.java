package lesson7;

public class Cat {

    private String name;
    private int appetite;
    private int satiety;

    public Cat(String name, int appetite,int satiety) {
        this.name = name;
        this.appetite = appetite;
        this.satiety = satiety;
    }

//    public String getName() {
//        return name;
//    }
//    public int getAppetite() {
//        return appetite;
//    }
//    public void setName(String name) {
//        this.name = name;
//    }


    public void eat(Plate plate){
        System.out.println(" Кот начал есть");
        plate.decreaseFood(appetite);
    }

    public boolean canEat(int satiety) {
        satiety = 0;
        if (this.satiety > appetite) {
            System.out.println(" Кот не голоден");
        } return true;

    }








    }






