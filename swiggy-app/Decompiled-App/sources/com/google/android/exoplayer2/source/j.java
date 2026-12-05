package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.c2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends com.google.android.exoplayer2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f18602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f18603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c2[] f18604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object[] f18605i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f18606j;

    public j(ArrayList arrayList, j1 j1Var) {
        super(j1Var);
        int size = arrayList.size();
        this.f18602f = new int[size];
        this.f18603g = new int[size];
        this.f18604h = new c2[size];
        this.f18605i = new Object[size];
        this.f18606j = new HashMap();
        Iterator it = arrayList.iterator();
        int iO = 0;
        int iH = 0;
        int i2 = 0;
        while (it.hasNext()) {
            m mVar = (m) it.next();
            c2[] c2VarArr = this.f18604h;
            z zVar = mVar.f18632a.o;
            c2VarArr[i2] = zVar;
            this.f18603g[i2] = iO;
            this.f18602f[i2] = iH;
            iO += zVar.b.o();
            iH += this.f18604h[i2].h();
            Object[] objArr = this.f18605i;
            Object obj = mVar.b;
            objArr[i2] = obj;
            this.f18606j.put(obj, Integer.valueOf(i2));
            i2++;
        }
        this.f18600d = iO;
        this.f18601e = iH;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int h() {
        return this.f18601e;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int o() {
        return this.f18600d;
    }

    @Override // com.google.android.exoplayer2.a
    public final int q(Object obj) {
        Integer num = (Integer) this.f18606j.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.google.android.exoplayer2.a
    public final int r(int i2) {
        return com.google.android.exoplayer2.util.x.c(i2 + 1, this.f18602f);
    }

    @Override // com.google.android.exoplayer2.a
    public final int s(int i2) {
        return com.google.android.exoplayer2.util.x.c(i2 + 1, this.f18603g);
    }

    @Override // com.google.android.exoplayer2.a
    public final Object t(int i2) {
        return this.f18605i[i2];
    }

    @Override // com.google.android.exoplayer2.a
    public final int u(int i2) {
        return this.f18602f[i2];
    }

    @Override // com.google.android.exoplayer2.a
    public final int v(int i2) {
        return this.f18603g[i2];
    }

    @Override // com.google.android.exoplayer2.a
    public final c2 x(int i2) {
        return this.f18604h[i2];
    }
}
