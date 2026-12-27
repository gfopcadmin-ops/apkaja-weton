package com.apkaja.weton;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.NumberPicker;

/** Day / Month / Year wheel picker with month names and day clamping. */
public class DateRow extends LinearLayout {

    public static final int YEAR_MIN = 1940;
    public static final int YEAR_MAX = 2027;

    private NumberPicker npDay, npMonth, npYear;

    public DateRow(Context c) {
        super(c);
        init(c);
    }

    public DateRow(Context c, AttributeSet a) {
        super(c, a);
        init(c);
    }

    private void init(Context c) {
        setOrientation(HORIZONTAL);
        LayoutInflater.from(c).inflate(R.layout.date_row, this, true);
        npDay = findViewById(R.id.npDay);
        npMonth = findViewById(R.id.npMonth);
        npYear = findViewById(R.id.npYear);

        npDay.setMinValue(1);
        npDay.setMaxValue(31);
        npDay.setWrapSelectorWheel(true);

        npMonth.setMinValue(0);
        npMonth.setMaxValue(11);
        npMonth.setDisplayedValues(WetonCalc.BULAN);
        npMonth.setWrapSelectorWheel(false);

        npYear.setMinValue(YEAR_MIN);
        npYear.setMaxValue(YEAR_MAX);
        npYear.setWrapSelectorWheel(false);

        NumberPicker.OnValueChangeListener l = new NumberPicker.OnValueChangeListener() {
            public void onValueChange(NumberPicker picker, int oldVal, int newVal) {
                clampDay();
            }
        };
        npMonth.setOnValueChangedListener(l);
        npYear.setOnValueChangedListener(l);

        npDay.setDescendantFocusability(NumberPicker.FOCUS_BLOCK_DESCENDANTS);
        npMonth.setDescendantFocusability(NumberPicker.FOCUS_BLOCK_DESCENDANTS);
        npYear.setDescendantFocusability(NumberPicker.FOCUS_BLOCK_DESCENDANTS);

        setDate(1995, 8, 17);
    }

    private static int clamp(int v, int lo, int hi) {
        return Math.max(lo, Math.min(hi, v));
    }

    public void setDate(int y, int m, int d) {
        npYear.setValue(clamp(y, YEAR_MIN, YEAR_MAX));
        npMonth.setValue(clamp(m, 1, 12) - 1);
        clampDay();
        npDay.setValue(Math.min(clamp(d, 1, 31), npDay.getMaxValue()));
    }

    private void clampDay() {
        int y = npYear.getValue();
        int m = npMonth.getValue() + 1;
        int dim = WetonCalc.daysInMonth(y, m);
        if (npDay.getMaxValue() != dim) {
            int cur = npDay.getValue();
            npDay.setMaxValue(dim);
            if (cur > dim) npDay.setValue(dim);
        }
    }

    public int year() { return npYear.getValue(); }
    public int month() { return npMonth.getValue() + 1; }
    public int day() { return npDay.getValue(); }
    public int days() { return WetonCalc.daysFromCivil(year(), month(), day()); }
}