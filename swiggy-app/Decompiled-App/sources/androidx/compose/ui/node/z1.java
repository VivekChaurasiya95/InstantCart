package androidx.compose.ui.node;

/* JADX INFO: loaded from: classes3.dex */
public final class z1 {
    public static final int a(int i2, long j2) {
        int i3 = a2.b;
        return ((int) (j2 >> (i2 * 15))) & 32767;
    }

    public static long b() {
        return a2.f7777a;
    }

    public static long c(int i2, int i3, int i4, int i5) {
        return (((long) (i3 & 32767)) << 15) | ((long) (i2 & 32767)) | (((long) (i4 & 32767)) << 30) | (((long) (i5 & 32767)) << 45) | Long.MIN_VALUE;
    }
}
