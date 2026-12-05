package org.bouncycastle.pqc.crypto.xmss;

import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f89938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f89939f;

    public e(d dVar) {
        super(dVar);
        this.f89938e = dVar.f89936e;
        this.f89939f = dVar.f89937f;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.k
    public final byte[] a() {
        byte[] bArrA = super.a();
        u.B(0, bArrA, 16);
        u.B(this.f89938e, bArrA, 20);
        u.B(this.f89939f, bArrA, 24);
        return bArrA;
    }
}
