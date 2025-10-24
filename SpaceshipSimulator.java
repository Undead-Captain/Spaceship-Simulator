import java.util.Scanner;

public class SpaceshipSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int credits = 100;
        int hull = 1, engine = 1, weapons = 1;
        int hullCost = 20, engineCost = 30, weaponsCost = 25;
        double hullMultiplier = 1.0, engineMultiplier = 1.0, weaponsMultiplier = 1.0;

        System.out.println("=== Spaceship Upgrade Simulator ===");

        while (true) {
            System.out.println("\nYour spaceship stats:");
            System.out.printf("Hull: %d (x%.1f) | Engine: %d (x%.1f) | Weapons: %d (x%.1f)\n",
                    hull, hullMultiplier, engine, engineMultiplier, weapons, weaponsMultiplier);
            System.out.println("Credits: " + credits);

            System.out.println("\nChoose an action:");
            System.out.printf("1. Upgrade Hull (Cost: %d credits)\n", hullCost);
            System.out.printf("2. Upgrade Engine (Cost: %d credits)\n", engineCost);
            System.out.printf("3. Upgrade Weapons (Cost: %d credits)\n", weaponsCost);
            System.out.println("4. Earn Credits (+50 credits)");
            System.out.println("5. Quit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    if (credits >= hullCost) {
                        credits -= hullCost;
                        hull++;
                        hullMultiplier += 0.1;
                        hullCost += 10;
                        System.out.println("Hull upgraded!");
                    } else {
                        System.out.println("Not enough credits!");
                    }
                    break;
                case 2:
                    if (credits >= engineCost) {
                        credits -= engineCost;
                        engine++;
                        engineMultiplier += 0.1;
                        engineCost += 15;
                        System.out.println("Engine upgraded!");
                    } else {
                        System.out.println("Not enough credits!");
                    }
                    break;
                case 3:
                    if (credits >= weaponsCost) {
                        credits -= weaponsCost;
                        weapons++;
                        weaponsMultiplier += 0.1;
                        weaponsCost += 12;
                        System.out.println("Weapons upgraded!");
                    } else {
                        System.out.println("Not enough credits!");
                    }
                    break;
                case 4:
                    credits += 50;
                    System.out.println("You earned 50 credits!");
                    break;
                case 5:
                    System.out.println("Exiting simulator. Safe travels, captain!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
