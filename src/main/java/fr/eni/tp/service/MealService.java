package fr.eni.tp.service;

import fr.eni.tp.bo.Meal;
import fr.eni.tp.dao.MealDAO;

import java.util.List;

import static fr.eni.tp.Main.createLog;

public class MealService {

    public MealDAO mealDAO;

    public MealService() {
        this.mealDAO = new MealDAO();
    }

    public List<Meal> getAll() {
        createLog(200, "La liste des repas a été récupérée avec succès", mealDAO.getAll());
        return mealDAO.getAll();
    }

    public Meal getById(int id) {
        if (mealDAO.getById(id) == null) {
            createLog(702, "Repas non trouvé avec l'id : " + id, null);
            return null;
        } else {
            createLog(200, "Repas récupéré avec succès", mealDAO.getById(id));
        }
        return mealDAO.getById(id);
    }

    public Meal removeById(int id) {
        return mealDAO.removeMealById(id);
    }

    public void addMeal(Meal meal) {
        // Log of failure is in meal.DAO.addMeal
        mealDAO.addMeal(meal);
    }


}
