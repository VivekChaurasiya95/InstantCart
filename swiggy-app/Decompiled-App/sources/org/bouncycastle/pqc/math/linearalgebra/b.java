package org.bouncycastle.pqc.math.linearalgebra;

import androidx.camera.camera2.internal.l;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f90033a;
    public final int b;

    public b(byte[] bArr) {
        this.f90033a = 0;
        if (bArr.length != 4) {
            com.google.gson.internal.c.t("byte array is not an encoded finite field");
            throw null;
        }
        int iX = 2;
        int i2 = ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
        this.b = i2;
        if (i2 != 0) {
            int iT = g.t(i2) >>> 1;
            for (int i3 = 0; i3 < iT; i3++) {
                iX = g.X(iX, iX, i2);
                int i4 = iX ^ 2;
                int i5 = i2;
                while (i5 != 0) {
                    int iC0 = g.c0(i4, i5);
                    i4 = i5;
                    i5 = iC0;
                }
                if (i4 == 1) {
                }
            }
            this.f90033a = g.t(this.b);
            return;
        }
        com.google.gson.internal.c.t("byte array is not an encoded finite field");
        throw null;
    }

    public final int a(int i2) {
        int i3 = (1 << this.f90033a) - 2;
        if (i3 != 0) {
            if (i2 == 0) {
                return 0;
            }
            if (i2 != 1) {
                if (i3 < 0) {
                    i2 = a(i2);
                    i3 = -i3;
                }
                int iX = 1;
                while (i3 != 0) {
                    int i4 = i3 & 1;
                    int i5 = this.b;
                    if (i4 == 1) {
                        iX = g.X(iX, i2, i5);
                    }
                    i2 = g.X(i2, i2, i5);
                    i3 >>>= 1;
                }
                return iX;
            }
        }
        return 1;
    }

    public final boolean b(int i2) {
        int i3 = this.f90033a;
        if (i3 == 31) {
            return i2 >= 0;
        }
        return i2 >= 0 && i2 < (1 << i3);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof b)) {
            b bVar = (b) obj;
            if (this.f90033a == bVar.f90033a && this.b == bVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Finite Field GF(2^");
        sb.append(this.f90033a);
        sb.append(") = GF(2)[X]/<");
        int i2 = this.b;
        if (i2 == 0) {
            str = "0";
        } else {
            String strI = ((byte) (i2 & 1)) == 1 ? "1" : "";
            int i3 = i2 >>> 1;
            int i4 = 1;
            while (i3 != 0) {
                if (((byte) (i3 & 1)) == 1) {
                    strI = androidx.compose.ui.unit.a.i(i4, strI, "+x^");
                }
                i3 >>>= 1;
                i4++;
            }
            str = strI;
        }
        return l.v(sb, str, "> ");
    }
}
