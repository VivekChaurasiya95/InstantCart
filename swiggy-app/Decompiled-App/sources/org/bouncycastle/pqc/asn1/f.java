package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends org.bouncycastle.asn1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.bouncycastle.asn1.h f89815a;
    public org.bouncycastle.asn1.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[][] f89816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f89817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[][] f89818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f89819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f89820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public org.bouncycastle.pqc.crypto.rainbow.a[] f89821h;

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final org.bouncycastle.asn1.n c() {
        org.bouncycastle.pqc.crypto.rainbow.a[] aVarArr = this.f89821h;
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d();
        org.bouncycastle.asn1.c cVar = this.f89815a;
        if (cVar == null) {
            cVar = this.b;
        }
        dVar.a(cVar);
        org.bouncycastle.asn1.d dVar2 = new org.bouncycastle.asn1.d();
        int i2 = 0;
        while (true) {
            byte[][] bArr = this.f89816c;
            if (i2 >= bArr.length) {
                break;
            }
            dVar2.a(new p0(bArr[i2]));
            i2++;
        }
        s0 s0Var = new s0(dVar2);
        s0Var.b = -1;
        dVar.a(s0Var);
        org.bouncycastle.asn1.d dVar3 = new org.bouncycastle.asn1.d();
        dVar3.a(new p0(this.f89817d));
        s0 s0Var2 = new s0(dVar3);
        s0Var2.b = -1;
        dVar.a(s0Var2);
        org.bouncycastle.asn1.d dVar4 = new org.bouncycastle.asn1.d();
        int i3 = 0;
        while (true) {
            byte[][] bArr2 = this.f89818e;
            if (i3 >= bArr2.length) {
                break;
            }
            dVar4.a(new p0(bArr2[i3]));
            i3++;
        }
        s0 s0Var3 = new s0(dVar4);
        s0Var3.b = -1;
        dVar.a(s0Var3);
        org.bouncycastle.asn1.d dVar5 = new org.bouncycastle.asn1.d();
        dVar5.a(new p0(this.f89819f));
        s0 s0Var4 = new s0(dVar5);
        s0Var4.b = -1;
        dVar.a(s0Var4);
        org.bouncycastle.asn1.d dVar6 = new org.bouncycastle.asn1.d();
        dVar6.a(new p0(this.f89820g));
        s0 s0Var5 = new s0(dVar6);
        s0Var5.b = -1;
        dVar.a(s0Var5);
        org.bouncycastle.asn1.d dVar7 = new org.bouncycastle.asn1.d();
        for (int i4 = 0; i4 < aVarArr.length; i4++) {
            org.bouncycastle.asn1.d dVar8 = new org.bouncycastle.asn1.d();
            byte[][][] bArrQ = in.swiggy.android.widget.list.expandable.cta.di.a.q(aVarArr[i4].f89900d);
            org.bouncycastle.asn1.d dVar9 = new org.bouncycastle.asn1.d();
            for (byte[][] bArr3 : bArrQ) {
                org.bouncycastle.asn1.d dVar10 = new org.bouncycastle.asn1.d();
                int i5 = 0;
                while (true) {
                    if (i5 < bArr3.length) {
                        dVar10.a(new p0(bArr3[i5]));
                        i5++;
                    }
                }
                s0 s0Var6 = new s0(dVar10);
                s0Var6.b = -1;
                dVar9.a(s0Var6);
            }
            s0 s0Var7 = new s0(dVar9);
            s0Var7.b = -1;
            dVar8.a(s0Var7);
            byte[][][] bArrQ2 = in.swiggy.android.widget.list.expandable.cta.di.a.q(aVarArr[i4].f89901e);
            org.bouncycastle.asn1.d dVar11 = new org.bouncycastle.asn1.d();
            for (byte[][] bArr4 : bArrQ2) {
                org.bouncycastle.asn1.d dVar12 = new org.bouncycastle.asn1.d();
                int i6 = 0;
                while (true) {
                    if (i6 < bArr4.length) {
                        dVar12.a(new p0(bArr4[i6]));
                        i6++;
                    }
                }
                s0 s0Var8 = new s0(dVar12);
                s0Var8.b = -1;
                dVar11.a(s0Var8);
            }
            s0 s0Var9 = new s0(dVar11);
            s0Var9.b = -1;
            dVar8.a(s0Var9);
            byte[][] bArrO = in.swiggy.android.widget.list.expandable.cta.di.a.o(aVarArr[i4].f89902f);
            org.bouncycastle.asn1.d dVar13 = new org.bouncycastle.asn1.d();
            for (byte[] bArr5 : bArrO) {
                dVar13.a(new p0(bArr5));
            }
            s0 s0Var10 = new s0(dVar13);
            s0Var10.b = -1;
            dVar8.a(s0Var10);
            dVar8.a(new p0(in.swiggy.android.widget.list.expandable.cta.di.a.m(aVarArr[i4].f89903g)));
            s0 s0Var11 = new s0(dVar8);
            s0Var11.b = -1;
            dVar7.a(s0Var11);
        }
        s0 s0Var12 = new s0(dVar7);
        s0Var12.b = -1;
        dVar.a(s0Var12);
        s0 s0Var13 = new s0(dVar);
        s0Var13.b = -1;
        return s0Var13;
    }
}
