package com.caverock.androidsvg;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u0 extends w0 implements v0, t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f15834i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HashSet f15835j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f15836k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashSet f15837l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashSet f15838m = null;

    @Override // com.caverock.androidsvg.t0
    public final Set a() {
        return null;
    }

    @Override // com.caverock.androidsvg.t0
    public final String b() {
        return this.f15836k;
    }

    @Override // com.caverock.androidsvg.v0
    public final List d() {
        return this.f15834i;
    }

    @Override // com.caverock.androidsvg.t0
    public final void e(HashSet hashSet) {
        this.f15835j = hashSet;
    }

    @Override // com.caverock.androidsvg.t0
    public final Set f() {
        return this.f15835j;
    }

    public void h(z0 z0Var) {
        this.f15834i.add(z0Var);
    }

    @Override // com.caverock.androidsvg.t0
    public final void i(HashSet hashSet) {
        this.f15838m = hashSet;
    }

    @Override // com.caverock.androidsvg.t0
    public final void j(String str) {
        this.f15836k = str;
    }

    @Override // com.caverock.androidsvg.t0
    public final void k(HashSet hashSet) {
        this.f15837l = hashSet;
    }

    @Override // com.caverock.androidsvg.t0
    public final Set m() {
        return this.f15837l;
    }

    @Override // com.caverock.androidsvg.t0
    public final Set n() {
        return this.f15838m;
    }

    @Override // com.caverock.androidsvg.t0
    public final void g(HashSet hashSet) {
    }
}
