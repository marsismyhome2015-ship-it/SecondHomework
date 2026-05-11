package org.example;

public class Student extends Person {

    String courseName;
    String printStudentInfo() {
        return "სტუდენტის სახელია " + name + ", მისი ასაკია " +  age + ", ის სწავლობს კურსზე " + courseName;
    }

}
