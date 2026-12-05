package androidx.compose.ui.unit;

import defpackage.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final long a(int i2, int i3, int i4, int i5) {
        if (!((i4 >= 0) & (i3 >= i2) & (i5 >= i4) & (i2 >= 0))) {
            j.a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return h(i2, i3, i4, i5);
    }

    public static /* synthetic */ long b(int i2, int i3, int i4, int i5, int i6) {
        if ((i6 & 1) != 0) {
            i2 = 0;
        }
        if ((i6 & 2) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        if ((i6 & 4) != 0) {
            i4 = 0;
        }
        if ((i6 & 8) != 0) {
            i5 = Integer.MAX_VALUE;
        }
        return a(i2, i3, i4, i5);
    }

    public static final int c(int i2) {
        if (i2 < 8191) {
            return 13;
        }
        if (i2 < 32767) {
            return 15;
        }
        if (i2 < 65535) {
            return 16;
        }
        return i2 < 262143 ? 18 : 255;
    }

    public static final long d(long j2, long j3) {
        int i2 = (int) (j3 >> 32);
        int iK = b.k(j2);
        int i3 = b.i(j2);
        if (i2 < iK) {
            i2 = iK;
        }
        if (i2 <= i3) {
            i3 = i2;
        }
        int i4 = (int) (j3 & 4294967295L);
        int iJ = b.j(j2);
        int iH = b.h(j2);
        if (i4 < iJ) {
            i4 = iJ;
        }
        if (i4 <= iH) {
            iH = i4;
        }
        return (((long) i3) << 32) | (((long) iH) & 4294967295L);
    }

    public static final long e(long j2, long j3) {
        int iK = b.k(j2);
        int i2 = b.i(j2);
        int iJ = b.j(j2);
        int iH = b.h(j2);
        int iK2 = b.k(j3);
        if (iK2 < iK) {
            iK2 = iK;
        }
        if (iK2 > i2) {
            iK2 = i2;
        }
        int i3 = b.i(j3);
        if (i3 >= iK) {
            iK = i3;
        }
        if (iK <= i2) {
            i2 = iK;
        }
        int iJ2 = b.j(j3);
        if (iJ2 < iJ) {
            iJ2 = iJ;
        }
        if (iJ2 > iH) {
            iJ2 = iH;
        }
        int iH2 = b.h(j3);
        if (iH2 >= iJ) {
            iJ = iH2;
        }
        if (iJ <= iH) {
            iH = iJ;
        }
        return a(iK2, i2, iJ2, iH);
    }

    public static final int f(int i2, long j2) {
        int iJ = b.j(j2);
        int iH = b.h(j2);
        if (i2 < iJ) {
            i2 = iJ;
        }
        return i2 > iH ? iH : i2;
    }

    public static final int g(int i2, long j2) {
        int iK = b.k(j2);
        int i3 = b.i(j2);
        if (i2 < iK) {
            i2 = iK;
        }
        return i2 > i3 ? i3 : i2;
    }

    public static final long h(int i2, int i3, int i4, int i5) {
        int i6 = i5 == Integer.MAX_VALUE ? i4 : i5;
        int iC = c(i6);
        int i7 = i3 == Integer.MAX_VALUE ? i2 : i3;
        int iC2 = c(i7);
        if (iC + iC2 > 31) {
            j(i7, i6);
        }
        int i8 = i3 + 1;
        int i9 = i5 + 1;
        int i10 = iC2 - 13;
        return (((long) (i8 & (~(i8 >> 31)))) << 33) | ((long) ((i10 >> 1) + (i10 & 1))) | (((long) i2) << 2) | (((long) i4) << (iC2 + 2)) | (((long) (i9 & (~(i9 >> 31)))) << (iC2 + 33));
    }

    public static final long i(int i2, int i3, long j2) {
        int iK = b.k(j2) + i2;
        if (iK < 0) {
            iK = 0;
        }
        int i4 = b.i(j2);
        if (i4 != Integer.MAX_VALUE && (i4 = i4 + i2) < 0) {
            i4 = 0;
        }
        int iJ = b.j(j2) + i3;
        if (iJ < 0) {
            iJ = 0;
        }
        int iH = b.h(j2);
        return a(iK, i4, iJ, (iH == Integer.MAX_VALUE || (iH = iH + i3) >= 0) ? iH : 0);
    }

    public static final void j(int i2, int i3) {
        throw new IllegalArgumentException(w.l("Can't represent a width of ", " and height of ", i2, i3, " in Constraints"));
    }

    @NotNull
    public static final Void k(int i2) {
        throw new IllegalArgumentException(androidx.camera.camera2.internal.l.j(i2, "Can't represent a size of ", " in Constraints"));
    }
}
