
public class OrderSystem {
    public static void main (String[] args){
        Item item1 = new Item("Burger", 23);
        Item item2 = new Item("Pizza", 32);

        order order = new order(1);
        order.addItem(item1);
        order.addItem(item2);

        order.calculateTotal() ;
        order.displayOrder() ;

        Payment payment = new Payment(105, order.totalAmount, "Card");
        payment.processPayment();
    }
}
