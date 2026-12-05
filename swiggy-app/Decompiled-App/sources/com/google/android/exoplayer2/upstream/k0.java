package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19592a;
    public final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o0 f19594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j0 f19595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f19596f;

    public k0(j jVar, Uri uri, int i2, j0 j0Var) {
        Map map = Collections.EMPTY_MAP;
        com.google.android.exoplayer2.util.c.k(uri, "The uri must be set.");
        m mVar = new m(uri, 0L, 1, null, map, 0L, -1L, null, 1);
        this.f19594d = new o0(jVar);
        this.b = mVar;
        this.f19593c = i2;
        this.f19595e = j0Var;
        this.f19592a = com.google.android.exoplayer2.source.u.f18918d.getAndIncrement();
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void A() {
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void m() {
        this.f19594d.b = 0L;
        k kVar = new k(this.f19594d, this.b);
        try {
            kVar.a();
            Uri uri = this.f19594d.f19636a.getUri();
            uri.getClass();
            this.f19596f = this.f19595e.k(uri, kVar);
        } finally {
            com.google.android.exoplayer2.util.x.g(kVar);
        }
    }
}
