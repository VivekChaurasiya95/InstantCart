package com.caverock.androidsvg;

import android.graphics.Matrix;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z extends w0 implements b0, t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HashSet f15869i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f15870j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HashSet f15871k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashSet f15872l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashSet f15873m = null;
    public Matrix n;

    @Override // com.caverock.androidsvg.t0
    public final Set a() {
        return this.f15871k;
    }

    @Override // com.caverock.androidsvg.t0
    public final String b() {
        return this.f15870j;
    }

    @Override // com.caverock.androidsvg.t0
    public final void e(HashSet hashSet) {
        this.f15869i = hashSet;
    }

    @Override // com.caverock.androidsvg.t0
    public final Set f() {
        return this.f15869i;
    }

    @Override // com.caverock.androidsvg.t0
    public final void g(HashSet hashSet) {
        this.f15871k = hashSet;
    }

    @Override // com.caverock.androidsvg.t0
    public final void i(HashSet hashSet) {
        this.f15873m = hashSet;
    }

    @Override // com.caverock.androidsvg.t0
    public final void j(String str) {
        this.f15870j = str;
    }

    @Override // com.caverock.androidsvg.t0
    public final void k(HashSet hashSet) {
        this.f15872l = hashSet;
    }

    @Override // com.caverock.androidsvg.b0
    public final void l(Matrix matrix) {
        this.n = matrix;
    }

    @Override // com.caverock.androidsvg.t0
    public final Set m() {
        return this.f15872l;
    }

    @Override // com.caverock.androidsvg.t0
    public final Set n() {
        return this.f15873m;
    }
}
