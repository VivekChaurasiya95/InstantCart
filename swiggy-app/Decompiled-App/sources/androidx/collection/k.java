package androidx.collection;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f2156a;

    static {
        long[] jArr = w0.f2204a;
        int iD = w0.d(0);
        int iMax = iD > 0 ? Math.max(7, w0.c(iD)) : 0;
        if (iMax != 0) {
            int i2 = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i2];
            Arrays.fill(jArr2, 0, i2, -9187201950435737472L);
            jArr = jArr2;
        }
        int i3 = iMax >> 3;
        long j2 = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j2)) | j2;
        float[] fArr = new float[iMax];
        f2156a = new float[0];
    }
}
