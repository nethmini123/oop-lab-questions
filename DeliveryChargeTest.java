/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lab05;

public class DeliveryChargeTest {

    public static void main(String[] args) {

        DeliveryChargeCalculator calculator =
                new DeliveryChargeCalculator();

        System.out.println("Base Charge Only: "
                + calculator.calculateCharge(1000));

        System.out.println("Base + Distance: "
                + calculator.calculateCharge(1000, 5));

        System.out.println("Base + Distance + Weight: "
                + calculator.calculateCharge(1000, 5, 10));

        System.out.println("Base + Express Delivery: "
                + calculator.calculateCharge(1000, true));

        // Compile-time polymorphism:
        // Java chooses the correct overloaded method based on parameters.
    }
}