package com.app;

import com.model.University;
import com.service.UniversityService;
import com.ui.ConsoleMenu;
import com.util.DataSeeder;

public class Main {
    public static void main(String[] args) {
        University university = DataSeeder.createUniversityWithSampleData();
        UniversityService universityService = new UniversityService(university);
        ConsoleMenu consoleMenu = new ConsoleMenu(universityService);

        consoleMenu.start();
    }
}