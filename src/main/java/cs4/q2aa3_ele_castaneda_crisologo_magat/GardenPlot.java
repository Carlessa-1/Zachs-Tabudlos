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
    
    public GardenPlot (String plantedIng, double growthTime, double growthProg){
        this.plantedIng = plantedIng;
        this.growthTime = growthTime;
        this.growthProg = growthProg;
    }
    
    public void harvest(){
        System.out.println("You harvested "+ plantedIng + ".");
    } 
    
    public void resetPlot(){
        System.out.println("You reset the plot.");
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

