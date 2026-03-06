package org.example;

import ProyectoCajero.User;
import ProyectoCajero.Transaction;
import ProyectoCajero.BankSystem;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== Bank System Test =====");

        // Crear usuario
        User user1 = new User();
        user1.setUsername("juan123");
        user1.setPassword("1234");
        user1.setBalance(500);
        user1.setBlocked(false);

        System.out.println("User: " + user1.getUsername());
        System.out.println("Balance: " + user1.getBalance());

        // Crear transacción
        Transaction transaction1 = new Transaction();
        transaction1.setType("Deposit");
        transaction1.setAmount(200);
        transaction1.setDate(LocalDateTime.now());

        System.out.println("Transaction: " + transaction1.getType());
        System.out.println("Amount: " + transaction1.getAmount());

        // Crear sistema bancario
        BankSystem bank = new BankSystem();

        bank.getUsers().add(user1);
        bank.getTransactions().add(transaction1);

        System.out.println("Users in system: " + bank.getUsers().size());
        System.out.println("Transactions in system: " + bank.getTransactions().size());
    }
}