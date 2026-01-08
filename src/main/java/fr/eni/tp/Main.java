package fr.eni.tp;


import fr.eni.tp.bo.Meal;
import fr.eni.tp.service.MealService;

public class Main {

    public static void main(String[] args) {
        // Initialisation du Service
        MealService mealService = new MealService();

        // Tester la fonctionnalité getAll
        System.out.println("=== Liste de tous les repas ===");
        for (Meal meal : mealService.getAll()) {
            System.out.println(meal);
        }

        // Tester la fonctionnalité getById
        System.out.println("\n=== Recherche d'un repas par ID ===");
        int testId = 2;
        Meal foundMeal = mealService.getById(testId);
        if (foundMeal != null) {
            System.out.println("Repas trouvé pour l'ID " + testId + " : " + foundMeal);
        } else {
            System.out.println("Aucun repas trouvé pour l'ID " + testId);
        }

        // Tester un ID qui n'existe pas
        int invalidId = 5;
        Meal notFoundMeal = mealService.getById(invalidId);
        if (notFoundMeal != null) {
            System.out.println("Repas trouvé pour l'ID " + invalidId + " : " + notFoundMeal);
        } else {
            System.out.println("Aucun repas trouvé pour l'ID " + invalidId);
        }

        MealCLI cli = new MealCLI();
        cli.start();


    }

    public static void createLog(int code, String message, Object data) {
        System.out.printf("Code: %d | Message: %s | Données : ", code, message);
    }
}