package org.example.task1;

public class Animal {
    private String name;
    private static int animalCount;
    public Animal (String name){
        this.name = name;
        animalCount++;
    }
    public String getName(){
        return name;
    }
    public static int getAnimalCount(){
        return animalCount;
    }
}
