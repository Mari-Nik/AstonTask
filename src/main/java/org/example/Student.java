package org.example;

import java.util.List;

public class Student {
    private String name;
    private String group;
    private int course;
    private List<Integer> grades;
    public Student (String name, String group, int course, List<Integer> grades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = grades;
    }
    public double score(){
        int sum = 0;
        for (int num : grades) {
            sum = sum + num;
        }
        return ((double) sum / grades.size());
    }

    public int getCourse() {
        return course;
    }

    public String getName() {
        return name;
    }

    public void setCourse(int course) {
        this.course = course;
    }
}
