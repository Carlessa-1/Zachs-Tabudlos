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
    private int growthTime;
    private int growthProg;
    
    public GardenPlot (String plantedIng, int growthTime, int growthProg){
        this.plantedIng = plantedIng;
        this.growthTime = growthTime;
        this.growthProg = growthProg;
    }
    
    public void harvestIng(){
        System.out.println("You harvested an ingredient!");
    }
    
    public void resetPlot(){
        System.out.println("You reset the plot.");
    } 

    public void setPlantedIng(String plantedIng) {
        this.plantedIng = plantedIng;
    }

    public void setGrowthTime(int growthTime) {
        this.growthTime = growthTime;
    }

    public void setGrowthProg(int growthProg) {
        this.growthProg = growthProg;
    }

    public String getPlantedIng() {
        return plantedIng;
    }

    public int getGrowthTime() {
        return growthTime;
    }

    public int getGrowthProg() {
        return growthProg;
    }
    }

