package online_appointment;

import java.time.LocalDate;
import java.util.ArrayList;

public class DatePool {

    private final ArrayList<LocalDate> allowed = new ArrayList<>();
    private final DateRule rule;

    public DatePool(DateRule rule) {
        this.rule = rule;
    }

    public void clear() {
        allowed.clear();
    }

    public boolean addIfValid(LocalDate d) {
        if (!rule.canPick(d)) {
            return false;
        }
        if (!allowed.contains(d)) {
            allowed.add(d);
        }
        return true;
    }

    public boolean contains(LocalDate d) {
        return allowed.contains(d);
    }

    public LocalDate getMinDate() {
        return rule.getMinDate();
    }
}
