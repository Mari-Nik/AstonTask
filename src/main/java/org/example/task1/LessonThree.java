package org.example.task1;

public class LessonThree {
    public static void main(String[] args) {
        Dog dog1 = new Dog("Бобик");
        Dog dog2 = new Dog("Шарик");

        Bowl bowl = new Bowl(30);

        Cat[] cats = {
                new Cat("Барсик", 10),
                new Cat("Мурзик", 15),
                new Cat("Рыжик", 20)
        };
        int[] runDistances = {100, 180, 250};
        int[] swimDistances = {5, 3, 7};

        dog1.run(150);
        dog1.swim(8);

        dog2.run(600);
        dog2.swim(15);

        for (int i = 0; i < cats.length; i++) {
            cats[i].run(runDistances[i]);
            cats[i].swim(swimDistances[i]);
        }

        System.out.println();

        for (Cat cat : cats) {
            cat.eat(bowl);
        }

        System.out.println();

        for (Cat cat : cats) {
            cat.printSatiety();
        }

        System.out.println("Еды осталось: " + bowl.getFood());
        System.out.println("Собак: " + Dog.getDogCount());
        System.out.println("Котов: " + Cat.getCatCount());
        System.out.println("Животных: " + Animal.getAnimalCount());
    }
}
