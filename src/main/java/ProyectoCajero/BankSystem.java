package ProyectoCajero;


import java.util.ArrayList;


public class BankSystem {



    private ArrayList<User> users;
    private ArrayList<Transaction> transactions;

    // Constructors

    public BankSystem() {
        users = new ArrayList<>();
        transactions = new ArrayList<>();
    }

    public BankSystem(ArrayList<User> users, ArrayList<Transaction> transactions) {
        this.users = users;
        this.transactions = transactions;
    }

    // Getters and Setters

    public ArrayList<User> getUsers(){
        return users;
    }

    public void setUsers(ArrayList<User> users){
        this.users = users;
    }

    public ArrayList<Transaction> getTransactions(){
        return transactions;
    }

    public void setTransactions(ArrayList<Transaction> transactions){
        this.transactions = transactions;
    }

    // Class Methods

    public void registerUser(User user){

    }

    public User login(String username, String password){
        return null;
    }

    public void deposit(User user, double amount){

    }

    public void withdraw(User user, double amount){

    }

    public void showBalance(User user){

    }

    public void showTransactions(){

    }

}
