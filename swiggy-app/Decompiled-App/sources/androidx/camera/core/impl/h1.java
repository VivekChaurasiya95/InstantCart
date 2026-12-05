package androidx.camera.core.impl;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class h1 implements t {
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1472d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h1(t tVar, androidx.camera.core.b0 b0Var) {
        this(tVar, (byte) 0);
        this.f1471c = 1;
        this.f1472d = b0Var;
    }

    @Override // androidx.camera.core.impl.t
    public com.google.common.util.concurrent.j a(float f2) {
        switch (this.f1471c) {
            case 0:
                return ((t) this.f1472d).a(f2);
            default:
                return this.b.a(f2);
        }
    }

    @Override // androidx.camera.core.impl.t
    public final Rect b() {
        return this.b.b();
    }

    @Override // androidx.camera.core.impl.t
    public final void c(int i2) {
        this.b.c(i2);
    }

    @Override // androidx.camera.core.impl.t
    public com.google.common.util.concurrent.j d(boolean z) {
        switch (this.f1471c) {
            case 0:
                return ((t) this.f1472d).d(z);
            default:
                return this.b.d(z);
        }
    }

    @Override // androidx.camera.core.impl.t
    public final e0 e() {
        return this.b.e();
    }

    @Override // androidx.camera.core.impl.t
    public final void f(e0 e0Var) {
        this.b.f(e0Var);
    }

    @Override // androidx.camera.core.impl.t
    public final void g(k1 k1Var) {
        this.b.g(k1Var);
    }

    @Override // androidx.camera.core.impl.t
    public com.google.common.util.concurrent.j h(ArrayList arrayList, int i2, int i3) {
        int i4 = this.f1471c;
        t tVar = this.b;
        switch (i4) {
            case 1:
                in.swiggy.android.feature.logout.a.j(arrayList.size() == 1, "Only support one capture config.");
                com.google.common.util.concurrent.j jVarI = tVar.i(i2, i3);
                return new androidx.camera.core.impl.utils.futures.n(new ArrayList(Collections.singletonList(androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.d.a(jVarI), new androidx.camera.core.impl.utils.futures.g(jVarI, 2), in.swiggy.android.dodineoutwidgets.di.a.m()), new androidx.camera.camera2.interop.d(5, this, arrayList), in.swiggy.android.dodineoutwidgets.di.a.m()), new androidx.camera.core.impl.utils.futures.g(jVarI, 3), in.swiggy.android.dodineoutwidgets.di.a.m()))), true, in.swiggy.android.dodineoutwidgets.di.a.m());
            default:
                return tVar.h(arrayList, i2, i3);
        }
    }

    @Override // androidx.camera.core.impl.t
    public final com.google.common.util.concurrent.j i(int i2, int i3) {
        return this.b.i(i2, i3);
    }

    @Override // androidx.camera.core.impl.t
    public com.google.common.util.concurrent.j j(androidx.camera.core.y yVar) {
        switch (this.f1471c) {
            case 0:
                return ((t) this.f1472d).j(yVar);
            default:
                return this.b.j(yVar);
        }
    }

    @Override // androidx.camera.core.impl.t
    public final void k(androidx.camera.core.s0 s0Var) {
        this.b.k(s0Var);
    }

    @Override // androidx.camera.core.impl.t
    public final void l() {
        this.b.l();
    }

    public h1(t tVar, byte b) {
        this.b = tVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h1(t tVar) {
        this(tVar, (byte) 0);
        this.f1471c = 0;
        this.f1472d = tVar;
    }
}
