//Marcus Lane
//1-25-26
//PlaceOrder.java
//Chapter 6

import java.util.Scanner;

public class PlaceOrder {

   public static void main(String[] args) {

      Scanner keyboard = new Scanner(System.in);

      String name;
      String item;
      String address;
      int quantity;
      double price;
      int orderType;

      System.out.println("Welcome valued customer!!");
      System.out.println("Can we have a name for your order please:");
      name = keyboard.nextLine();

      System.out.println("Which item are you interested in today:");
      item = keyboard.nextLine();

      System.out.println("How many would you like to purchase:");
      quantity = keyboard.nextInt();

      System.out.println("Enter item price:");
      price = keyboard.nextDouble();
      keyboard.nextLine();

      System.out.println("Order type (1 = Pickup, 2 = Delivery):");
      orderType = keyboard.nextInt();
      keyboard.nextLine();

      if (orderType == Order.DELIVERY) {
         System.out.println("Enter delivery address:");
         address = keyboard.nextLine();

         calculateOrderTotal(name, item, quantity, price, address);
      } else {
         calculateOrderTotal(name, item, quantity, price);
      }
   }   

   // Pickup order
   public static void calculateOrderTotal(String name, String item,
                                 int quantity, double price) {

      Order order = new Order();

      order.setName(name);
      order.setItem(item);
      order.setQuantity(quantity);
      order.setPrice(price);

      displayOrderData(order);
   }

   // Delivery order
   public static void calculateOrderTotal(String name, String item,
                                 int quantity, double price, String address) {

      Order order = new Order(Order.DELIVERY, address);

      order.setName(name);
      order.setItem(item);
      order.setQuantity(quantity);
      order.setPrice(price);

      displayOrderData(order);
   }

   // Display order summary
   public static void displayOrderData(Order order) {

      double subtotal = order.getQuantity() * order.getPrice();
      double total = subtotal + order.getDeliveryFee();
      
      String typeLabel;

      if (order.getOrderType() == Order.DELIVERY) {
         typeLabel = "Delivery";
      } else {
         typeLabel = "Pickup";
      }

      System.out.println("\n----- ORDER SUMMARY -----");
      System.out.printf("Name: %s%n", order.getName());
      System.out.printf("Order Type: %s%n", typeLabel);
      System.out.printf("Address: %s%n", order.getAddress());
      System.out.printf("Item: %s%n", order.getItem());
      System.out.printf("Item Price: $%.2f%n", order.getPrice());
      System.out.printf("Quantity: %d%n", order.getQuantity());
      System.out.printf("Subtotal: $%.2f%n", subtotal);
      System.out.printf("Order Fee: $%.2f%n", order.getDeliveryFee());
      System.out.printf("Total Due: $%.2f%n", total);
      System.out.println("Thank you for your order!");
   }

} 


   
   

