package com.apkaja.weton;

/**
 * Pure-Java primbon calendar math (no Android dependencies).
 *
 * Verified anchors (Dec 2026 / Jan 2027):
 *   2026-12-27 = Minggu Pon, neptu 12, wuku Julungwangi day 1
 *   2026-12-01 = Selasa Pahing, wuku Tolu day 3
 *   2027-01-13 = Rabu Kliwon, wuku Galungan day 4 (Galungan, Bali)
 *   2027-01-23 = Sabtu Kliwon, wuku Kuningan day 7 (Kuningan)
 *   1945-08-17 = Jumat Legi (Proklamasi Kemerdekaan)
 */
public final class WetonCalc {

    public static final String[] HARI = {"Minggu", "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
    public static final String[] HARI_SINGKAT = {"Min", "Sen", "Sel", "Rab", "Kam", "Jum", "Sab"};
    public static final int[] NEPTU_HARI = {5, 4, 3, 7, 8, 6, 9};

    public static final String[] PASARAN = {"Legi", "Pahing", "Pon", "Wage", "Kliwon"};
    public static final String[] PASARAN_SINGKAT = {"Lg", "Ph", "Pn", "Wg", "Kl"};
    public static final int[] NEPTU_PASARAN = {5, 9, 7, 4, 8};

    public static final String[] WUKU = {
            "Sinta", "Landep", "Wukir", "Kurantil", "Tolu", "Gumbreg",
            "Wariga", "Warigadean", "Julungwangi", "Sungsang", "Galungan", "Kuningan",
            "Langkir", "Mandasiya", "Julungpujut", "Pahang", "Kuruwelut", "Marakeh",
            "Tambir", "Medangkungan", "Maktal", "Wuye", "Manahil", "Prangbakat",
            "Bala", "Wugu", "Wayang", "Kulawu", "Dukut", "Watugala"
    };

    /** Index by (neptu1 + neptu2) % 8. */
    public static final String[] JODOH = {
            "Pesthi", "Pegat", "Ratu", "Jodoh", "Topo", "Tinari", "Padu", "Sujanan"
    };

    public static final String[] JODOH_ARTI = {
            "Diyakini rukun, tenteram, dan awet sampai lanjut usia.",
            "Diyakini sering menghadapi ujian; komunikasi dan kesabaran jadi kunci.",
            "Diyakini sebagai pasangan yang harmonis, dihormati, dan disegani lingkungan.",
            "Diyakini saling cocok dan menerima kekurangan masing-masing hingga tua.",
            "Diyakini berat di awal, lalu membaik seiring waktu bila saling mengalah.",
            "Diyakini mudah mendapat rezeki dan hidup bahagia.",
            "Diyakini sering berselisih paham; perlu belajar mengelola emosi.",
            "Diyakini rawan cemburu dan konflik; butuh kepercayaan serta keterbukaan."
    };

    public static final String[] BULAN = {
            "Januari", "Februari", "Maret", "April", "Mei", "Juni",
            "Juli", "Agustus", "September", "Oktober", "November", "Desember"
    };

    private static final int ANCHOR = daysFromCivil(2026, 12, 27); // Minggu Pon, wuku #9 day 1
    private static final int ANCHOR_WUKU = 8; // 0-based index of Julungwangi

    private WetonCalc() {}

    /** Days since 1970-01-01 (Howard Hinnant's civil calendar algorithm). */
    public static int daysFromCivil(int y, int m, int d) {
        y -= (m <= 2) ? 1 : 0;
        final int era = (y >= 0 ? y : y - 399) / 400;
        final int yoe = y - era * 400;
        final int doy = (153 * (m + (m > 2 ? -3 : 9)) + 2) / 5 + d - 1;
        final int doe = yoe * 365 + yoe / 4 - yoe / 100 + doy;
        return era * 146097 + doe - 719468;
    }

    public static int floorDiv(int a, int b) {
        int q = a / b;
        if ((a % b != 0) && ((a < 0) != (b < 0))) q--;
        return q;
    }

    public static int floorMod(int a, int b) {
        int r = a % b;
        return (r < 0) ? r + b : r;
    }

    public static int weekday(int days) {
        return floorMod(days + 4, 7); // 0 = Minggu (1970-01-01 was Thursday)
    }

    public static int pasaran(int days) {
        return floorMod(2 + days - ANCHOR, 5); // anchor day = Pon (index 2)
    }

    public static int wuku(int days) {
        return floorMod(ANCHOR_WUKU + floorDiv(days - ANCHOR, 7), 30);
    }

    public static int wukuDay(int days) {
        return floorMod(days - ANCHOR, 7) + 1;
    }

    public static int neptu(int days) {
        return NEPTU_HARI[weekday(days)] + NEPTU_PASARAN[pasaran(days)];
    }

    public static String wetonName(int days) {
        return HARI[weekday(days)] + " " + PASARAN[pasaran(days)];
    }

    public static boolean isLeap(int y) {
        return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
    }

    public static int daysInMonth(int y, int m) { // m: 1..12
        switch (m) {
            case 2: return isLeap(y) ? 29 : 28;
            case 4: case 6: case 9: case 11: return 30;
            default: return 31;
        }
    }

    public static int jodohIndex(int totalNeptu) {
        return totalNeptu % 8;
    }
}