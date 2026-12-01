/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs4.q2aa3_ele_castaneda_crisologo_magat;

/**
 *
 * @author pc
 */
public class Equipment implements Upgradable {
    private String name;
    private String type;
    private String tier;
    private double speedMult;
    private int upgCost;
    
    public Equipment(String name, String type, String tier, double speedMult, int upgCost){
        this.name = name;
        this.type = type;
        this.tier = tier;
        this.speedMult = speedMult;
        this.upgCost = upgCost;
    }
    public boolean checkIfUpgradable(){
        System.out.println("Checked if equipment was upgradable");
        return false;
    }
    
    @Override
    public void upgrade(){
        System.out.println("You upgraded your equipment!");
    }
}
