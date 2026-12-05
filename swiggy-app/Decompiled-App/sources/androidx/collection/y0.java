package androidx.collection;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long[] f2211a = new long[0];

    public static final int a(h hVar, Object obj, int i2) {
        int i3 = hVar.f2139c;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iA = androidx.collection.internal.a.a(i3, i2, hVar.f2138a);
            if (iA < 0 || Intrinsics.e(obj, hVar.b[iA])) {
                return iA;
            }
            int i4 = iA + 1;
            while (i4 < i3 && hVar.f2138a[i4] == i2) {
                if (Intrinsics.e(obj, hVar.b[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iA - 1; i5 >= 0 && hVar.f2138a[i5] == i2; i5--) {
                if (Intrinsics.e(obj, hVar.b[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            defpackage.e.h();
            return 0;
        }
    }
}
