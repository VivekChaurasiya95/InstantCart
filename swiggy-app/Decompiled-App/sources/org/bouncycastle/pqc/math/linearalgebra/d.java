package org.bouncycastle.pqc.math.linearalgebra;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.widget.multisizemxn.item.n;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f90035a;

    public d(byte[] bArr) {
        int i2;
        int[] iArr;
        if (bArr.length <= 4) {
            com.google.gson.internal.c.t("invalid encoding");
            throw null;
        }
        int iE = in.swiggy.android.widget.instamart.item.kit.marker.c.e(0, bArr);
        int i3 = iE - 1;
        int i4 = c.f90034a;
        if (i3 == 0) {
            i2 = 1;
        } else {
            i2 = 0;
            for (i3 = i3 < 0 ? -i3 : i3; i3 > 0; i3 >>>= 8) {
                i2++;
            }
        }
        if (bArr.length != (iE * i2) + 4) {
            com.google.gson.internal.c.t("invalid encoding");
            throw null;
        }
        this.f90035a = new int[iE];
        int i5 = 0;
        while (true) {
            iArr = this.f90035a;
            if (i5 >= iE) {
                break;
            }
            int i6 = (i5 * i2) + 4;
            int i7 = 0;
            for (int i8 = i2 - 1; i8 >= 0; i8--) {
                i7 |= (bArr[i6 + i8] & 255) << (i8 * 8);
            }
            iArr[i5] = i7;
            i5++;
        }
        int length = iArr.length;
        boolean[] zArr = new boolean[length];
        for (int i9 : iArr) {
            if (i9 < 0 || i9 >= length || zArr[i9]) {
                com.google.gson.internal.c.t("invalid encoding");
                throw null;
            }
            zArr[i9] = true;
        }
    }

    public final byte[] a() {
        int i2;
        int[] iArr = this.f90035a;
        int length = iArr.length;
        int i3 = length - 1;
        int i4 = c.f90034a;
        if (i3 == 0) {
            i2 = 1;
        } else {
            if (i3 < 0) {
                i3 = -i3;
            }
            i2 = 0;
            while (i3 > 0) {
                i2++;
                i3 >>>= 8;
            }
        }
        byte[] bArr = new byte[(length * i2) + 4];
        in.swiggy.android.widget.instamart.item.kit.marker.c.c(length, bArr, 0);
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = iArr[i5];
            int i7 = (i5 * i2) + 4;
            for (int i8 = i2 - 1; i8 >= 0; i8--) {
                bArr[i7 + i8] = (byte) (i6 >>> (i8 * 8));
            }
        }
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return in.swiggy.android.widgetlist.menufooter.di.a.m(this.f90035a, ((d) obj).f90035a);
        }
        return false;
    }

    public final int hashCode() {
        return n.y(this.f90035a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        int[] iArr = this.f90035a;
        sb.append(iArr[0]);
        String string = sb.toString();
        for (int i2 = 1; i2 < iArr.length; i2++) {
            StringBuilder sbZ = l.z(string, ", ");
            sbZ.append(iArr[i2]);
            string = sbZ.toString();
        }
        return string.concat("]");
    }
}
