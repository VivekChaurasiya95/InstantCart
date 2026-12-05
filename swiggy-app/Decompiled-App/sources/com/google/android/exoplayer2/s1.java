package com.google.android.exoplayer2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class s1 extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f18139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f18140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c2[] f18141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object[] f18142i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f18143j;

    public s1(ArrayList arrayList, com.google.android.exoplayer2.source.j1 j1Var) {
        super(j1Var);
        int size = arrayList.size();
        this.f18139f = new int[size];
        this.f18140g = new int[size];
        this.f18141h = new c2[size];
        this.f18142i = new Object[size];
        this.f18143j = new HashMap();
        Iterator it = arrayList.iterator();
        int iO = 0;
        int iH = 0;
        int i2 = 0;
        while (it.hasNext()) {
            d1 d1Var = (d1) it.next();
            this.f18141h[i2] = d1Var.b();
            this.f18140g[i2] = iO;
            this.f18139f[i2] = iH;
            iO += this.f18141h[i2].o();
            iH += this.f18141h[i2].h();
            this.f18142i[i2] = d1Var.a();
            this.f18143j.put(this.f18142i[i2], Integer.valueOf(i2));
            i2++;
        }
        this.f18137d = iO;
        this.f18138e = iH;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int h() {
        return this.f18138e;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int o() {
        return this.f18137d;
    }

    @Override // com.google.android.exoplayer2.a
    public final int q(Object obj) {
        Integer num = (Integer) this.f18143j.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.google.android.exoplayer2.a
    public final int r(int i2) {
        return com.google.android.exoplayer2.util.x.c(i2 + 1, this.f18139f);
    }

    @Override // com.google.android.exoplayer2.a
    public final int s(int i2) {
        return com.google.android.exoplayer2.util.x.c(i2 + 1, this.f18140g);
    }

    @Override // com.google.android.exoplayer2.a
    public final Object t(int i2) {
        return this.f18142i[i2];
    }

    @Override // com.google.android.exoplayer2.a
    public final int u(int i2) {
        return this.f18139f[i2];
    }

    @Override // com.google.android.exoplayer2.a
    public final int v(int i2) {
        return this.f18140g[i2];
    }

    @Override // com.google.android.exoplayer2.a
    public final c2 x(int i2) {
        return this.f18141h[i2];
    }
}
