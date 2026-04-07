package org.example;

import java.util.ArrayList;
import java.util.List;

public class Park {
        private String name;
        private String city;
        private List<Attraction> attractions;
        public Park(String name, String city) {
            this.name = name;
            this.city = city;
            this.attractions = new ArrayList<>();
        }
    public void addAttraction(Attraction attraction) {
        attractions.add(attraction);
    }
    public void printParkInfo() {
        System.out.println("Парк: " + name);
        System.out.println("Город: " + city);
        System.out.println("Аттракционы:");

        for (int i = 0; i < attractions.size(); i++) {
            System.out.println("Название: " + attractions.get(i).name);
            System.out.println("Время работы: " + attractions.get(i).workingHours);
            System.out.println("Стоимость: " + attractions.get(i).price);
            System.out.println();
        }
    }

        class Attraction{
            private String name;
            private String workingHours;
            private double price;
            public Attraction(String name, String workingHours, double price){
                this.name = name;
                this.workingHours = workingHours;
                this.price = price;
            }

        }
    }

