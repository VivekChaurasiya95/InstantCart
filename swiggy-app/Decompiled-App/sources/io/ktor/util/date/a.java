package io.ktor.util.date;

import in.swiggy.android.tejas.r;
import j$.util.DesugarTimeZone;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f86259a;
    public static final int[] b;

    static {
        DesugarTimeZone.getTimeZone("GMT");
        f86259a = new int[]{0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334};
        b = new int[]{0, 31, 60, 91, 121, 152, 182, 213, 244, 274, 305, 335};
    }

    public static final d a(Long l2) {
        int i2;
        int i3;
        long jLongValue = l2 != null ? l2.longValue() : System.currentTimeMillis();
        long jFloorDiv = Math.floorDiv(jLongValue, 1000L);
        long jFloorMod = Math.floorMod(jFloorDiv, 86400L);
        int i4 = (int) (jFloorMod % 60);
        int i5 = (int) ((jFloorMod / 60) % 60);
        int i6 = (int) (jFloorMod / 3600);
        int iFloorDiv = (int) Math.floorDiv(jFloorDiv, 86400L);
        WeekDay.Companion.getClass();
        WeekDay weekDay = (WeekDay) WeekDay.getEntries().get(((iFloorDiv % 7) + 10) % 7);
        int i7 = 719468 + iFloorDiv;
        if (i7 >= 0) {
            i2 = i7 / 146097;
            i3 = i7 % 146097;
        } else {
            i2 = (iFloorDiv + 573372) / 146097;
            i3 = i7 - (146097 * i2);
        }
        int i8 = (((i3 / 36524) + (i3 - (i3 / 1460))) - (i3 / 146096)) / 365;
        int i9 = (i2 * r.ERROR_CODE_BAD_REQUEST) + i8;
        int i10 = i3 - (((i8 / 4) + (i8 * 365)) - (i8 / 100));
        int i11 = ((i10 * 5) + 2) / 153;
        int i12 = (i10 - (((i11 * 153) + 2) / 5)) + 1;
        int i13 = i11 < 10 ? i11 + 2 : i11 - 10;
        if (i13 <= 1) {
            i9++;
        }
        int i14 = i9;
        int i15 = ((i14 % 4 != 0 || (i14 % 100 == 0 && i14 % r.ERROR_CODE_BAD_REQUEST != 0)) ? f86259a : b)[i13] + i12;
        Month.Companion.getClass();
        return new d(i4, i5, i6, weekDay, i12, i15, (Month) Month.getEntries().get(i13), i14, jLongValue);
    }
}
