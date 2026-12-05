package org.bouncycastle.asn1.x9;

import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends org.bouncycastle.asn1.i implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.bouncycastle.asn1.k f89479a = l.l1;
    public n b;

    public k(int i2, int i3, int i4, int i5) {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(3);
        dVar.a(new org.bouncycastle.asn1.h(i2));
        if (i4 == 0) {
            if (i5 != 0) {
                com.google.gson.internal.c.t("inconsistent k values");
                throw null;
            }
            dVar.a(l.m1);
            dVar.a(new org.bouncycastle.asn1.h(i3));
        } else {
            if (i4 <= i3 || i5 <= i4) {
                com.google.gson.internal.c.t("inconsistent k values");
                throw null;
            }
            dVar.a(l.n1);
            org.bouncycastle.asn1.d dVar2 = new org.bouncycastle.asn1.d(3);
            dVar2.a(new org.bouncycastle.asn1.h(i3));
            dVar2.a(new org.bouncycastle.asn1.h(i4));
            dVar2.a(new org.bouncycastle.asn1.h(i5));
            s0 s0Var = new s0(dVar2);
            s0Var.b = -1;
            dVar.a(s0Var);
        }
        s0 s0Var2 = new s0(dVar);
        s0Var2.b = -1;
        this.b = s0Var2;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(2);
        dVar.a(this.f89479a);
        dVar.a(this.b);
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }
}
