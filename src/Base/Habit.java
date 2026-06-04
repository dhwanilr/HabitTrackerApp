/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Base;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
/**
 *
 * @author dhwanilrana
 */
public class Habit {
   
    // Habit attributes
    private String name;
    private String description;
    private LocalDate createdDate;
    private Set<LocalDate> completedDates;
    
    // Constructor
    public Habit(String name, String description) {
        this.name = name;
        this.description = description;
        this.createdDate = LocalDate.now();
        this.completedDates = new HashSet<>();
    }
    
    // Adds date to completed
    public void markCompleted(LocalDate date) {
        completedDates.add(date);
    }
    
    // Removes date from completed
    public void unmarkcompleted(LocalDate date) {
        completedDates.remove(date);
    }
    
    // Toggle for completion
    public boolean toggleToday() {
        LocalDate today = LocalDate.now();
        
        // Uncompletes if completted
        if (completedDates.contains(today)) {
            completedDates.remove(today);
            return false;
        }
        
        // Completes 
        else {
            completedDates.add(today);
            return true;
        }
    }
    
    // Checks if habit is completed today
    public boolean isCompletedToday() {
        return completedDates.contains(LocalDate.now());
    }
    
    // Return the size of completed dates set
    public int getTotalCompletions() {
        return completedDates.size();
    }
    
    // Translates completed dates to string
    public String completedDatesToString() {
        // Initiates new string builder 
        StringBuilder sb = new StringBuilder();
        // For every date
        for (LocalDate d : completedDates) {
            if (sb.length() > 0) {
                sb.append("|");
            }
            sb.append(d.toString());
        }
        return sb.toString();
    }
    
    // Loads Dates from String
    public void loadCompletedDatesFromString(String data) {
        // Clears the set of completed dates
        completedDates.clear();
        // If the data is null or blank then returns 
        if (data == null || data.isBlank()) {
            return;
        }
        // For every split it adds the date
        for (String part : data.split("\\|")) {
            // Try adding date to set or else throw exception
            try {
                completedDates.add(LocalDate.parse(part.trim()));
            } catch (Exception ignored) {}
        }
    }
    
    // Returns the streak for the habit
    public int getCurrentStreak() {
        int streak = 0;
        LocalDate date = LocalDate.now();
        
        // If habit is not completed today, it checks for the previous day
        if (!isCompletedToday()) {
            date = date.minusDays(1);
        }
        
        // Goes back until streak is completed 
        while (completedDates.contains(date)) {
            // Increases the count until the start of the streak
            streak++;
            date = date.minusDays(1);
        }
        return streak;
    }
    
    // Getters and Setters
    public String getName()                    { return name; }
    public void   setName(String name)         { this.name = name; }

    public String getDescription()             { return description; }
    public void   setDescription(String desc)  { this.description = desc; }

    public LocalDate getCreatedDate()          { return createdDate; }
    public void      setCreatedDate(LocalDate d){ this.createdDate = d; }

    public Set<LocalDate> getCompletedDates()  { return completedDates; }
    
    @Override
    public String toString() {
        return "Habit{name='" + name + "', streak=" + getCurrentStreak()
                + ", total=" + getTotalCompletions() + "}";
    }
}
