package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class r0 extends in.swiggy.android.network.interceptors.v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.core.view.j1 f23079d = s0.f23082c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23080e;

    @Override // in.swiggy.android.network.interceptors.v
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public r0 b(Object obj) {
        Objects.requireNonNull(this.f23079d);
        obj.getClass();
        if (this.f23080e) {
            K();
            this.f23080e = false;
        }
        this.f23079d = this.f23079d.a(obj);
        return this;
    }

    public ImmutableSet J() {
        Objects.requireNonNull(this.f23079d);
        this.f23080e = true;
        androidx.core.view.j1 j1VarJ = this.f23079d.j();
        this.f23079d = j1VarJ;
        return j1VarJ.c();
    }

    public void K() {
        Objects.requireNonNull(this.f23079d);
        this.f23079d = this.f23079d.d();
    }
}
