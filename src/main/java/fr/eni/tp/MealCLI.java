package fr.eni.tp;

import fr.eni.tp.bo.Ingredient;
import fr.eni.tp.bo.Meal;
import fr.eni.tp.service.MealService;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class MealCLI {
    private MealService mealService;
    private Scanner scanner;
    private Random random;

    public MealCLI() {
        this.mealService = new MealService();
        this.scanner = new Scanner(System.in);
        this.random = new Random();
    }

    public void start() {
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getUserChoice();
            switch (choice) {
                case 1:
                    displayAllMeals();
                    break;
                case 2:
                    displayMealDetails();
                    break;
                case 3:
                    addMealWithIngredients();
                    break;
                case 4:
                    deleteMeal();
                    break;
                case 5:
                    running = false;
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide. Veuillez réessayer.");
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n=== Gestion des Repas ===");
        System.out.println("1. Voir la liste des repas");
        System.out.println("2. Afficher les détails d'un repas");
        System.out.println("3. Ajouter un repas avec des ingrédients");
        System.out.println("4. Supprimer un repas");
        System.out.println("5. Quitter");
        System.out.print("Choisissez une option : ");
    }

    private int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void displayAllMeals() {
        List<Meal> meals = mealService.getAll();
        if (meals.isEmpty()) {
            System.out.println("Aucun repas disponible.");
        } else {
            System.out.println("\n=== Liste des repas ===");
            for (Meal meal : meals) {
                System.out.println(meal);
            }
        }
    }

    private void displayMealDetails() {
        System.out.print("Entrez l'ID du repas : ");
        int id = Integer.parseInt(scanner.nextLine());
        Meal meal = mealService.getById(id);
        if (meal != null) {
            System.out.println("\n=== Détails du repas ===");
            System.out.println(meal);
            if (!meal.ingredients.isEmpty()) {
                System.out.println("\nIngrédients :");
                for (Ingredient ingredient : meal.ingredients) {
                    System.out.println("- " + ingredient);
                }
            } else {
                System.out.println("\nAucun ingrédient pour ce repas.");
            }
        } else {
            System.out.println("Aucun repas trouvé avec l'ID " + id);
        }
    }

    private void addMealWithIngredients() {
        System.out.print("Entrez le nom du repas : ");
        String mealName = scanner.nextLine();
        int mealId = random.nextInt(1000);
        Meal newMeal = new Meal(mealName,mealId);

        System.out.print("Combien d'ingrédients souhaitez-vous ajouter ? ");
        int ingredientCount = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < ingredientCount; i++) {
            System.out.println("\nIngrédient " + (i + 1) + " :");
            System.out.print("Nom : ");
            String ingredientName = scanner.nextLine();
            System.out.print("Quantité (en grammes) : ");
            Float quantity = Float.parseFloat(scanner.nextLine());
            int ingredientId = random.nextInt(1000);
            Ingredient ingredient = new Ingredient(ingredientId, ingredientName, quantity);
            newMeal.addIngredient(ingredient);
        }

        mealService.addMeal(newMeal);
        System.out.println("Repas ajouté avec succès ! ID : " + newMeal.id);
    }

    private void deleteMeal() {
        System.out.print("Entrez l'ID du repas à supprimer : ");
        int id = Integer.parseInt(scanner.nextLine());
        Meal deletedMeal = mealService.removeById(id);
        if (deletedMeal != null) {
            System.out.println("Repas supprimé : " + deletedMeal.name);
        } else {
            System.out.println("Aucun repas trouvé avec l'ID " + id);
        }
    }

    public static void main(String[] args) {
        MealCLI mealCLI = new MealCLI();
        mealCLI.start();
    }
}
