package org.bouncycastle.pqc.jcajce.provider.rainbow;

import in.swiggy.android.widget.multisizemxn.item.n;
import java.io.IOException;
import java.security.PrivateKey;
import java.util.Arrays;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.pkcs.c;
import org.bouncycastle.pqc.asn1.e;
import org.bouncycastle.pqc.asn1.f;
import org.bouncycastle.pqc.crypto.rainbow.a;

/* JADX INFO: loaded from: classes8.dex */
public class BCRainbowPrivateKey implements PrivateKey {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short[][] f90005a;
    public final short[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short[][] f90006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final short[] f90007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a[] f90008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f90009f;

    public BCRainbowPrivateKey(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, a[] aVarArr) {
        this.f90005a = sArr;
        this.b = sArr2;
        this.f90006c = sArr3;
        this.f90007d = sArr4;
        this.f90009f = iArr;
        this.f90008e = aVarArr;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCRainbowPrivateKey)) {
            return false;
        }
        BCRainbowPrivateKey bCRainbowPrivateKey = (BCRainbowPrivateKey) obj;
        a[] aVarArr = bCRainbowPrivateKey.f90008e;
        boolean zEquals = in.swiggy.android.widget.list.expandable.cta.di.a.w(this.f90005a, bCRainbowPrivateKey.f90005a) && in.swiggy.android.widget.list.expandable.cta.di.a.w(this.f90006c, bCRainbowPrivateKey.f90006c) && in.swiggy.android.widget.list.expandable.cta.di.a.v(this.b, bCRainbowPrivateKey.b) && in.swiggy.android.widget.list.expandable.cta.di.a.v(this.f90007d, bCRainbowPrivateKey.f90007d) && Arrays.equals(this.f90009f, bCRainbowPrivateKey.f90009f);
        a[] aVarArr2 = this.f90008e;
        if (aVarArr2.length != aVarArr.length) {
            return false;
        }
        for (int length = aVarArr2.length - 1; length >= 0; length--) {
            zEquals &= aVarArr2[length].equals(aVarArr[length]);
        }
        return zEquals;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        f fVar = new f();
        fVar.f89815a = new h(1L);
        fVar.f89816c = in.swiggy.android.widget.list.expandable.cta.di.a.o(this.f90005a);
        fVar.f89817d = in.swiggy.android.widget.list.expandable.cta.di.a.m(this.b);
        fVar.f89818e = in.swiggy.android.widget.list.expandable.cta.di.a.o(this.f90006c);
        fVar.f89819f = in.swiggy.android.widget.list.expandable.cta.di.a.m(this.f90007d);
        int[] iArr = this.f90009f;
        byte[] bArr = new byte[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            bArr[i2] = (byte) iArr[i2];
        }
        fVar.f89820g = bArr;
        fVar.f89821h = this.f90008e;
        try {
            return new c(new org.bouncycastle.asn1.x509.a(e.f89807a, n0.f89329a), fVar, null, null).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        a[] aVarArr = this.f90008e;
        int iY = n.y(this.f90009f) + ((n.A(this.f90007d) + ((n.B(this.f90006c) + ((n.A(this.b) + ((n.B(this.f90005a) + (aVarArr.length * 37)) * 37)) * 37)) * 37)) * 37);
        for (int length = aVarArr.length - 1; length >= 0; length--) {
            iY = (iY * 37) + aVarArr[length].hashCode();
        }
        return iY;
    }
}
