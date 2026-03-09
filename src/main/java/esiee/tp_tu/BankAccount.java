/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esiee.tp_tu;

/**
 *
 * @author Gianni
 */
public class BankAccount {
 private double balance = 0;
 public void deposit(double amount) {
 if (amount <= 0) {
 throw new IllegalArgumentException("Montant invalide");
 }
 balance += amount;
 }
 public void withdraw(double amount) {
 if (amount <= 0) {
 throw new IllegalArgumentException("Montant invalide");
 }
 if (amount > balance) {
 throw new IllegalArgumentException("Solde insuffisant");
 }
  balance -= amount;
 }
 public double getBalance() {
 return balance;
 }
}
