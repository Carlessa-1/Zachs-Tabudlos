/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs4.q2aa3_ele_castaneda_crisologo_magat;

/**
 *
 * @author ELECTRON
 */
public class Craftsman extends Merchant {
       public Craftsman (String name, String merchantType, String speciality){
        super(name, merchantType, speciality);
    }
       public void sellEquipment() {
    System.out.println("You bought from the Craftsman!");
}
             public boolean checkIfUpgradable() { //someone fix my method name
    System.out.println("Checked if upgradable");
           return false;
}
}
