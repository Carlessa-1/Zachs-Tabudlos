/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package cs4.q2aa3_ele_castaneda_crisologo_magat;

/**
 *
 * @author ELECTRON
 */
import java.util.ArrayList;
import java.util.Scanner;
public class Q2AA3_ELE_Castaneda_Crisologo_Magat {

     private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        Player player = new Player("Babaylan", 500);

        Farmer farmer = new Farmer(
                "Mang Kardo", "Farmer", "Ingredients");

        Craftsman craftsman = new Craftsman(
                "Mang Panday", "Craftsman", "Heating");

        
        farmer.addStock("Aloe");
        farmer.addStock("Sampaguita");
        farmer.addStock("Tree Sap");

        
        Equipment palayok = new Equipment(
                "Clay Palayok", "Heating", "1", 1.0, 100);

        craftsman.addStock(palayok.getName());

        
        GardenPlot plot = new GardenPlot(null, 0, 0);

        
        Recipe healingRecipe = new Recipe(
                "Healing Potion",
                "Aloe", "Sampaguita", "Tree Sap");

        Recipe sleepRecipe = new Recipe(
                "Sleep Potion",
                "Aloe", "Sampaguita", "Tree Sap");

        
        Event healingFestival = new Event(
                "Healing Festival", 3, 5);

        healingFestival.getBoostedPotions().add("Healing Potion");

        int day = 1;
        int choice = 0;

        System.out.println("ANG SALAMANGKA NG BABAYLAN!");

        while (choice != 9) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("Day: " + day + " || Gold: " + player.getGold());

            System.out.println("1. Buy equipment");
            System.out.println("2. Collect garden ingredients");
            System.out.println("3. Customer receives correct potion");
            System.out.println("4. Customer receives incorrect potion");
            System.out.println("5. Event increases potion orders");
            System.out.println("6. Buy ingredients from Farmer");
            System.out.println("7. View inventory and equipment");
            System.out.println("8. Advance to next day");
            System.out.println("9. Exit");

            System.out.print("Choose an action: ");
            choice = readInt();

            switch (choice) {

                case 1:
                    buyEquipment(player, craftsman, palayok);
                    break;

                case 2:
                    gardenScenario(input, player, plot);
                    break;

                case 3:
                    serveCustomer(
                            player, healingRecipe, "Healing Potion", 1, palayok, true);
                    break;

                case 4:
                    serveCustomer(
                            player, sleepRecipe, "Healing Potion", 2, palayok, false);
                    break;

                case 5:
                    eventScenario(healingFestival, day);
                    break;

                case 6:
                    buyIngredients(player, farmer);
                    break;

                case 7:
                    showInventory(player);
                    break;

                case 8:
                    day++;

                    System.out.println("Today is day " + day + ".");
                    break;

                case 9:
                    System.out.println("Thank you for playing!");
                    break;

                default:
                    System.out.println(
                            "Please choose a number from 1 to 8.");
            }

