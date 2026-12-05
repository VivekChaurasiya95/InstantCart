package com.google.android.exoplayer2.trackselection;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* JADX INFO: loaded from: classes3.dex */
public class w implements com.google.android.exoplayer2.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19302a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f19307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f19308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f19309i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f19310j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f19311k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ImmutableList f19312l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f19313m;
    public final ImmutableList n;
    public final int o;
    public final int p;
    public final int q;
    public final ImmutableList r;
    public final ImmutableList s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final u x;
    public final ImmutableSet y;

    static {
        new v();
    }

    public w(v vVar) {
        this.f19302a = vVar.f19290a;
        this.b = vVar.b;
        this.f19303c = vVar.f19291c;
        this.f19304d = vVar.f19292d;
        this.f19305e = vVar.f19293e;
        this.f19306f = vVar.f19294f;
        this.f19307g = vVar.f19295g;
        this.f19308h = vVar.f19296h;
        this.f19309i = vVar.f19297i;
        this.f19310j = vVar.f19298j;
        this.f19311k = vVar.f19299k;
        this.f19312l = vVar.f19300l;
        this.f19313m = vVar.f19301m;
        this.n = vVar.n;
        this.o = vVar.o;
        this.p = vVar.p;
        this.q = vVar.q;
        this.r = vVar.r;
        this.s = vVar.s;
        this.t = vVar.t;
        this.u = vVar.u;
        this.v = vVar.v;
        this.w = vVar.w;
        this.x = vVar.x;
        this.y = vVar.y;
    }

    public v a() {
        v vVar = new v();
        vVar.b(this);
        return vVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            w wVar = (w) obj;
            if (this.f19302a == wVar.f19302a && this.b == wVar.b && this.f19303c == wVar.f19303c && this.f19304d == wVar.f19304d && this.f19305e == wVar.f19305e && this.f19306f == wVar.f19306f && this.f19307g == wVar.f19307g && this.f19308h == wVar.f19308h && this.f19311k == wVar.f19311k && this.f19309i == wVar.f19309i && this.f19310j == wVar.f19310j && this.f19312l.equals(wVar.f19312l) && this.f19313m == wVar.f19313m && this.n.equals(wVar.n) && this.o == wVar.o && this.p == wVar.p && this.q == wVar.q && this.r.equals(wVar.r) && this.s.equals(wVar.s) && this.t == wVar.t && this.u == wVar.u && this.v == wVar.v && this.w == wVar.w && this.x.equals(wVar.x) && this.y.equals(wVar.y)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.y.hashCode() + ((this.x.f19289a.hashCode() + ((((((((((this.s.hashCode() + ((this.r.hashCode() + ((((((((this.n.hashCode() + ((((this.f19312l.hashCode() + ((((((((((((((((((((((this.f19302a + 31) * 31) + this.b) * 31) + this.f19303c) * 31) + this.f19304d) * 31) + this.f19305e) * 31) + this.f19306f) * 31) + this.f19307g) * 31) + this.f19308h) * 31) + (this.f19311k ? 1 : 0)) * 31) + this.f19309i) * 31) + this.f19310j) * 31)) * 31) + this.f19313m) * 31)) * 31) + this.o) * 31) + this.p) * 31) + this.q) * 31)) * 31)) * 31) + this.t) * 31) + (this.u ? 1 : 0)) * 31) + (this.v ? 1 : 0)) * 31) + (this.w ? 1 : 0)) * 31)) * 31);
    }
}
