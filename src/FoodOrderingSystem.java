import java.io.* ;
import java.util.ArrayList ;
import java.util.Scanner ;

public class FoodOrderingSystem {
    private ArrayList<User> users = new ArrayList<> () ;
    private final String USER_FILE = "users.txt";
    private Scanner sc = new Scanner(System.in);

    private Menu menu = new Menu();

    public static void main(String[] args) {
        FoodOrderingSystem system = new FoodOrderingSystem();
        system.setupInitialMenu (); // Added some items so the system is not empty
        system.loadDate();
        system.showMainMenu();
    }

    private void setupInitialMenu() {
        menu.addItem(new FoodItem(1, "Burger" , 23 , "FastFood",true));
        menu.addItem(new FoodItem(2, "Pizza", 32, "Main",true));
    }

    public void saveDate(){
        try (PrintWriter writer = new PrintWriter (new FileWriter(USER_FILE))) {
            for (User u : users ) {
                String type = (u instanceof Customer) ? "Customer" : "Owner"; // Variable = (Condition) ? Value if True : Value id False (if-else)
                writer.println(type + "," + u.getUserID() + u.getName() + "," + u.getPassword());

            }
        }
        catch (IOException e ) {
            System.out.println("Error saving date : " + e.getMessage());
        }
    }
    public void loadDate () {
        File file = new File (USER_FILE);
        if (!file.exists()) return ;
        try(Scanner reader = new Scanner(file)) { // try-with-resources
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                if (line.isEmpty()) continue; // the continue keyword tells java to skip everything else and jump straight to the next line .
                String[] data = line.split(",");
                String type = data[0];
                int id = Integer.parseInt(data[1].trim());
                String name = data[2];
                String pass = data[3];
                if (type.equals("Customer")) {
                    users.add(new Customer(id , name , pass));
                } else if (type.equals("Owner")) {
                    users.add(new RestaurantOwner(id , name , pass , "Global Restaurant"));
                }
            }
        }
        catch (Exception e){
            System.out.println("Error loading data.");
        }
    }
    public void showMainMenu() {
        System.out.println("\nFOOD ORDERING SYSTEM");
        System.out.println("1. Login");
        System.out.println("2. Register as customer");
        System.out.println("3. Exist");
        System.out.println("Choice: ");

        if (sc.hasNextInt()) {
            int choice = sc.nextInt();
            if (choice == 1) handleLogin();
            else if (choice == 2 ) handleRegistration();
            else if (choice == 3) {
                saveDate ();
                System.out.println("System closed.");
                System.exit(0);
            }
        }
    }
    private void handleRegistration () {
        System.out.println("Enter ID: ");
        int id = sc.nextInt();
        System.out.println("Enter Name: ");
        String name = sc.next();
        System.out.println("Enter Password: ");
        String pass = sc.next();

        users.add(new Customer(id, name, pass));
        saveDate();
        System.out.println("Registration successful");
        showMainMenu();
    }
    private void handleLogin () {
        int attempts = 0 ;
        boolean authenticated = false ;

        while (attempts < 3 && !authenticated)  {
            System.out.print("Username: ");
            String name = sc.next();
            System.out.print("Password: ");
            String pass = sc.next();

            for(User u : users){
                if(u.getName().equals(name) && u.getPassword().equals(pass)) {
                    System.out.println("Login Successful! Welcome, " + name);
                    authenticated = true ;

                    if(u instanceof Customer){
                        handleCustomerFlow((Customer) u );
                    } else {
                        System.out.println("Showing Menu for owner...");
                        menu.displayMenu();
                    }
                    return ;
                }
            }
                    attempts ++ ;
                          System.out.println("Invalid credentials . Try again. ");
        }
        showMainMenu();
    }
    private void handleCustomerFlow(Customer c) {
        System.out.println("\nOrdering Pizza for " + c.getName() + "...");
        order order = new order(987);
        order.addItem(new Item("Pizza", 32.0));
        order.calculateTotal();
        order.displayOrder();

        Payment payment = new Payment(154 , 32.0 , "Card");
        payment.processPayment();
        showMainMenu();
    }

}
