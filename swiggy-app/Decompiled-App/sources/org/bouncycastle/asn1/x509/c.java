package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f89456a;
    public a b;

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(2);
        dVar.a(this.b);
        dVar.a(new p0(this.f89456a));
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }
}
