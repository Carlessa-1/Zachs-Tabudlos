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
public class Recipe {
    private String name;
    private String ing1;
    private String ing2;
    private String ing3;
    private ArrayList<String> craftingSteps = new ArrayList<>();
    
    public Recipe(String name, String ing1,String ing2, String ing3){
        this.name = name;
        this.ing1 = ing1;
        this.ing2 = ing2;
        this.ing3 = ing3;
        craftingSteps = new ArrayList<>();
        
    }
}
