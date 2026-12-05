package org.bouncycastle.pqc.crypto.rainbow;

import in.swiggy.android.widget.multisizemxn.item.n;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f89898a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f89899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public short[][][] f89900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public short[][][] f89901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short[][] f89902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public short[] f89903g;

    public final boolean equals(Object obj) {
        boolean zW;
        boolean zW2;
        if (obj != null && (obj instanceof a)) {
            a aVar = (a) obj;
            if (this.f89898a == aVar.f89898a && this.b == aVar.b && this.f89899c == aVar.f89899c) {
                short[][][] sArr = this.f89900d;
                short[][][] sArr2 = aVar.f89900d;
                if (sArr.length != sArr2.length) {
                    zW = false;
                } else {
                    zW = true;
                    for (int length = sArr.length - 1; length >= 0; length--) {
                        zW &= in.swiggy.android.widget.list.expandable.cta.di.a.w(sArr[length], sArr2[length]);
                    }
                }
                if (zW) {
                    short[][][] sArr3 = this.f89901e;
                    short[][][] sArr4 = aVar.f89901e;
                    if (sArr3.length != sArr4.length) {
                        zW2 = false;
                    } else {
                        zW2 = true;
                        for (int length2 = sArr3.length - 1; length2 >= 0; length2--) {
                            zW2 &= in.swiggy.android.widget.list.expandable.cta.di.a.w(sArr3[length2], sArr4[length2]);
                        }
                    }
                    if (zW2 && in.swiggy.android.widget.list.expandable.cta.di.a.w(this.f89902f, aVar.f89902f) && in.swiggy.android.widget.list.expandable.cta.di.a.v(this.f89903g, aVar.f89903g)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = ((((this.f89898a * 37) + this.b) * 37) + this.f89899c) * 37;
        short[][][] sArr = this.f89900d;
        int iB = 0;
        for (int i3 = 0; i3 != sArr.length; i3++) {
            iB = (iB * 257) + n.B(sArr[i3]);
        }
        int i4 = (iB + i2) * 37;
        short[][][] sArr2 = this.f89901e;
        int iB2 = 0;
        for (int i5 = 0; i5 != sArr2.length; i5++) {
            iB2 = (iB2 * 257) + n.B(sArr2[i5]);
        }
        return n.A(this.f89903g) + ((n.B(this.f89902f) + ((iB2 + i4) * 37)) * 37);
    }
}
