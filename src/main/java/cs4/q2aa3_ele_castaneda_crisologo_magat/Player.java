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
public class Player {
    String name;
    int gold;
    private ArrayList<String> inventory = new ArrayList<>();
    private ArrayList<String> tools = new ArrayList<>();
    
    public Player(String name, int gold){
        this.name = name;
        this.gold = gold;
        inventory = new ArrayList<>();
        tools = new ArrayList<>();
    }
    
    public void buyItem(){
        System.out.println("You bought an item!");
    }
    
    public void plantSeed(){
        System.out.println("You planted a seed!");
    }
    
    public void craftPotion(){
        System.out.println("You crafted a potion!");
    }
}
