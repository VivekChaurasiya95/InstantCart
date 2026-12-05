package in.swiggy.android.dagger;

import in.swiggy.android.dash.tracking.TrackingFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class j6 implements dagger.android.b {
    public final dagger.internal.c A;
    public final dagger.internal.c B;
    public final dagger.internal.c C;
    public final dagger.internal.c D;
    public final dagger.internal.e E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackingFragment f39801a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y1 f39802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f39803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f39804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f39805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f39806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f39807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f39808i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f39809j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f39810k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39811l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f39812m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;
    public final dagger.internal.e v;
    public final dagger.internal.e w;
    public final dagger.internal.e x;
    public final a6 y;
    public final dagger.internal.c z;

    public j6(w1 w1Var, y1 y1Var, TrackingFragment trackingFragment) {
        this.b = w1Var;
        this.f39802c = y1Var;
        this.f39801a = trackingFragment;
        this.f39803d = j4.f(w1Var, y1Var, this, 1);
        this.f39804e = j4.f(w1Var, y1Var, this, 2);
        this.f39805f = j4.f(w1Var, y1Var, this, 3);
        this.f39806g = j4.f(w1Var, y1Var, this, 5);
        this.f39807h = j4.f(w1Var, y1Var, this, 4);
        this.f39808i = j4.f(w1Var, y1Var, this, 6);
        this.f39809j = j4.f(w1Var, y1Var, this, 7);
        this.f39810k = j4.f(w1Var, y1Var, this, 8);
        this.f39811l = j4.f(w1Var, y1Var, this, 10);
        this.f39812m = j4.f(w1Var, y1Var, this, 9);
        this.n = j4.f(w1Var, y1Var, this, 12);
        this.o = j4.f(w1Var, y1Var, this, 11);
        this.p = j4.f(w1Var, y1Var, this, 13);
        this.q = j4.f(w1Var, y1Var, this, 14);
        this.r = j4.f(w1Var, y1Var, this, 15);
        this.s = j4.f(w1Var, y1Var, this, 17);
        this.t = j4.f(w1Var, y1Var, this, 16);
        this.u = j4.f(w1Var, y1Var, this, 18);
        this.v = j4.f(w1Var, y1Var, this, 19);
        this.w = j4.f(w1Var, y1Var, this, 20);
        this.x = j4.f(w1Var, y1Var, this, 22);
        a6 a6Var = new a6(w1Var, y1Var, this, 21, 6);
        this.y = a6Var;
        this.z = dagger.internal.c.a(new in.swiggy.android.accounts.servicelines.t(w1Var.r, w1Var.f40459d, w1Var.t, this.v, w1Var.u5, this.w, dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(this.w, w1Var.o, a6Var, w1Var.N, w1Var.r, w1Var.f40459d, w1Var.t, 0))));
        int i2 = 0;
        this.A = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.r, w1Var.f40459d, w1Var.t, this.v, w1Var.u5, i2));
        this.B = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.r, w1Var.f40459d, w1Var.t, this.v, w1Var.u5, i2));
        this.C = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.r, w1Var.f40459d, w1Var.t, this.v, w1Var.u5, i2));
        this.D = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.f40465j, this.z, this.A, this.B, this.C, dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.r, w1Var.f40459d, w1Var.t, this.v, w1Var.u5, this.p, this.w, w1Var.f40467l, w1Var.o, w1Var.N, this.y, this.f39807h, 0)), 20));
        this.E = j4.f(w1Var, y1Var, this, 0);
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        TrackingFragment trackingFragment = (TrackingFragment) obj;
        trackingFragment.N = (dagger.android.c) this.f39802c.p.get();
        trackingFragment.W = (in.swiggy.android.dash.tracking.n) this.E.get();
        trackingFragment.X = (io.reactivex.disposables.a) this.q.get();
    }
}
