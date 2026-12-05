package androidx.compose.runtime.snapshots;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6729a;
    public long[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f6730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f6731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6732e;

    public final int a(long j2) {
        int i2 = this.f6729a + 1;
        long[] jArr = this.b;
        int length = jArr.length;
        if (i2 > length) {
            int i3 = length * 2;
            long[] jArr2 = new long[i3];
            int[] iArr = new int[i3];
            kotlin.collections.u.d(0, 0, jArr.length, jArr, jArr2);
            kotlin.collections.u.h(0, this.f6730c, 0, iArr, 14);
            this.b = jArr2;
            this.f6730c = iArr;
        }
        int i4 = this.f6729a;
        this.f6729a = i4 + 1;
        int length2 = this.f6731d.length;
        if (this.f6732e >= length2) {
            int i5 = length2 * 2;
            int[] iArr2 = new int[i5];
            int i6 = 0;
            while (i6 < i5) {
                int i7 = i6 + 1;
                iArr2[i6] = i7;
                i6 = i7;
            }
            kotlin.collections.u.h(0, this.f6731d, 0, iArr2, 14);
            this.f6731d = iArr2;
        }
        int i8 = this.f6732e;
        int[] iArr3 = this.f6731d;
        this.f6732e = iArr3[i8];
        long[] jArr3 = this.b;
        jArr3[i4] = j2;
        this.f6730c[i4] = i8;
        iArr3[i8] = i4;
        while (i4 > 0) {
            int i9 = ((i4 + 1) >> 1) - 1;
            if (Intrinsics.g(jArr3[i9], j2) <= 0) {
                break;
            }
            b(i9, i4);
            i4 = i9;
        }
        return i8;
    }

    public final void b(int i2, int i3) {
        long[] jArr = this.b;
        int[] iArr = this.f6730c;
        int[] iArr2 = this.f6731d;
        long j2 = jArr[i2];
        jArr[i2] = jArr[i3];
        jArr[i3] = j2;
        int i4 = iArr[i2];
        int i5 = iArr[i3];
        iArr[i2] = i5;
        iArr[i3] = i4;
        iArr2[i5] = i2;
        iArr2[i4] = i3;
    }
}
