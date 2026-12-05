package androidx.compose.runtime.internal;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6590a;
    public final long[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f6591c;

    public n(int i2, long[] jArr, Object[] objArr) {
        this.f6590a = i2;
        this.b = jArr;
        this.f6591c = objArr;
    }

    public final int a(long j2) {
        int i2 = this.f6590a - 1;
        if (i2 != -1) {
            long[] jArr = this.b;
            int i3 = 0;
            if (i2 != 0) {
                while (i3 <= i2) {
                    int i4 = (i3 + i2) >>> 1;
                    long j3 = jArr[i4] - j2;
                    if (j3 < 0) {
                        i3 = i4 + 1;
                    } else {
                        if (j3 <= 0) {
                            return i4;
                        }
                        i2 = i4 - 1;
                    }
                }
                return -(i3 + 1);
            }
            long j4 = jArr[0];
            if (j4 == j2) {
                return 0;
            }
            if (j4 > j2) {
                return -2;
            }
        }
        return -1;
    }

    public final n b(long j2, Object obj) {
        long[] jArr;
        int i2;
        Object[] objArr = this.f6591c;
        int i3 = 0;
        int i4 = 0;
        for (Object obj2 : objArr) {
            if (obj2 != null) {
                i4++;
            }
        }
        int i5 = i4 + 1;
        long[] jArr2 = new long[i5];
        Object[] objArr2 = new Object[i5];
        if (i5 > 1) {
            int i6 = 0;
            while (true) {
                jArr = this.b;
                i2 = this.f6590a;
                if (i3 >= i5 || i6 >= i2) {
                    break;
                }
                long j3 = jArr[i6];
                Object obj3 = objArr[i6];
                if (j3 > j2) {
                    jArr2[i3] = j2;
                    objArr2[i3] = obj;
                    i3++;
                    break;
                }
                if (obj3 != null) {
                    jArr2[i3] = j3;
                    objArr2[i3] = obj3;
                    i3++;
                }
                i6++;
            }
            if (i6 == i2) {
                jArr2[i4] = j2;
                objArr2[i4] = obj;
            } else {
                while (i3 < i5) {
                    long j4 = jArr[i6];
                    Object obj4 = objArr[i6];
                    if (obj4 != null) {
                        jArr2[i3] = j4;
                        objArr2[i3] = obj4;
                        i3++;
                    }
                    i6++;
                }
            }
        } else {
            jArr2[0] = j2;
            objArr2[0] = obj;
        }
        return new n(i5, jArr2, objArr2);
    }
}
