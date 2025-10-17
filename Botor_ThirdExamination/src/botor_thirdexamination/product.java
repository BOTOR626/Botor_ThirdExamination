/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package botor_thirdexamination;

/**
 *
 * @author yahik
 */
public class product {
    
    String productName;
    public int quantitySold;

    public product(int productID, String productName, double price) {
        this.productName = productName;
        this.quantitySold = 0;
    }

    public void sellProduct(int quantity) {
        this.quantitySold += quantity;
    }

    @Override
    public String toString() {
        return productName + " = " + quantitySold + " sales";
    }
}

