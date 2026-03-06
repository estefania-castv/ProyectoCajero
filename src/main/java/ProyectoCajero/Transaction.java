package ProyectoCajero;


import java.time.LocalDateTime;
import java.util.List;

public class Transaction {



    private String type;
    private double amount;
    private LocalDateTime date;

    // Constructors

    public Transaction() {
    }

    public Transaction(String type){
        this.type = type;
    }

    public Transaction(String type, double amount, LocalDateTime date) {
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    // Getters and Setters

    public String getType(){
        return type;
    }

    public void setType(String type){
        this.type = type;
    }

    public double getAmount(){
        return amount;
    }

    public void setAmount(double amount){
        this.amount = amount;
    }

    public LocalDateTime getDate(){
        return date;
    }

    public void setDate(LocalDateTime date){
        this.date = date;
    }

    // Class Methods

    public Transaction createTransaction(Transaction transaction){
        return transaction;
    }

    public Transaction updateTransaction(Transaction transaction){
        return transaction;
    }

    public List<Transaction> getTransactions(){
        return null;
    }

    public void showTransaction(){

    }

}