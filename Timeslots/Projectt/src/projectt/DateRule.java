
package online_appointment;

import java.time.LocalDate;

public class DateRule {
    private LocalDate minDate = LocalDate.now(); // or LocalDate.of(2026, 12, 10)

    public DateRule() {}
    public DateRule(LocalDate minDate) { this.minDate = minDate; }

    public boolean canPick(LocalDate d) { return d != null && !d.isBefore(minDate); }
    public LocalDate getMinDate() { return minDate; }
}

