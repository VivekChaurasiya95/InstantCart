package in.swiggy.android.dagger;

import dagger.android.support.DaggerFragment;
import in.swiggy.android.dash.timeline.TimeLineFragment;
import in.swiggy.android.track.v4.fragment.TrackActionsFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class f6 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39601a = 1;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f39602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f39603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f39604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f39605f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f39606g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f39607h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f39608i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f39609j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f39610k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39611l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f39612m;
    public final dagger.internal.e n;
    public final DaggerFragment o;
    public final dagger.android.b p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;
    public final dagger.internal.e v;
    public final dagger.internal.e w;
    public final dagger.internal.e x;
    public final dagger.internal.e y;

    public f6(w1 w1Var, y1 y1Var, TimeLineFragment timeLineFragment) {
        this.b = w1Var;
        this.p = y1Var;
        this.o = timeLineFragment;
        this.f39602c = dagger.internal.b.b(new a6(w1Var, y1Var, this, 2, 2));
        this.f39603d = dagger.internal.b.b(new a6(w1Var, y1Var, this, 1, 2));
        this.f39604e = dagger.internal.b.b(new a6(w1Var, y1Var, this, 3, 2));
        this.f39605f = dagger.internal.b.b(new a6(w1Var, y1Var, this, 5, 2));
        this.f39606g = dagger.internal.b.b(new a6(w1Var, y1Var, this, 4, 2));
        this.f39607h = dagger.internal.b.b(new a6(w1Var, y1Var, this, 6, 2));
        this.f39608i = dagger.internal.b.b(new a6(w1Var, y1Var, this, 7, 2));
        this.f39609j = dagger.internal.b.b(new a6(w1Var, y1Var, this, 8, 2));
        this.f39610k = dagger.internal.b.b(new a6(w1Var, y1Var, this, 9, 2));
        dagger.internal.e eVarB = dagger.internal.b.b(new a6(w1Var, y1Var, this, 10, 2));
        this.f39611l = eVarB;
        this.q = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.r, w1Var.f40459d, w1Var.t, this.f39610k, w1Var.u5, eVarB, this.f39603d, w1Var.f40467l, 0));
        this.f39612m = dagger.internal.b.b(new a6(w1Var, y1Var, this, 12, 2));
        a6 a6Var = new a6(w1Var, y1Var, this, 11, 2);
        this.y = a6Var;
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(this.f39603d, w1Var.o, a6Var, w1Var.N, w1Var.r, w1Var.f40459d, w1Var.t, 0));
        this.r = cVarA;
        this.s = dagger.internal.c.a(new in.swiggy.android.accounts.servicelines.t(w1Var.r, w1Var.f40459d, w1Var.t, this.f39610k, w1Var.u5, this.f39603d, cVarA));
        this.t = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.r, w1Var.f40459d, w1Var.t, this.f39610k, w1Var.u5, this.f39603d, (dagger.internal.c) this.r, 1));
        this.u = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.f40459d, w1Var.t, this.f39610k, w1Var.u5, this.f39603d, 2));
        this.v = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.f40459d, w1Var.t, this.f39610k, w1Var.u5, this.f39603d, 1));
        this.w = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.r, w1Var.f40459d, w1Var.t, this.f39610k, w1Var.u5, 0));
        this.x = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.r, w1Var.f40459d, w1Var.t, this.f39610k, w1Var.u5, this.f39611l, this.f39603d, w1Var.f40467l, w1Var.o, w1Var.N, (a6) this.y, dagger.internal.b.b(new a6(w1Var, y1Var, this, 13, 2)), 0));
        this.n = dagger.internal.b.b(new a6(w1Var, y1Var, this, 0, 2));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f39601a;
        dagger.android.b bVar = this.p;
        switch (i2) {
            case 0:
                TimeLineFragment timeLineFragment = (TimeLineFragment) obj;
                timeLineFragment.N = (dagger.android.c) ((y1) bVar).p.get();
                timeLineFragment.P = (in.swiggy.android.dash.timeline.j) this.n.get();
                timeLineFragment.T = (io.reactivex.disposables.a) this.f39608i.get();
                break;
            default:
                TrackActionsFragment trackActionsFragment = (TrackActionsFragment) obj;
                g6 g6Var = (g6) bVar;
                trackActionsFragment.N = (dagger.android.c) g6Var.r.get();
                trackActionsFragment.O = (a6) this.q;
                trackActionsFragment.P = (in.swiggy.android.track.v4.deeplink.impl.f) this.y.get();
                trackActionsFragment.Q = (in.swiggy.android.commons.utils.a) this.b.f40467l.get();
                trackActionsFragment.R = (in.swiggy.android.navigation.a) g6Var.A.get();
                trackActionsFragment.S = (in.swiggy.android.track.v4.service.d) g6Var.G.get();
                break;
        }
    }

    public f6(w1 w1Var, g6 g6Var, TrackActionsFragment trackActionsFragment) {
        this.b = w1Var;
        this.p = g6Var;
        this.o = trackActionsFragment;
        this.f39602c = dagger.internal.b.b(new a6(w1Var, g6Var, this, 1, 3));
        this.f39603d = dagger.internal.f.a(new a6(w1Var, g6Var, this, 2, 3));
        this.q = new a6(w1Var, g6Var, this, 0, 3);
        this.f39604e = dagger.internal.b.b(new a6(w1Var, g6Var, this, 5, 3));
        this.f39605f = dagger.internal.b.b(new a6(w1Var, g6Var, this, 6, 3));
        this.f39606g = dagger.internal.f.a(new a6(w1Var, g6Var, this, 8, 3));
        this.f39607h = dagger.internal.b.b(new a6(w1Var, g6Var, this, 7, 3));
        this.f39608i = dagger.internal.b.b(new a6(w1Var, g6Var, this, 9, 3));
        this.f39609j = dagger.internal.b.b(new a6(w1Var, g6Var, this, 10, 3));
        this.f39610k = dagger.internal.b.b(new a6(w1Var, g6Var, this, 11, 3));
        this.f39611l = dagger.internal.b.b(new a6(w1Var, g6Var, this, 12, 3));
        this.f39612m = dagger.internal.b.b(new a6(w1Var, g6Var, this, 13, 3));
        this.n = dagger.internal.b.b(new a6(w1Var, g6Var, this, 14, 3));
        this.r = dagger.internal.b.b(new a6(w1Var, g6Var, this, 15, 3));
        this.s = dagger.internal.b.b(new a6(w1Var, g6Var, this, 16, 3));
        this.t = dagger.internal.b.b(new a6(w1Var, g6Var, this, 17, 3));
        this.u = dagger.internal.b.b(new a6(w1Var, g6Var, this, 18, 3));
        this.v = dagger.internal.b.b(new a6(w1Var, g6Var, this, 19, 3));
        this.w = dagger.internal.b.b(new a6(w1Var, g6Var, this, 20, 3));
        this.x = dagger.internal.b.b(new a6(w1Var, g6Var, this, 4, 3));
        this.y = dagger.internal.b.b(new a6(w1Var, g6Var, this, 3, 3));
    }
}
