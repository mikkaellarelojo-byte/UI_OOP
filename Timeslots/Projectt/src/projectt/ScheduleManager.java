package online_appointment;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScheduleManager {

    public static final String[] DEFAULT_TIMES = {
        "7:00 AM", "8:00 AM", "9:00 AM", "10:00 AM", "11:00 AM",
        "12:00 PM", "1:00 PM", "2:00 PM", "3:00 PM"
    };
    private static final int DEFAULT_CAPACITY = 5;

    private final Map<LocalDate, List<SlotEntry>> schedulesByDate = new HashMap<>();
    private LocalDate activeDate;
    private SlotEntry selectedSlot;

    public ScheduleManager(LocalDate initialDate) {
        setActiveDate(initialDate);
    }

    public void setActiveDate(LocalDate date) {
        this.activeDate = (date != null) ? date : LocalDate.now();
        this.selectedSlot = null;
        schedulesByDate.computeIfAbsent(this.activeDate, d -> createDefaultDaySlots());
    }

    private List<SlotEntry> createDefaultDaySlots() {
        List<SlotEntry> list = new ArrayList<>();
        for (String time : DEFAULT_TIMES) {
            list.add(new SlotEntry(time, DEFAULT_CAPACITY));
        }
        return list;
    }

    public LocalDate getActiveDate() {
        return activeDate;
    }

    public String getFormattedActiveDate() {
        return activeDate.format(DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy"));
    }

    public List<SlotEntry> getSlotsForActiveDate() {
        return schedulesByDate.computeIfAbsent(activeDate, d -> createDefaultDaySlots());
    }

    public SlotEntry findSlot(String timeLabel) {
        if (timeLabel == null) {
            return null;
        }
        for (SlotEntry entry : getSlotsForActiveDate()) {
            if (entry.getTimeLabel().equalsIgnoreCase(timeLabel.trim())) {
                return entry;
            }
        }
        return null;
    }

    public boolean selectAndDecrement(String timeLabel) {
        SlotEntry entry = findSlot(timeLabel);
        if (entry == null || !entry.decrementSlot()) {
            return false;
        }
        this.selectedSlot = entry;
        return true;
    }

    public SlotEntry getSelectedSlot() {
        return selectedSlot;
    }
}
