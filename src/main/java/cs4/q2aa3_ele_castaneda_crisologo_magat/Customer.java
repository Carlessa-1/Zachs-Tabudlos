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
public class Customer {
    private String name;
    private String order;
    private int patience;
    private int baseTip;
    private static ArrayList<String> customerTraits = new ArrayList<>();
    
    public Customer(String name, String order, int patience, int baseTip){
        this.name = name;
        this.order = order;
        this.patience = patience;
        this.baseTip = baseTip;
        Customer.customerTraits = new ArrayList<>();
    }
    
    public void lowerPatience(){
        System.out.println("Patience lowered");
    }
    
    public void computeTip(){
        System.out.println("Tip was computed");
    }
    
    public boolean checkIfComplete(){
        System.out.println("Checked if complete");
        return false;  
    }
    
}
