package com.ui;


import com.model.UniversityClass;
import com.service.UniversityService;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private final UniversityService universityService;
    private final Scanner scanner;

    public ConsoleMenu(UniversityService universityService) {
        if (universityService == null) {
            throw new IllegalArgumentException("El servicio no puede ser null.");
        }
        this.universityService = universityService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;

        while (running) {
            try {
                showMainMenu();
                int option = readInt("Seleccione una opción: ");

                switch (option) {
                    case 1:
                        universityService.printAllTeachers();
                        break;
                    case 2:
                        handlePrintClassesMenu();
                        break;
                    case 3:
                        handleCreateStudentAndAddToClass();
                        break;
                    case 4:
                        handleCreateClass();
                        break;
                    case 5:
                        handleFindClassesByStudentId();
                        break;
                    case 6:
                        universityService.printSystemSummary();
                        System.out.println("Saliendo del sistema...");
                        running = false;
                        break;
                    default:
                        System.out.println("Opción inválida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Ocurrió un error inesperado: " + e.getMessage());
            }

            System.out.println();
        }

        scanner.close();
    }

    private void showMainMenu() {
        System.out.println("======================================");
        System.out.println(" SISTEMA DE GESTIÓN UNIVERSITARIA");
        System.out.println("======================================");
        System.out.println("1. Imprimir todos los profesores");
        System.out.println("2. Imprimir todas las clases y ver detalle");
        System.out.println("3. Crear un nuevo estudiante y agregarlo a una clase");
        System.out.println("4. Crear una nueva clase");
        System.out.println("5. Listar clases en las que está un estudiante por ID");
        System.out.println("6. Salir");
        System.out.println("======================================");
    }

    private void handlePrintClassesMenu() {
        universityService.printAllClasses();

        int index = readInt("Seleccione el número de la clase para ver detalle (0 para volver): ");
        if (index == 0) {
            return;
        }

        universityService.printClassDetailByIndex(index - 1);
    }

    private void handleCreateStudentAndAddToClass() {
        System.out.println("\n===== CREAR ESTUDIANTE =====");
        String name = readLine("Nombre del estudiante: ");
        String id = readLine("ID del estudiante: ");
        int age = readInt("Edad del estudiante: ");

        universityService.printAllClasses();
        int classOption = readInt("Seleccione la clase a la que desea agregarlo: ");

        universityService.createStudent(name, id, age);
        universityService.addStudentToClass(id, classOption - 1);

        System.out.println("Estudiante creado y agregado a la clase correctamente.");
    }

    private void handleCreateClass() {
        System.out.println("\n===== CREAR CLASE =====");
        String className = readLine("Nombre de la clase: ");
        String classroom = readLine("Salón: ");

        universityService.printAllTeachers();
        int teacherOption = readInt("Seleccione el número del profesor: ");

        universityService.printStudents();
        System.out.println("Ingrese los números de estudiantes separados por coma. Ejemplo: 1,3,5");
        String rawIndexes = readLine("Estudiantes: ");

        List<Integer> studentIndexes = parseStudentIndexes(rawIndexes);

        universityService.createClass(className, classroom, teacherOption - 1, studentIndexes);

        System.out.println("Clase creada correctamente.");
    }

    private void handleFindClassesByStudentId() {
        System.out.println("\n===== BUSCAR CLASES POR ESTUDIANTE =====");
        String studentId = readLine("Ingrese el ID del estudiante: ");

        List<UniversityClass> classes = universityService.findClassesByStudentId(studentId);

        if (classes.isEmpty()) {
            System.out.println("No se encontraron clases para el estudiante con ID: " + studentId);
            return;
        }

        System.out.println("El estudiante con ID " + studentId + " está inscrito en:");
        for (UniversityClass universityClass : classes) {
            System.out.println("- " + universityClass.basicInfo());
        }
    }

    private List<Integer> parseStudentIndexes(String rawIndexes) {
        String[] parts = rawIndexes.split(",");
        List<Integer> indexes = new ArrayList<>();

        for (String part : parts) {
            int parsed = Integer.parseInt(part.trim());
            indexes.add(parsed - 1);
        }

        return indexes;
    }

    private int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número válido.");
            }
        }
    }

    private String readLine(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }
}