package org.example.task1;

public class Dog extends Animal {
    private static int dogCount;
    public Dog(String name) {
        super(name);
        dogCount++;
    }
    public void run (int distance){
        if (distance < 0) {
            System.out.println("Дистанция не может быть отрицательной.");
        } else if (distance <= 500) {
            System.out.println(getName() + " пробежал " + distance + " м.");
        } else {
            System.out.println(getName() + " не смог пробежать " + distance + " м.");
        }
    }
    public void swim (int distance){
        if (distance < 0) {
            System.out.println("Дистанция не может быть отрицательной.");
        } else if (distance <= 10) {
            System.out.println(getName() + " проплыл " + distance + " м.");
        } else {
            System.out.println(getName() + " не смог проплыть " + distance + " м.");
        }
    }
    public static int getDogCount() {
        return dogCount;
    }

}
