package androidx.compose.foundation.text;

import androidx.compose.runtime.w2;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class i1 {
    public final androidx.compose.runtime.h1 A;
    public final androidx.compose.runtime.h1 B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p1 f4756a;
    public final androidx.compose.runtime.y1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.platform.f2 f4757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.work.impl.model.c f4758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.ui.text.input.f0 f4759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f4760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f4761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.compose.ui.layout.c0 f4762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f4763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.compose.ui.text.h f4764j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f4765k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f4766l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f4767m;
    public final androidx.compose.runtime.h1 n;
    public final androidx.compose.runtime.h1 o;
    public boolean p;
    public final androidx.compose.runtime.h1 q;
    public final f1 r;
    public final androidx.compose.runtime.h1 s;
    public final androidx.compose.runtime.h1 t;
    public Function1 u;
    public final i0 v;
    public final i0 w;
    public final i0 x;
    public final androidx.compose.ui.graphics.j y;
    public long z;

    public i1(p1 p1Var, androidx.compose.runtime.y1 y1Var, androidx.compose.ui.platform.f2 f2Var) {
        this.f4756a = p1Var;
        this.b = y1Var;
        this.f4757c = f2Var;
        androidx.work.impl.model.c cVar = new androidx.work.impl.model.c();
        androidx.compose.ui.text.h hVar = androidx.compose.ui.text.i.f8473a;
        long j2 = androidx.compose.ui.text.a1.b;
        androidx.compose.ui.text.input.y yVar = new androidx.compose.ui.text.input.y(hVar, j2, (androidx.compose.ui.text.a1) null);
        cVar.f12620a = yVar;
        cVar.b = new androidx.compose.ui.text.input.g(hVar, yVar.b);
        this.f4758d = cVar;
        Boolean bool = Boolean.FALSE;
        this.f4760f = androidx.compose.runtime.t.p(bool);
        this.f4761g = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.f4763i = androidx.compose.runtime.t.p(null);
        this.f4765k = androidx.compose.runtime.t.p(HandleState.None);
        this.f4766l = androidx.compose.runtime.t.p(bool);
        this.f4767m = androidx.compose.runtime.t.p(bool);
        this.n = androidx.compose.runtime.t.p(bool);
        this.o = androidx.compose.runtime.t.p(bool);
        int i2 = 1;
        this.p = true;
        this.q = androidx.compose.runtime.t.p(Boolean.TRUE);
        this.r = new f1(f2Var);
        this.s = androidx.compose.runtime.t.p(bool);
        this.t = androidx.compose.runtime.t.p(bool);
        this.u = new v0(i2);
        this.v = new i0(this, i2);
        this.w = new i0(this, 2);
        this.x = new i0(this, 3);
        this.y = com.facebook.appevents.c.b();
        this.z = androidx.compose.ui.graphics.a0.f7015k;
        this.A = androidx.compose.runtime.t.p(new androidx.compose.ui.text.a1(j2));
        this.B = androidx.compose.runtime.t.p(new androidx.compose.ui.text.a1(j2));
    }

    public final HandleState a() {
        return (HandleState) ((w2) this.f4765k).getValue();
    }

    public final boolean b() {
        return ((Boolean) ((w2) this.f4760f).getValue()).booleanValue();
    }

    public final androidx.compose.ui.layout.c0 c() {
        androidx.compose.ui.layout.c0 c0Var = this.f4762h;
        if (c0Var == null || !c0Var.f()) {
            return null;
        }
        return c0Var;
    }

    public final m2 d() {
        return (m2) ((w2) this.f4763i).getValue();
    }

    public final void e(long j2) {
        ((w2) this.B).setValue(new androidx.compose.ui.text.a1(j2));
    }

    public final void f(long j2) {
        ((w2) this.A).setValue(new androidx.compose.ui.text.a1(j2));
    }
}
