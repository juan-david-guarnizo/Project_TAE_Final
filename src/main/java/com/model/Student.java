package com.model;

public class Student extends Person {
    private static int totalStudents = 0;

    private String id;
    private int age;

    public Student(String name, String id, int age) {
        super(name);
        setId(id);
        setAge(age);
        totalStudents++;
    }

    public String getId() {
        return id;
    }

    public final void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del estudiante no puede estar vacío.");
        }
        this.id = id.trim();
    }

    public int getAge() {
        return age;
    }

    public final void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("La edad debe ser mayor que cero.");
        }
        this.age = age;
    }

    public static int getTotalStudents() {
        return totalStudents;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + getName() + '\'' +
                ", id='" + id + '\'' +
                ", age=" + age +
                '}';
    }
}