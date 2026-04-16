package org.example;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class StudentManager {
    public static void main (String[] args) {
        Set<Student> studentSet = new HashSet<>();
        studentSet.add(new Student("Дмитрий", "16ПО", 2, List.of(4, 2, 3, 5, 5)));
        studentSet.add(new Student("Максим", "16ПО", 2, List.of(2, 2, 2, 4, 3)));
        studentSet.add(new Student("Виктория", "12ПО", 4, List.of(3, 3, 2, 3, 2)));
        studentSet.add(new Student("Нина", "18ПО", 1, List.of(4, 5, 5, 5, 4)));
        deleteStudent(studentSet);
        for (Student student : studentSet){
            nextGrade(student);
        }
        for (Student student : studentSet) {
            System.out.println(student.getName());
        }
        printStudents(studentSet, 3);

    }
    public static void deleteStudent (Set<Student> students) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.score()<3) {
                iterator.remove();
            }
        }

    }
    public static void nextGrade (Student student) {
        if (student.score()>=3) {
            student.setCourse(student.getCourse()+1);
        }

    }
    public static void printStudents(Set<Student> students, int course){
        for (Student student : students) {
            if(student.getCourse()==course){
                System.out.println(student.getName());
            }
        }
    }

}
