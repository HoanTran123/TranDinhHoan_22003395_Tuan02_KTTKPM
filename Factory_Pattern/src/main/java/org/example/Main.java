package org.example;


public class Main {
    public static void main(String[] args) {

        Course c1 = CourseFactory.getCourse("online");
        c1.create();

        Course c2 = CourseFactory.getCourse("offline");
        c2.create();
    }
}