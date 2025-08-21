import java.util.Scanner;

public class WaterTankSystem {
    private int waterLevel;
    private boolean pumpStatus;
    private boolean waterQuality;

    public WaterTankSystem() {
        this.waterLevel = 0;
        this.pumpStatus = false;
        this.waterQuality = true; // Assuming water quality is initially good
    }

    public int getWaterLevel() {
        return waterLevel;
    }

    public void fillWater(int amount) {
        if (waterLevel + amount <= 1000) {
            waterLevel += amount;
            System.out.println("Water level increased by " + amount + " ml. Current water level: " + waterLevel + " ml");
        } else {
            waterLevel = 1000; // Max water level
            System.out.println("Water tank is full. Max water level reached. Pump switched off.");
            stopPump();
        }

        if (waterLevel < 250 && !pumpStatus) {
            startPump();
        }
    }

    public void startPump() {
        if (waterLevel > 0) {
            pumpStatus = true;
            System.out.println("Water pump started.");
        } else {
            System.out.println("Water level is too low to start the pump.");
        }
    }

    public void stopPump() {
        pumpStatus = false;
        System.out.println("Water pump stopped.");
    }

    public void checkWaterQuality() {
        if (waterQuality) {
            System.out.println("Water quality is good.");
        } else {
            System.out.println("Water quality is poor. Consider purifying the water.");
        }
    }

    public void userControl() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Select mode (1 for Automatic, 2 for Manual): ");
        int mode = scanner.nextInt();

        if (mode == 1) {
            // Automatic mode
            fillWaterAutomatically();
        } else if (mode == 2) {
            // Manual mode
            System.out.print("Enter the amount of water you want to fill (in ml): ");
            int amount = scanner.nextInt();
            fillWater(amount);
        } else {
            System.out.println("Invalid mode selection. Please choose 1 for Automatic or 2 for Manual.");
        }

        scanner.close();
    }

    private void fillWaterAutomatically() {
        int remainingWater = 1000 - waterLevel;
        if (remainingWater > 0) {
            fillWater(remainingWater);
            System.out.println("Automatic filling completed. Pump stopped.");
        } else {
            System.out.println("Water tank is already full. Pump remains off.");
        }
    }

    public static void main(String[] args) {
        WaterTankSystem tankSystem = new WaterTankSystem();
        tankSystem.userControl();
        tankSystem.checkWaterQuality();
    }
}