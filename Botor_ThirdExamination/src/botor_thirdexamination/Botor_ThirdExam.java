/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package botor_thirdexamination;

import java.util.Scanner;
public class Botor_ThirdExam {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n Sari-Sari Store Menu:\n");
            System.out.println("[1] - Add Product");
            System.out.println("[2] - Sell Product");
            System.out.println("[3] - View Inventory");
            System.out.println("[4] - Display Top Selling Products");
            System.out.println("[5] - Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1: 
                    System.out.print("Enter product name: ");
                    String productName = scanner.next();
                    System.out.print("Enter product price: ");
                    double productPrice = scanner.nextDouble();
                    inventory.addProduct(productName, productPrice);
                   break;
                case 2: 
                    System.out.print("Enter product to sell: ");
                    String sellProductName = scanner.next();
                    System.out.print("Enter quantity to sell: ");
                    int sellQuantity = scanner.nextInt();
                    inventory.sellProduct(sellProductName, sellQuantity);
                    break;
                case 3 : 
                    inventory.viewInventory();
                    break;
                case 4 : 
                    inventory.displayTopSellingProducts();
                    break;
                case 5 :
                    System.out.println("Exit.....");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

}

    