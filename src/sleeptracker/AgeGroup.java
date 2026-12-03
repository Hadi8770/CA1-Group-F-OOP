/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sleeptracker;

/**
 *
 * @author hadis
 */
public class AgeGroup extends Person{
   
    public AgeGroup(String name, int age){
        super(name, age);
    }

    public String getAgeGroup(){
        if (age <= 12) return "child";
        else if (age <= 17) return "Teenager";
        else if (age <= 25) return "Young Adult";
        else if (age <= 64) return "Adult";
        else return "Older Adult";
    }
    
    @Override
    public String displayDetails(){
        return super.displayDetails() 
                + "Age Group: " + getAgeGroup() + "\n";
    }
    
}
