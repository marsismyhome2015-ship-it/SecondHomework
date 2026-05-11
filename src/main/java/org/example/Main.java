package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

       // 2.1. პირველი დავალება

        Student object = new Student();
        object.name = "ლილი";
        object.age = 33;
        object.courseName = "Automation Testing.";

        System.out.println(object.printInfo());
        System.out.println(object.printStudentInfo());

        // 2.2. მეორე დავალება (Overriding)

        Cow object1 = new Cow();
        object1.makeSound();
        System.out.println(object1.makeSound());

        // 2.3. მესამე დავალება (Array)

        int[] array = {70, 85, 89, 73, 95, 100, 75, 92};
        for (int i = 0; i < array.length; i++) {
            if (array[i] > 75)
                System.out.println(array[i]);
        }

        // 2.4. მეოთხე დავალება (Abstract class, public setter)

        Motorbike bike = new Motorbike();

        bike.brand = "Harley";
        bike.year = 2025;
        bike.setSpeed(120);

        // 2.5. მეხუთე დავალება (Interface, Overriding)

        Chef chef1 = new Chef();
        chef1.cooking();
        chef1.baking();
        chef1.frying();

        // 2.6. მეექვსე დავალება (Overloading). ამაზე დავიტანჯე, ლელა მას :(

        Student1 firstObject = new Student1();

        int[] grades = {90, 85, 100, 75, 80};
        String[] names = {"Ana", "Nino", "Sophia", "Natalia", "Gela"};

        firstObject.printStudentData(grades);
        firstObject.printStudentData(names);


    }
}