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
    protected ArrayList<String> stockedItems;
    protected String merchantType;
    protected String speciality;

    public Merchant(String name, String merchantType, String speciality) {
        this.name = name;
        this.merchantType = merchantType;
        this.speciality = speciality;
        stockedItems = new ArrayList<>();
    }

    public boolean sellItem(String itemName) {
        int index = stockedItems.indexOf(itemName);

        if (index >= 0) {
            stockedItems.remove(index);
            System.out.println(name + " sold " + itemName + ".");
            return true;
        }

        System.out.println(itemName + " is not available at " + name + ".");
        return false;
    }

    public void visitMerchant() {
        System.out.println("You visited " + name + ", the " + merchantType + ".");
    }

    public void addStock(String itemName) {
        stockedItems.add(itemName);
    }

    public ArrayList<String> getStockedItems() {
        return new ArrayList<>(stockedItems);
    }

    public String getName() {
        return name;
    }

    public String getSpeciality() {
        return speciality;
    }
}
