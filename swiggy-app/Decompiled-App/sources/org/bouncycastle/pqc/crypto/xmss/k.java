package org.bouncycastle.pqc.crypto.xmss;

import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89953a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f89954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f89955d;

    public k(j jVar) {
        this.f89953a = jVar.b;
        this.b = jVar.f89951c;
        this.f89954c = jVar.f89950a;
        this.f89955d = jVar.f89952d;
    }

    public byte[] a() {
        byte[] bArr = new byte[32];
        u.B(this.f89953a, bArr, 0);
        u.T(this.b, bArr, 4);
        u.B(this.f89954c, bArr, 12);
        u.B(this.f89955d, bArr, 28);
        return bArr;
    }
}
