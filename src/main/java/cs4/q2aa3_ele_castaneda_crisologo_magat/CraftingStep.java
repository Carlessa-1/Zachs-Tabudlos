/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs4.q2aa3_ele_castaneda_crisologo_magat;

/**
 *
 * @author pc
 */
public class CraftingStep {
    private String action;
    private double duration;
    private Equipment equipment;

    public CraftingStep(String action, double duration, Equipment equipment) {
        this.action = action;
        this.duration = duration;
        this.equipment = equipment;
    }

    public void executeStep() {

    String equipmentName;

    if (equipment == null) {
        equipmentName = "no equipment";
    } else {
        equipmentName = equipment.getName();
    }

    System.out.println("You perform the action: " + action + " using " + equipmentName + " (" + duration + " minutes).");
}

    public boolean checkInput(String action, Equipment equipment) {
        return this.action.equalsIgnoreCase(action) && this.equipment == equipment;
    }

    public String getAction() {
        return action;
    }

    public double getDuration() {
        return duration;
    }

    public Equipment getEquipment() {
        return equipment;
    }
}