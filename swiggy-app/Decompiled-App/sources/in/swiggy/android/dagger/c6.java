package in.swiggy.android.dagger;

import in.swiggy.android.suggesterpage.activity.SuggesterActivity;

/* JADX INFO: loaded from: classes4.dex */
public final class c6 implements dagger.android.b {
    public final dagger.internal.e A;
    public final dagger.internal.e B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moengage.core.internal.repository.e f39413a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b6 f39414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b6 f39415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b6 f39416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b6 f39417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b6 f39418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b6 f39419h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b6 f39420i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b6 f39421j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b6 f39422k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b6 f39423l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b6 f39424m;
    public final b6 n;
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
    public final dagger.internal.e z;

    public c6(w1 w1Var, com.moengage.core.internal.repository.e eVar, SuggesterActivity suggesterActivity) {
        this.b = w1Var;
        this.f39413a = eVar;
        int i2 = 0;
        this.f39414c = new b6(w1Var, this, 1, i2);
        this.f39415d = new b6(w1Var, this, 2, i2);
        this.f39416e = new b6(w1Var, this, 3, i2);
        this.f39417f = new b6(w1Var, this, 4, i2);
        this.f39418g = new b6(w1Var, this, 5, i2);
        this.f39419h = new b6(w1Var, this, 6, i2);
        this.f39420i = new b6(w1Var, this, 7, i2);
        this.f39421j = new b6(w1Var, this, 8, i2);
        this.f39422k = new b6(w1Var, this, 9, i2);
        this.f39423l = new b6(w1Var, this, 10, i2);
        this.f39424m = new b6(w1Var, this, i2, i2);
        this.n = new b6(w1Var, this, 11, i2);
        this.o = dagger.internal.b.b(new b6(w1Var, this, 12, i2));
        this.p = dagger.internal.b.b(new b6(w1Var, this, 13, i2));
        this.q = dagger.internal.b.b(dagger.internal.c.a(suggesterActivity));
        this.r = dagger.internal.b.b(new b6(w1Var, this, 15, i2));
        this.s = dagger.internal.b.b(new b6(w1Var, this, 14, i2));
        this.t = dagger.internal.b.b(new b6(w1Var, this, 16, i2));
        this.u = dagger.internal.b.b(new b6(w1Var, this, 17, i2));
        this.v = dagger.internal.b.b(new b6(w1Var, this, 19, i2));
        this.w = dagger.internal.b.b(new b6(w1Var, this, 18, i2));
        this.x = dagger.internal.b.b(new b6(w1Var, this, 20, i2));
        this.y = dagger.internal.b.b(new b6(w1Var, this, 21, i2));
        this.z = dagger.internal.b.b(new b6(w1Var, this, 23, i2));
        this.A = dagger.internal.b.b(new b6(w1Var, this, 24, i2));
        this.B = dagger.internal.b.b(new b6(w1Var, this, 22, i2));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        SuggesterActivity suggesterActivity = (SuggesterActivity) obj;
        suggesterActivity.f27359i = (dagger.android.c) this.f39424m.get();
        suggesterActivity.f57505k = this.n;
        suggesterActivity.q = (in.swiggy.android.commonsui.ui.arch.navigation.a) this.o.get();
        w1 w1Var = this.b;
        suggesterActivity.r = dagger.internal.b.a(w1Var.f40463h);
        suggesterActivity.s = dagger.internal.b.a(w1Var.E2);
        suggesterActivity.t = dagger.internal.b.a(w1Var.t);
        suggesterActivity.v = (in.swiggy.android.commonsui.rv.b) this.p.get();
    }
}
