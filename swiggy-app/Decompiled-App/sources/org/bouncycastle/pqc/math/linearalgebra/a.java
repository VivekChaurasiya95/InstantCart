package org.bouncycastle.pqc.math.linearalgebra;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90030a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[][] f90031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f90032d;

    public a(byte[] bArr) {
        if (bArr.length < 9) {
            kotlinx.io.a.C("given array is not an encoded matrix over GF(2)");
            throw null;
        }
        this.f90030a = in.swiggy.android.widget.instamart.item.kit.marker.c.e(0, bArr);
        int iE = in.swiggy.android.widget.instamart.item.kit.marker.c.e(4, bArr);
        this.b = iE;
        int i2 = this.f90030a;
        int i3 = ((iE + 7) >>> 3) * i2;
        if (i2 > 0) {
            int i4 = 8;
            if (i3 == bArr.length - 8) {
                int i5 = (iE + 31) >>> 5;
                this.f90032d = i5;
                this.f90031c = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i2, i5);
                int i6 = this.b;
                int i7 = i6 >> 5;
                int i8 = i6 & 31;
                for (int i9 = 0; i9 < this.f90030a; i9++) {
                    int i10 = 0;
                    while (i10 < i7) {
                        this.f90031c[i9][i10] = in.swiggy.android.widget.instamart.item.kit.marker.c.e(i4, bArr);
                        i10++;
                        i4 += 4;
                    }
                    int i11 = 0;
                    while (i11 < i8) {
                        int[] iArr = this.f90031c[i9];
                        iArr[i7] = iArr[i7] ^ ((bArr[i4] & 255) << i11);
                        i11 += 8;
                        i4++;
                    }
                }
                return;
            }
        }
        kotlinx.io.a.C("given array is not an encoded matrix over GF(2)");
        throw null;
    }

    public final byte[] a() {
        int[][] iArr = this.f90031c;
        int i2 = (this.b + 7) >>> 3;
        int i3 = this.f90030a;
        int i4 = 8;
        byte[] bArr = new byte[(i2 * i3) + 8];
        in.swiggy.android.widget.instamart.item.kit.marker.c.c(i3, bArr, 0);
        in.swiggy.android.widget.instamart.item.kit.marker.c.c(this.b, bArr, 4);
        int i5 = this.b;
        int i6 = i5 >>> 5;
        int i7 = i5 & 31;
        for (int i8 = 0; i8 < this.f90030a; i8++) {
            int i9 = 0;
            while (i9 < i6) {
                in.swiggy.android.widget.instamart.item.kit.marker.c.c(iArr[i8][i9], bArr, i4);
                i9++;
                i4 += 4;
            }
            int i10 = 0;
            while (i10 < i7) {
                bArr[i4] = (byte) ((iArr[i8][i6] >>> i10) & 255);
                i10 += 8;
                i4++;
            }
        }
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f90030a != aVar.f90030a || this.b != aVar.b || this.f90032d != aVar.f90032d) {
            return false;
        }
        for (int i2 = 0; i2 < this.f90030a; i2++) {
            if (!in.swiggy.android.widgetlist.menufooter.di.a.m(this.f90031c[i2], aVar.f90031c[i2])) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iY = (((this.f90030a * 31) + this.b) * 31) + this.f90032d;
        for (int i2 = 0; i2 < this.f90030a; i2++) {
            iY = (iY * 31) + n.y(this.f90031c[i2]);
        }
        return iY;
    }

    public final String toString() {
        int[][] iArr;
        int i2 = this.b & 31;
        int i3 = this.f90032d;
        int i4 = i2 == 0 ? i3 : i3 - 1;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i5 = 0; i5 < this.f90030a; i5++) {
            stringBuffer.append(i5 + ComposeSessionReplayConstants.Formats.COLON_SPACE);
            int i6 = 0;
            while (true) {
                iArr = this.f90031c;
                if (i6 >= i4) {
                    break;
                }
                int i7 = iArr[i5][i6];
                for (int i8 = 0; i8 < 32; i8++) {
                    if (((i7 >>> i8) & 1) == 0) {
                        stringBuffer.append('0');
                    } else {
                        stringBuffer.append('1');
                    }
                }
                stringBuffer.append(SafeJsonPrimitive.NULL_CHAR);
                i6++;
            }
            int i9 = iArr[i5][i3 - 1];
            for (int i10 = 0; i10 < i2; i10++) {
                if (((i9 >>> i10) & 1) == 0) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append('1');
                }
            }
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    public a(a aVar) {
        this.b = aVar.b;
        this.f90030a = aVar.f90030a;
        this.f90032d = aVar.f90032d;
        this.f90031c = new int[aVar.f90031c.length][];
        int i2 = 0;
        while (true) {
            int[][] iArr = this.f90031c;
            if (i2 >= iArr.length) {
                return;
            }
            int[] iArr2 = aVar.f90031c[i2];
            int[] iArr3 = new int[iArr2.length];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
            iArr[i2] = iArr3;
            i2++;
        }
    }
}
