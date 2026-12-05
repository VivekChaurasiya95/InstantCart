package org.bouncycastle.pqc.jcajce.provider.mceliece;

import in.swiggy.android.widget.multisizemxn.item.n;
import java.io.IOException;
import java.security.PrivateKey;
import org.bouncycastle.asn1.pkcs.c;
import org.bouncycastle.asn1.x509.a;
import org.bouncycastle.pqc.crypto.mceliece.b;
import org.bouncycastle.pqc.math.linearalgebra.d;
import org.bouncycastle.pqc.math.linearalgebra.e;

/* JADX INFO: loaded from: classes8.dex */
public class BCMcElieceCCA2PrivateKey implements PrivateKey {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f89997a;

    public final boolean equals(Object obj) {
        b bVar = this.f89997a;
        if (obj != null && (obj instanceof BCMcElieceCCA2PrivateKey)) {
            b bVar2 = ((BCMcElieceCCA2PrivateKey) obj).f89997a;
            if (bVar.b == bVar2.b && bVar.f89879f == bVar2.f89879f && bVar.f89880i.equals(bVar2.f89880i) && bVar.f89881j.equals(bVar2.f89881j) && bVar.f89882k.equals(bVar2.f89882k) && bVar.f89883l.equals(bVar2.f89883l)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "McEliece-CCA2";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            b bVar = this.f89997a;
            int i2 = bVar.b;
            int i3 = bVar.f89879f;
            org.bouncycastle.pqc.math.linearalgebra.b bVar2 = bVar.f89880i;
            e eVar = bVar.f89881j;
            d dVar = bVar.f89882k;
            a aVarX = in.swiggy.android.widget.griddishfirst.view.di.a.x(bVar.f89878a);
            org.bouncycastle.pqc.asn1.a aVar = new org.bouncycastle.pqc.asn1.a();
            aVar.f89791a = i2;
            aVar.b = i3;
            int i4 = bVar2.b;
            aVar.f89792c = new byte[]{(byte) i4, (byte) (i4 >>> 8), (byte) (i4 >>> 16), (byte) (i4 >>> 24)};
            aVar.f89793d = eVar.e();
            aVar.f89794e = dVar.a();
            aVar.f89795f = aVarX;
            return new c(new a(org.bouncycastle.pqc.asn1.e.f89808c), aVar, null, null).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        b bVar = this.f89997a;
        return bVar.f89883l.hashCode() + ((n.y(bVar.f89882k.f90035a) + ((bVar.f89881j.hashCode() + (((((bVar.f89879f * 37) + bVar.b) * 37) + bVar.f89880i.b) * 37)) * 37)) * 37);
    }
}
