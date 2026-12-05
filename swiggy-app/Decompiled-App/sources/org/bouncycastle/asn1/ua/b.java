package org.bouncycastle.asn1.ua;

import java.math.BigInteger;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.asn1.v0;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f89435a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f89436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f89437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f89438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f89439f;

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(6);
        BigInteger bigInteger = this.f89435a;
        if (bigInteger.compareTo(BigInteger.valueOf(0L)) != 0) {
            dVar.a(new v0(true, 0, new h(bigInteger), 0));
        }
        dVar.a(this.b);
        dVar.a(this.f89436c);
        dVar.a(this.f89437d);
        dVar.a(this.f89438e);
        dVar.a(this.f89439f);
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }
}
