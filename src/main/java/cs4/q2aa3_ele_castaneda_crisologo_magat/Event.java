/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs4.q2aa3_ele_castaneda_crisologo_magat;


/**
 *
 * @author pc
 */
import java.util.ArrayList;

public class Event {
    private String name;
    private int triggerDay;
    private int endDay;
    private ArrayList<String> boostedPotions;
    private int regularIndex;
    private int boostedIndex;

    public Event(String name, int triggerDay, int endDay) {
        this.name = name;
        this.triggerDay = triggerDay;
        this.endDay = endDay;
        boostedPotions = new ArrayList<>();
    }

    public boolean isActive(int currentDay) {
        return currentDay >= triggerDay && currentDay <= endDay;
    }

     public String makePotionOrder(
            int currentDay, ArrayList<String> regPotions) {

        if (regPotions == null || regPotions.isEmpty()) {
            return null;
        }

        if (isActive(currentDay) && !boostedPotions.isEmpty()) {

            String potion = boostedPotions.get(boostedIndex);

            boostedIndex++;

            if (boostedIndex >= boostedPotions.size()) {
                boostedIndex = 0;
            }

            return potion;
        }

        String potion = regPotions.get(regularIndex);

        regularIndex++;

        if (regularIndex >= regPotions.size()) {
            regularIndex = 0;
        }

        return potion;
    }

    public String getName() {
        return name;
    }

    public int getTriggerDay() {
        return triggerDay;
    }

    public int getTrigerDay() {
        return triggerDay;
    }

    public int getEndDay() {
        return endDay;
    }

    public ArrayList<String> getBoostedPotions() {
        return boostedPotions;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTriggerDay(int triggerDay) {
        this.triggerDay = triggerDay;
    }

    public void setEndDay(int endDay) {
        this.endDay = endDay;
    }

    public void setBoostedPotions(ArrayList<String> boostedPotions) {
        this.boostedPotions = new ArrayList<>(boostedPotions);
    }
}