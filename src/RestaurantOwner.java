public class RestaurantOwner extends User{

    private String restaurantName;
    // Constructor :

    public RestaurantOwner(int userID , String name , String password , String restaurantName)
    {
        super(userID , name , password );
        this.restaurantName = restaurantName;
    }

    public String getRestaurantName(){

        return restaurantName;
    }
}
