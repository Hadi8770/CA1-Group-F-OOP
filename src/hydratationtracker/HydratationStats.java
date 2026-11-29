/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hydratationtracker;
import java.util.ArrayList;
/**
 *
 * @author uevor
 */
public class HydratationStats {
   
    private ArrayList<HydratationTrack> records;

    public HydratationStats() {
        records = new ArrayList<>();
    }

    public void addRecord(HydratationTrack record) {
        records.add(record);
    }
    // Display all hydration records
    public String displayRecords() {
    String result = "";

    for (HydratationTrack record : records) {
        result += record.toString() + "\n";
        }

    return result;
}
}
