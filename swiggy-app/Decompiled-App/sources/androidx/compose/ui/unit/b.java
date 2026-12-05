package androidx.compose.ui.unit;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8722a;

    public /* synthetic */ b(long j2) {
        this.f8722a = j2;
    }

    public static final long a(int i2, int i3, int i4, int i5) {
        if (i3 < i2 || i5 < i4 || i2 < 0 || i4 < 0) {
            j.a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return c.h(i2, i3, i4, i5);
    }

    public static /* synthetic */ long b(long j2, int i2, int i3, int i4, int i5, int i6) {
        if ((i6 & 1) != 0) {
            i2 = k(j2);
        }
        if ((i6 & 2) != 0) {
            i3 = i(j2);
        }
        if ((i6 & 4) != 0) {
            i4 = j(j2);
        }
        if ((i6 & 8) != 0) {
            i5 = h(j2);
        }
        return a(i2, i3, i4, i5);
    }

    public static final boolean c(long j2, long j3) {
        return j2 == j3;
    }

    public static final boolean d(long j2) {
        int i2 = (int) (3 & j2);
        int i3 = (((i2 & 2) >> 1) * 3) + ((i2 & 1) << 1);
        return (((int) (j2 >> (i3 + 46))) & ((1 << (18 - i3)) - 1)) != 0;
    }

    public static final boolean e(long j2) {
        int i2 = (int) (3 & j2);
        return (((int) (j2 >> 33)) & ((1 << a.a((i2 & 2) >> 1, 3, (i2 & 1) << 1, 13)) - 1)) != 0;
    }

    public static final boolean f(long j2) {
        int i2 = (int) (3 & j2);
        int i3 = (((i2 & 2) >> 1) * 3) + ((i2 & 1) << 1);
        int i4 = (1 << (18 - i3)) - 1;
        int i5 = ((int) (j2 >> (i3 + 15))) & i4;
        int i6 = ((int) (j2 >> (i3 + 46))) & i4;
        return i5 == (i6 == 0 ? Integer.MAX_VALUE : i6 - 1);
    }

    public static final boolean g(long j2) {
        int i2 = (int) (3 & j2);
        int iA = (1 << a.a((i2 & 2) >> 1, 3, (i2 & 1) << 1, 13)) - 1;
        int i3 = ((int) (j2 >> 2)) & iA;
        int i4 = ((int) (j2 >> 33)) & iA;
        return i3 == (i4 == 0 ? Integer.MAX_VALUE : i4 - 1);
    }

    public static final int h(long j2) {
        int i2 = (int) (3 & j2);
        int i3 = (((i2 & 2) >> 1) * 3) + ((i2 & 1) << 1);
        int i4 = ((int) (j2 >> (i3 + 46))) & ((1 << (18 - i3)) - 1);
        if (i4 == 0) {
            return Integer.MAX_VALUE;
        }
        return i4 - 1;
    }

    public static final int i(long j2) {
        int i2 = (int) (3 & j2);
        int i3 = (int) (j2 >> 33);
        int iA = i3 & ((1 << a.a((i2 & 2) >> 1, 3, (i2 & 1) << 1, 13)) - 1);
        if (iA == 0) {
            return Integer.MAX_VALUE;
        }
        return iA - 1;
    }

    public static final int j(long j2) {
        int i2 = (int) (3 & j2);
        int i3 = (((i2 & 2) >> 1) * 3) + ((i2 & 1) << 1);
        return ((int) (j2 >> (i3 + 15))) & ((1 << (18 - i3)) - 1);
    }

    public static final int k(long j2) {
        int i2 = (int) (3 & j2);
        return ((int) (j2 >> 2)) & ((1 << a.a((i2 & 2) >> 1, 3, (i2 & 1) << 1, 13)) - 1);
    }

    public static final boolean l(long j2) {
        int i2 = (int) (3 & j2);
        int i3 = (((i2 & 2) >> 1) * 3) + ((i2 & 1) << 1);
        return ((((int) (j2 >> 33)) & ((1 << (i3 + 13)) - 1)) - 1 == 0) | ((((int) (j2 >> (i3 + 46))) & ((1 << (18 - i3)) - 1)) - 1 == 0);
    }

    public static String m(long j2) {
        int i2 = i(j2);
        String strValueOf = i2 == Integer.MAX_VALUE ? "Infinity" : String.valueOf(i2);
        int iH = h(j2);
        String strValueOf2 = iH != Integer.MAX_VALUE ? String.valueOf(iH) : "Infinity";
        StringBuilder sb = new StringBuilder("Constraints(minWidth = ");
        sb.append(k(j2));
        sb.append(", maxWidth = ");
        sb.append(strValueOf);
        sb.append(", minHeight = ");
        sb.append(j(j2));
        sb.append(", maxHeight = ");
        return androidx.camera.camera2.internal.l.t(sb, strValueOf2, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f8722a == ((b) obj).f8722a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8722a);
    }

    public final String toString() {
        return m(this.f8722a);
    }
}
