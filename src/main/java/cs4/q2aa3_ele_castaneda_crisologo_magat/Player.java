/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs4.q2aa3_ele_castaneda_crisologo_magat;



/**
 *
 * @author pc
 */
import java.util.ArrayList;

public class Player {
    private String name;
    private int gold;
    private ArrayList<String> inventory;
    private ArrayList<String> tools;
    private ArrayList<Equipment> equipmentOwned; // why

    public Player(String name, int gold) {
        this.name = name;
        this.gold = gold;
        inventory = new ArrayList<>();
        tools = new ArrayList<>();
        equipmentOwned = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getGold() {
        return gold;
    }

    public ArrayList<String> getInventory() {
        return inventory;
    }

    public ArrayList<String> getTools() {
        return tools;
    }

    public ArrayList<Equipment> getEquipmentOwned() {
        return equipmentOwned;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGold(int gold) {
        if (gold >= 0) {
            this.gold = gold;
        }
    }

    public void setInventory(ArrayList<String> inventory) {
        this.inventory = inventory;
    }

    public void setTools(ArrayList<String> tools) {
        this.tools = tools;
    }

    public boolean buyItem(
            Merchant merchant, String itemName, int price) {

        if (price < 0 || gold < price) {
            System.out.println("Not enough gold to buy " + itemName + ".");
            return false;
        }

        if (!merchant.sellItem(itemName)) {
            return false;
        }

        gold -= price;
        inventory.add(itemName);

        System.out.println("Bought " + itemName + ". Gold remaining: " + gold);

        return true;
    }

    public boolean buyEquipment(
            Merchant merchant, Equipment equipment) {

        int price = equipment.getUpgCost();

        if (gold < price) {
            System.out.println("Not enough gold to buy " + equipment.getName() + ".");
            return false;
        }

        if (!merchant.sellItem(equipment.getName())) {
            return false;
        }

        gold -= price;
        tools.add(equipment.getName());
        equipmentOwned.add(equipment);

        System.out.println("Bought " + equipment.getName() + ". Gold remaining: " + gold);

        return true;
    }

    public boolean upgradeEquipment(
            Equipment equipment, Craftsman craftsman) {

        if (!equipmentOwned.contains(equipment)) {
            System.out.println("You do not own this equipment.");
            return false;
        }

        if (!craftsman.canUpgrade(equipment)) {
            System.out.println("This equipment cannot be upgraded by this Craftsman.");
            return false;
        }

        int cost = equipment.getUpgCost();

        if (gold < cost) {
            System.out.println("Not enough gold to upgrade.");
            return false;
        }

        gold -= cost;
        equipment.upgrade();

        System.out.println("Gold remaining: " + gold);

        return true;
    }

    public boolean plantSeed(
            GardenPlot plot, String ingredientName, double growthTime) {

        if (!plot.isEmpty()) {
            System.out.println("This garden plot is already filled.");
            return false;
        }

        if (!inventory.contains(ingredientName)) {
            System.out.println("You do not have " + ingredientName + " to plant.");
            return false;
        }

        inventory.remove(ingredientName);
        plot.setPlantedIng(ingredientName);
        plot.setGrowthTime(growthTime);
        plot.setGrowthProg(0);

        System.out.println("You planted " + ingredientName + ".");

        return true;
    }

    public Potion craftPotion(Recipe recipe, int quality) {

        if (!recipe.canCraft(this)) {
            System.out.println("Not enough ingredients to craft " + recipe.getName() + ".");
            return null;
        }

        inventory.remove(recipe.getIng1());
        inventory.remove(recipe.getIng2());
        inventory.remove(recipe.getIng3());

        Potion potion = new Potion(
                recipe.getName(), recipe.getName(), quality);

        System.out.println("You crafted " + potion.getName() + " with quality " + quality + ".");

        return potion;
    }

    public Potion craftPotion(Recipe recipe, Equipment equipment) {

        if (!recipe.canCraft(this)) {
            System.out.println("Not enough ingredients to craft " + recipe.getName() + ".");
            return null;
        }

        if (equipment == null || !equipmentOwned.contains(equipment)) {
            System.out.println("You need to own the required equipment first.");
            return null;
        }

        double totalTime = 0;

        for (String action : recipe.getCraftingSteps()) {
            double duration = 5.0 / equipment.getSpeedMult();

            CraftingStep step = new CraftingStep(action, duration, equipment);

            step.executeStep();
            totalTime += duration;
        }

        int quality = 1;

        if (equipment.getTier().equals("2")) {
            quality = 2;
        }

        if (equipment.getTier().equals("3")) {
            quality = 3;
        }

        if (equipment.getSpeedMult() >= 2.0 && quality < 3) {
            quality++;
        }

        inventory.remove(recipe.getIng1());
        inventory.remove(recipe.getIng2());
        inventory.remove(recipe.getIng3());

        Potion potion = new Potion(
                recipe.getName(), recipe.getName(), quality, totalTime);

        System.out.println("Crafted " + potion.getName() + " | Quality: " + quality + " | Time: " + totalTime + " minutes.");

        return potion;
    }

    public void receivePayment(Potion potion, int payment) {
        if (potion == null || payment < 0) {
            return;
        }

        gold += payment;

        System.out.println("Received " + payment + " gold for " + potion.getName() + ".");
    }

    public void addIngredient(String ingredientName) { 
        inventory.add(ingredientName);
        System.out.println(ingredientName + " added to inventory.");
    }
}