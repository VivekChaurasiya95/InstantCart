package org.bouncycastle.pqc.jcajce.provider.mceliece;

import in.swiggy.android.widget.multisizemxn.item.n;
import java.io.IOException;
import java.security.PrivateKey;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.pqc.asn1.c;
import org.bouncycastle.pqc.crypto.mceliece.e;
import org.bouncycastle.pqc.math.linearalgebra.a;
import org.bouncycastle.pqc.math.linearalgebra.b;
import org.bouncycastle.pqc.math.linearalgebra.d;

/* JADX INFO: loaded from: classes8.dex */
public class BCMcEliecePrivateKey implements CipherParameters, PrivateKey {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f89999a;

    public final boolean equals(Object obj) {
        e eVar = this.f89999a;
        if (!(obj instanceof BCMcEliecePrivateKey)) {
            return false;
        }
        e eVar2 = ((BCMcEliecePrivateKey) obj).f89999a;
        return eVar.f89886a == eVar2.f89886a && eVar.b == eVar2.b && eVar.f89887f.equals(eVar2.f89887f) && eVar.f89888i.equals(eVar2.f89888i) && eVar.f89889j.equals(eVar2.f89889j) && eVar.f89890k.equals(eVar2.f89890k) && eVar.f89891l.equals(eVar2.f89891l);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "McEliece";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        e eVar = this.f89999a;
        int i2 = eVar.f89886a;
        int i3 = eVar.b;
        b bVar = eVar.f89887f;
        org.bouncycastle.pqc.math.linearalgebra.e eVar2 = eVar.f89888i;
        d dVar = eVar.f89890k;
        d dVar2 = eVar.f89891l;
        a aVar = eVar.f89889j;
        c cVar = new c();
        cVar.f89799a = i2;
        cVar.b = i3;
        int i4 = bVar.b;
        cVar.f89800c = new byte[]{(byte) i4, (byte) (i4 >>> 8), (byte) (i4 >>> 16), (byte) (i4 >>> 24)};
        cVar.f89801d = eVar2.e();
        cVar.f89802e = aVar.a();
        cVar.f89803f = dVar.a();
        cVar.f89804g = dVar2.a();
        try {
            return new org.bouncycastle.asn1.pkcs.c(new org.bouncycastle.asn1.x509.a(org.bouncycastle.pqc.asn1.e.b), cVar, null, null).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        e eVar = this.f89999a;
        return eVar.f89889j.hashCode() + ((n.y(eVar.f89891l.f90035a) + ((n.y(eVar.f89890k.f90035a) + ((eVar.f89888i.hashCode() + (((((eVar.b * 37) + eVar.f89886a) * 37) + eVar.f89887f.b) * 37)) * 37)) * 37)) * 37);
    }
}
