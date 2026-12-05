package org.bouncycastle.asn1.ua;

import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f89432a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f89433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f89434d;

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        int i2 = this.b;
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(2);
        dVar.a(new h(this.f89432a));
        int i3 = this.f89433c;
        if (i3 == 0) {
            dVar.a(new h(i2));
        } else {
            org.bouncycastle.asn1.d dVar2 = new org.bouncycastle.asn1.d(3);
            dVar2.a(new h(i2));
            dVar2.a(new h(i3));
            dVar2.a(new h(this.f89434d));
            s0 s0Var = new s0(dVar2);
            s0Var.b = -1;
            dVar.a(s0Var);
        }
        s0 s0Var2 = new s0(dVar);
        s0Var2.b = -1;
        return s0Var2;
    }
}
