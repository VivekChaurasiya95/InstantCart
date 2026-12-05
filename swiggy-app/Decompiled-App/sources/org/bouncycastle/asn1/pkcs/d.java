package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f89371a;
    public l b;

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(2);
        h hVar = this.f89371a;
        if (hVar != null) {
            dVar.a(hVar);
        }
        dVar.a(this.b);
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }
}
