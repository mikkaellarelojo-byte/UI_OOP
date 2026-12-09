
package online_appointment;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateSelectionModel {
    private static final String[] MONTHS = {
        "January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"
    };

    private int year;
    private int month; // 1..12
    private LocalDate selectedDate;

    public DateSelectionModel(int year, int month) {
        this.year = year;
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public LocalDate getSelectedDate() {
        return selectedDate;
    }

    public void setMonth(int month) {
        if (month >= 1 && month <= 12) {
            this.month = month;
            this.selectedDate = null; // clear day pick when switching months
        }
    }

    public void previousMonth() {
        if (month == 1) {
            month = 12;
            year--;
        } else {
            month--;
        }
        selectedDate = null;
    }

    public void nextMonth() {
        if (month == 12) {
            month = 1;
            year++;
        } else {
            month++;
        }
        selectedDate = null;
    }

    public LocalDate selectDay(int day) {
        this.selectedDate = LocalDate.of(year, month, day);
        return this.selectedDate;
    }

    public String getMonthYearLabel() {
        return MONTHS[month - 1] + " " + year;
    }

    public String formatSelectedDate() {
        if (selectedDate == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy");
        return selectedDate.format(formatter);
    }

    
}
