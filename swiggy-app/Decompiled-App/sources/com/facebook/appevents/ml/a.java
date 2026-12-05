package com.facebook.appevents.ml;

import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f16175a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f16176c;

    public a(int[] iArr) {
        int i2;
        this.f16175a = iArr;
        if (iArr.length == 0) {
            kotlinx.io.a.y("Empty array can't be reduced.");
            throw null;
        }
        int i3 = iArr[0];
        IntRange intRange = new IntRange(1, iArr.length - 1, 1);
        int i4 = intRange.b;
        int i5 = intRange.f87488c;
        boolean z = i5 <= 0 ? 1 >= i4 : 1 <= i4;
        int i6 = z ? 1 : i4;
        while (z) {
            if (i6 != i4) {
                i2 = i6 + i5;
            } else {
                if (!z) {
                    retrofit2.b.a();
                    throw null;
                }
                z = false;
                i2 = i6;
            }
            i3 *= iArr[i6];
            i6 = i2;
        }
        this.b = i3;
        this.f16176c = new float[i3];
    }
}
