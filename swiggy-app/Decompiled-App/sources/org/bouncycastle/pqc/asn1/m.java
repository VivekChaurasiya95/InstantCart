package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.asn1.v0;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends org.bouncycastle.asn1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89841a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f89842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f89843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f89844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f89845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f89846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f89847h;

    public m(p pVar) {
        int iV;
        org.bouncycastle.asn1.h hVarP = org.bouncycastle.asn1.h.p(pVar.q(0));
        if (!hVarP.s(org.bouncycastle.util.b.f90040a) && !hVarP.s(org.bouncycastle.util.b.b)) {
            com.google.gson.internal.c.t("unknown version of sequence");
            throw null;
        }
        this.f89841a = hVarP.v();
        if (pVar.size() != 2 && pVar.size() != 3) {
            com.google.gson.internal.c.t("key sequence wrong size");
            throw null;
        }
        p pVarP = p.p(pVar.q(1));
        this.b = org.bouncycastle.asn1.h.p(pVarP.q(0)).v();
        this.f89842c = in.swiggy.android.widget.multisizemxn.item.n.g(org.bouncycastle.asn1.l.p(pVarP.q(1)).f89324a);
        this.f89843d = in.swiggy.android.widget.multisizemxn.item.n.g(org.bouncycastle.asn1.l.p(pVarP.q(2)).f89324a);
        this.f89844e = in.swiggy.android.widget.multisizemxn.item.n.g(org.bouncycastle.asn1.l.p(pVarP.q(3)).f89324a);
        this.f89845f = in.swiggy.android.widget.multisizemxn.item.n.g(org.bouncycastle.asn1.l.p(pVarP.q(4)).f89324a);
        if (pVarP.size() == 6) {
            r rVarP = r.p(pVarP.q(5));
            if (rVarP.f89384a != 0) {
                com.google.gson.internal.c.t("unknown tag in XMSSPrivateKey");
                throw null;
            }
            org.bouncycastle.asn1.n nVarC = rVarP.f89385c.c();
            iV = (nVarC instanceof org.bouncycastle.asn1.h ? org.bouncycastle.asn1.h.p(nVarC) : new org.bouncycastle.asn1.h(true, org.bouncycastle.asn1.l.p(nVarC).f89324a)).v();
        } else {
            if (pVarP.size() != 5) {
                com.google.gson.internal.c.t("keySeq should be 5 or 6 in length");
                throw null;
            }
            iV = -1;
        }
        this.f89846g = iV;
        if (pVar.size() == 3) {
            this.f89847h = in.swiggy.android.widget.multisizemxn.item.n.g(org.bouncycastle.asn1.l.q(r.p(pVar.q(2))).f89324a);
        } else {
            this.f89847h = null;
        }
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final org.bouncycastle.asn1.n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d();
        int i2 = this.f89846g;
        dVar.a(i2 >= 0 ? new org.bouncycastle.asn1.h(1L) : new org.bouncycastle.asn1.h(0L));
        org.bouncycastle.asn1.d dVar2 = new org.bouncycastle.asn1.d();
        dVar2.a(new org.bouncycastle.asn1.h(this.b));
        dVar2.a(new p0(this.f89842c));
        dVar2.a(new p0(this.f89843d));
        dVar2.a(new p0(this.f89844e));
        dVar2.a(new p0(this.f89845f));
        if (i2 >= 0) {
            dVar2.a(new v0(false, 0, new org.bouncycastle.asn1.h(i2), 0));
        }
        s0 s0Var = new s0(dVar2);
        s0Var.b = -1;
        dVar.a(s0Var);
        dVar.a(new v0(true, 0, new p0(this.f89847h), 0));
        s0 s0Var2 = new s0(dVar);
        s0Var2.b = -1;
        return s0Var2;
    }

    public m(int i2, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i3) {
        this.f89841a = 1;
        this.b = i2;
        this.f89842c = in.swiggy.android.widget.multisizemxn.item.n.g(bArr);
        this.f89843d = in.swiggy.android.widget.multisizemxn.item.n.g(bArr2);
        this.f89844e = in.swiggy.android.widget.multisizemxn.item.n.g(bArr3);
        this.f89845f = in.swiggy.android.widget.multisizemxn.item.n.g(bArr4);
        this.f89847h = in.swiggy.android.widget.multisizemxn.item.n.g(bArr5);
        this.f89846g = i3;
    }

    public m(int i2, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f89841a = 0;
        this.b = i2;
        this.f89842c = in.swiggy.android.widget.multisizemxn.item.n.g(bArr);
        this.f89843d = in.swiggy.android.widget.multisizemxn.item.n.g(bArr2);
        this.f89844e = in.swiggy.android.widget.multisizemxn.item.n.g(bArr3);
        this.f89845f = in.swiggy.android.widget.multisizemxn.item.n.g(bArr4);
        this.f89847h = in.swiggy.android.widget.multisizemxn.item.n.g(bArr5);
        this.f89846g = -1;
    }
}
