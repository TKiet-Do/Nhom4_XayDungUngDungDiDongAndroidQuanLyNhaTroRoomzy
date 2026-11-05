package com.rbys.roomzy.util;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AppFormatUtils {

    private static final Locale VI_LOCALE = new Locale("vi", "VN");
    private static final DecimalFormatSymbols VI_SYMBOLS;

    static {
        VI_SYMBOLS = new DecimalFormatSymbols(VI_LOCALE);
        VI_SYMBOLS.setGroupingSeparator('.');
        VI_SYMBOLS.setDecimalSeparator(',');
    }

    public static String formatCurrency(double amount) {
        DecimalFormat df = new DecimalFormat("#,###", VI_SYMBOLS);
        return df.format(amount) + " đ";
    }

    public static String formatCurrencyVnd(double amount) {
        DecimalFormat df = new DecimalFormat("#,###", VI_SYMBOLS);
        return df.format(amount) + " VNĐ";
    }

    public static String formatNumber(double number) {
        DecimalFormat df = new DecimalFormat("#,###", VI_SYMBOLS);
        return df.format(number);
    }

    public static String formatDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) return "";
        dateStr = dateStr.trim();
        if (dateStr.matches("\\d{2}/\\d{2}/\\d{4}")) return dateStr;
        try {
            if (dateStr.length() > 10) {
                SimpleDateFormat src = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
                Date date = src.parse(dateStr);
                SimpleDateFormat dest = new SimpleDateFormat("dd/MM/yyyy", VI_LOCALE);
                return date != null ? dest.format(date) : dateStr;
            } else if (dateStr.matches("\\d{4}-\\d{2}-\\d{2}")) {
                SimpleDateFormat src = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                Date date = src.parse(dateStr);
                SimpleDateFormat dest = new SimpleDateFormat("dd/MM/yyyy", VI_LOCALE);
                return date != null ? dest.format(date) : dateStr;
            }
        } catch (ParseException ignored) {}
        return dateStr;
    }

    public static String formatDateTime(String dateTimeStr) {
        if (dateTimeStr == null || dateTimeStr.trim().isEmpty()) return "";
        dateTimeStr = dateTimeStr.trim();
        if (dateTimeStr.matches("\\d{2}:\\d{2} \\d{2}/\\d{2}/\\d{4}")) return dateTimeStr;
        try {
            if (dateTimeStr.contains(" ")) {
                SimpleDateFormat src = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
                Date date = src.parse(dateTimeStr);
                SimpleDateFormat dest = new SimpleDateFormat("HH:mm dd/MM/yyyy", VI_LOCALE);
                return date != null ? dest.format(date) : dateTimeStr;
            } else {
                return formatDate(dateTimeStr);
            }
        } catch (ParseException ignored) {}
        return dateTimeStr;
    }

    public static String formatMonth(String monthStr) {
        if (monthStr == null || monthStr.trim().isEmpty()) return "";
        monthStr = monthStr.trim();
        if (monthStr.matches("\\d{4}-\\d{2}")) {
            String[] parts = monthStr.split("-");
            return "Tháng " + parts[1] + "/" + parts[0];
        }
        if (monthStr.matches("\\d{2}/\\d{4}")) {
            return "Tháng " + monthStr;
        }
        return monthStr;
    }

    public static String formatMonthShort(String monthStr) {
        if (monthStr == null || monthStr.trim().isEmpty()) return "";
        monthStr = monthStr.trim();
        if (monthStr.matches("\\d{4}-\\d{2}")) {
            String[] parts = monthStr.split("-");
            return parts[1] + "/" + parts[0];
        }
        return monthStr;
    }

    public static String formatDateRange(String startDate, String endDate) {
        String s = formatDate(startDate);
        String e = formatDate(endDate);
        if (s.isEmpty() && e.isEmpty()) return "";
        if (s.isEmpty()) return e;
        if (e.isEmpty()) return s;
        return s + " - " + e;
    }

    public static String toIsoDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) return "";
        dateStr = dateStr.trim();
        if (dateStr.matches("\\d{2}/\\d{2}/\\d{4}")) {
            String[] parts = dateStr.split("/");
            return parts[2] + "-" + parts[1] + "-" + parts[0];
        }
        return dateStr;
    }
}
