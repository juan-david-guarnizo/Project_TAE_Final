package com.model;

public class PartTimeTeacher extends Teacher {
    private int activeHoursPerWeek;

    public PartTimeTeacher(String name, double baseSalary, int activeHoursPerWeek) {
        super(name, baseSalary);
        setActiveHoursPerWeek(activeHoursPerWeek);
    }

    public int getActiveHoursPerWeek() {
        return activeHoursPerWeek;
    }

    public final void setActiveHoursPerWeek(int activeHoursPerWeek) {
        if (activeHoursPerWeek <= 0) {
            throw new IllegalArgumentException("Las horas activas por semana deben ser mayores que cero.");
        }
        this.activeHoursPerWeek = activeHoursPerWeek;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() * activeHoursPerWeek;
    }

    @Override
    public String getTeacherType() {
        return "Part Time";
    }

    @Override
    public String toString() {
        return "PartTimeTeacher{" +
                "name='" + getName() + '\'' +
                ", baseSalary=" + getBaseSalary() +
                ", activeHoursPerWeek=" + activeHoursPerWeek +
                ", calculatedSalary=" + calculateSalary() +
                '}';
    }
}