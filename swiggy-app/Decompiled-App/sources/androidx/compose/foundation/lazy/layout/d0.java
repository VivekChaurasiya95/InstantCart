package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.w2;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.d0 f3955a;
    public final androidx.compose.ui.graphics.g0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h0 f3956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.animation.core.b0 f3957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.animation.core.b0 f3958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.animation.core.b0 f3959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f3961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f3962i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f3963j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f3964k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f3965l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f3966m;
    public androidx.compose.ui.graphics.layer.b n;
    public final androidx.compose.animation.core.b o;
    public final androidx.compose.animation.core.b p;
    public final androidx.compose.runtime.h1 q;
    public long r;

    public d0(kotlinx.coroutines.d0 d0Var, androidx.compose.ui.graphics.g0 g0Var, h0 h0Var) {
        this.f3955a = d0Var;
        this.b = g0Var;
        this.f3956c = h0Var;
        Boolean bool = Boolean.FALSE;
        this.f3961h = androidx.compose.runtime.t.p(bool);
        this.f3962i = androidx.compose.runtime.t.p(bool);
        this.f3963j = androidx.compose.runtime.t.p(bool);
        this.f3964k = androidx.compose.runtime.t.p(bool);
        this.f3965l = 9223372034707292159L;
        this.f3966m = 0L;
        Object obj = null;
        this.n = g0Var != null ? g0Var.a() : null;
        int i2 = 12;
        this.o = new androidx.compose.animation.core.b(new androidx.compose.ui.unit.k(0L), androidx.compose.animation.core.c.o, obj, i2);
        this.p = new androidx.compose.animation.core.b(Float.valueOf(1.0f), androidx.compose.animation.core.c.f2488i, obj, i2);
        this.q = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.k(0L));
        this.r = 9223372034707292159L;
    }

    public final void a() {
        androidx.compose.ui.graphics.layer.b bVar = this.n;
        androidx.compose.animation.core.b0 b0Var = this.f3957d;
        boolean zBooleanValue = ((Boolean) ((w2) this.f3962i).getValue()).booleanValue();
        kotlinx.coroutines.d0 d0Var = this.f3955a;
        if (zBooleanValue || b0Var == null || bVar == null) {
            if (c()) {
                if (bVar != null) {
                    bVar.f(1.0f);
                }
                kotlinx.coroutines.n.w(d0Var, null, null, new LazyLayoutItemAnimation$animateAppearance$1(this, null), 3);
                return;
            }
            return;
        }
        e(true);
        boolean zC = c();
        boolean z = !zC;
        if (!zC) {
            bVar.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        kotlinx.coroutines.n.w(d0Var, null, null, new LazyLayoutItemAnimation$animateAppearance$2(z, this, b0Var, bVar, null), 3);
    }

    public final void b() {
        if (((Boolean) ((w2) this.f3961h).getValue()).booleanValue()) {
            kotlinx.coroutines.n.w(this.f3955a, null, null, new LazyLayoutItemAnimation$cancelPlacementAnimation$1(this, null), 3);
        }
    }

    public final boolean c() {
        return ((Boolean) ((w2) this.f3963j).getValue()).booleanValue();
    }

    public final void d() {
        androidx.compose.ui.graphics.g0 g0Var;
        boolean zBooleanValue = ((Boolean) ((w2) this.f3961h).getValue()).booleanValue();
        kotlinx.coroutines.d0 d0Var = this.f3955a;
        if (zBooleanValue) {
            g(false);
            kotlinx.coroutines.n.w(d0Var, null, null, new LazyLayoutItemAnimation$release$1(this, null), 3);
        }
        if (((Boolean) ((w2) this.f3962i).getValue()).booleanValue()) {
            e(false);
            kotlinx.coroutines.n.w(d0Var, null, null, new LazyLayoutItemAnimation$release$2(this, null), 3);
        }
        if (c()) {
            f(false);
            kotlinx.coroutines.n.w(d0Var, null, null, new LazyLayoutItemAnimation$release$3(this, null), 3);
        }
        this.f3960g = false;
        h(0L);
        this.f3965l = 9223372034707292159L;
        androidx.compose.ui.graphics.layer.b bVar = this.n;
        if (bVar != null && (g0Var = this.b) != null) {
            g0Var.b(bVar);
        }
        this.n = null;
        this.f3957d = null;
        this.f3959f = null;
        this.f3958e = null;
    }

    public final void e(boolean z) {
        ((w2) this.f3962i).setValue(Boolean.valueOf(z));
    }

    public final void f(boolean z) {
        ((w2) this.f3963j).setValue(Boolean.valueOf(z));
    }

    public final void g(boolean z) {
        ((w2) this.f3961h).setValue(Boolean.valueOf(z));
    }

    public final void h(long j2) {
        ((w2) this.q).setValue(new androidx.compose.ui.unit.k(j2));
    }
}
