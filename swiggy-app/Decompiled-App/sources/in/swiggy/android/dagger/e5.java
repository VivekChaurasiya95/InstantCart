package in.swiggy.android.dagger;

import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.restaurantlistingpage.RestaurantListingFragment;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class e5 implements dagger.android.b {
    public final f3 A;
    public final f3 B;
    public final dagger.internal.e C;
    public final dagger.internal.c D;
    public final f3 E;
    public final dagger.internal.e F;
    public final dagger.internal.c G;
    public final dagger.internal.e H;
    public final dagger.internal.e I;
    public final dagger.internal.e J;
    public final dagger.internal.e K;
    public final f3 L;
    public final f3 M;
    public final f3 N;
    public final dagger.internal.c O;
    public final dagger.internal.c P;
    public final f3 Q;
    public final f3 R;
    public final f3 S;
    public final f3 T;
    public final dagger.internal.c U;
    public final dagger.internal.e V;
    public final dagger.internal.e W;
    public final dagger.internal.e X;
    public final f3 Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantListingFragment f39549a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y0 f39550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f39551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f39552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f39553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f39554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.c f39555h = dagger.internal.c.a(dagger.internal.d.a());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.c f39556i = dagger.internal.c.a(dagger.internal.d.a());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.c f39557j = dagger.internal.c.a(dagger.internal.d.a());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f39558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.c f39559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.c f39560m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.c p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.c s;
    public final dagger.internal.c t;
    public final f3 u;
    public final f3 v;
    public final f3 w;
    public final f3 x;
    public final f3 y;
    public final f3 z;

    public e5(w1 w1Var, y0 y0Var, RestaurantListingFragment restaurantListingFragment) {
        this.b = w1Var;
        this.f39550c = y0Var;
        this.f39549a = restaurantListingFragment;
        this.f39551d = dagger.internal.b.b(new f3(w1Var, y0Var, this, 2, 25));
        this.f39552e = dagger.internal.b.b(new f3(w1Var, y0Var, this, 1, 25));
        this.f39553f = dagger.internal.b.b(new f3(w1Var, y0Var, this, 5, 25));
        this.f39554g = dagger.internal.b.b(new f3(w1Var, y0Var, this, 6, 25));
        dagger.internal.e eVarB = dagger.internal.b.b(new f3(w1Var, y0Var, this, 7, 25));
        this.f39558k = eVarB;
        this.f39559l = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, w1Var.N, w1Var.r, y0Var.f40589g, w1Var.f40463h, eVarB, 17));
        this.f39560m = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.t, w1Var.f40463h, w1Var.r, w1Var.H5, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.s, w1Var.f40467l, w1Var.o, 0));
        this.n = dagger.internal.b.b(new f3(w1Var, y0Var, this, 8, 25));
        dagger.internal.e eVarB2 = dagger.internal.b.b(new f3(w1Var, y0Var, this, 9, 25));
        this.o = eVarB2;
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.c cVar = this.f39560m;
        dagger.internal.e eVar2 = this.n;
        dagger.internal.e eVar3 = y0Var.f40589g;
        v1 v1Var = w1Var.r;
        this.p = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar, aVar, cVar, eVar2, eVar3, v1Var, y0Var.f40593k, w1Var.f40466k, w1Var.f40459d, w1Var.f40463h, w1Var.H5, v1Var, w1Var.L7, w1Var.K7, w1Var.s, w1Var.f40467l, this.f39558k, eVarB2, 0));
        this.q = dagger.internal.b.b(new f3(w1Var, y0Var, this, 10, 25));
        dagger.internal.e eVarB3 = dagger.internal.b.b(new f3(w1Var, y0Var, this, 11, 25));
        this.r = eVarB3;
        this.s = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.r, w1Var.t, eVarB3, w1Var.f40459d, w1Var.N, w1Var.f40467l, w1Var.s, w1Var.f40463h, w1Var.o, 0));
        this.t = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.r, w1Var.t, w1Var.p0, w1Var.N, y0Var.f40594l, 8));
        this.u = new f3(w1Var, y0Var, this, 12, 25);
        this.v = new f3(w1Var, y0Var, this, 13, 25);
        this.w = new f3(w1Var, y0Var, this, 15, 25);
        this.x = new f3(w1Var, y0Var, this, 16, 25);
        this.y = new f3(w1Var, y0Var, this, 17, 25);
        this.z = new f3(w1Var, y0Var, this, 18, 25);
        this.A = new f3(w1Var, y0Var, this, 19, 25);
        this.B = new f3(w1Var, y0Var, this, 14, 25);
        dagger.internal.e eVarB4 = dagger.internal.b.b(new f3(w1Var, y0Var, this, 20, 25));
        this.C = eVarB4;
        this.D = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(y0Var.f40589g, y0Var.f40594l, this.u, this.v, w1Var.I5, w1Var.f40463h, w1Var.K7, w1Var.L7, w1Var.f40467l, w1Var.s, this.B, w1Var.s3, this.f39558k, eVarB4, this.o, 0));
        this.E = new f3(w1Var, y0Var, this, 21, 25);
        this.F = dagger.internal.b.b(new f3(w1Var, y0Var, this, 22, 25));
        this.G = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.r, w1Var.t, w1Var.f40459d, w1Var.H5, w1Var.N, w1Var.u5, w1Var.o, w1Var.f40466k, this.r, this.E, this.F, this.f39558k, dagger.internal.b.b(new f3(w1Var, y0Var, this, 23, 25)), 0));
        this.H = dagger.internal.b.b(new f3(w1Var, y0Var, this, 24, 25));
        this.I = dagger.internal.b.b(new f3(w1Var, y0Var, this, 4, 25));
        this.J = dagger.internal.b.b(new f3(w1Var, y0Var, this, 25, 25));
        this.K = dagger.internal.b.b(new f3(w1Var, y0Var, this, 26, 25));
        this.L = new f3(w1Var, y0Var, this, 27, 25);
        this.M = new f3(w1Var, y0Var, this, 28, 25);
        this.N = new f3(w1Var, y0Var, this, 3, 25);
        this.O = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(w1Var.N, w1Var.r, w1Var.t, y0Var.f40593k, w1Var.K7, w1Var.L7, w1Var.f40466k, w1Var.f40463h, w1Var.Z, this.n, y0Var.f40589g, w1Var.f40459d, this.f39558k, this.o, 2));
        this.P = dagger.internal.c.a(new in.swiggy.android.feature.landing.viewmodel.l0(w1Var.r, w1Var.p0, y0Var.f40593k, w1Var.N, w1Var.f40467l, y0Var.f40589g, w1Var.t, w1Var.f40466k, w1Var.f40459d, w1Var.H5, w1Var.J6, w1Var.u9, w1Var.s, w1Var.G5, this.n, w1Var.f40463h, y0Var.n, w1Var.o, w1Var.L7, w1Var.K7, w1Var.v9, 0));
        this.Q = new f3(w1Var, y0Var, this, 30, 25);
        this.R = new f3(w1Var, y0Var, this, 31, 25);
        this.S = new f3(w1Var, y0Var, this, 29, 25);
        this.T = new f3(w1Var, y0Var, this, 0, 25);
        this.U = dagger.internal.c.a(dagger.internal.d.a());
        this.V = dagger.internal.f.a(new f3(w1Var, y0Var, this, 33, 25));
        this.W = dagger.internal.f.a(new f3(w1Var, y0Var, this, 34, 25));
        this.X = dagger.internal.f.a(new f3(w1Var, y0Var, this, 35, 25));
        this.Y = new f3(w1Var, y0Var, this, 32, 25);
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        RestaurantListingFragment restaurantListingFragment = (RestaurantListingFragment) obj;
        y0 y0Var = this.f39550c;
        restaurantListingFragment.O = (dagger.android.c) ((q4) y0Var.Y).get();
        restaurantListingFragment.Q = this.T;
        w1 w1Var = this.b;
        restaurantListingFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        restaurantListingFragment.Y = dagger.internal.b.a(w1Var.E2);
        restaurantListingFragment.c0 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        restaurantListingFragment.A0 = new in.swiggy.android.customisationsheets.cart.b();
        restaurantListingFragment.C0 = (ICartServiceProvider) y0Var.f40593k.get();
        restaurantListingFragment.e1 = (dagger.b) this.U.f27364a;
        restaurantListingFragment.g1 = (in.swiggy.android.tejas.feature.relevance.b) this.Y.get();
        restaurantListingFragment.p1 = Optional.of(new in.swiggy.android.commonapp.navigator.g());
    }
}
