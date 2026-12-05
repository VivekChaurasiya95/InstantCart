package kotlin.math;

/* JADX INFO: loaded from: classes3.dex */
public class c extends b {
    public static int a(double d2) {
        if (Double.isNaN(d2)) {
            com.google.gson.internal.c.t("Cannot round NaN value.");
            return 0;
        }
        if (d2 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d2 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d2);
    }

    public static int b(float f2) {
        if (!Float.isNaN(f2)) {
            return Math.round(f2);
        }
        com.google.gson.internal.c.t("Cannot round NaN value.");
        return 0;
    }

    public static long c(double d2) {
        if (!Double.isNaN(d2)) {
            return Math.round(d2);
        }
        com.google.gson.internal.c.t("Cannot round NaN value.");
        return 0L;
    }
}
