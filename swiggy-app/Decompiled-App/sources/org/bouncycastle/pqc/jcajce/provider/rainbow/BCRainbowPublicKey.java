package org.bouncycastle.pqc.jcajce.provider.rainbow;

import in.swiggy.android.widget.list.expandable.cta.di.a;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.security.PublicKey;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.x509.d;
import org.bouncycastle.pqc.asn1.e;
import org.bouncycastle.pqc.asn1.g;

/* JADX INFO: loaded from: classes8.dex */
public class BCRainbowPublicKey implements PublicKey {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short[][] f90010a;
    public final short[][] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short[] f90011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f90012d;

    public BCRainbowPublicKey(int i2, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f90012d = i2;
        this.f90010a = sArr;
        this.b = sArr2;
        this.f90011c = sArr3;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof BCRainbowPublicKey)) {
            BCRainbowPublicKey bCRainbowPublicKey = (BCRainbowPublicKey) obj;
            if (this.f90012d == bCRainbowPublicKey.f90012d && a.w(this.f90010a, bCRainbowPublicKey.f90010a)) {
                short[][] sArr = bCRainbowPublicKey.b;
                short[][] sArr2 = new short[sArr.length][];
                for (int i2 = 0; i2 != sArr.length; i2++) {
                    sArr2[i2] = n.j(sArr[i2]);
                }
                if (a.w(this.b, sArr2)) {
                    if (a.v(this.f90011c, n.j(bCRainbowPublicKey.f90011c))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        g gVar = new g();
        gVar.f89822a = new h(0L);
        gVar.f89823c = new h(this.f90012d);
        gVar.f89824d = a.o(this.f90010a);
        gVar.f89825e = a.o(this.b);
        gVar.f89826f = a.m(this.f90011c);
        try {
            return new d(new org.bouncycastle.asn1.x509.a(e.f89807a, n0.f89329a), gVar).g("DER");
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return n.A(this.f90011c) + ((n.B(this.b) + ((n.B(this.f90010a) + (this.f90012d * 37)) * 37)) * 37);
    }
}
