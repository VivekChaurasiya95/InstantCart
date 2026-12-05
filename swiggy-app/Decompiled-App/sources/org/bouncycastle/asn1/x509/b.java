package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f89454a;
    public h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f89455c;

    public b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f89454a = new h(bigInteger);
        this.b = new h(bigInteger2);
        this.f89455c = new h(bigInteger3);
    }

    public static b h(n nVar) {
        if (nVar != null) {
            p pVarP = p.p(nVar);
            b bVar = new b();
            if (pVarP.size() == 3) {
                Enumeration enumerationR = pVarP.r();
                bVar.f89454a = h.p(enumerationR.nextElement());
                bVar.b = h.p(enumerationR.nextElement());
                bVar.f89455c = h.p(enumerationR.nextElement());
                return bVar;
            }
            com.google.gson.internal.c.h(pVarP.size(), "Bad sequence size: ");
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(3);
        dVar.a(this.f89454a);
        dVar.a(this.b);
        dVar.a(this.f89455c);
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }
}
