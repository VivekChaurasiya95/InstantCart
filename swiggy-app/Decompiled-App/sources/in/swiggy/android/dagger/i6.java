package in.swiggy.android.dagger;

import in.swiggy.android.track.v4.fragment.TrackQuickActionHalfCardFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class i6 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackQuickActionHalfCardFragment f39767a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g6 f39768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f39769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f39770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f39771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a6 f39772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f39773h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f39774i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f39775j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f39776k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39777l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f39778m;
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
    public final dagger.internal.e y;

    public i6(w1 w1Var, g6 g6Var, TrackQuickActionHalfCardFragment trackQuickActionHalfCardFragment) {
        this.b = w1Var;
        this.f39768c = g6Var;
        this.f39767a = trackQuickActionHalfCardFragment;
        this.f39769d = dagger.internal.b.b(new a6(w1Var, g6Var, this, 2, 5));
        this.f39770e = dagger.internal.b.b(new a6(w1Var, g6Var, this, 1, 5));
        this.f39771f = dagger.internal.f.a(new a6(w1Var, g6Var, this, 3, 5));
        this.f39772g = new a6(w1Var, g6Var, this, 0, 5);
        this.f39773h = dagger.internal.b.b(new a6(w1Var, g6Var, this, 6, 5));
        this.f39774i = dagger.internal.b.b(new a6(w1Var, g6Var, this, 7, 5));
        this.f39775j = dagger.internal.f.a(new a6(w1Var, g6Var, this, 9, 5));
        this.f39776k = dagger.internal.b.b(new a6(w1Var, g6Var, this, 8, 5));
        this.f39777l = dagger.internal.b.b(new a6(w1Var, g6Var, this, 10, 5));
        this.f39778m = dagger.internal.b.b(new a6(w1Var, g6Var, this, 11, 5));
        this.n = dagger.internal.b.b(new a6(w1Var, g6Var, this, 12, 5));
        this.o = dagger.internal.b.b(new a6(w1Var, g6Var, this, 13, 5));
        this.p = dagger.internal.b.b(new a6(w1Var, g6Var, this, 14, 5));
        this.q = dagger.internal.b.b(new a6(w1Var, g6Var, this, 15, 5));
        this.r = dagger.internal.b.b(new a6(w1Var, g6Var, this, 16, 5));
        this.s = dagger.internal.b.b(new a6(w1Var, g6Var, this, 17, 5));
        this.t = dagger.internal.b.b(new a6(w1Var, g6Var, this, 18, 5));
        this.u = dagger.internal.b.b(new a6(w1Var, g6Var, this, 19, 5));
        this.v = dagger.internal.b.b(new a6(w1Var, g6Var, this, 20, 5));
        this.w = dagger.internal.b.b(new a6(w1Var, g6Var, this, 21, 5));
        this.x = dagger.internal.b.b(new a6(w1Var, g6Var, this, 5, 5));
        this.y = dagger.internal.b.b(new a6(w1Var, g6Var, this, 4, 5));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        TrackQuickActionHalfCardFragment trackQuickActionHalfCardFragment = (TrackQuickActionHalfCardFragment) obj;
        g6 g6Var = this.f39768c;
        trackQuickActionHalfCardFragment.x1 = (dagger.android.c) g6Var.r.get();
        trackQuickActionHalfCardFragment.A1 = this.f39772g;
        trackQuickActionHalfCardFragment.a2 = (in.swiggy.android.track.v4.navigation.b) this.f39769d.get();
        trackQuickActionHalfCardFragment.b2 = (in.swiggy.android.track.v4.service.d) g6Var.G.get();
        trackQuickActionHalfCardFragment.c2 = (in.swiggy.android.track.v4.repository.e) g6Var.B.get();
        trackQuickActionHalfCardFragment.d2 = (in.swiggy.android.track.v4.deeplink.impl.f) this.y.get();
    }
}
