package androidx.collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long[] f2204a = {-9187201950435737345L, -1};
    public static final p0 b = new p0(0);

    public static final int a(int i2) {
        if (i2 == 7) {
            return 6;
        }
        return i2 - (i2 / 8);
    }

    public static final int b(int i2) {
        if (i2 == 0) {
            return 6;
        }
        return (i2 * 2) + 1;
    }

    public static final int c(int i2) {
        if (i2 > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i2);
        }
        return 0;
    }

    public static final int d(int i2) {
        if (i2 == 7) {
            return 8;
        }
        return defpackage.w.a(i2, 1, 7, i2);
    }
}
