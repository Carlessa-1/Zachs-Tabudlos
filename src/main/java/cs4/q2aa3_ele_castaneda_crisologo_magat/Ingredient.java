/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs4.q2aa3_ele_castaneda_crisologo_magat;

/**
 *
 * @author pc
 */
public class Ingredient {
    private String name;
    private String type;
    private int basePrice;
    private String source;
    private String rarity;

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getBasePrice() {
        return basePrice;
    }

    public String getSource() {
        return source;
    }

    public String getRarity() {
        return rarity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setBasePrice(int basePrice) {
        this.basePrice = basePrice;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setRarity(String rarity) {
        this.rarity = rarity;
    }
    
    public Ingredient(String name, String type, int basePrice, String source, String rarity){
        this.name = name;
        this.type = type;
        this.basePrice = basePrice;
        this.source = source;
        this.rarity = rarity;
    }
    
    public boolean isAvailable(){
        System.out.println("Checked if this ingredient was available");
        return false;
    }
}
