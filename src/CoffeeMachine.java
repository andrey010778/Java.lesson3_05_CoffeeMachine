public class CoffeeMachine {
    public static int createdCount = 0;

    public final int machineNumber;
    private String model;
    private int cupsMade;
    private double machineRevenue;


    public static final String DEFAULT_CURRENCY = "RUB";

    static {
        System.out.println("CoffeeMachine class is loaded");
    }

    {
        System.out.println("A new coffee machine object is being prepared");
    }

        public CoffeeMachine(String model) {
            createdCount++;
            machineNumber = createdCount;
            this.model = model;
            cupsMade = 0;
            machineRevenue = 0;
            System.out.println("Constructor finished for machine is  being #" + machineNumber);
       }

        public void makeCoffee(String drinkName, double price){
            cupsMade++;
            machineRevenue += price;
            System.out.println("Machine # " + machineNumber + ", model " + model + ",  made: " + drinkName + " for " + price + " " + DEFAULT_CURRENCY);
        }

        public void printStatus(){
            System.out.println("Machine # " + machineNumber + ", model " + model + ", cups made: " + cupsMade + " cups" + ", for revenue " + machineRevenue + " " + DEFAULT_CURRENCY);

        }
        public static int getCreatedCount() {
            return createdCount;
        }

}
