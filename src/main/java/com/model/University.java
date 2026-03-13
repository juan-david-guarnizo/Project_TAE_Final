package com.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class University {
    private String name;
    private List<Teacher> teachers;
    private List<Student> students;
    private List<UniversityClass> classes;

    public University(String name) {
        setName(name);
        this.teachers = new ArrayList<>();
        this.students = new ArrayList<>();
        this.classes = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public final void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la universidad no puede estar vacío.");
        }
        this.name = name.trim();
    }

    public List<Teacher> getTeachers() {
        return Collections.unmodifiableList(teachers);
    }

    public List<Student> getStudents() {
        return Collections.unmodifiableList(students);
    }

    public List<UniversityClass> getClasses() {
        return Collections.unmodifiableList(classes);
    }

    public void addTeacher(Teacher teacher) {
        if (teacher == null) {
            throw new IllegalArgumentException("El profesor no puede ser null.");
        }
        teachers.add(teacher);
    }

    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("El estudiante no puede ser null.");
        }
        students.add(student);
    }

    public void addClass(UniversityClass universityClass) {
        if (universityClass == null) {
            throw new IllegalArgumentException("La clase no puede ser null.");
        }
        classes.add(universityClass);
    }
}