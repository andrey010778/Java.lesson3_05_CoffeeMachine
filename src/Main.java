public class Main {
    public static void main(String[] args) {
        CoffeeMachine first = new CoffeeMachine("Delonghi Magnifica");
        first.makeCoffee("Latte", 250);
        first.makeCoffee("Americano", 150);
        first.printStatus();

        CoffeeMachine second = new CoffeeMachine("Saeco Barrista");
        second.makeCoffee("Espresso", 150);
        second.makeCoffee("Cappuchino", 250);
        second.printStatus();

        System.out.println("Created machines: " + CoffeeMachine.getCreatedCount());
    }


}
