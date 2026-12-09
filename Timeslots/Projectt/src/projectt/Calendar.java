package online_appointment;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.Locale;

public class Calendar {
    private int year;
    private int month; // 1 = January ... 12 = December
    

    public Calendar(int year, int month) {
        setYearMonth(year, month);
    }

    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public void setYearMonth(int year, int month) {
        if (month < 1 || month > 12) {
           
        }
        this.year = year;
        this.month = month;
    }

    public void setMonth(int month) {
        setYearMonth(this.year, month);
    }

    public void nextMonth() {
        YearMonth next = YearMonth.of(year, month).plusMonths(1);
        this.year = next.getYear();
        this.month = next.getMonthValue();
    }

    public void previousMonth() {
        YearMonth prev = YearMonth.of(year, month).minusMonths(1);
        this.year = prev.getYear();
        this.month = prev.getMonthValue();
    }

    public String getMonthYearLabel() {
        YearMonth ym = YearMonth.of(year, month);
        String name = ym.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        return name + " " + year;
    }

    public int getDaysInMonth() {
     return YearMonth.of(year, month).lengthOfMonth();
    }

    public int getStartDayIndexSunToSat() {
       java.time.DayOfWeek dow = LocalDate.of(year, month, 1).getDayOfWeek();
    return dow.getValue() % 7;
    }
}
    

