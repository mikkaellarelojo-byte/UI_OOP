package online_appointment;

import java.time.LocalDate;

public class Booking {

    private final LocalDate minDate;

    public Booking() {
        this(LocalDate.now());
    }

    public Booking(LocalDate minDate) {
        this.minDate = minDate;
    }

    public boolean isAllowed(LocalDate date) {
        return date != null && !date.isBefore(minDate);
    }

    public LocalDate getMinDate() {
        return minDate;
    }
}
