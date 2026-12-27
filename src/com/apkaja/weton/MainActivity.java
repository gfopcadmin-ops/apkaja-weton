package com.apkaja.weton;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.Calendar;

/**
 * Primbon Jawa: Weton & Kalender Jawa - APK Aja (com.apkaja.weton)
 * Offline, no permissions: today's weton, birth-date weton lookup, weton jodoh, and a
 * month calendar with pasaran labels.
 */
public class MainActivity extends Activity {

    private static final int BG = 0xFF14100B;
    private static final int CARD = 0xFF221A11;
    private static final int ACCENT = 0xFFE9A13B;
    private static final int ACCENT_DARK = 0xFF3A2A12;
    private static final int TEXT = 0xFFF7F1E6;
    private static final int MUTED = 0xFFA5977F;
    private static final int LINE = 0x22FFFFFF;

    private int todayDays, todayY, todayM, todayD;
    private int calYear, calMonth;
    private TextView calTitle;
    private GridLayout calGrid;

    private int dp(float v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }

    private GradientDrawable round(int fill, int stroke, float radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setColor(fill);
        g.setCornerRadius(dp(radiusDp));
        if (stroke != 0) g.setStroke(dp(1), stroke);
        return g;
    }

    private TextView text(String s, float sp, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(sp);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private LinearLayout card() {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setBackground(round(CARD, 0, 22));
        c.setPadding(dp(16), dp(16), dp(16), dp(16));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(14);
        c.setLayoutParams(lp);
        return c;
    }

    private TextView button(String label) {
        TextView b = text(label, 16, 0xFF24170A, true);
        b.setGravity(Gravity.CENTER);
        b.setPadding(dp(16), dp(13), dp(16), dp(13));
        b.setBackground(round(ACCENT, 0, 14));
        return b;
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        Window w = getWindow();
        w.setStatusBarColor(BG);
        w.setNavigationBarColor(BG);

        Calendar now = Calendar.getInstance();
        todayY = now.get(Calendar.YEAR);
        todayM = now.get(Calendar.MONTH) + 1;
        todayD = now.get(Calendar.DAY_OF_MONTH);
        todayDays = WetonCalc.daysFromCivil(todayY, todayM, todayD);
        calYear = todayY;
        calMonth = todayM;

        ScrollView sv = new ScrollView(this);
        sv.setBackgroundColor(BG);
        sv.setFillViewport(true);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(22), dp(16), dp(24));
        sv.addView(root);

        // ---------- header ----------
        TextView title = text("Primbon Jawa", 25, ACCENT, true);
        root.addView(title);
        root.addView(text("Weton, wuku & kalender Jawa \u2022 offline \u2022 tanpa iklan", 12, MUTED, false));

        // ---------- today card ----------
        LinearLayout cToday = card();
        cToday.addView(text("HARI INI", 11, MUTED, true));
        TextView bigWeton = text(WetonCalc.wetonName(todayDays), 36, TEXT, true);
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        blp.topMargin = dp(4);
        cToday.addView(bigWeton, blp);
        int hIdx = WetonCalc.weekday(todayDays);
        int pIdx = WetonCalc.pasaran(todayDays);
        TextView neptuView = text("Neptu " + WetonCalc.neptu(todayDays) + "  (" + WetonCalc.HARI[hIdx] + " " + WetonCalc.NEPTU_HARI[hIdx] + " + " + WetonCalc.PASARAN[pIdx] + " " + WetonCalc.NEPTU_PASARAN[pIdx] + ")", 15, ACCENT, true);
        LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        nlp.topMargin = dp(6);
        cToday.addView(neptuView, nlp);
        int wIdx = WetonCalc.wuku(todayDays);
        cToday.addView(text("Wuku " + WetonCalc.WUKU[wIdx] + ", hari ke-" + WetonCalc.wukuDay(todayDays) + " dari 7", 14, TEXT, false));
        cToday.addView(text(WetonCalc.HARI[hIdx] + ", " + todayD + " " + WetonCalc.BULAN[todayM - 1] + " " + todayY, 13, MUTED, false));
        root.addView(cToday);

        // ---------- birth weton card ----------
        LinearLayout cBirth = card();
        cBirth.addView(text("CEK WETON KELAHIRAN", 11, MUTED, true));
        final DateRow drBirth = new DateRow(this);
        LinearLayout.LayoutParams dlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dlp.topMargin = dp(6);
        cBirth.addView(drBirth, dlp);
        final TextView resBirth = text("Pilih tanggal lahir lalu tekan tombol di bawah.", 14, MUTED, false);
        LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rlp.topMargin = dp(8);
        resBirth.setLineSpacing(dp(3), 1f);
        cBirth.addView(resBirth, rlp);
        TextView btnBirth = button("Hitung Weton");
        LinearLayout.LayoutParams blp2 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        blp2.topMargin = dp(8);
        cBirth.addView(btnBirth, blp2);
        btnBirth.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                int d = drBirth.days();
                int hi = WetonCalc.weekday(d), pi = WetonCalc.pasaran(d), wi = WetonCalc.wuku(d);
                int n = WetonCalc.neptu(d);
                resBirth.setTextColor(TEXT);
                resBirth.setText(WetonCalc.wetonName(d)
                        + "\nNeptu " + n + " (" + WetonCalc.HARI[hi] + " " + WetonCalc.NEPTU_HARI[hi] + " + " + WetonCalc.PASARAN[pi] + " " + WetonCalc.NEPTU_PASARAN[pi] + ")"
                        + "\nWuku " + WetonCalc.WUKU[wi] + ", hari ke-" + WetonCalc.wukuDay(d) + " dari 7"
                        + "\n" + drBirth.day() + " " + WetonCalc.BULAN[drBirth.month() - 1] + " " + drBirth.year());
            }
        });
        root.addView(cBirth);

        // ---------- jodoh card ----------
        LinearLayout cJodoh = card();
        cJodoh.addView(text("WETON JODOH (KECOCOKAN)", 11, MUTED, true));
        cJodoh.addView(text("Weton kamu", 13, MUTED, false));
        final DateRow dr1 = new DateRow(this);
        cJodoh.addView(dr1, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        TextView lbl2 = text("Weton pasangan", 13, MUTED, false);
        LinearLayout.LayoutParams l2lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        l2lp.topMargin = dp(8);
        cJodoh.addView(lbl2, l2lp);
        final DateRow dr2 = new DateRow(this);
        cJodoh.addView(dr2, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        final TextView resJodoh = text("Pilih dua tanggal lahir, lalu tekan Hitung Kecocokan.", 14, MUTED, false);
        LinearLayout.LayoutParams jlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        jlp.topMargin = dp(8);
        resJodoh.setLineSpacing(dp(3), 1f);
        cJodoh.addView(resJodoh, jlp);
        TextView btnJodoh = button("Hitung Kecocokan");
        LinearLayout.LayoutParams blp3 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        blp3.topMargin = dp(8);
        cJodoh.addView(btnJodoh, blp3);
        btnJodoh.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                int d1 = dr1.days(), d2 = dr2.days();
                int n1 = WetonCalc.neptu(d1), n2 = WetonCalc.neptu(d2);
                int total = n1 + n2;
                int ji = WetonCalc.jodohIndex(total);
                resJodoh.setTextColor(TEXT);
                resJodoh.setText("Kamu: " + WetonCalc.wetonName(d1) + " (neptu " + n1 + ")"
                        + "\nPasangan: " + WetonCalc.wetonName(d2) + " (neptu " + n2 + ")"
                        + "\nJumlah neptu: " + total + " \u2192 sisa " + ji + " dari 8"
                        + "\n\nHasil: " + WetonCalc.JODOH[ji]
                        + "\n" + WetonCalc.JODOH_ARTI[ji]
                        + "\n\nWeton kamu: wuku " + WetonCalc.WUKU[WetonCalc.wuku(d1)]
                        + " \u2022 Weton pasangan: wuku " + WetonCalc.WUKU[WetonCalc.wuku(d2)]);
            }
        });
        root.addView(cJodoh);

        // ---------- calendar card ----------
        LinearLayout cCal = card();
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        TextView prev = text("\u2039", 30, ACCENT, true);
        prev.setGravity(Gravity.CENTER);
        prev.setBackground(round(ACCENT_DARK, 0, 12));
        header.addView(prev, new LinearLayout.LayoutParams(dp(44), dp(44)));
        calTitle = text("", 17, TEXT, true);
        calTitle.setGravity(Gravity.CENTER);
        header.addView(calTitle, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        TextView next = text("\u203A", 30, ACCENT, true);
        next.setGravity(Gravity.CENTER);
        next.setBackground(round(ACCENT_DARK, 0, 12));
        header.addView(next, new LinearLayout.LayoutParams(dp(44), dp(44)));
        cCal.addView(header);

        LinearLayout dow = new LinearLayout(this);
        dow.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams dowlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dowlp.topMargin = dp(10);
        cCal.addView(dow, dowlp);
        String[] dows = {"Min", "Sen", "Sel", "Rab", "Kam", "Jum", "Sab"};
        for (String s : dows) {
            TextView t = text(s, 12, MUTED, true);
            t.setGravity(Gravity.CENTER);
            dow.addView(t, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        }

        calGrid = new GridLayout(this);
        calGrid.setColumnCount(7);
        LinearLayout.LayoutParams glp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        glp.topMargin = dp(6);
        cCal.addView(calGrid, glp);

        TextView legend = text("Lg Legi \u2022 Ph Pahing \u2022 Pn Pon \u2022 Wg Wage \u2022 Kl Kliwon", 11, MUTED, false);
        LinearLayout.LayoutParams llp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        llp.topMargin = dp(8);
        cCal.addView(legend, llp);
        root.addView(cCal);

        prev.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                calMonth--;
                if (calMonth < 1) { calMonth = 12; calYear--; }
                renderCalendar();
            }
        });
        next.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                calMonth++;
                if (calMonth > 12) { calMonth = 1; calYear++; }
                renderCalendar();
            }
        });

        // ---------- disclaimer ----------
        TextView disc = text("Perhitungan weton memakai patokan yang umum dipakai di primbon Jawa (neptu hari + pasaran, siklus wuku 30 x 7 hari, pola jodoh bagi 8). Hasil hanya untuk pengetahuan budaya dan hiburan, bukan ramalan pasti.", 11, MUTED, false);
        LinearLayout.LayoutParams dsc = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dsc.topMargin = dp(16);
        disc.setLineSpacing(dp(2), 1f);
        root.addView(disc, dsc);
        TextView footer = text("APK Aja \u2022 apkaja.com", 11, 0xFF6B604E, false);
        LinearLayout.LayoutParams flp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        flp.topMargin = dp(10);
        root.addView(footer, flp);

        setContentView(sv);
        renderCalendar();
    }

    private void renderCalendar() {
        calTitle.setText(WetonCalc.BULAN[calMonth - 1] + " " + calYear);
        calGrid.removeAllViews();
        int first = WetonCalc.daysFromCivil(calYear, calMonth, 1);
        int offset = WetonCalc.weekday(first); // 0 = Minggu column
        int dim = WetonCalc.daysInMonth(calYear, calMonth);
        int rows = (offset + dim + 6) / 7;
        int total = rows * 7;
        for (int i = 0; i < total; i++) {
            int dayNum = i - offset + 1;
            LinearLayout cell = new LinearLayout(this);
            cell.setOrientation(LinearLayout.VERTICAL);
            cell.setGravity(Gravity.CENTER);
            GridLayout.LayoutParams glp = new GridLayout.LayoutParams();
            glp.width = 0;
            glp.height = dp(46);
            glp.rowSpec = GridLayout.spec(i / 7);
            glp.columnSpec = GridLayout.spec(i % 7, 1f);
            cell.setLayoutParams(glp);
            if (dayNum >= 1 && dayNum <= dim) {
                int days = WetonCalc.daysFromCivil(calYear, calMonth, dayNum);
                boolean isToday = days == todayDays;
                TextView num = text(String.valueOf(dayNum), 15, isToday ? 0xFF24170A : TEXT, isToday);
                num.setGravity(Gravity.CENTER_HORIZONTAL);
                TextView pas = text(WetonCalc.PASARAN_SINGKAT[WetonCalc.pasaran(days)], 10, isToday ? 0xFF24170A : MUTED, false);
                pas.setGravity(Gravity.CENTER_HORIZONTAL);
                cell.addView(num);
                cell.addView(pas);
                if (isToday) cell.setBackground(round(ACCENT, 0, 10));
            }
            calGrid.addView(cell);
        }
    }
}