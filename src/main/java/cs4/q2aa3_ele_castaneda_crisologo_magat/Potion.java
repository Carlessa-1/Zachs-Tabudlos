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
    
    public void setName(String name) {
        this.name = name;
    }

    public void setRecipe(String recipe) {
        this.recipe = recipe;
    }

    public void setQuality(int quality) {
        this.quality = quality;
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
    
    public Potion(String name, String recipe, int quality){
        this.name = name;
        this.recipe = recipe;
        this.quality = quality;
    }
        
    public boolean matchesOrder() {
        System.out.println("Checked if potion order matches.");
        return false;
    }
    
}
