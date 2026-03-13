package com.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UniversityClass {
    private static int totalClasses = 0;

    private String name;
    private String classroom;
    private Teacher teacher;
    private List<Student> students;

    public UniversityClass(String name, String classroom, Teacher teacher) {
        setName(name);
        setClassroom(classroom);
        setTeacher(teacher);
        this.students = new ArrayList<>();
        totalClasses++;
    }

    public String getName() {
        return name;
    }

    public final void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la clase no puede estar vacío.");
        }
        this.name = name.trim();
    }

    public String getClassroom() {
        return classroom;
    }

    public final void setClassroom(String classroom) {
        if (classroom == null || classroom.trim().isEmpty()) {
            throw new IllegalArgumentException("El salón no puede estar vacío.");
        }
        this.classroom = classroom.trim();
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public final void setTeacher(Teacher teacher) {
        if (teacher == null) {
            throw new IllegalArgumentException("La clase debe tener un profesor.");
        }
        this.teacher = teacher;
    }

    public List<Student> getStudents() {
        return Collections.unmodifiableList(students);
    }

    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("El estudiante no puede ser null.");
        }

        boolean exists = students.stream()
                .anyMatch(s -> s.getId().equalsIgnoreCase(student.getId()));

        if (!exists) {
            students.add(student);
        }
    }

    public static int getTotalClasses() {
        return totalClasses;
    }

    public String basicInfo() {
        return "Clase: " + name + " | Aula: " + classroom + " | Profesor: " + teacher.getName();
    }

    public String detailedInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n===== DETALLE DE LA CLASE =====\n");
        sb.append("Nombre: ").append(name).append("\n");
        sb.append("Aula: ").append(classroom).append("\n");
        sb.append("Profesor: ").append(teacher.getName()).append("\n");
        sb.append("Tipo profesor: ").append(teacher.getTeacherType()).append("\n");
        sb.append("Salario calculado: ").append(teacher.calculateSalary()).append("\n");
        sb.append("Estudiantes:\n");

        if (students.isEmpty()) {
            sb.append("  No hay estudiantes inscritos.\n");
        } else {
            for (int i = 0; i < students.size(); i++) {
                sb.append("  ").append(i + 1).append(". ").append(students.get(i)).append("\n");
            }
        }

        return sb.toString();
    }

    @Override
    public String toString() {
        return basicInfo();
    }
}