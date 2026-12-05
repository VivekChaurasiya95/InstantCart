package com.airbnb.lottie.model.content;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f14351a;
    public final int[] b;

    public c(float[] fArr, int[] iArr) {
        this.f14351a = fArr;
        this.b = iArr;
    }

    public final void a(c cVar) {
        int i2 = 0;
        while (true) {
            int[] iArr = cVar.b;
            if (i2 >= iArr.length) {
                return;
            }
            this.f14351a[i2] = cVar.f14351a[i2];
            this.b[i2] = iArr[i2];
            i2++;
        }
    }

    public final c b(float[] fArr) {
        int iL;
        int[] iArr = new int[fArr.length];
        for (int i2 = 0; i2 < fArr.length; i2++) {
            float f2 = fArr[i2];
            float[] fArr2 = this.f14351a;
            int iBinarySearch = Arrays.binarySearch(fArr2, f2);
            int[] iArr2 = this.b;
            if (iBinarySearch >= 0) {
                iL = iArr2[iBinarySearch];
            } else {
                int i3 = -(iBinarySearch + 1);
                if (i3 == 0) {
                    iL = iArr2[0];
                } else if (i3 == iArr2.length - 1) {
                    iL = iArr2[iArr2.length - 1];
                } else {
                    int i4 = i3 - 1;
                    float f3 = fArr2[i4];
                    iL = in.swiggy.android.widget.instamart.item.kit.marker.c.l((f2 - f3) / (fArr2[i3] - f3), iArr2[i4], iArr2[i3]);
                }
            }
            iArr[i2] = iL;
        }
        return new c(fArr, iArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return Arrays.equals(this.f14351a, cVar.f14351a) && Arrays.equals(this.b, cVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Arrays.hashCode(this.f14351a) * 31);
    }
}
