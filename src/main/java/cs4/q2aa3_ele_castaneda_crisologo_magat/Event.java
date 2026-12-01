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
public class Event { //what is trigger day is this a var or like method)
    String name;
    private ArrayList<String> boostedPotions = new ArrayList<>();
    
    public Event(String name){
        this.name = name;
        boostedPotions = new ArrayList<>();
    }
    
    public boolean isActive(){
        System.out.println("Checked if event is active.");
        return false;
    }
    
}
