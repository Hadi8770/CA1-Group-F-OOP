/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hydratationtracker;

/**
 *
 * @author uevor
 */
public class HydratationTrack {
    
    private int amount;
    private String date;

    // Constructor
    public HydratationTrack(int amount, String date) {
        this.amount = amount;
        this.date = date;
    }

    // Getters
    public int getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    // Setters
    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void setDate(String date) {
        this.date = date;
    }

    // Returns the record information
    @Override
    public String toString() {
        return "Date: " + date + " | Amount: " + amount + " ml";
    }
    
}
