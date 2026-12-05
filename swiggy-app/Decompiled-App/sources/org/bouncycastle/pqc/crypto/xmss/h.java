package org.bouncycastle.pqc.crypto.xmss;

import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f89946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f89947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f89948g;

    public h(f fVar) {
        super(fVar);
        this.f89946e = fVar.f89940e;
        this.f89947f = fVar.f89941f;
        this.f89948g = fVar.f89942g;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.k
    public final byte[] a() {
        byte[] bArrA = super.a();
        u.B(this.f89946e, bArrA, 16);
        u.B(this.f89947f, bArrA, 20);
        u.B(this.f89948g, bArrA, 24);
        return bArrA;
    }
}
