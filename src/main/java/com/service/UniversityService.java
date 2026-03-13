package com.service;

import com.model.Student;
import com.model.Teacher;
import com.model.University;
import com.model.UniversityClass;

import java.util.ArrayList;
import java.util.List;

public class UniversityService {
    private final University university;

    public UniversityService(University university) {
        if (university == null) {
            throw new IllegalArgumentException("La universidad no puede ser null.");
        }
        this.university = university;
    }

    public University getUniversity() {
        return university;
    }

    public void printAllTeachers() {
        System.out.println("\n===== PROFESORES =====");
        List<Teacher> teachers = university.getTeachers();

        if (teachers.isEmpty()) {
            System.out.println("No hay profesores registrados.");
            return;
        }

        for (int i = 0; i < teachers.size(); i++) {
            Teacher teacher = teachers.get(i);
            System.out.println((i + 1) + ". " + teacher);
        }
    }

    public void printAllClasses() {
        System.out.println("\n===== CLASES =====");
        List<UniversityClass> classes = university.getClasses();

        if (classes.isEmpty()) {
            System.out.println("No hay clases registradas.");
            return;
        }

        for (int i = 0; i < classes.size(); i++) {
            System.out.println((i + 1) + ". " + classes.get(i).basicInfo());
        }
    }

    public void printClassDetailByIndex(int classIndex) {
        List<UniversityClass> classes = university.getClasses();

        if (classIndex < 0 || classIndex >= classes.size()) {
            throw new IllegalArgumentException("Índice de clase inválido.");
        }

        System.out.println(classes.get(classIndex).detailedInfo());
    }

    public Student createStudent(String name, String id, int age) {
        Student student = new Student(name, id, age);
        university.addStudent(student);
        return student;
    }

    public void addStudentToClass(String studentId, int classIndex) {
        Student student = findStudentById(studentId);
        if (student == null) {
            throw new IllegalArgumentException("No existe un estudiante con ID: " + studentId);
        }

        List<UniversityClass> classes = university.getClasses();
        if (classIndex < 0 || classIndex >= classes.size()) {
            throw new IllegalArgumentException("Índice de clase inválido.");
        }

        classes.get(classIndex).addStudent(student);
    }

    public UniversityClass createClass(String className, String classroom, int teacherIndex, List<Integer> studentIndexes) {
        List<Teacher> teachers = university.getTeachers();
        List<Student> students = university.getStudents();

        if (teacherIndex < 0 || teacherIndex >= teachers.size()) {
            throw new IllegalArgumentException("Índice de profesor inválido.");
        }

        UniversityClass universityClass = new UniversityClass(className, classroom, teachers.get(teacherIndex));

        for (Integer studentIndex : studentIndexes) {
            if (studentIndex == null || studentIndex < 0 || studentIndex >= students.size()) {
                throw new IllegalArgumentException("Uno de los índices de estudiantes es inválido.");
            }
            universityClass.addStudent(students.get(studentIndex));
        }

        university.addClass(universityClass);
        return universityClass;
    }

    public Student findStudentById(String studentId) {
        for (Student student : university.getStudents()) {
            if (student.getId().equalsIgnoreCase(studentId)) {
                return student;
            }
        }
        return null;
    }

    public List<UniversityClass> findClassesByStudentId(String studentId) {
        List<UniversityClass> result = new ArrayList<>();

        for (UniversityClass universityClass : university.getClasses()) {
            boolean found = universityClass.getStudents().stream()
                    .anyMatch(student -> student.getId().equalsIgnoreCase(studentId));

            if (found) {
                result.add(universityClass);
            }
        }

        return result;
    }

    public void printStudents() {
        System.out.println("\n===== ESTUDIANTES =====");
        List<Student> students = university.getStudents();

        if (students.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i));
        }
    }

    public void printSystemSummary() {
        System.out.println("\n===== RESUMEN DEL SISTEMA =====");
        System.out.println("Universidad: " + university.getName());
        System.out.println("Total profesores: " + university.getTeachers().size());
        System.out.println("Total estudiantes: " + university.getStudents().size());
        System.out.println("Total clases: " + university.getClasses().size());
        System.out.println("Contador estático profesores: " + Teacher.getTotalTeachers());
        System.out.println("Contador estático estudiantes: " + Student.getTotalStudents());
        System.out.println("Contador estático clases: " + UniversityClass.getTotalClasses());
    }
}