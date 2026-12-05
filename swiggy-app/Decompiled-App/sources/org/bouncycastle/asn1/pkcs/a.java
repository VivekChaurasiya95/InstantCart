package org.bouncycastle.asn1.pkcs;

import java.util.Enumeration;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f89353a;
    public h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f89354c;

    public static a h(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj == null) {
            return null;
        }
        p pVarP = p.p(obj);
        a aVar = new a();
        Enumeration enumerationR = pVarP.r();
        aVar.f89353a = h.p(enumerationR.nextElement());
        aVar.b = h.p(enumerationR.nextElement());
        if (enumerationR.hasMoreElements()) {
            aVar.f89354c = (h) enumerationR.nextElement();
            return aVar;
        }
        aVar.f89354c = null;
        return aVar;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(3);
        dVar.a(this.f89353a);
        dVar.a(this.b);
        h hVar = this.f89354c;
        if ((hVar == null ? null : hVar.q()) != null) {
            dVar.a(hVar);
        }
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }
}
