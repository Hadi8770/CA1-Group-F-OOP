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
        for (HealthRecord record : records) {
            result += record.getDetails() + "\n";
        }

    return result;
    }
    // Search hydration records by date
    public String searchRecord(String date) {
        String result = "";
        for (HydratationTrack record : records) {
            if (record.getDate().equals(date)) {
                result += record.toString() + "\n";
            }
        }
        if (result.isEmpty()) {
            return "No records found.";
        }
    return result;
    }
    // Delete a hydration record
    public boolean deleteRecord(String date, int amount) {
        for (int i = 0; i < records.size(); i++) {
            if (records.get(i).getDate().equals(date)
                && records.get(i).getAmount() == amount) {
                records.remove(i);
                return true;
            }
        }
    return false;
    }
}
