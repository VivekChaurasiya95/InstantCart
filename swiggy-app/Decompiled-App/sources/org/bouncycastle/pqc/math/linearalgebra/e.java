package org.bouncycastle.pqc.math.linearalgebra;

import androidx.camera.camera2.internal.l;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f90036a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f90037c;

    public e(b bVar, byte[] bArr) {
        this.f90036a = bVar;
        int i2 = 8;
        int i3 = 1;
        while (bVar.f90033a > i2) {
            i3++;
            i2 += 8;
        }
        if (bArr.length % i3 != 0) {
            com.google.gson.internal.c.t(" Error: byte array is not encoded polynomial over given finite field GF2m");
            throw null;
        }
        this.f90037c = new int[bArr.length / i3];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = this.f90037c;
            if (i4 >= iArr.length) {
                if (iArr.length == 1 || iArr[iArr.length - 1] != 0) {
                    c();
                    return;
                } else {
                    com.google.gson.internal.c.t(" Error: byte array is not encoded polynomial over given finite field GF2m");
                    throw null;
                }
            }
            int i6 = 0;
            while (i6 < i2) {
                int[] iArr2 = this.f90037c;
                iArr2[i4] = ((bArr[i5] & 255) << i6) ^ iArr2[i4];
                i6 += 8;
                i5++;
            }
            if (!this.f90036a.b(this.f90037c[i4])) {
                com.google.gson.internal.c.t(" Error: byte array is not encoded polynomial over given finite field GF2m");
                throw null;
            }
            i4++;
        }
    }

    public static int b(int[] iArr) {
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0) {
            length--;
        }
        return length;
    }

    public final int[] a(int[] iArr, int[] iArr2) {
        int[] iArr3;
        if (iArr.length < iArr2.length) {
            iArr3 = new int[iArr2.length];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
        } else {
            iArr3 = new int[iArr.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            iArr = iArr2;
        }
        for (int length = iArr.length - 1; length >= 0; length--) {
            b bVar = this.f90036a;
            int i2 = iArr3[length];
            int i3 = iArr[length];
            bVar.getClass();
            iArr3[length] = i2 ^ i3;
        }
        return iArr3;
    }

    public final void c() {
        int length = this.f90037c.length;
        do {
            this.b = length - 1;
            length = this.b;
            if (length < 0) {
                return;
            }
        } while (this.f90037c[length] == 0);
    }

    public final int d(int i2) {
        if (i2 < 0 || i2 > this.b) {
            return 0;
        }
        return this.f90037c[i2];
    }

    public final byte[] e() {
        int i2 = 8;
        int i3 = 1;
        while (this.f90036a.f90033a > i2) {
            i3++;
            i2 += 8;
        }
        byte[] bArr = new byte[this.f90037c.length * i3];
        int i4 = 0;
        for (int i5 = 0; i5 < this.f90037c.length; i5++) {
            int i6 = 0;
            while (i6 < i2) {
                bArr[i4] = (byte) (this.f90037c[i5] >>> i6);
                i6 += 8;
                i4++;
            }
        }
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof e)) {
            e eVar = (e) obj;
            if (this.f90036a.equals(eVar.f90036a) && this.b == eVar.b) {
                int[] iArr = this.f90037c;
                int[] iArr2 = eVar.f90037c;
                int iB = b(iArr);
                if (iB == b(iArr2)) {
                    for (int i2 = 0; i2 <= iB; i2++) {
                        if (iArr[i2] == iArr2[i2]) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int[] f(int i2, int[] iArr) {
        int iB = b(iArr);
        if (iB == -1 || i2 == 0) {
            return new int[1];
        }
        if (i2 == 1) {
            int[] iArr2 = new int[iArr.length];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            return iArr2;
        }
        int[] iArr3 = new int[iB + 1];
        while (iB >= 0) {
            iArr3[iB] = g.X(iArr[iB], i2, this.f90036a.b);
            iB--;
        }
        return iArr3;
    }

    public final int hashCode() {
        int i2 = this.f90036a.b;
        int i3 = 0;
        while (true) {
            int[] iArr = this.f90037c;
            if (i3 >= iArr.length) {
                return i2;
            }
            i2 = (i2 * 31) + iArr[i3];
            i3++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(" Polynomial over ");
        b bVar = this.f90036a;
        sb.append(bVar.toString());
        sb.append(": \n");
        String string = sb.toString();
        for (int i2 = 0; i2 < this.f90037c.length; i2++) {
            StringBuilder sbY = l.y(string);
            int i3 = this.f90037c[i2];
            String strConcat = "";
            for (int i4 = 0; i4 < bVar.f90033a; i4++) {
                strConcat = ((((byte) i3) & 1) == 0 ? "0" : "1").concat(strConcat);
                i3 >>>= 1;
            }
            sbY.append(strConcat);
            sbY.append("Y^");
            sbY.append(i2);
            sbY.append("+");
            string = sbY.toString();
        }
        return string.concat(";");
    }

    public e(b bVar, int[] iArr) {
        int[] iArr2;
        this.f90036a = bVar;
        int iB = b(iArr);
        if (iB == -1) {
            iArr2 = new int[1];
        } else {
            int i2 = iB + 1;
            if (iArr.length == i2) {
                iArr2 = new int[iArr.length];
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            } else {
                int[] iArr3 = new int[i2];
                System.arraycopy(iArr, 0, iArr3, 0, i2);
                iArr2 = iArr3;
            }
        }
        this.f90037c = iArr2;
        c();
    }
}
