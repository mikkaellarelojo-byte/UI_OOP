
package online_appointment;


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
    
