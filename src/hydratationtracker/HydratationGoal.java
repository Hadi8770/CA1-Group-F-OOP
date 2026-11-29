/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hydratationtracker;

/**
 *
 * @author uevor
 */
public class HydratationGoal {
    private int goal;
    // Constructor
    public HydratationGoal(int goal) {
        this.goal = goal;
    }
    // Getter
    public int getGoal() {
        return goal;
    }
    // Setter
    public void setGoal(int goal) {
        this.goal = goal;
    }
    // Calculate remaining water
    public int calculateRemaining(int total) {
        return Math.max(0, goal - total);
    }
    // Calculate progress percentage
    public double calculateProgress(int total) {
        return (double) total / goal * 100;
    }
    // Check if the goal has been reached
    public boolean goalReached(int total) {
        return total >= goal;
    }
}
