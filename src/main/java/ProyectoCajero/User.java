package ProyectoCajero;


import java.util.List;

public class User {



    private String username;
    private String password;
    private double balance;
    private boolean blocked;

    // Constructors

    public User() {
    }

    public User(String username){
        this.username = username;
    }

    public User(String username, String password, double balance, boolean blocked) {
        this.username = username;
        this.password = password;
        this.balance = balance;
        this.blocked = blocked;
    }

    // Getters and Setters

    public String getUsername(){
        return username;
    }

    public void setUsername(String username){
        this.username = username;
    }

    public String getPassword(){
        return password;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public double getBalance(){
        return balance;
    }

    public void setBalance(double balance){
        this.balance = balance;
    }

    public boolean isBlocked(){
        return blocked;
    }

    public void setBlocked(boolean blocked){
        this.blocked = blocked;
    }

    // Class Methods

    public User createUser(User user){
        return user;
    }

    public User updateUser(User user){
        return user;
    }

    public List<User> getUsers(){
        return null;
    }

    public User getUserByUsername(String username){
        return null;
    }

    public void deleteUser(String username){

    }

}
