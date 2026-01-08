package fr.eni.tp.dao;

import fr.eni.tp.bo.Meal;

import java.util.ArrayList;
import java.util.List;

import static fr.eni.tp.Main.createLog;

public class MealDAO {
    public List<Meal> meals = new ArrayList<>();

    public MealDAO() {
        this.meals.add(new Meal("Pizza",1));
        this.meals.add(new Meal("Salade",2));
        this.meals.add(new Meal("Pâtes",3));
    }


    public void addMeal(Meal meal) {
        for (Meal meal1 : meals) {
            if (meal1.id == meal.id) {
                createLog(702, "Repas non créer car l'id existe déja", meal.name);

                return;
            }
            if (meal1.name == meal.name) {
                createLog(702, "Repas non créer car le nom existe déja", meal.name);
                return;
            }
        }
        createLog(200, "Repas récupéré avec succès", meal.name);
        meals.add(meal);
    }

    public Meal removeMealById(int id) {
        for (Meal meal : meals) {
            if (meal.id == id) {
                meals.remove(meal);
                createLog(200, String.format("Le repas %d a été supprimé avec succès",id), null);
                return meal;
            }
        }
        createLog(702, String.format("Le repas %d n'existe pas ",id), null);
        return null;
    }

    public List<Meal> getAll() {
        return new ArrayList<>(meals);
    }

    public Meal getById(int id) {
        for (Meal meal : meals) {
            if (meal.id == id) {
                return meal;
            }
        }
        return null;
    }



}
