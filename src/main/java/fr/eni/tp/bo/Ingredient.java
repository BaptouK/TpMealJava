package fr.eni.tp.bo;

public class Ingredient {

    public int id;
    public String name;
    public Float quantity;

    public Ingredient(int id, String name, Float quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Ingredient{id=" + id + ", name='" + name + "', Quantité=" + quantity + "}";
    }
}
