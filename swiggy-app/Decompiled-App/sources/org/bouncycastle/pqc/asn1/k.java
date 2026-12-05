package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.asn1.v0;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends org.bouncycastle.asn1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89833a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f89834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f89835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f89836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f89837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f89838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f89839h;

    public k(p pVar) {
        long jX;
        org.bouncycastle.asn1.h hVarP = org.bouncycastle.asn1.h.p(pVar.q(0));
        if (!hVarP.s(org.bouncycastle.util.b.f90040a) && !hVarP.s(org.bouncycastle.util.b.b)) {
            com.google.gson.internal.c.t("unknown version of sequence");
            throw null;
        }
        this.f89833a = hVarP.v();
        if (pVar.size() != 2 && pVar.size() != 3) {
            com.google.gson.internal.c.t("key sequence wrong size");
            throw null;
        }
        p pVarP = p.p(pVar.q(1));
        this.b = org.bouncycastle.asn1.h.p(pVarP.q(0)).x();
        this.f89835d = in.swiggy.android.widget.multisizemxn.item.n.g(org.bouncycastle.asn1.l.p(pVarP.q(1)).f89324a);
        this.f89836e = in.swiggy.android.widget.multisizemxn.item.n.g(org.bouncycastle.asn1.l.p(pVarP.q(2)).f89324a);
        this.f89837f = in.swiggy.android.widget.multisizemxn.item.n.g(org.bouncycastle.asn1.l.p(pVarP.q(3)).f89324a);
        this.f89838g = in.swiggy.android.widget.multisizemxn.item.n.g(org.bouncycastle.asn1.l.p(pVarP.q(4)).f89324a);
        if (pVarP.size() == 6) {
            r rVarP = r.p(pVarP.q(5));
            if (rVarP.f89384a != 0) {
                com.google.gson.internal.c.t("unknown tag in XMSSPrivateKey");
                throw null;
            }
            org.bouncycastle.asn1.n nVarC = rVarP.f89385c.c();
            jX = (nVarC instanceof org.bouncycastle.asn1.h ? org.bouncycastle.asn1.h.p(nVarC) : new org.bouncycastle.asn1.h(true, org.bouncycastle.asn1.l.p(nVarC).f89324a)).x();
        } else {
            if (pVarP.size() != 5) {
                com.google.gson.internal.c.t("keySeq should be 5 or 6 in length");
                throw null;
            }
            jX = -1;
        }
        this.f89834c = jX;
        if (pVar.size() == 3) {
            this.f89839h = in.swiggy.android.widget.multisizemxn.item.n.g(org.bouncycastle.asn1.l.q(r.p(pVar.q(2))).f89324a);
        } else {
            this.f89839h = null;
        }
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final org.bouncycastle.asn1.n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d();
        long j2 = this.f89834c;
        dVar.a(j2 >= 0 ? new org.bouncycastle.asn1.h(1L) : new org.bouncycastle.asn1.h(0L));
        org.bouncycastle.asn1.d dVar2 = new org.bouncycastle.asn1.d();
        dVar2.a(new org.bouncycastle.asn1.h(this.b));
        dVar2.a(new p0(this.f89835d));
        dVar2.a(new p0(this.f89836e));
        dVar2.a(new p0(this.f89837f));
        dVar2.a(new p0(this.f89838g));
        if (j2 >= 0) {
            dVar2.a(new v0(false, 0, new org.bouncycastle.asn1.h(j2), 0));
        }
        s0 s0Var = new s0(dVar2);
        s0Var.b = -1;
        dVar.a(s0Var);
        dVar.a(new v0(true, 0, new p0(this.f89839h), 0));
        s0 s0Var2 = new s0(dVar);
        s0Var2.b = -1;
        return s0Var2;
    }

    public k(long j2, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, long j3) {
        this.f89833a = 1;
        this.b = j2;
        this.f89835d = in.swiggy.android.widget.multisizemxn.item.n.g(bArr);
        this.f89836e = in.swiggy.android.widget.multisizemxn.item.n.g(bArr2);
        this.f89837f = in.swiggy.android.widget.multisizemxn.item.n.g(bArr3);
        this.f89838g = in.swiggy.android.widget.multisizemxn.item.n.g(bArr4);
        this.f89839h = in.swiggy.android.widget.multisizemxn.item.n.g(bArr5);
        this.f89834c = j3;
    }

    public k(long j2, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f89833a = 0;
        this.b = j2;
        this.f89835d = in.swiggy.android.widget.multisizemxn.item.n.g(bArr);
        this.f89836e = in.swiggy.android.widget.multisizemxn.item.n.g(bArr2);
        this.f89837f = in.swiggy.android.widget.multisizemxn.item.n.g(bArr3);
        this.f89838g = in.swiggy.android.widget.multisizemxn.item.n.g(bArr4);
        this.f89839h = in.swiggy.android.widget.multisizemxn.item.n.g(bArr5);
        this.f89834c = -1L;
    }
}
