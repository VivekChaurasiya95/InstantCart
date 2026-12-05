package com.google.android.exoplayer2.trackselection;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19296h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19290a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19291c = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19292d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19297i = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f19298j = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f19299k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImmutableList f19300l = ImmutableList.m();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f19301m = 0;
    public ImmutableList n = ImmutableList.m();
    public int o = 0;
    public int p = Integer.MAX_VALUE;
    public int q = Integer.MAX_VALUE;
    public ImmutableList r = ImmutableList.m();
    public ImmutableList s = ImmutableList.m();
    public int t = 0;
    public boolean u = false;
    public boolean v = false;
    public boolean w = false;
    public u x = u.b;
    public ImmutableSet y = ImmutableSet.o();

    public w a() {
        return new w(this);
    }

    public final void b(w wVar) {
        this.f19290a = wVar.f19302a;
        this.b = wVar.b;
        this.f19291c = wVar.f19303c;
        this.f19292d = wVar.f19304d;
        this.f19293e = wVar.f19305e;
        this.f19294f = wVar.f19306f;
        this.f19295g = wVar.f19307g;
        this.f19296h = wVar.f19308h;
        this.f19297i = wVar.f19309i;
        this.f19298j = wVar.f19310j;
        this.f19299k = wVar.f19311k;
        this.f19300l = wVar.f19312l;
        this.f19301m = wVar.f19313m;
        this.n = wVar.n;
        this.o = wVar.o;
        this.p = wVar.p;
        this.q = wVar.q;
        this.r = wVar.r;
        this.s = wVar.s;
        this.t = wVar.t;
        this.u = wVar.u;
        this.v = wVar.v;
        this.w = wVar.w;
        this.x = wVar.x;
        this.y = wVar.y;
    }

    public v c(Set set) {
        this.y = ImmutableSet.l(set);
        return this;
    }

    public v d(int i2, int i3) {
        this.f19290a = i2;
        this.b = i3;
        return this;
    }

    public v e(u uVar) {
        this.x = uVar;
        return this;
    }

    public v f(int i2, int i3) {
        this.f19297i = i2;
        this.f19298j = i3;
        this.f19299k = true;
        return this;
    }
}
