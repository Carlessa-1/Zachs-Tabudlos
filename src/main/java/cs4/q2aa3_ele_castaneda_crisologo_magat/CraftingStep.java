/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs4.q2aa3_ele_castaneda_crisologo_magat;

/**
 *
 * @author pc
 */
public class CraftingStep { //actually idk what to do for this one 
    String action;
    double duration;
    Equipment equipment;
    
    public CraftingStep(String action, double duration, Equipment equipment){
        this.action = action;
        this.duration = duration;
        this.equipment = equipment;
    }
    
    public void executeStep(){
        System.out.println("Executed the  " + action + " action.");
    }
    
    public boolean checkInput(String action, Equipment equipment) {
    return this.action.equals(action) && this.equipment.equals(equipment);
}
}
