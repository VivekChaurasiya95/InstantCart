package in.swiggy.android.dagger;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.feature.menu.IMenuListingAPI;
import in.swiggy.android.tejas.feature.menu.IMeuItemCollectionResultAPI;
import java.util.Optional;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class l4 implements dagger.android.b {
    public final dagger.internal.e A;
    public final dagger.internal.e B;
    public final dagger.internal.e C;
    public final dagger.internal.e D;
    public final dagger.internal.e E;
    public final dagger.internal.e F;
    public final dagger.internal.e G;
    public final dagger.internal.c H;
    public final dagger.internal.c I;
    public final dagger.internal.e J;
    public final f3 K;
    public final f3 L;
    public final f3 M;
    public final dagger.internal.c N;
    public final dagger.internal.e O;
    public final dagger.internal.e P;
    public final dagger.internal.e Q;
    public final dagger.internal.e R;
    public final dagger.internal.e S;
    public final dagger.internal.e T;
    public final dagger.internal.e U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuFragmentV4 f39883a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n4 f39884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f3 f39885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f3 f39886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f3 f39887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f3 f39888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f3 f39889h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f3 f39890i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f3 f39891j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f3 f39892k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f3 f39893l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f3 f39894m;
    public final f3 n;
    public final f3 o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;
    public final dagger.internal.e v;
    public final dagger.internal.e w;
    public final f3 x;
    public final f3 y;
    public final dagger.internal.e z;

    public l4(w1 w1Var, n4 n4Var, MenuFragmentV4 menuFragmentV4) {
        this.b = w1Var;
        this.f39884c = n4Var;
        this.f39883a = menuFragmentV4;
        int i2 = 15;
        this.f39885d = new f3(w1Var, n4Var, this, 1, i2);
        this.f39886e = new f3(w1Var, n4Var, this, 2, i2);
        this.f39887f = new f3(w1Var, n4Var, this, 3, i2);
        this.f39888g = new f3(w1Var, n4Var, this, 4, i2);
        this.f39889h = new f3(w1Var, n4Var, this, 5, i2);
        this.f39890i = new f3(w1Var, n4Var, this, 6, i2);
        this.f39891j = new f3(w1Var, n4Var, this, 7, i2);
        this.f39892k = new f3(w1Var, n4Var, this, 8, i2);
        this.f39893l = new f3(w1Var, n4Var, this, 9, i2);
        this.f39894m = new f3(w1Var, n4Var, this, 10, i2);
        this.n = new f3(w1Var, n4Var, this, 11, i2);
        this.o = new f3(w1Var, n4Var, this, 0, i2);
        this.p = n0.r(w1Var, n4Var, this, 14);
        this.q = n0.r(w1Var, n4Var, this, 15);
        this.r = n0.r(w1Var, n4Var, this, 13);
        this.s = n0.r(w1Var, n4Var, this, 17);
        this.t = n0.r(w1Var, n4Var, this, 16);
        this.u = dagger.internal.f.a(new f3(w1Var, n4Var, this, 19, i2));
        this.v = dagger.internal.f.a(new f3(w1Var, n4Var, this, 20, i2));
        this.w = dagger.internal.f.a(new f3(w1Var, n4Var, this, 21, i2));
        this.x = new f3(w1Var, n4Var, this, 18, i2);
        this.y = new f3(w1Var, n4Var, this, 22, i2);
        this.z = n0.r(w1Var, n4Var, this, 23);
        this.A = n0.r(w1Var, n4Var, this, 24);
        this.B = dagger.internal.f.a(new f3(w1Var, n4Var, this, 27, i2));
        this.C = n0.r(w1Var, n4Var, this, 26);
        this.D = n0.r(w1Var, n4Var, this, 25);
        this.E = n0.r(w1Var, n4Var, this, 28);
        this.F = n0.r(w1Var, n4Var, this, 30);
        this.G = n0.r(w1Var, n4Var, this, 29);
        int i3 = 19;
        this.H = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, i3));
        this.I = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, i3));
        this.J = n0.r(w1Var, n4Var, this, 31);
        int i4 = 15;
        this.K = new f3(w1Var, n4Var, this, 32, i4);
        this.L = new f3(w1Var, n4Var, this, 12, i4);
        this.M = new f3(w1Var, n4Var, this, 33, i4);
        this.N = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, n4Var.w, w1Var.U7, 2));
        this.O = n0.r(w1Var, n4Var, this, 34);
        this.P = n0.r(w1Var, n4Var, this, 35);
        this.Q = n0.r(w1Var, n4Var, this, 36);
        this.R = n0.r(w1Var, n4Var, this, 37);
        this.S = n0.r(w1Var, n4Var, this, 38);
        this.T = n0.r(w1Var, n4Var, this, 39);
        this.U = n0.r(w1Var, n4Var, this, 40);
    }

    public final in.swiggy.android.tejas.feature.menu.f a() {
        in.swiggy.android.tejas.commons.transformers.c cVar = (in.swiggy.android.tejas.commons.transformers.c) this.u.get();
        in.swiggy.android.tejas.commons.transformers.c cVar2 = (in.swiggy.android.tejas.commons.transformers.c) this.B.get();
        n4 n4Var = this.f39884c;
        IMenuListingAPI iMenuListingAPI = (IMenuListingAPI) n4Var.B.get();
        IMeuItemCollectionResultAPI iMeuItemCollectionResultAPI = (IMeuItemCollectionResultAPI) n4Var.D.get();
        w1 w1Var = this.b;
        return new in.swiggy.android.tejas.feature.menu.f(cVar, cVar2, iMenuListingAPI, iMeuItemCollectionResultAPI, in.swiggy.android.tejas.dinersone.feature.dineout.a.t((Retrofit) w1Var.G3.get()), (in.swiggy.android.tejas.api.c) this.v.get(), (in.swiggy.android.tejas.commons.transformers.c) this.w.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        MenuFragmentV4 menuFragmentV4 = (MenuFragmentV4) obj;
        menuFragmentV4.O = (dagger.android.c) this.o.get();
        menuFragmentV4.Q = this.L;
        w1 w1Var = this.b;
        menuFragmentV4.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        menuFragmentV4.Y = dagger.internal.b.a(w1Var.E2);
        menuFragmentV4.c0 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        menuFragmentV4.A0 = new in.swiggy.android.customisationsheets.cart.b();
        n4 n4Var = this.f39884c;
        menuFragmentV4.C0 = (ICartServiceProvider) n4Var.z.get();
        menuFragmentV4.e1 = (in.swiggy.android.widgetitem.dishfirst.kit.c) n4Var.H.get();
        menuFragmentV4.g1 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        menuFragmentV4.p1 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        menuFragmentV4.x1 = (in.swiggy.android.listingkit.interfaces.k) n4Var.w.get();
        menuFragmentV4.y1 = (in.swiggy.android.menupage.service.b) this.t.get();
        menuFragmentV4.A1 = (in.swiggy.android.searchresults.f) this.M.get();
        menuFragmentV4.C1 = dagger.internal.b.a(w1Var.f40459d);
        menuFragmentV4.T1 = dagger.internal.b.a(w1Var.K7);
        menuFragmentV4.U1 = (IFeatureFlags) w1Var.f40463h.get();
        menuFragmentV4.V1 = Optional.of(new in.swiggy.android.feature.menuv2.service.a((dagger.b) this.N.f27364a));
    }
}
