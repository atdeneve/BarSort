package com.decafdevs.barsort.util;

import android.widget.EditText;

import java.text.DecimalFormat;

public class NumberUtil {
    // This is a member variables so it can be more easily changed
    public final static DecimalFormat numberFormat = new DecimalFormat("#.##");

    public static String formatNumberOutput(Number number) {
        if (number == null)
            return "";
        return numberFormat.format(number);
    }

    public static Integer getValidIntegerInput(EditText editText) {
        String input = editText.getText().toString().trim();
        if (input.isEmpty())
            return null;

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            return null;
        }
    }

    public static Double getValidDoubleInput(EditText editText) {
        String input = editText.getText().toString().trim();
        if (input.isEmpty())
            return null;

        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException exception) {
            return null;
        }
    }
}
