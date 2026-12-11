/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs4.q2aa3_ele_castaneda_crisologo_magat;

import java.util.List;

/**
 *
 * @author pc
 */
public class Potion {
    private String name;
    private String recipe;
    private int quality;
    private double timeTaken;

    public Potion(String name, String recipe, int quality) {
        this(name, recipe, quality, 0.0);
    }

    public Potion(String name, String recipe, int quality,
            double timeTaken) {
        this.name = name;
        this.recipe = recipe;
        this.quality = quality;
        this.timeTaken = timeTaken;
    }

    public String getName() {
        return name;
    }

    public String getRecipe() {
        return recipe;
    }

    public int getQuality() {
        return quality;
    }

    public double getTimeTaken() {
        return timeTaken;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRecipe(String recipe) {
        this.recipe = recipe;
    }

    public void setQuality(int quality) {
        this.quality = quality;
    }

    public void setTimeTaken(double timeTaken) {
        this.timeTaken = timeTaken;
    }

    public boolean matchesOrder(PotionOrder order) {
        if(name.equalsIgnoreCase(order.getName())){
        return name.equalsIgnoreCase(order.getName()) && order.isAcceptable(this);
        }
        else{
            System.out.println("The order does not match");
            return false;
        }
    }
}