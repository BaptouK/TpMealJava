package fr.eni.tp.bo;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

public class Meal {
    public int id;
    public String name;
    public List<Ingredient> ingredients;

    public Meal(String name, int id) {
        this.name = name;
        this.id = id;
        this.ingredients = new ArrayList<>();
    }

    public Meal() {
    }

    public void addIngredient(Ingredient ingredient) {
        this.ingredients.add(ingredient);
    }

    @Override
    public String toString() {
        return "Meal{id=" + id + ", name='" + name + "', ingredients=" + ingredients + "}";
    }
}
