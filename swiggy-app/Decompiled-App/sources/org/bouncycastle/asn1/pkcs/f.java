package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f89381a;
    public BigInteger b;

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(2);
        dVar.a(new h(this.f89381a));
        dVar.a(new h(this.b));
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }
}
