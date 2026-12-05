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
    private String name;
    private int gold;
    private ArrayList<String> inventory = new ArrayList<>();
    private ArrayList<String> tools = new ArrayList<>();

     public String getName() {
        return name;
    }

    public int getGold() {
        return gold;
    }

    public ArrayList<String> getInventory() {
        return inventory;
    }

    public ArrayList<String> getTools() {
        return tools;
    }
    
    public void setName(String name) {
        this.name = name;
    }

    public void setGold(int gold) {
        this.gold = gold;
    }

    public void setInventory(ArrayList<String> inventory) {
        this.inventory = inventory;
    }

    public void setTools(ArrayList<String> tools) {
        this.tools = tools;
    }
    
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
    
    public void recievePayment(Potion potion){
        System.out.println("You recieved x gold!");
    }   
    

}
