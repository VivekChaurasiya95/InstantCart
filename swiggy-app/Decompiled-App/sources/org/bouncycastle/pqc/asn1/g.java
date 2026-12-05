package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends org.bouncycastle.asn1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.bouncycastle.asn1.h f89822a;
    public org.bouncycastle.asn1.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.bouncycastle.asn1.h f89823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[][] f89824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[][] f89825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f89826f;

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final org.bouncycastle.asn1.n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d();
        org.bouncycastle.asn1.c cVar = this.f89822a;
        if (cVar == null) {
            cVar = this.b;
        }
        dVar.a(cVar);
        dVar.a(this.f89823c);
        org.bouncycastle.asn1.d dVar2 = new org.bouncycastle.asn1.d();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            byte[][] bArr = this.f89824d;
            if (i3 >= bArr.length) {
                break;
            }
            dVar2.a(new p0(bArr[i3]));
            i3++;
        }
        s0 s0Var = new s0(dVar2);
        s0Var.b = -1;
        dVar.a(s0Var);
        org.bouncycastle.asn1.d dVar3 = new org.bouncycastle.asn1.d();
        while (true) {
            byte[][] bArr2 = this.f89825e;
            if (i2 >= bArr2.length) {
                s0 s0Var2 = new s0(dVar3);
                s0Var2.b = -1;
                dVar.a(s0Var2);
                org.bouncycastle.asn1.d dVar4 = new org.bouncycastle.asn1.d();
                dVar4.a(new p0(this.f89826f));
                s0 s0Var3 = new s0(dVar4);
                s0Var3.b = -1;
                dVar.a(s0Var3);
                s0 s0Var4 = new s0(dVar);
                s0Var4.b = -1;
                return s0Var4;
            }
            dVar3.a(new p0(bArr2[i2]));
            i2++;
        }
    }
}
