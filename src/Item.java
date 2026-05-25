import java.util.ArrayList;

class Item {
    String name ;
    double price;

    public Item(String name , double price){
        this.name = name ;
        this.price = price ;
    }
}

class order {
    int orderID ;
    ArrayList<Item> items = new ArrayList<>() ;
    double totalAmount;
    String status ;

    public order(int orderID){
        this.orderID = orderID ;
        this.status = "Placed";
    }

    public void addItem(Item item){
        items.add(item);
    }
    public void calculateTotal() {
        totalAmount = 0 ;
        for(Item item : items){
            totalAmount += item.price ;
        }
    }
    public void displayOrder(){
        System.out.println(orderID + " " +status + " " + totalAmount);
    }
}

class Payment {
    int paymentID;
    double amount ;
    String method ;
    String status ;

    public Payment(int paymentID , double amount , String method ){
        this.paymentID = paymentID;
        this.amount = amount ;
        this.method = method ;
        this.status = "Pending";
    }

    public void processPayment() {
        if (method.equalsIgnoreCase("Cash") || method.equalsIgnoreCase("Card")) {
            status = "Paid";
        } else {
            status = "Failed";
        }
        System.out.println(status);
    }
}
