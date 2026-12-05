package org.bouncycastle.pqc.crypto.xmss;

import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f89943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f89944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f89945g;

    public g(f fVar) {
        super(fVar);
        this.f89943e = fVar.f89940e;
        this.f89944f = fVar.f89941f;
        this.f89945g = fVar.f89942g;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.k
    public final byte[] a() {
        byte[] bArrA = super.a();
        u.B(this.f89943e, bArrA, 16);
        u.B(this.f89944f, bArrA, 20);
        u.B(this.f89945g, bArrA, 24);
        return bArrA;
    }
}