            if (choice != 9) {
                System.out.print("\nPress Enter to continue...");
                input.nextLine();
            }
        }

        input.close();
    }

    
    private static int readInt() {

        while (!input.hasNextInt()) {
            System.out.print("Enter a whole number: ");
            input.nextLine();
        }

        int value = input.nextInt();
        input.nextLine();

        return value;
    }

    
    private static void buyEquipment(
            Player player, Craftsman craftsman,
            Equipment equipment) {

        System.out.println("\n--- EQUIPMENT SHOP ---");

        craftsman.visitMerchant();

        System.out.println("1. Buy " + equipment.getName() + " (" + equipment.getUpgCost() + " gold)");

        System.out.println("2. Upgrade owned equipment (" + equipment.getUpgCost() + " gold)");

        System.out.println("0. Return");

        System.out.print("Choose: ");
        int choice = readInt();

        if (choice == 1) {
            player.buyEquipment(craftsman, equipment);
        } else if (choice == 2) {
            player.upgradeEquipment(equipment, craftsman);
        } else {
            System.out.println("Going back to the main menu.");
        }
    }

    
    private static void gardenScenario(
            Scanner scanner, Player player, GardenPlot plot) {

        System.out.println("\n--- GARDEN ---");

        if (plot.isEmpty()) {

            System.out.println("1. Plant Aloe (requires Aloe in inventory)");

            System.out.println("0. Return");

            System.out.print("Choose: ");
            int choice = readInt();

            if (choice == 1) {
                player.plantSeed(plot, "Aloe", 10.0);
            }

        } else {

            System.out.println("Planted: " + plot.getPlantedIng());

            System.out.println("Growth: " + plot.getGrowthProg()+ "/" + plot.getGrowthTime());

            System.out.println("1. Let time pass (5 minutes)");
            System.out.println("2. Harvest");
            System.out.println("0. Return");

            System.out.print("Choose: ");
            int choice = readInt();

            if (choice == 1) {
                plot.grow(5.0);

            } else if (choice == 2) {

                String harvested = plot.harvest();

                if (harvested != null) {
                    player.addIngredient(harvested);
                }
            }
        }
    }

    
    private static void serveCustomer(
            Player player, Recipe recipe, String requestedPotion,
            int minimumQuality, Equipment equipment,
            boolean correctScenario) {

        System.out.println("\n--- CUSTOMER ORDER ---");

        PotionOrder order = new PotionOrder(
                requestedPotion, minimumQuality, 30.0);

        Customer customer = new Customer(
                correctScenario ? "Amihan" : "Lira", order, 100, 40);

        customer.applyTrait(new CustomerTrait("Generous", 1.5, 1.0));

        customer.placeOrder();

        if (player.getEquipmentOwned().isEmpty()) {
            System.out.println("You need to have the right equipment before crafting.");
            return;
        }

        if (!recipe.canCraft(player)) {

            System.out.println("You need these ingredients: " + recipe.getIng1() + ", " + recipe.getIng2() + ", " + recipe.getIng3() + ".");

            System.out.println("Use the Farmer option to buy missing ingredients.");

            return;
        }

        Potion potion = player.craftPotion(recipe, equipment);

        if (potion == null) {
            return;
        }

        customer.lowerPatience(potion.getTimeTaken());

        if (customer.isComplete(potion)) {

            customer.receivePotion();

            int payment = 100 + customer.computeTip();

            player.receivePayment(potion, payment);

        } else {

            System.out.println(customer.getName() + " rejected the potion. No payment was received.");
        }
    }

    
    private static void eventScenario(Event event, int day) {

        System.out.println("\n--- SPECIAL EVENT ---");
        System.out.println("Current day: " + day);

        if (!event.isActive(day)) {

            System.out.println(event.getName() + " is not active. It runs from day " + event.getTriggerDay() + " to day " + event.getEndDay() + ".");

            System.out.println("Advance the day by choosing the event demonstration " + "again after progressing days.");

            return;
        }

        System.out.println(event.getName() + " is active!");

        ArrayList<String> regularPotions = new ArrayList<>();

        regularPotions.add("Healing Potion");
        regularPotions.add("Sleep Potion");
        regularPotions.add("Energy Potion");

        System.out.println("Generated customer orders:");

        for (int i = 1; i <= 10; i++) {

            String generated = event.makePotionOrder(day, regularPotions);

            System.out.println(i + ". " + generated);
        }

        System.out.println("Boosted potion orders are more likely during this event.");
    }

    
    private static void buyIngredients(
            Player player, Farmer farmer) {

        System.out.println("\n--- FARMER ---");

        farmer.visitMerchant();

        ArrayList<String> stock = farmer.getStockedItems();

        if (stock.isEmpty()) {
            System.out.println("The Farmer is out of stock.");
            return;
        }

        for (int i = 0; i < stock.size(); i++) {

            System.out.println((i + 1) + ". " + stock.get(i) + " - 20 gold");
        }

        System.out.print("Choose ingredient (0 to cancel): ");
        int choice = readInt();

        if (choice == 0) {
            return;
        }

        if (choice < 1 || choice > stock.size()) {
            System.out.println("Invalid selection.");
            return;
        }

        String selected = stock.get(choice - 1);

        Ingredient ingredient = new Ingredient(
                selected, "Herb", 20, "Farmer", "Common");

        if (farmer.sellsIngredient(ingredient)) {

            player.buyItem(farmer, ingredient.getName(), ingredient.getBasePrice());

        } else {
            System.out.println("The Farmer does not sell this ingredient.");
        }
    }

    
    private static void showInventory(Player player) {

        System.out.println("\n--- PLAYER STATUS ---");

        System.out.println("Gold: " + player.getGold());

        System.out.println("Ingredients: " + player.getInventory());

        System.out.println("Tools: " + player.getTools());

        for (Equipment equipment : player.getEquipmentOwned()) {

            System.out.println(equipment.getName() + " | Tier " + equipment.getTier() + " | Speed multiplier: " + equipment.getSpeedMult());
        }
    }
}
