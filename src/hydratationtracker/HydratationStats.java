/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hydratationtracker;
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
/**
 *
 * @author uevor
 */
public class HydratationStats  implements FileStorage {
   
    private ArrayList<HydratationTrack> records;
    private final String fileName = "hydration_records.txt";

    public HydratationStats() {
        records = new ArrayList<>();
        loadRecords();
    }

    public void addRecord(HydratationTrack record) {
        records.add(record);
        saveRecords();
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
                saveRecords();
                return true;
            }
        }
    return false;
    }
    // Save hydration records to a text file
    @Override
    public void saveRecords() {
        try (FileWriter writer = new FileWriter(fileName)) {
            for (HydratationTrack record : records) {
                writer.write(record.getDate() + ","
                    + record.getAmount() + "\n");
            }
        } 
        catch (IOException e) {
            System.out.println("Error saving records.");
        }
    }
    // Load hydration records from a text file
    @Override
    public void loadRecords() {
        File file = new File(fileName);
        if (!file.exists()) {
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            records.clear();

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] data = line.split(",");

                if (data.length == 2) {
                    try {
                        String date = data[0];
                        int amount = Integer.parseInt(data[1]);

                        if (amount > 0) {
                            records.add(new HydratationTrack(amount, date));
                        }

                    } 
                        catch (NumberFormatException e) {
                            System.out.println("Invalid record skipped.");
                        }
                }
            }
        } 
        catch (IOException e) {
            System.out.println("Error loading records.");
        }
    }
    // Calculate total water consumed on a specific date
    public int calculateTotal(String date) {
        int total = 0;
        for (HydratationTrack record : records) {
            if (record.getDate().equals(date)) {
                total += record.getAmount();
            }
        }
        return total;
    }
}
