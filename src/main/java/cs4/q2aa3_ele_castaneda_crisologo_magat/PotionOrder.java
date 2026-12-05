/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs4.q2aa3_ele_castaneda_crisologo_magat;

/**
 *
 * @author pc
 */
public class PotionOrder {
    private String name;
    private String minimumQuality;
    private int maxTime;
    
     public String getName() {
        return name;
    }

    public String getMinimumQuality() {
        return minimumQuality;
    }

    public int getMaxTime() {
        return maxTime;
    }
    
        public void setName(String name) {
        this.name = name;
    }

    public void setMinimumQuality(String minimumQuality) {
        this.minimumQuality = minimumQuality;
    }

    public void setMaxTime(int maxTime) {
        this.maxTime = maxTime;
    }
    
    public PotionOrder(String name, String minimumQuality, int maxTime){
        this.name = name;
        this.minimumQuality = minimumQuality;
        this.maxTime = maxTime;
    }
    
    public boolean checkIfAcceptable(){
        System.out.println("Checked if acceptable");
        return false;
    }
    
    public void placeOrder(){
        System.out.println("You placed an order for " + name);
    }



   
}
