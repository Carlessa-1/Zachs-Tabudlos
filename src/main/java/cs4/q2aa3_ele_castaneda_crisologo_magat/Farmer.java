/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs4.q2aa3_ele_castaneda_crisologo_magat;

/**
 *
 * @author ELECTRON
 */
public class Farmer extends Merchant {

    public Farmer(String name, String merchantType, String speciality) {
        super(name, merchantType, speciality);
    }

    public boolean sellsIngredient(String ingredientName) {
        return stockedItems.contains(ingredientName);
    }

    public boolean sellsIngredient(Ingredient ingredient) {
        return ingredient != null && ingredient.isAvailable("Farmer") && sellsIngredient(ingredient.getName());
    }
}