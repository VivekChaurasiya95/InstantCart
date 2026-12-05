package in.swiggy.android.dagger;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class u5 implements dagger.android.b {
    public final dagger.internal.e A;
    public final f3 A0;
    public final dagger.internal.c A1;
    public final dagger.internal.e A2;
    public final dagger.internal.c B;
    public final dagger.internal.e B2;
    public final dagger.internal.c C;
    public final dagger.internal.c C0;
    public final f3 C1;
    public final dagger.internal.e C2;
    public final dagger.internal.e D;
    public final dagger.internal.e D2;
    public final dagger.internal.c E;
    public final dagger.internal.e E2;
    public final dagger.internal.c F;
    public final dagger.internal.e F2;
    public final dagger.internal.c G;
    public final dagger.internal.e H;
    public final dagger.internal.c I;
    public final dagger.internal.c J;
    public final dagger.internal.c K;
    public final dagger.internal.c L;
    public final dagger.internal.c M;
    public final dagger.internal.c N;
    public final dagger.internal.e O;
    public final dagger.internal.c P;
    public final dagger.internal.c Q;
    public final dagger.internal.c R;
    public final dagger.internal.c S;
    public final dagger.internal.c T;
    public final f3 T1;
    public final f3 U;
    public final f3 U1;
    public final dagger.internal.c V;
    public final dagger.internal.e V1;
    public final dagger.internal.c W;
    public final dagger.internal.e W1;
    public final f3 X;
    public final f3 X1;
    public final f3 Y;
    public final f3 Y1;
    public final f3 Z;
    public final f3 Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchFragment f40379a;
    public final dagger.internal.e a2;
    public final w1 b;
    public final dagger.internal.e b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y0 f40380c;
    public final dagger.internal.e c0;
    public final f3 c1;
    public final dagger.internal.e c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f3 f40381d;
    public final f3 d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f3 f40382e;
    public final dagger.internal.e e1;
    public final f3 e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f3 f40383f;
    public final dagger.internal.c f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f3 f40384g;
    public final dagger.internal.e g1;
    public final dagger.internal.c g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f3 f40385h;
    public final dagger.internal.c h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40386i;
    public final dagger.internal.c i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f3 f40387j;
    public final dagger.internal.e j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.c f40388k = dagger.internal.c.a(dagger.internal.d.a());
    public final f3 k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f3 f40389l;
    public final dagger.internal.e l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f40390m;
    public final f3 m2;
    public final f3 n;
    public final dagger.internal.e n2;
    public final dagger.internal.e o;
    public final dagger.internal.e o2;
    public final dagger.internal.e p;
    public final dagger.internal.e p0;
    public final dagger.internal.e p1;
    public final dagger.internal.c p2;
    public final dagger.internal.e q;
    public final dagger.internal.c q2;
    public final dagger.internal.c r;
    public final dagger.internal.c r2;
    public final dagger.internal.c s;
    public final f3 s2;
    public final dagger.internal.c t;
    public final dagger.internal.e t2;
    public final dagger.internal.c u;
    public final f3 u2;
    public final dagger.internal.c v;
    public final dagger.internal.e v2;
    public final dagger.internal.c w;
    public final dagger.internal.e w2;
    public final dagger.internal.c x;
    public final f3 x1;
    public final dagger.internal.e x2;
    public final dagger.internal.c y;
    public final f3 y1;
    public final dagger.internal.e y2;
    public final dagger.internal.e z;
    public final dagger.internal.e z2;

    public u5(w1 w1Var, y0 y0Var, SearchFragment searchFragment) {
        this.b = w1Var;
        this.f40380c = y0Var;
        this.f40379a = searchFragment;
        int i2 = 27;
        this.f40381d = new f3(w1Var, y0Var, this, 1, i2);
        this.f40382e = new f3(w1Var, y0Var, this, 2, i2);
        this.f40383f = new f3(w1Var, y0Var, this, 3, i2);
        this.f40384g = new f3(w1Var, y0Var, this, 4, i2);
        this.f40385h = new f3(w1Var, y0Var, this, 0, i2);
        this.f40386i = n0.d(w1Var, y0Var, this, 6);
        this.f40387j = new f3(w1Var, y0Var, this, 8, i2);
        this.f40389l = new f3(w1Var, y0Var, this, 7, i2);
        this.f40390m = n0.d(w1Var, y0Var, this, 9);
        this.n = new f3(w1Var, y0Var, this, 10, i2);
        this.o = n0.d(w1Var, y0Var, this, 11);
        this.p = n0.d(w1Var, y0Var, this, 12);
        this.q = n0.d(w1Var, y0Var, this, 13);
        this.r = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.s = l0.q(w1Var.r, w1Var.N);
        this.t = in.swiggy.android.compose.screen.host.o6.z(w1Var.N, w1Var.r, w1Var.t);
        this.u = k0.l(w1Var.r, w1Var.N);
        this.v = k0.m(w1Var.r, w1Var.N, w1Var.t);
        this.w = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.x = m0.g(w1Var.N, w1Var.r, w1Var.u5);
        this.y = l0.z(w1Var.N, w1Var.r);
        this.z = n0.d(w1Var, y0Var, this, 14);
        this.A = n0.d(w1Var, y0Var, this, 15);
        dagger.internal.c cVarV = k0.v(w1Var.N, w1Var.r);
        this.B = cVarV;
        dagger.internal.c cVar = this.r;
        dagger.internal.c cVar2 = this.s;
        dagger.internal.c cVar3 = this.t;
        dagger.internal.c cVar4 = this.u;
        dagger.internal.c cVar5 = this.v;
        dagger.internal.c cVar6 = this.w;
        dagger.internal.c cVar7 = this.x;
        dagger.internal.c cVar8 = this.y;
        v1 v1Var = w1Var.r;
        dagger.internal.e eVar = w1Var.f40459d;
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var2 = w1Var.K7;
        v1 v1Var3 = w1Var.L7;
        dagger.internal.e eVar2 = w1Var.g3;
        dagger.internal.e eVar3 = w1Var.s3;
        dagger.internal.e eVar4 = w1Var.f40463h;
        this.C = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, v1Var, eVar, aVar, v1Var2, v1Var3, eVar2, eVar3, eVar4, this.z, this.A, y0Var.u, cVarV, w1Var.G7, eVar4, w1Var.f40467l));
        this.D = n0.d(w1Var, y0Var, this, 16);
        f3 f3Var = new f3(w1Var, y0Var, this, 17, 27);
        dagger.internal.a aVar2 = w1Var.N;
        dagger.internal.e eVar5 = w1Var.f40459d;
        dagger.internal.e eVar6 = w1Var.f40466k;
        dagger.internal.e eVar7 = w1Var.Q2;
        v1 v1Var4 = w1Var.r;
        dagger.internal.a aVar3 = w1Var.Z;
        dagger.internal.e eVar8 = w1Var.Jb;
        this.E = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(aVar2, eVar5, eVar6, eVar7, f3Var, v1Var4, eVar6, aVar3, eVar8, eVar8, w1Var.Kb, w1Var.Y, w1Var.f40463h, w1Var.s, 3));
        this.F = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.N, w1Var.r, w1Var.u5, w1Var.Jb, w1Var.Kb, 15));
        this.G = dagger.internal.c.a(dagger.internal.d.a());
        dagger.internal.e eVarD = n0.d(w1Var, y0Var, this, 18);
        this.H = eVarD;
        this.I = dagger.internal.c.a(new in.swiggy.android.feature.landing.viewmodel.l0(w1Var.r, w1Var.p0, y0Var.f40593k, w1Var.N, w1Var.f40467l, y0Var.f40589g, w1Var.t, w1Var.f40466k, w1Var.f40459d, w1Var.H5, w1Var.J6, w1Var.u9, w1Var.s, w1Var.G5, eVarD, w1Var.f40463h, y0Var.n, w1Var.o, w1Var.L7, w1Var.K7, w1Var.v9, 0));
        this.J = dagger.internal.c.a(dagger.internal.d.a());
        this.K = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.r, w1Var.U8, w1Var.N, y0Var.f40589g, w1Var.t, w1Var.f40466k, w1Var.f40459d, this.H, w1Var.f40467l, 2));
        this.L = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.N, w1Var.r, w1Var.f40459d, w1Var.f40466k, 26));
        int i3 = 7;
        this.M = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.f40459d, w1Var.f40466k, w1Var.K7, w1Var.L7, w1Var.Y, w1Var.t, i3));
        this.N = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.f40459d, w1Var.f40466k, w1Var.K7, w1Var.L7, w1Var.Y, w1Var.t, i3));
        dagger.internal.e eVarD2 = n0.d(w1Var, y0Var, this, 19);
        this.O = eVarD2;
        this.P = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.Q, w1Var.f40459d, w1Var.f40466k, w1Var.N, w1Var.r, w1Var.t, this.L, this.M, this.N, eVarD2, w1Var.f40467l, w1Var.f40463h, 4));
        this.Q = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.N, w1Var.f40463h, 18));
        this.R = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.f40459d, w1Var.f40466k, 16));
        this.S = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, w1Var.r, w1Var.f40459d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.g3, w1Var.s3, w1Var.f40463h, this.z, this.A, 1));
        this.T = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.r, 19));
        this.U = new f3(w1Var, y0Var, this, 20, 27);
        this.V = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.f40466k, w1Var.f40459d, this.O, w1Var.Jb, 13));
        this.W = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.Jb, this.O, 6));
        int i4 = 27;
        this.X = new f3(w1Var, y0Var, this, 21, i4);
        this.Y = new f3(w1Var, y0Var, this, 23, i4);
        this.Z = new f3(w1Var, y0Var, this, 22, i4);
        this.c0 = dagger.internal.f.a(new f3(w1Var, y0Var, this, 25, i4));
        dagger.internal.e eVarD3 = n0.d(w1Var, y0Var, this, 26);
        this.p0 = eVarD3;
        f3 f3Var2 = new f3(w1Var, y0Var, this, 24, i4);
        f3 f3Var3 = new f3(w1Var, y0Var, this, 27, i4);
        this.A0 = f3Var3;
        this.C0 = dagger.internal.c.a(new in.swiggy.android.feature.search.f0(this.C, w1Var.t, w1Var.r, w1Var.f40459d, w1Var.N, w1Var.Q, w1Var.o, w1Var.G5, this.D, this.E, this.F, this.G, this.I, this.J, this.K, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, w1Var.f40466k, this.p, w1Var.pb, w1Var.Z, this.q, this.W, w1Var.f40465j, w1Var.Jb, w1Var.f40463h, w1Var.Y, w1Var.s, w1Var.H7, this.X, this.Z, f3Var2, w1Var.g3, f3Var3, eVarD3, w1Var.s3, y0Var.f40595m));
        int i5 = 27;
        this.c1 = new f3(w1Var, y0Var, this, 28, i5);
        this.e1 = n0.d(w1Var, y0Var, this, 29);
        this.g1 = n0.d(w1Var, y0Var, this, 31);
        this.p1 = n0.d(w1Var, y0Var, this, 30);
        this.x1 = new f3(w1Var, y0Var, this, 32, i5);
        this.y1 = new f3(w1Var, y0Var, this, 33, i5);
        this.A1 = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.Aa, 16));
        this.C1 = new f3(w1Var, y0Var, this, 35, i5);
        this.T1 = new f3(w1Var, y0Var, this, 36, i5);
        this.U1 = new f3(w1Var, y0Var, this, 34, i5);
        this.V1 = dagger.internal.f.a(new f3(w1Var, y0Var, this, 39, i5));
        this.W1 = dagger.internal.f.a(new f3(w1Var, y0Var, this, 40, i5));
        this.X1 = new f3(w1Var, y0Var, this, 38, i5);
        this.Y1 = new f3(w1Var, y0Var, this, 41, i5);
        this.Z1 = new f3(w1Var, y0Var, this, 42, i5);
        this.a2 = dagger.internal.f.a(new f3(w1Var, y0Var, this, 44, i5));
        this.b2 = dagger.internal.f.a(new f3(w1Var, y0Var, this, 45, i5));
        this.c2 = dagger.internal.f.a(new f3(w1Var, y0Var, this, 43, i5));
        this.d2 = new f3(w1Var, y0Var, this, 37, i5);
        this.e2 = new f3(w1Var, y0Var, this, 5, i5);
        this.f2 = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.N, 18));
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.r, w1Var.u5, w1Var.t, w1Var.Jb, w1Var.Kb, 16));
        this.g2 = dagger.internal.c.a(new in.swiggy.android.feature.collection.o0(w1Var.N, cVarA, w1Var.Jb, w1Var.Kb, w1Var.r));
        this.h2 = dagger.internal.c.a(new in.swiggy.android.feature.dbbpopup.view.viewmodel.g(this.f40385h, w1Var.p5, w1Var.N, w1Var.r, 1));
        f3 f3Var4 = new f3(w1Var, y0Var, this, 46, 27);
        dagger.internal.e eVar9 = w1Var.f40465j;
        dagger.internal.e eVar10 = w1Var.f40463h;
        this.i2 = dagger.internal.c.a(new in.swiggy.android.fragmentservices.impl.m(eVar9, eVar10, w1Var.f40467l, w1Var.u5, w1Var.t, w1Var.r, w1Var.Z, w1Var.f40458c, w1Var.N, w1Var.f40459d, w1Var.T1, w1Var.N7, this.f2, w1Var.f40466k, this.g2, w1Var.j3, w1Var.Kb, eVar10, f3Var4));
        int i6 = 27;
        this.j2 = dagger.internal.f.a(new f3(w1Var, y0Var, this, 48, i6));
        this.k2 = new f3(w1Var, y0Var, this, 47, i6);
        this.l2 = n0.d(w1Var, y0Var, this, 51);
        this.m2 = new f3(w1Var, y0Var, this, 52, i6);
        this.n2 = n0.d(w1Var, y0Var, this, 53);
        this.o2 = n0.d(w1Var, y0Var, this, 54);
        this.p2 = dagger.internal.c.a(new in.swiggy.android.feature.themedrop.b(this.f40385h, w1Var.s5, w1Var.t, w1Var.j3, w1Var.N, 0));
        this.q2 = dagger.internal.c.a(new in.swiggy.android.feature.themedrop.b(this.f40385h, w1Var.z5, w1Var.r, w1Var.f40467l, w1Var.f40461f, 1));
        this.r2 = dagger.internal.c.a(new in.swiggy.android.fragments.d(this.f40385h, w1Var.M7, w1Var.J6, 0));
        int i7 = 27;
        this.s2 = new f3(w1Var, y0Var, this, 55, i7);
        this.t2 = n0.d(w1Var, y0Var, this, 50);
        this.u2 = new f3(w1Var, y0Var, this, 49, i7);
        this.v2 = n0.d(w1Var, y0Var, this, 56);
        this.w2 = n0.d(w1Var, y0Var, this, 57);
        this.x2 = n0.d(w1Var, y0Var, this, 58);
        this.y2 = n0.d(w1Var, y0Var, this, 59);
        this.z2 = n0.d(w1Var, y0Var, this, 60);
        this.A2 = n0.d(w1Var, y0Var, this, 61);
        this.B2 = n0.d(w1Var, y0Var, this, 62);
        this.C2 = n0.d(w1Var, y0Var, this, 63);
        this.D2 = n0.d(w1Var, y0Var, this, 64);
        this.E2 = n0.d(w1Var, y0Var, this, 65);
        this.F2 = n0.d(w1Var, y0Var, this, 66);
    }

    public final in.swiggy.android.instamart.transformers.a a() {
        return new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final in.swiggy.android.instamart.transformers.b b() {
        return new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) this.V1.get(), (in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        SearchFragment searchFragment = (SearchFragment) obj;
        searchFragment.O = (dagger.android.c) this.f40385h.get();
        searchFragment.Q = this.e2;
        w1 w1Var = this.b;
        searchFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        searchFragment.Y = dagger.internal.b.a(w1Var.E2);
        searchFragment.c0 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        searchFragment.A0 = new in.swiggy.android.customisationsheets.cart.b();
        y0 y0Var = this.f40380c;
        searchFragment.C0 = (ICartServiceProvider) y0Var.f40593k.get();
        searchFragment.p1 = dagger.internal.b.a(w1Var.f40459d);
        searchFragment.x1 = dagger.internal.b.a(w1Var.x9);
        searchFragment.y1 = dagger.internal.b.a(w1Var.f40466k);
        searchFragment.A1 = dagger.internal.b.a(w1Var.G5);
        searchFragment.C1 = dagger.internal.b.a(w1Var.t);
        searchFragment.T1 = dagger.internal.b.a(w1Var.s);
        searchFragment.U1 = dagger.internal.b.a(w1Var.r);
        Optional.of(new in.swiggy.android.commonapp.navigator.e(0));
        in.swiggy.android.restaurantlistingpage.navigator.a aVar = new in.swiggy.android.restaurantlistingpage.navigator.a();
        aVar.f62864a = dagger.internal.b.a(y0Var.f40590h);
        searchFragment.V1 = Optional.of(aVar);
        searchFragment.W1 = Optional.of(new in.swiggy.android.commonapp.navigator.g());
        searchFragment.X1 = dagger.internal.b.a(this.i2);
        searchFragment.Y1 = dagger.internal.b.a(w1Var.Lb);
        searchFragment.Z1 = dagger.internal.b.a(this.k2);
        searchFragment.b2 = dagger.internal.b.a(w1Var.j3);
        searchFragment.c2 = dagger.internal.b.a(w1Var.X9);
        searchFragment.d2 = dagger.internal.b.a(w1Var.E3);
        searchFragment.e2 = dagger.internal.b.a(w1Var.Z);
        searchFragment.f2 = dagger.internal.b.a(this.u2);
        searchFragment.g2 = dagger.internal.b.a(this.v2);
        searchFragment.h2 = dagger.internal.b.a(y0Var.f40588f);
        searchFragment.i2 = dagger.internal.b.a(w1Var.f40465j);
        searchFragment.j2 = dagger.internal.b.a(w1Var.Fa);
        searchFragment.k2 = dagger.internal.b.a(w1Var.N);
        searchFragment.l2 = dagger.internal.b.a(w1Var.o);
        searchFragment.m2 = (in.swiggy.android.apputils.c0) w1Var.s3.get();
        searchFragment.n2 = (IFeatureFlags) w1Var.f40463h.get();
        searchFragment.w2 = (in.swiggy.android.commonapp_kit.feature.header.location.a) this.n2.get();
    }
}
