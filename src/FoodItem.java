import java.util.ArrayList;

class FoodItem {
    int itemID ;
    String name ;
    double price ;
    String category;
    boolean available ;

    public FoodItem(int itemID , String name , double price , String category , boolean available){
        this.itemID = itemID;
        this.name = name ;
        this.price = price ;
        this.category = category ;
        this.available = available ;
    }
    public void displayItem(){
        System.out.println(itemID + " "+ name +" "+ " "+ price+ " "+ category+ " "+(available?"Yes":"No"));
    }
}

class Menu {
    ArrayList<FoodItem> items = new ArrayList<>();

    public void addItem(FoodItem item){
        items.add(item);
        System.out.println(item.name);
    }
    public void removeItem(int itemID){
        for (FoodItem item : items){
            if(item.itemID == itemID){
                items.remove(item);
                System.out.println("Removed");
                return;
            }
        }
        System.out.println("Not Found");

    }
    public void updateItem(int itemID , String newName , double newPrice){
        for(FoodItem item : items){
            item.name = newName;
            item.price = newPrice;
            System.out.println("Updated");
            return;
        }
        System.out.println("Not found");
    }
    public void displayMenu(){
        for(FoodItem item : items ){
            item.displayItem();
        }
    }


}