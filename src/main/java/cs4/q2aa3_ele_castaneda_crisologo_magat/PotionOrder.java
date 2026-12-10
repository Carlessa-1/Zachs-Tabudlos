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
    private int minimumQuality;
    private double maxTime;

    public PotionOrder(String name, int minimumQuality, double maxTime) {
        this.name = name;
        this.minimumQuality = minimumQuality;
        this.maxTime = maxTime;
    }

    public String getName() {
        return name;
    }

    public int getMinimumQuality() {
        return minimumQuality;
    }

    public double getMaxTime() {
        return maxTime;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMinimumQuality(int minimumQuality) {
        this.minimumQuality = minimumQuality;
    }

    public void setMaxTime(double maxTime) {
        this.maxTime = maxTime;
    }

    public boolean isAcceptable(Potion potion) {
        boolean accepted = potion != null && potion.getQuality() >= minimumQuality && potion.getTimeTaken() <= maxTime;

        if (accepted) {
            System.out.println("Potion quality and preparation time are acceptable.");
        } else {
            System.out.println("Potion does not meet the order requirements.");
        }

        return accepted;
    }

    public void placeOrder() {
        System.out.println("Customer ordered: " + name + " (minimum quality " + minimumQuality + ", maximum time " + maxTime + " minutes).");
    }

    public void isCorrect() {
        System.out.println("The potion order is correct!");
    }
}