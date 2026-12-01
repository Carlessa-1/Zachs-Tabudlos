/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs4.q2aa3_ele_castaneda_crisologo_magat;

import java.util.ArrayList;

/**
 *
 * @author ELECTRON
 */
public class Merchant {
    protected String name;
    protected static ArrayList<String> stockedItems = new ArrayList<>();
    protected String merchantType;
    protected String speciality;
    
    public Merchant (String name, String merchantType, String speciality){
        this.name = name;
        this.merchantType = merchantType;
        this.speciality = speciality;
        Merchant.stockedItems = new ArrayList<>();
    }
    
    public void buyItem(){
    System.out.println("You bought an Item!");
    }
    
}

