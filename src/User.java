public abstract class User {
    private int userID;
    private String name;
    private String password;

    // constructor sitting the values :
    public User (int userID , String name , String password)
    {

        this.userID = userID;
        this.name = name;
        this.password = password;

    }
    // Getters :

    public int getUserID(){

        return userID;
    }

    public String getName(){

        return name;
    }

    public String getPassword(){

        return password ;
    }
}