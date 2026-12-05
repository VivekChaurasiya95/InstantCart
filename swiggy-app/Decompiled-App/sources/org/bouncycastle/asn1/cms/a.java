package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f89273a;
    public int b;

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        d dVar = new d(2);
        dVar.a(new p0(this.f89273a));
        int i2 = this.b;
        if (i2 != 12) {
            dVar.a(new h(i2));
        }
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }
}
