package com.model;

public abstract class Teacher extends Person {
    private static int totalTeachers = 0;

    private double baseSalary;

    protected Teacher(String name, double baseSalary) {
        super(name);
        setBaseSalary(baseSalary);
        totalTeachers++;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public final void setBaseSalary(double baseSalary) {
        if (baseSalary <= 0) {
            throw new IllegalArgumentException("El salario base debe ser mayor que cero.");
        }
        this.baseSalary = baseSalary;
    }

    public static int getTotalTeachers() {
        return totalTeachers;
    }

    public abstract double calculateSalary();

    public abstract String getTeacherType();
}