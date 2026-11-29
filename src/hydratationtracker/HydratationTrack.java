/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hydratationtracker;

/**
 *
 * @author uevor
 */
public class HydratationTrack extends HealthRecord {

    private int amount;

    // Constructor
    public HydratationTrack(int amount, String date) {
        super(date);
        this.amount = amount;
    }

    // Getter
    public int getAmount() {
        return amount;
    }

    // Setter
    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public String getDetails() {
        return "Date: " + getDate() + " | Amount: " + amount + " ml";
    }

    @Override
    public String toString() {
        return getDetails();
    }
}
