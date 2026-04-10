package org.example.task1;

public class Cat extends Animal {
    private static int catCount;
    private boolean satiety;
    private int appetite;
    public Cat(String name, int appetite) {
        super(name);
        this.appetite = appetite;
        satiety = false;
        catCount++;
    }
    public void run (int distance){
        if (distance < 0){
            System.out.println( "Дистанция не может быть отрицательной." );
        } else if (distance <= 200) {
            System.out.println( getName() +  " пробежал " + distance + " м." );
        } else {
            System.out.println(getName() + " не смог пробежать " + distance + " м.");
        }
    }
    public void swim (int distance){
        if (distance < 0) {
            System.out.println("Дистанция не может быть отрицательной.");
        } else {
            System.out.println(getName() + " не умеет плавать.");
        }
    }
    public void eat(Bowl bowl) {
        if (bowl.decreaseFood(appetite)) {
            satiety = true;
            System.out.println(getName() + " поел.");
        } else {
            System.out.println(getName() + " не поел. Недостаточно еды в миске.");
        }
    }
    public void printSatiety() {
        System.out.println(getName() + ": сытость = " + satiety);
    }
    public static int getCatCount() {
        return catCount;
    }
}
