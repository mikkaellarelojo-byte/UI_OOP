/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//package timeslots;


public class SlotEntry {
    private final String timeLabel;
    private int availableSlots;

    public SlotEntry(String timeLabel, int availableSlots) {
        this.timeLabel = timeLabel;
        this.availableSlots = Math.max(0, availableSlots);
    }

    public String getTimeLabel() {
        return timeLabel;
    }

    public int getAvailableSlots() {
        return availableSlots;
    }

    public boolean hasSlots() {
        return availableSlots > 0;
    }

    public boolean decrementSlot() {
        if (availableSlots <= 0) {
            return false;
        }
        availableSlots--;
        return true;
    }

    public String formatAvailability() {
        return availableSlots + " Available Slot";
    }
}
    
