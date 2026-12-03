/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sleeptracker;

/**
 *
 * @author hadis
 */
public class Person implements Displayable {
    protected String name; 
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
    
    @Override
    public String  displayDetails(){
        return "Name: " + name + "\n" + " Age: " + age + "\n";
    }
}
