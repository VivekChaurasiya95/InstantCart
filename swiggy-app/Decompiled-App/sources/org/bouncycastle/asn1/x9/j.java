package org.bouncycastle.asn1.x9;

import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.math.ec.q;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends org.bouncycastle.asn1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f89477a;
    public final org.bouncycastle.math.ec.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q f89478c;

    public j(q qVar) {
        this.f89478c = qVar.n();
        this.f89477a = new p0(qVar.f());
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        return this.f89477a;
    }

    public final synchronized q h() {
        try {
            if (this.f89478c == null) {
                this.f89478c = this.b.g(this.f89477a.f89324a).n();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f89478c;
    }

    public j(org.bouncycastle.math.ec.h hVar, byte[] bArr) {
        this.b = hVar;
        this.f89477a = new p0(in.swiggy.android.widget.multisizemxn.item.n.g(bArr));
    }
}
