package com.example.sprintproject.model;

import java.util.Calendar;

public final class DateCalculation {
    public static String convertDaysToDate(int number) {
        String[] dateElement = new String[3];

        dateElement[2] = String.valueOf(number / 365);
        int remainNumber = number % 365;

        dateElement[0] = toMonth(remainNumber / 30);
        remainNumber %= 30;

        dateElement[1] = String.valueOf(remainNumber);

        return String.join(" ", dateElement);
    }

    public static String getTodayDate() {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH) + 1;
        int day = cal.get(Calendar.DAY_OF_MONTH);

        String monthString = toMonth(month);

        return String.format("%s %d %d", monthString, day, year);
    }

    public static int convertDateToDays(String date) {
        if (date == null) {
            return 0;
        }
        String[] dateElement = date.split(" ");
        if (dateElement.length != 3) {
            throw new IllegalArgumentException("Date format is invalid. "
                    + "Expected format: 'MMM dd yyyy'");
        }
        int month = reverseMonth(dateElement[0]);
        int day = Integer.parseInt(dateElement[1]);
        int year = Integer.parseInt(dateElement[2]);

        return month + day + year * 365;
    }

    public static int getDaysDifferent(String date1, String date2) {
        return convertDateToDays(date1) - convertDateToDays(date2);
    }

    public static String toMonth(int month) {
        switch (month) {
        case 2:
            return "FEB";
        case 3:
            return "MAR";
        case 4:
            return "APR";
        case 5:
            return "MAY";
        case 6:
            return "JUN";
        case 7:
            return "JUL";
        case 8:
            return "AUG";
        case 9:
            return "SEP";
        case 10:
            return "OCT";
        case 11:
            return "NOV";
        case 12:
            return "DEC";
        default:
            return "JAN";
        }
    }

    public static int reverseMonth(String month) {
        switch (month) {
        case "FEB":
            return 60;
        case "MAR":
            return 91;
        case "APR":
            return 121;
        case "MAY":
            return 152;
        case "JUN":
            return 182;
        case "JUL":
            return 213;
        case "AUG":
            return 243;
        case "SEP":
            return 274;
        case "OCT":
            return 304;
        case "NOV":
            return 335;
        case "DEC":
            return 365;
        default:
            return 31;
        }
    }
}
