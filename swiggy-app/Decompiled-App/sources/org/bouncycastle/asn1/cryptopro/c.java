package org.bouncycastle.asn1.cryptopro;

import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f89282a;
    public k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f89283c;

    public static c h(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj == null) {
            return null;
        }
        p pVarP = p.p(obj);
        c cVar = new c();
        cVar.f89282a = (k) pVarP.q(0);
        cVar.b = (k) pVarP.q(1);
        if (pVarP.size() > 2) {
            cVar.f89283c = (k) pVarP.q(2);
        }
        return cVar;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        d dVar = new d(3);
        dVar.a(this.f89282a);
        dVar.a(this.b);
        k kVar = this.f89283c;
        if (kVar != null) {
            dVar.a(kVar);
        }
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }
}
