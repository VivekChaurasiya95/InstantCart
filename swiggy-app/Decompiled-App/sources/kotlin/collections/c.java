package kotlin.collections;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public c(DefaultConstructorMarker defaultConstructorMarker) {
    }

    public static void a(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            com.google.gson.internal.c.i(i4, defpackage.w.u("startIndex: ", ", endIndex: ", i2, i3, ", size: "));
        } else {
            if (i2 <= i3) {
                return;
            }
            com.google.gson.internal.c.t(defpackage.w.g(i2, i3, "startIndex: ", " > endIndex: "));
        }
    }

    public static void b(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            kotlinx.io.a.i(defpackage.w.g(i2, i3, "index: ", ", size: "));
        }
    }

    public static void c(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            kotlinx.io.a.i(defpackage.w.g(i2, i3, "index: ", ", size: "));
        }
    }

    public static void d(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            com.google.gson.internal.c.i(i4, defpackage.w.u("fromIndex: ", ", toIndex: ", i2, i3, ", size: "));
        } else {
            if (i2 <= i3) {
                return;
            }
            com.google.gson.internal.c.t(defpackage.w.g(i2, i3, "fromIndex: ", " > toIndex: "));
        }
    }

    public static int e(int i2, int i3) {
        int i4 = i2 + (i2 >> 1);
        if (i4 - i3 < 0) {
            i4 = i3;
        }
        if (i4 - 2147483639 > 0) {
            return i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        return i4;
    }
}
