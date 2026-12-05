package org.bouncycastle.pqc.asn1;

import java.math.BigInteger;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends org.bouncycastle.asn1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f89848a;
    public final byte[] b;

    public n(p pVar) {
        if (!org.bouncycastle.asn1.h.p(pVar.q(0)).s(BigInteger.valueOf(0L))) {
            com.google.gson.internal.c.t("unknown version of sequence");
            throw null;
        }
        this.f89848a = in.swiggy.android.widget.multisizemxn.item.n.g(org.bouncycastle.asn1.l.p(pVar.q(1)).f89324a);
        this.b = in.swiggy.android.widget.multisizemxn.item.n.g(org.bouncycastle.asn1.l.p(pVar.q(2)).f89324a);
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final org.bouncycastle.asn1.n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d();
        dVar.a(new org.bouncycastle.asn1.h(0L));
        dVar.a(new p0(this.f89848a));
        dVar.a(new p0(this.b));
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }

    public n(byte[] bArr, byte[] bArr2) {
        this.f89848a = in.swiggy.android.widget.multisizemxn.item.n.g(bArr);
        this.b = in.swiggy.android.widget.multisizemxn.item.n.g(bArr2);
    }
}
