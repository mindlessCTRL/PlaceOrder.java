//Marcus Lane
//1-25-26
//Order.java
//Chapter 6

public class Order {

   // Constants for order type
   public static final int PICKUP = 1;
   public static final int DELIVERY = 2;

   private String orderName;
   private String itemDescription;
   private int orderQuantity;
   private double itemPrice;
   private int orderType;
   private String orderAddress;
   private double orderFee = 0.0;

   // Delivery constructor
   public Order(int type, String address) {
      orderType = type;

      if (type == DELIVERY) {
         orderFee = 15.00;
         orderAddress = address;
      }
   }

   // Default constructor (pickup)
   public Order() {
      orderAddress = "1122 Restaurant Avenue";
      orderType = PICKUP;
   }

   // Order Name
   public void setName(String name) {
      orderName = name;
   }

   public String getName() {
      return orderName;
   }

   // Item Ordered
   public void setItem(String item) {
      itemDescription = item;
   }

   public String getItem() {
      return itemDescription;
   }

   // Quantity
   public void setQuantity(int quantity) {
      orderQuantity = quantity;
   }

   public int getQuantity() {
      return orderQuantity;
   }

   // Price
   public void setPrice(double price) {
      itemPrice = price;
   }

   public double getPrice() {
      return itemPrice;
   }

   // Order fee
   public double getDeliveryFee() {
      return orderFee;
   }

   // Order address
   public String getAddress() {
      return orderAddress;
   }
   
   public int getOrderType() {
   return orderType;
   }
}

   
   
      
      