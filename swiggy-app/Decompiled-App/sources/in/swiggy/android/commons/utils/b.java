package in.swiggy.android.commons.utils;

import android.graphics.Color;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static int a(String str) {
        str.getClass();
        try {
            return Color.parseColor(str);
        } catch (Exception e2) {
            w.l("ColorUtils", e2);
            return 0;
        }
    }
}
