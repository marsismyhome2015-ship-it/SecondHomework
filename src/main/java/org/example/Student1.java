package org.example;

public class Student1 {
    public void printStudentData(int[] grades) {

        for (int i = 0; i < grades.length; i++) {
            System.out.print(grades[i] + " ");
        }
        System.out.println("- these are students' grades.");
    }

    public void printStudentData (String[] names){

        for (int i = 0; i < names.length; i++) {
            System.out.print(names[i] + " ");
        }

        System.out.println("- these are students' names.");
    }

}
