package in.swiggy.android.tejas.utils;

import defpackage.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static final double BASE = 2.0d;

    @NotNull
    public static final a Companion = new a(0);
    private static final int DEFAULT = -9999;
    public static final int EMPTY = 0;
    private int bitValue;
    private int position;

    public b(int i2, int i3, int i4) {
        i2 = (i4 & 1) != 0 ? DEFAULT : i2;
        i3 = (i4 & 2) != 0 ? DEFAULT : i3;
        this.position = i2;
        this.bitValue = i3;
        if (i2 == DEFAULT && i3 == DEFAULT) {
            com.google.gson.internal.c.t("Either position or bitValue needs to be provided.");
            throw null;
        }
        if (i2 != DEFAULT && i3 != DEFAULT) {
            com.google.gson.internal.c.t("Either position or bitValue needs to be provided, not both.");
            throw null;
        }
        if (i2 < 0 && i2 != DEFAULT) {
            com.google.gson.internal.c.t("Position can't be negative.");
            throw null;
        }
        if (i2 > 30) {
            com.google.gson.internal.c.t("Position can't be greater than 30.");
            throw null;
        }
        if (i3 == DEFAULT) {
            this.bitValue = i2 > 0 ? (int) Math.pow(BASE, i2 - 1) : 0;
        }
    }

    public final int a() {
        return this.bitValue;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return this.bitValue == ((b) obj).bitValue;
    }

    public final int hashCode() {
        return this.bitValue;
    }

    public final String toString() {
        String strValueOf;
        String binaryString = Integer.toBinaryString(this.bitValue);
        int i2 = this.position;
        String strValueOf2 = "DEFAULT";
        if (i2 != DEFAULT) {
            strValueOf = i2 != 0 ? String.valueOf(i2) : "EMPTY";
        } else {
            strValueOf = "DEFAULT";
        }
        int i3 = this.bitValue;
        if (i3 != DEFAULT) {
            strValueOf2 = i3 != 0 ? String.valueOf(i3) : "EMPTY";
        }
        StringBuilder sbW = w.w("pos = ", strValueOf, ", bitValue = ", strValueOf2, ", binary = ");
        sbW.append(binaryString);
        return sbW.toString();
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }

    public b() {
        this(0, 0, 3);
    }
}
