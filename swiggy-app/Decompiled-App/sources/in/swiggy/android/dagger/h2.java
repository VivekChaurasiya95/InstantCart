package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import com.google.common.collect.ImmutableMap;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuSearchFragment;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridSkuCollectionsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class h2 implements dagger.android.b {
    public final dagger.internal.c A;
    public final dagger.internal.c A0;
    public final dagger.internal.c A1;
    public final dagger.internal.c A2;
    public dagger.internal.c A3;
    public final dagger.internal.c B;
    public final dagger.internal.c B2;
    public dagger.internal.a B3;
    public final o0 C;
    public final o0 C0;
    public final dagger.internal.c C1;
    public final dagger.internal.c C2;
    public dagger.internal.c C3;
    public final o0 D;
    public final dagger.internal.c D2;
    public dagger.internal.c D3;
    public final o0 E;
    public final dagger.internal.c E2;
    public final o0 F;
    public final dagger.internal.e F2;
    public final o0 G;
    public final dagger.internal.c G2;
    public final o0 H;
    public final dagger.internal.c H2;
    public final o0 I;
    public final dagger.internal.c I2;
    public final o0 J;
    public final dagger.internal.c J2;
    public final dagger.internal.e K;
    public final dagger.internal.c K2;
    public final dagger.internal.c L;
    public final dagger.internal.c L2;
    public final o0 M;
    public final o0 M2;
    public final dagger.internal.e N;
    public final o0 N2;
    public final dagger.internal.c O;
    public final dagger.internal.c O2;
    public final dagger.internal.e P;
    public final dagger.internal.c P2;
    public final dagger.internal.e Q;
    public final dagger.internal.c Q2;
    public final dagger.internal.e R;
    public final dagger.internal.c R2;
    public final o0 S;
    public final dagger.internal.c S2;
    public final o0 T;
    public final dagger.internal.c T1;
    public final dagger.internal.c T2;
    public final dagger.internal.c U;
    public final dagger.internal.c U1;
    public final dagger.internal.c U2;
    public final dagger.internal.e V;
    public final dagger.internal.c V1;
    public final o0 V2;
    public final dagger.internal.c W;
    public final dagger.internal.c W1;
    public final dagger.internal.c W2;
    public final dagger.internal.c X;
    public final dagger.internal.c X1;
    public final dagger.internal.c X2;
    public final dagger.internal.c Y;
    public final dagger.internal.c Y1;
    public final dagger.internal.c Y2;
    public final dagger.internal.e Z;
    public final dagger.internal.c Z1;
    public final o0 Z2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f39696a;
    public final dagger.internal.c a2;
    public final dagger.internal.e a3;
    public final e2 b;
    public final dagger.internal.c b2;
    public final dagger.internal.c b3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h2 f39697c = this;
    public final dagger.internal.e c0;
    public final dagger.internal.c c1;
    public final o0 c2;
    public final dagger.internal.c c3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f39698d;
    public final dagger.internal.c d2;
    public final dagger.internal.c d3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f39699e;
    public final dagger.internal.c e1;
    public final dagger.internal.c e2;
    public final dagger.internal.c e3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o0 f39700f;
    public final dagger.internal.e f2;
    public final dagger.internal.c f3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f39701g;
    public final dagger.internal.c g1;
    public final dagger.internal.e g2;
    public final dagger.internal.e g3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f39702h;
    public final dagger.internal.c h2;
    public final dagger.internal.e h3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.c f39703i;
    public final dagger.internal.c i2;
    public final dagger.internal.e i3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.c f39704j;
    public final dagger.internal.c j2;
    public final dagger.internal.c j3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f39705k;
    public final o0 k2;
    public final dagger.internal.c k3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39706l;
    public final dagger.internal.c l2;
    public final dagger.internal.c l3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f39707m;
    public final dagger.internal.c m2;
    public final dagger.internal.c m3;
    public final dagger.internal.e n;
    public final dagger.internal.c n2;
    public final dagger.internal.c n3;
    public final dagger.internal.e o;
    public final dagger.internal.c o2;
    public final dagger.internal.c o3;
    public final dagger.internal.e p;
    public final dagger.internal.c p0;
    public final dagger.internal.c p1;
    public final dagger.internal.c p2;
    public final dagger.internal.c p3;
    public final dagger.internal.c q;
    public final dagger.internal.c q2;
    public final dagger.internal.c q3;
    public final dagger.internal.c r;
    public final o0 r2;
    public dagger.internal.c r3;
    public final dagger.internal.c s;
    public final dagger.internal.c s2;
    public o0 s3;
    public final dagger.internal.e t;
    public final dagger.internal.c t2;
    public dagger.internal.e t3;
    public final dagger.internal.c u;
    public final o0 u2;
    public dagger.internal.e u3;
    public final dagger.internal.c v;
    public final dagger.internal.c v2;
    public dagger.internal.c v3;
    public final dagger.internal.e w;
    public final dagger.internal.c w2;
    public dagger.internal.e w3;
    public final dagger.internal.c x;
    public final dagger.internal.c x1;
    public final dagger.internal.c x2;
    public dagger.internal.e x3;
    public final dagger.internal.e y;
    public final dagger.internal.c y1;
    public final o0 y2;
    public dagger.internal.e y3;
    public final dagger.internal.e z;
    public final o0 z2;
    public dagger.internal.c z3;

    public h2(w1 w1Var, e2 e2Var) {
        this.f39696a = w1Var;
        this.b = e2Var;
        this.f39698d = n0.k(w1Var, e2Var, this, 2);
        this.f39699e = n0.k(w1Var, e2Var, this, 3);
        this.f39700f = new o0(w1Var, e2Var, this, 4, 13);
        this.f39701g = n0.k(w1Var, e2Var, this, 5);
        dagger.internal.e eVarK = n0.k(w1Var, e2Var, this, 6);
        this.f39702h = eVarK;
        this.f39703i = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.L7, this.f39700f, this.f39701g, eVarK, w1Var.f40459d, w1Var.o, w1Var.N, w1Var.t, w1Var.r, w1Var.l3, this.f39698d, 2));
        this.f39704j = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, this.f39702h, w1Var.N, 4));
        this.f39705k = dagger.internal.b.b(new o0(w1Var, e2Var, this, 1, 13));
        this.f39706l = n0.k(w1Var, e2Var, this, 9);
        this.f39707m = n0.k(w1Var, e2Var, this, 10);
        this.n = n0.k(w1Var, e2Var, this, 8);
        this.o = n0.k(w1Var, e2Var, this, 11);
        this.p = n0.k(w1Var, e2Var, this, 12);
        this.q = dagger.internal.c.a(dagger.internal.d.a());
        this.r = dagger.internal.c.a(dagger.internal.d.a());
        this.s = dagger.internal.c.a(dagger.internal.d.a());
        dagger.internal.e eVarK2 = n0.k(w1Var, e2Var, this, 13);
        this.t = eVarK2;
        this.u = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, w1Var.N, w1Var.r, this.f39702h, w1Var.f40463h, eVarK2, 17));
        this.v = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.t, w1Var.f40463h, w1Var.r, w1Var.H5, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.s, w1Var.f40467l, w1Var.o, 0));
        dagger.internal.e eVarK3 = n0.k(w1Var, e2Var, this, 14);
        this.w = eVarK3;
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.c cVar = this.v;
        dagger.internal.e eVar2 = e2Var.F;
        dagger.internal.e eVar3 = this.f39702h;
        v1 v1Var = w1Var.r;
        this.x = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar, aVar, cVar, eVar2, eVar3, v1Var, e2Var.E, w1Var.f40466k, w1Var.f40459d, w1Var.f40463h, w1Var.H5, v1Var, w1Var.L7, w1Var.K7, w1Var.s, w1Var.f40467l, this.t, eVarK3, 0));
        this.y = n0.k(w1Var, e2Var, this, 15);
        dagger.internal.e eVarK4 = n0.k(w1Var, e2Var, this, 16);
        this.z = eVarK4;
        this.A = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.r, w1Var.t, eVarK4, w1Var.f40459d, w1Var.N, w1Var.f40467l, w1Var.s, w1Var.f40463h, w1Var.o, 0));
        this.B = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.r, w1Var.t, w1Var.p0, w1Var.N, this.f39707m, 8));
        int i2 = 13;
        this.C = new o0(w1Var, e2Var, this, 17, i2);
        this.D = new o0(w1Var, e2Var, this, 18, i2);
        this.E = new o0(w1Var, e2Var, this, 20, i2);
        this.F = new o0(w1Var, e2Var, this, 21, i2);
        this.G = new o0(w1Var, e2Var, this, 22, i2);
        this.H = new o0(w1Var, e2Var, this, 23, i2);
        this.I = new o0(w1Var, e2Var, this, 24, i2);
        this.J = new o0(w1Var, e2Var, this, 19, i2);
        dagger.internal.e eVarK5 = n0.k(w1Var, e2Var, this, 25);
        this.K = eVarK5;
        this.L = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.f39702h, this.f39707m, this.C, this.D, w1Var.I5, w1Var.f40463h, w1Var.K7, w1Var.L7, w1Var.f40467l, w1Var.s, this.J, w1Var.s3, this.t, eVarK5, this.w, 0));
        this.M = new o0(w1Var, e2Var, this, 26, 13);
        this.N = n0.k(w1Var, e2Var, this, 27);
        this.O = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.r, w1Var.t, w1Var.f40459d, w1Var.H5, w1Var.N, w1Var.u5, w1Var.o, w1Var.f40466k, this.z, this.M, this.N, this.t, n0.k(w1Var, e2Var, this, 28), 0));
        this.P = n0.k(w1Var, e2Var, this, 30);
        this.Q = n0.k(w1Var, e2Var, this, 32);
        dagger.internal.e eVarK6 = n0.k(w1Var, e2Var, this, 31);
        this.R = eVarK6;
        int i3 = 13;
        this.S = new o0(w1Var, e2Var, this, 34, i3);
        o0 o0Var = new o0(w1Var, e2Var, this, 33, i3);
        this.T = o0Var;
        this.U = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(eVarK6, o0Var, e2Var.G, this.K, w1Var.L9, 12));
        dagger.internal.e eVarK7 = n0.k(w1Var, e2Var, this, 35);
        this.V = eVarK7;
        int i4 = 2;
        this.W = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.R, this.T, e2Var.G, this.K, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.t, eVarK7, i4));
        this.X = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.R, this.T, e2Var.G, this.K, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.t, this.V, i4));
        this.Y = dagger.internal.c.a(dagger.internal.d.a());
        this.Z = n0.k(w1Var, e2Var, this, 36);
        this.c0 = n0.k(w1Var, e2Var, this, 37);
        this.p0 = k0.h(in.swiggy.android.compose.screen.host.o6.k(dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11)), w1Var.N, w1Var.f40459d, this.f39702h), w1Var.r);
        this.A0 = k0.f(dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.M, this.t, this.f39702h, w1Var.Q, 2)));
        int i5 = 13;
        this.C0 = new o0(w1Var, e2Var, this, 38, i5);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(new o0(w1Var, e2Var, this, 39, i5), this.F, w1Var.L7, this.f39702h, this.H, w1Var.U7, w1Var.f40465j, new o0(w1Var, e2Var, this, 40, i5), this.I, this.G, this.Q, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, 1));
        this.c1 = cVarA;
        this.e1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.C0, cVarA, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, this.f39702h, w1Var.l3, this.t, 3));
        int i6 = 3;
        this.g1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.C0, this.c1, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, this.f39702h, w1Var.l3, this.t, i6));
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.C0, this.c1, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, this.f39702h, w1Var.l3, this.t, i6));
        this.p1 = cVarA2;
        this.x1 = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.e1, this.g1, cVarA2));
        this.y1 = l0.j(w1Var.t);
        this.A1 = l0.p(w1Var.G5);
        this.C1 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.R, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.K, 2));
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, new o0(w1Var, e2Var, this, 41, 13), this.R, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.T1 = cVarA3;
        this.U1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.C1, cVarA3, new o0(w1Var, e2Var, this, 42, 13), w1Var.Ra, w1Var.f40463h));
        this.V1 = k0.o(w1Var.l3, this.Q, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.W1 = cVarI;
        this.X1 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.C0, this.C1, this.T1, this.V1, this.c1, w1Var.K7, this.f39698d, w1Var.L7, cVarI, w1Var.s3));
        this.Y1 = dagger.internal.c.a(dagger.internal.d.a());
        this.Z1 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.Q);
        this.a2 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.Q);
        this.b2 = l0.A(this.K);
        this.c2 = new o0(w1Var, e2Var, this, 43, 13);
        this.d2 = l0.o(this.f39702h, w1Var.r, w1Var.N, this.z, this.w);
        dagger.internal.e eVarK8 = n0.k(w1Var, e2Var, this, 44);
        v1 v1Var2 = w1Var.r;
        o0 o0Var2 = this.c2;
        dagger.internal.e eVar4 = w1Var.t;
        dagger.internal.e eVar5 = w1Var.r9;
        dagger.internal.e eVar6 = this.y;
        this.e2 = k0.C(dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var2, o0Var2, eVar4, eVar5, eVar6, w1Var.o, this.f39702h, eVar6, this.d2, e2Var.E, eVarK8, w1Var.N, w1Var.j9, this.t, 1)));
        this.f2 = n0.k(w1Var, e2Var, this, 45);
        dagger.internal.e eVarK9 = n0.k(w1Var, e2Var, this, 46);
        this.g2 = eVarK9;
        dagger.internal.c cVarA4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, this.f2, eVarK9, 8));
        this.h2 = cVarA4;
        this.i2 = k0.w(cVarA4);
        this.j2 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.K);
        this.k2 = new o0(w1Var, e2Var, this, 47, 13);
        this.l2 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, this.k2, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), e2Var.J))), w1Var.K7, w1Var.L7, w1Var.N);
        this.m2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, this.f39702h, w1Var.o, w1Var.l3, 1));
        this.n2 = l0.g(this.m2, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, this.f39702h, w1Var.o, w1Var.l3, 0)));
        dagger.internal.c cVarX = k0.x(w1Var.t);
        this.o2 = cVarX;
        int i7 = 13;
        this.p2 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, e2Var.E, w1Var.o, this.f39702h, this.y, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, this.z, w1Var.s3, cVarX, new o0(w1Var, e2Var, this, 49, i7), new o0(w1Var, e2Var, this, 50, i7), this.D, this.E, this.F, this.G, this.H, w1Var.f40465j, this.I, w1Var.o9, w1Var.p9, w1Var.H5, e2Var.F, this.w, this.K, this.t, new o0(w1Var, e2Var, this, 51, i7)));
        this.q2 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, new o0(w1Var, e2Var, this, 52, 13), this.o2, e2Var.F, 1));
        int i8 = 13;
        this.r2 = new o0(w1Var, e2Var, this, 54, i8);
        this.s2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, this.f39702h, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.o2, new o0(w1Var, e2Var, this, 53, i8), 5));
        this.t2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.o2, new o0(w1Var, e2Var, this, 55, 13), 6));
        dagger.internal.c cVar2 = m6.f40001a;
        o0 o0Var3 = new o0(w1Var, e2Var, this, 56, 13);
        this.u2 = o0Var3;
        this.v2 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, this.f39702h, this.y, w1Var.f40463h, this.o2, w1Var.s3, w1Var.f40465j, this.r2, cVar2, o0Var3, 6));
        this.w2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(this.M, w1Var.o, this.f39702h, w1Var.r9, this.y, this.r2, this.o2, w1Var.f40463h, this.u2, e2Var.G, 4));
        this.x2 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, this.M, w1Var.o, this.f39702h, this.y, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, this.f39698d, this.o2, this.Q, w1Var.ab, this.t, new o0(w1Var, e2Var, this, 57, 13), 3));
        int i9 = 13;
        this.y2 = new o0(w1Var, e2Var, this, 59, i9);
        this.z2 = new o0(w1Var, e2Var, this, 58, i9);
        this.A2 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.p0, this.A0, this.x1, this.y1, this.A1, this.U1, this.X1, this.Y1, this.Z1, this.a2, this.b2, this.e2, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.i2, w1Var.E3, this.j2, this.l2, this.f39702h, w1Var.I, w1Var.f40463h, this.W1, new o0(w1Var, e2Var, this, 48, i9), w1Var.l3, this.K, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.R);
        this.B2 = cVarH;
        this.C2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.y, this.U, this.f39702h, this.f39698d, this.A2, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.D2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.R, this.T, e2Var.G, this.K, w1Var.L9, 12));
        int i10 = 13;
        this.E2 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.A2, dagger.internal.c.a(dagger.internal.d.a()), w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, new o0(w1Var, e2Var, this, 60, i10), new o0(w1Var, e2Var, this, 61, i10), w1Var.Y, this.T, this.K, this.V, e2Var.G, 1));
        this.F2 = n0.k(w1Var, e2Var, this, 62);
        this.G2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, this.S, w1Var.N, w1Var.r, this.f39702h, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, this.z2, w1Var.I, w1Var.La, this.K, 1));
        this.H2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, this.f39702h, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, this.z2, this.S, new o0(w1Var, e2Var, this, 63, 13), this.K, this.V, 2));
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var3 = w1Var.r;
        this.I2 = in.swiggy.android.compose.screen.host.o6.e(aVar2, this.c1, this.V, this.K, v1Var3);
        this.J2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, this.f39702h, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, this.z2, this.S, w1Var.f40463h, this.K, this.V, 3));
        v1 v1Var4 = w1Var.K7;
        this.K2 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var4);
        v1 v1Var5 = w1Var.K7;
        this.L2 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, this.f39702h, v1Var5, w1Var.r);
        int i11 = 13;
        o0 o0Var4 = new o0(w1Var, e2Var, this, 64, i11);
        this.M2 = o0Var4;
        o0 o0Var5 = new o0(w1Var, e2Var, this, 65, i11);
        this.N2 = o0Var5;
        this.O2 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(o0Var4, o0Var5, w1Var.r, 18)), w1Var.r);
        this.P2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.M2, this.N2, w1Var.N, 17));
        this.Q2 = in.swiggy.android.compose.screen.host.o6.d(w1Var.N);
        this.R2 = in.swiggy.android.compose.screen.host.o6.l(this.f39702h);
        this.S2 = in.swiggy.android.compose.screen.host.o6.l(this.f39702h);
        int i12 = 8;
        this.T2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, this.f39698d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i12));
        this.U2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, this.f39698d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i12));
        this.V2 = new o0(w1Var, e2Var, this, 66, 13);
        this.W2 = dagger.internal.c.a(dagger.internal.d.a());
        this.X2 = com.swiggy.assure.v1.x0.i(w1Var.r, w1Var.N, this.K);
        this.Y2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.K7, w1Var.E3, w1Var.N, this.f39702h, w1Var.I, this.K, 9));
        o0 o0Var6 = new o0(w1Var, e2Var, this, 29, 13);
        this.Z2 = o0Var6;
        this.a3 = dagger.internal.b.b(o0Var6);
        this.b3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.f39702h, w1Var.N, w1Var.t, 22));
        this.c3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.r, w1Var.f40466k, w1Var.t, this.g2, w1Var.N, this.f39707m, this.t, 6));
        this.d3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.N, w1Var.r, w1Var.t, w1Var.f40467l, this.t, 7));
        this.e3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.K7, w1Var.L7, w1Var.N, w1Var.R8, this.f39702h, 5));
        this.f3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.K7, w1Var.L7, w1Var.N, 21));
        int i13 = 13;
        this.g3 = dagger.internal.b.b(new o0(w1Var, e2Var, this, 7, i13));
        this.h3 = dagger.internal.b.b(new o0(w1Var, e2Var, this, 67, i13));
        this.i3 = dagger.internal.b.b(this.Z2);
        this.j3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.r, w1Var.p0, w1Var.A0, w1Var.f40466k, w1Var.N, w1Var.t, w1Var.v, w1Var.f40459d, w1Var.o, n0.k(w1Var, e2Var, this, 69), w1Var.Z, this.g2, w1Var.p3, this.f39707m, w1Var.H3, w1Var.K7, w1Var.L7, w1Var.f40468m, 4));
        this.k3 = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.p0, 7));
        this.l3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(this.g2, w1Var.r, w1Var.N, w1Var.f40459d, this.M, w1Var.t, 10));
        this.m3 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.I5, this.f39707m, w1Var.o, w1Var.t, this.j3, w1Var.r9, this.k3, this.l3, this.g2, this.M, w1Var.p0, w1Var.f40463h, w1Var.U7, w1Var.P, w1Var.s3, this.t, n0.k(w1Var, e2Var, this, 70), 0));
        this.n3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.L7, w1Var.K7, w1Var.t, w1Var.r, 18));
        dagger.internal.c cVarA5 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.y, w1Var.t, w1Var.r, this.f39698d, this.h2, this.B2, w1Var.s, this.T, w1Var.f40467l, 4));
        this.o3 = cVarA5;
        this.p3 = dagger.internal.c.a(new in.swiggy.android.menu.header.m0(w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.I5, this.f39707m, w1Var.o, w1Var.t, this.j3, this.n3, w1Var.r9, this.k3, this.g2, this.M, w1Var.p0, w1Var.f40463h, cVarA5, w1Var.P, w1Var.s3, w1Var.L7, this.E, this.F, this.G, this.H, w1Var.f40465j, this.I, w1Var.o9, this.f39702h, w1Var.p9, this.t, 0));
        this.q3 = dagger.internal.c.a(new in.swiggy.android.menu.header.m0(w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.I5, this.f39707m, w1Var.o, w1Var.t, this.j3, this.n3, w1Var.r9, this.k3, this.g2, this.M, w1Var.p0, w1Var.f40463h, this.o3, w1Var.P, w1Var.s3, w1Var.L7, this.E, this.F, this.G, this.H, w1Var.f40465j, this.I, w1Var.o9, this.f39702h, w1Var.p9, this.t, 0));
        w1 w1Var2 = this.f39696a;
        this.r3 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(w1Var2.f40467l, w1Var2.K7, w1Var2.L7, w1Var2.r, w1Var2.t, w1Var2.N, w1Var2.f40466k, w1Var2.f40463h, w1Var2.f40459d, w1Var2.I5, w1Var2.s3, this.t, this.K, this.g2, 0));
        e2 e2Var2 = this.b;
        h2 h2Var = this.f39697c;
        int i14 = 13;
        this.s3 = new o0(w1Var2, e2Var2, h2Var, 71, i14);
        this.t3 = n0.k(w1Var2, e2Var2, h2Var, 72);
        this.u3 = dagger.internal.b.b(new o0(w1Var2, e2Var2, h2Var, 68, i14));
        this.v3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.f39702h, w1Var2.N, w1Var2.r, 29));
        this.w3 = n0.k(w1Var2, e2Var2, h2Var, 74);
        this.x3 = n0.k(w1Var2, e2Var2, h2Var, 75);
        this.y3 = n0.k(w1Var2, e2Var2, h2Var, 73);
        this.z3 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var2.K7, w1Var2.L7, this.f39702h, w1Var2.N, 3));
        this.A3 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var2.N, w1Var2.l3, w1Var2.K7, w1Var2.L7, w1Var2.r, w1Var2.t, this.f39702h, w1Var2.U7, 2)), w1Var2.Q, w1Var2.L7, w1Var2.K7, this.f39702h, w1Var2.N, w1Var2.t, w1Var2.u5, w1Var2.r, w1Var2.s, w1Var2.f40465j, 3));
        dagger.internal.a aVar3 = new dagger.internal.a();
        this.B3 = aVar3;
        this.C3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var2.K7, w1Var2.L7, w1Var2.t, w1Var2.r, w1Var2.f40459d, aVar3, this.T, 7));
        dagger.internal.a.a(this.B3, dagger.internal.b.b(new o0(w1Var2, e2Var2, h2Var, 0, 13)));
        this.D3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var2.r, this.B3, this.y, w1Var2.f40463h, w1Var2.t, w1Var2.f40459d, w1Var2.f40467l, 4));
    }

    public final in.swiggy.android.dodineoutwidgets.factories.b a() {
        w1 w1Var = this.f39696a;
        return new in.swiggy.android.dodineoutwidgets.factories.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39702h.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new in.swiggy.android.web.intentChooser.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (String) this.f39699e.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
    }

    public final in.swiggy.android.dodineoutwidgets.factories.p b() {
        w1 w1Var = this.f39696a;
        return new in.swiggy.android.dodineoutwidgets.factories.p((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39702h.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())));
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d c() {
        w1 w1Var = this.f39696a;
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final in.swiggy.android.listingkit.utils.h d() {
        return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) this.f39696a.f40465j.get());
    }

    public final Map e() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(18);
        in.swiggy.android.dovoucher.factory.a aVar = new in.swiggy.android.dovoucher.factory.a(0);
        aVar.b = (dagger.b) this.n2.f27364a;
        in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA, GridSkuCollectionsSection.class, aVar);
        bVarN.f73057c = (dagger.b) this.p2.f27364a;
        w1 w1Var = this.f39696a;
        bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        n0VarA.b(GridDishFirstSection.class, bVarN);
        in.swiggy.android.widget.grid.meals.b bVar = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
        bVar.f72382c = (dagger.b) this.q2.f27364a;
        in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA, GridMealsSection.class, bVar);
        aVarV.b = (dagger.b) this.s2.f27364a;
        in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
        aVarW.b = (dagger.b) this.t2.f27364a;
        aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA, GridSimilarRestaurantSection.class, aVarW);
        aVarA.f72949a = (dagger.b) this.v2.f27364a;
        aVarA.b = (dagger.b) this.w2.f27364a;
        aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        aVarA.f72957j = (SharedPreferences) w1Var.f40459d.get();
        in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
        aVarJ.b = (dagger.b) this.x2.f27364a;
        n0VarA.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
        in.swiggy.android.mvvm.h hVarC = da.c(w1Var);
        o0 o0Var = this.z2;
        n0VarA.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(hVarC, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get()));
        n0VarA.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get()));
        n0VarA.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), da.c(w1Var)));
        n0VarA.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), 0));
        dagger.internal.e eVar = this.f39702h;
        n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) eVar.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), d()));
        n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) eVar.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), d()));
        n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), 1));
        n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
        n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(c(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), (dagger.b) this.c1.f27364a));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
        n0VarA.b(DineoutRestaurantSection.class, new in.swiggy.android.dodineoutwidgets.factories.l((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) eVar.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (in.swiggy.android.apputils.d0) w1Var.l3.get()));
        return n0VarA.a();
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        DoDigitalMenuSearchFragment doDigitalMenuSearchFragment = (DoDigitalMenuSearchFragment) obj;
        doDigitalMenuSearchFragment.N = (dagger.b) this.D3.f27364a;
        w1 w1Var = this.f39696a;
        doDigitalMenuSearchFragment.O = (in.swiggy.android.dodigitalmenu.mapper.c) w1Var.Ub.get();
        doDigitalMenuSearchFragment.P = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
    }
}
