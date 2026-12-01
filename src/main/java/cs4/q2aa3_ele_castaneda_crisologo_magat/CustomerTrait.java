/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs4.q2aa3_ele_castaneda_crisologo_magat;

/**
 *
 * @author pc
 */
public class CustomerTrait {
    private String name;
    private double tipMultiplier;
    private double patienceMultiplier;
    
    public CustomerTrait(String name, double tipMultiplier, double patienceMultiplier){
        this.name = name;
        this.tipMultiplier = tipMultiplier;
        this.patienceMultiplier = patienceMultiplier;
    }
    
    public void applyTrait(){
        System.out.println("Trait was applied.");
    }
}
