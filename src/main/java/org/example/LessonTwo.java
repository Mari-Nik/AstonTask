package org.example;

public class LessonTwo {
    public static void main(String[] args) {
        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);

        productsArray[1] = new Product("iPhone 16 Pro", "15.01.2025",
                "Apple Inc.", "USA", 6499, false);

        productsArray[2] = new Product("Xiaomi 15", "20.03.2025",
                "Xiaomi", "China", 3999, true);

        productsArray[3] = new Product("Sony PlayStation 5", "10.11.2024",
                "Sony", "Japan", 2999, false);

        productsArray[4] = new Product("Dyson V15", "05.12.2024",
                "Dyson", "Malaysia", 2799, true);

        for (int i = 0; i < productsArray.length; i++) {
            productsArray[i].getInfo();
            System.out.println();
        }

        Park park = new Park("Dream Land", "Moscow");

        Park.Attraction attraction1 = park.new Attraction("Колесо обозрения", "10:00 - 22:00", 500);
        Park.Attraction attraction2 = park.new Attraction("Американские горки", "11:00 - 21:00", 800);
        Park.Attraction attraction3 = park.new Attraction("Комната страха", "12:00 - 20:00", 600);

        park.addAttraction(attraction1);
        park.addAttraction(attraction2);
        park.addAttraction(attraction3);

        park.printParkInfo();
    }


}
