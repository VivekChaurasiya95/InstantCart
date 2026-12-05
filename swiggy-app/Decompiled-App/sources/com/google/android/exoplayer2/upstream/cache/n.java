package com.google.android.exoplayer2.upstream.cache;

import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19540a;
    public final TreeSet b = new TreeSet(new m());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f19541c;

    public n(long j2) {
        this.f19540a = j2;
    }

    public final void a(p pVar, long j2) {
        while (this.f19541c + j2 > this.f19540a && !this.b.isEmpty()) {
            q qVar = (q) this.b.first();
            synchronized (pVar) {
                com.google.android.exoplayer2.util.c.i(!pVar.f19551i);
                pVar.n(qVar);
            }
        }
    }

    public final void b(p pVar, q qVar) {
        this.b.add(qVar);
        this.f19541c += qVar.f19557c;
        a(pVar, 0L);
    }
}
