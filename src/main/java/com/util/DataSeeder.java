package com.util;


import com.model.*;

public final class DataSeeder {

    private DataSeeder() {
    }

    public static University createUniversityWithSampleData() {
        University university = new University("Universidad Demo");

        // Full Time Teachers
        FullTimeTeacher ft1 = new FullTimeTeacher("Ana Torres", 2000, 5);
        FullTimeTeacher ft2 = new FullTimeTeacher("Carlos Pérez", 2500, 8);

        // Part Time Teachers
        PartTimeTeacher pt1 = new PartTimeTeacher("Laura Gómez", 50, 20);
        PartTimeTeacher pt2 = new PartTimeTeacher("Miguel Rojas", 60, 15);

        university.addTeacher(ft1);
        university.addTeacher(ft2);
        university.addTeacher(pt1);
        university.addTeacher(pt2);

        // Students
        Student s1 = new Student("Juan", "S001", 20);
        Student s2 = new Student("María", "S002", 21);
        Student s3 = new Student("Pedro", "S003", 19);
        Student s4 = new Student("Luisa", "S004", 22);
        Student s5 = new Student("Camila", "S005", 20);
        Student s6 = new Student("Andrés", "S006", 23);

        university.addStudent(s1);
        university.addStudent(s2);
        university.addStudent(s3);
        university.addStudent(s4);
        university.addStudent(s5);
        university.addStudent(s6);

        // Classes
        UniversityClass c1 = new UniversityClass("Programación I", "A101", ft1);
        c1.addStudent(s1);
        c1.addStudent(s2);
        c1.addStudent(s3);

        UniversityClass c2 = new UniversityClass("Bases de Datos", "B202", ft2);
        c2.addStudent(s2);
        c2.addStudent(s4);

        UniversityClass c3 = new UniversityClass("Matemáticas Discretas", "C303", pt1);
        c3.addStudent(s1);
        c3.addStudent(s5);

        UniversityClass c4 = new UniversityClass("Arquitectura de Software", "D404", pt2);
        c4.addStudent(s3);
        c4.addStudent(s4);
        c4.addStudent(s6);

        university.addClass(c1);
        university.addClass(c2);
        university.addClass(c3);
        university.addClass(c4);

        return university;
    }
}