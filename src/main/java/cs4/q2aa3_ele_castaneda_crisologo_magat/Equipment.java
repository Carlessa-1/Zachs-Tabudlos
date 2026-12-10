/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs4.q2aa3_ele_castaneda_crisologo_magat;

/**
 *
 * @author pc
 */
public class Equipment implements Upgradable {
    private String name;
    private String type;
    private String tier;
    private double speedMult;
    private int upgCost;
    
    
    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setTier(String tier) {
        this.tier = tier;
    }

    public void setSpeedMult(double speedMult) {
        this.speedMult = speedMult;
    }

    public void setUpgCost(int upgCost) {
        this.upgCost = upgCost;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getTier() {
        return tier;
    }

    public double getSpeedMult() {
        return speedMult;
    }

    public int getUpgCost() {
        return upgCost;
    }
    
    public Equipment(String name, String type, String tier, double speedMult, int upgCost){
        this.name = name;
        this.type = type;
        this.tier = tier;
        this.speedMult = speedMult;
        this.upgCost = upgCost;
    }
    public boolean canUpgrade(){
        return !tier.equals("3");
    }
    
    @Override
    public void upgrade(){
        if(canUpgrade()) {
            switch (tier) {
                case "1":
                    tier = "2";
                    break;
                case "2":
                    tier = "3";
                    break;
            }
            
            speedMult *= 1.5;
            upgCost *= 2;
            
            System.out.println("Equipment has been upgraded.");
        } else {
            System.out.println("Equipment is already at max tier.");
        }
    }
}
