package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f89453a;
    public org.bouncycastle.asn1.c b;

    public a(k kVar, i iVar) {
        this.f89453a = kVar;
        this.b = iVar;
    }

    public static a h(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            p pVarP = p.p(obj);
            a aVar = new a();
            if (pVarP.size() >= 1 && pVarP.size() <= 2) {
                aVar.f89453a = k.r(pVarP.q(0));
                if (pVarP.size() == 2) {
                    aVar.b = pVarP.q(1);
                    return aVar;
                }
                aVar.b = null;
                return aVar;
            }
            com.google.gson.internal.c.h(pVarP.size(), "Bad sequence size: ");
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(2);
        dVar.a(this.f89453a);
        org.bouncycastle.asn1.c cVar = this.b;
        if (cVar != null) {
            dVar.a(cVar);
        }
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }

    public a(k kVar) {
        this.f89453a = kVar;
    }
}
