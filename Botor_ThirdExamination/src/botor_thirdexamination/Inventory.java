
package botor_thirdexamination;

import java.util.LinkedList;
import java.util.Scanner;

class Inventory {
      LinkedList<product> inventory;
       int nextProductID;
       Scanner scanner;

        public Inventory() {
            this.inventory = new LinkedList<>();
            this.nextProductID = 1;
            this.scanner = new Scanner(System.in);
    }

        public void addProduct(String productName, double price) {
            product newProduct = new product(nextProductID++, productName, price);
            inventory.add(newProduct);
            System.out.println("Added product: " + productName);
   }

        public void sellProduct(String productName, int quantity) {
            for (product products : inventory) {
                if (products.productName.equalsIgnoreCase(productName)) {
                    products.sellProduct(quantity);
                    System.out.println("Sold " + quantity + " of " + products.productName);
                    return;
 }
 }
            System.out.println("Product with name '" + productName + "' not found.");
 }

        public void displayTopSellingProducts() {
            inventory.sort((p1, p2) -> Integer.compare(p2.quantitySold, p1.quantitySold));
            System.out.println("TOP SALES OF THE MONTH:");
            for (product product : inventory) {
                System.out.println(product);
 }
 }

        public void viewInventory() {
            System.out.println("Current Inventory:");
            if (inventory.isEmpty()) {
                System.out.println("  (Inventory is empty)");
  }         else {
                for (product products : inventory) {
                    System.out.println("  " + products.productName + ": " + products.quantitySold + " sold");
        }
     }
  }

        public int getIntInput(String prompt) {
            System.out.print(prompt);
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                System.out.print(prompt);
       }
            return scanner.nextInt();
  }

        public double getDoubleInput(String prompt) {
            System.out.print(prompt);
            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                System.out.print(prompt);
     }
            return scanner.nextDouble();
  }

        public String getStringInput(String prompt) {
            System.out.print(prompt);
            return scanner.next();
     }
}

