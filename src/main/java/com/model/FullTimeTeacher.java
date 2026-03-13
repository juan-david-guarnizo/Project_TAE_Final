    package com.model;

public class FullTimeTeacher extends Teacher {
    private int experienceYears;

    public FullTimeTeacher(String name, double baseSalary, int experienceYears) {
        super(name, baseSalary);
        setExperienceYears(experienceYears);
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public final void setExperienceYears(int experienceYears) {
        if (experienceYears < 0) {
            throw new IllegalArgumentException("Los años de experiencia no pueden ser negativos.");
        }
        this.experienceYears = experienceYears;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() * (1 + (experienceYears * 0.10));
    }

    @Override
    public String getTeacherType() {
        return "Full Time";
    }

    @Override
    public String toString() {
        return "FullTimeTeacher{" +
                "name='" + getName() + '\'' +
                ", baseSalary=" + getBaseSalary() +
                ", experienceYears=" + experienceYears +
                ", calculatedSalary=" + calculateSalary() +
                '}';
    }
}
