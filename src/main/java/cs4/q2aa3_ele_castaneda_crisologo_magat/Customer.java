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
    private PotionOrder order;
    private int patience;
    private int baseTip;
    private ArrayList<CustomerTrait> customerTraits;

    public Customer(String name, PotionOrder order, int patience, int baseTip) {
        this.name = name;
        this.order = order;
        this.patience = patience;
        this.baseTip = baseTip;
        customerTraits = new ArrayList<>();
    }

    public void placeOrder() {
        order.placeOrder();
    }

    public void applyTrait(CustomerTrait trait) {
        customerTraits.add(trait);
        trait.applyTrait();
    }

    public void lowerPatience(double timeTaken) {
        double multiplier = 1.0;

        for (CustomerTrait trait : customerTraits) {
            multiplier *= trait.getPatienceMultiplier();
        }

        double patienceLoss = timeTaken *multiplier;
        int Loss = (int) patienceLoss;

        if (patienceLoss > Loss) {
            Loss++;
        }

        patience -= Loss;

        if (patience < 0) {
            patience = 0;
        }

        System.out.println(name + "'s remaining patience: " + patience);
    }

    public int computeTip() {
        double tip = baseTip;

        for (CustomerTrait trait : customerTraits) {
            tip *= trait.getTipMultiplier();
        }

        tip *= patience / 100.0;

        int finalTip = (int) tip;

        if (finalTip < 0) {
            finalTip = 0;
        }

        return finalTip;
    }

    public boolean isComplete(Potion potion) {
        return potion != null && potion.matchesOrder(order) && patience > 0;
    }

    public void receivePotion() {
        System.out.println(name + " received the correct potion.");
    }

    public PotionOrder getOrder() {
        return order;
    }

    public int getPatience() {
        return patience;
    }

    public String getName() {
        return name;
    }

    public int getBaseTip() {
        return baseTip;
    }

    public ArrayList<CustomerTrait> getCustomerTraits() {
        return customerTraits;
    }
    
    public void matchesOrder(){
    System.out.println("Scooba");
}
    public void isCorrect(){
        System.out.println("potion order is correct");
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOrder(PotionOrder order) {
        this.order = order;
    }

    public void setPatience(int patience) {
        this.patience = patience;
    }

    public void setBaseTip(int baseTip) {
        this.baseTip = baseTip;
    }

    public void setCustomerTraits(ArrayList<CustomerTrait> customerTraits) {
        this.customerTraits = customerTraits;
    }
}
