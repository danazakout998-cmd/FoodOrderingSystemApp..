public class Customer extends User {

    private String cart ;

    // Constructor :

    public Customer ( int userID , String name , String password ){
        super(userID , name , password );
        this.cart = "" ; // Starts empty .
    }
    // return the current items in the cart :
    public String getCart(){
        return cart ;
    }
    // update the customer's cart with the new items

    public void setCart(String cart){
        this.cart = cart ; // this.cart refers to the private variable at the top .
    }
}
