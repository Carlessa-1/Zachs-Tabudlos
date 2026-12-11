/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs4.q2aa3_ele_castaneda_crisologo_magat;

/**
 *
 * @author pc
 */
public class GardenPlot {
    private String plantedIng;
    private double growthTime;
    private double growthProg;

    public GardenPlot(String plantedIng, double growthTime,
            double growthProg) {
        this.plantedIng = plantedIng;
        this.growthTime = growthTime;
        this.growthProg = growthProg;
    }

    public boolean isEmpty() {
        return plantedIng == null;
    }

    public boolean isReady() {
        return !isEmpty() && growthProg >= growthTime;
    }

    public void grow(double timePassed) {
        if (isEmpty()) {
            System.out.println("This plot is empty.");
            return;
        }

        if (timePassed <= 0) {
            System.out.println("Growth time must be greater than zero.");
            return;
        }

        growthProg += timePassed;

        if (growthProg >= growthTime) {
            growthProg = growthTime;
            System.out.println(plantedIng + " is fully grown!");
        } else {
            System.out.println(plantedIng + " growth: "
                    + growthProg + "/" + growthTime);
        }
    }

    public String harvest(Player player) { // when harvesting it should run addIngredient in player class
        if (isEmpty()) {
            System.out.println("There is nothing planted in this plot.");
            return null;
        }

        if (!isReady()) {
            System.out.println(plantedIng + " is not ready to harvest.");
            return null;
        }

        else {
        String harvested = plantedIng;
        player.addIngredient(harvested);
        System.out.println("You harvested " + harvested + ".");
        resetPlot();
        
        player.addIngredient(harvested);
        
        return harvested;
        }
    }

    public void resetPlot() {
        plantedIng = null;
        growthProg = 0;
        growthTime = 0;
    }

    public void setPlantedIng(String plantedIng) {
        this.plantedIng = plantedIng;
    }

    public void setGrowthTime(double growthTime) {
        this.growthTime = growthTime;
    }

    public void setGrowthProg(double growthProg) {
        this.growthProg = growthProg;
    }

    public String getPlantedIng() {
        return plantedIng;
    }

    public double getGrowthTime() {
        return growthTime;
    }

    public double getGrowthProg() {
        return growthProg;
    }
}
