/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs4.q2aa3_ele_castaneda_crisologo_magat;

import java.util.ArrayList;

/**
 *
 * @author pc
 */
public class Recipe {
    private String name;
    private String ing1;
    private String ing2;
    private String ing3;
    private ArrayList<String> craftingSteps;

    public Recipe(String name, String ing1, String ing2, String ing3) {
        this.name = name;
        this.ing1 = ing1;
        this.ing2 = ing2;
        this.ing3 = ing3;

        craftingSteps = new ArrayList<>();
        craftingSteps.add("Mix");
        craftingSteps.add("Stir");
        craftingSteps.add("Heat");
    }

    public boolean canCraft(Player player) {
        return player.getInventory().contains(ing1) && player.getInventory().contains(ing2) && player.getInventory().contains(ing3);
    }

    public void addCraftingStep(String step) {
        craftingSteps.add(step);
    }

    public String getName() {
        return name;
    }

    public String getIng1() {
        return ing1;
    }

    public String getIng2() {
        return ing2;
    }

    public String getIng3() {
        return ing3;
    }

    public ArrayList<String> getCraftingSteps() {
        return new ArrayList<>(craftingSteps);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setIng1(String ing1) {
        this.ing1 = ing1;
    }

    public void setIng2(String ing2) {
        this.ing2 = ing2;
    }

    public void setIng3(String ing3) {
        this.ing3 = ing3;
    }

    public void setCraftingSteps(ArrayList<String> craftingSteps) {
        this.craftingSteps = new ArrayList<>(craftingSteps);
    }
}