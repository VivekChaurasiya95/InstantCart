package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridSkuCollectionsSection;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class u0 implements dagger.android.b {
    public final dagger.internal.e A;
    public final dagger.internal.c A0;
    public final dagger.internal.c A1;
    public final dagger.internal.c A2;
    public dagger.internal.c A3;
    public final o0 A4;
    public final o0 B;
    public final dagger.internal.c B2;
    public dagger.internal.e B3;
    public final o0 B4;
    public final o0 C;
    public final o0 C0;
    public final dagger.internal.c C1;
    public final dagger.internal.c C2;
    public dagger.internal.c C3;
    public final dagger.internal.c C4;
    public final o0 D;
    public final dagger.internal.c D2;
    public dagger.internal.c D3;
    public final o0 D4;
    public final dagger.internal.e E;
    public final dagger.internal.c E2;
    public dagger.internal.c E3;
    public final dagger.internal.c E4;
    public final dagger.internal.c F;
    public final dagger.internal.c F2;
    public dagger.internal.c F3;
    public final o0 F4;
    public final dagger.internal.e G;
    public final o0 G2;
    public dagger.internal.c G3;
    public final dagger.internal.e G4;
    public final o0 H;
    public final dagger.internal.c H2;
    public dagger.internal.c H3;
    public final dagger.internal.e H4;
    public final o0 I;
    public final dagger.internal.e I2;
    public dagger.internal.c I3;
    public final dagger.internal.e I4;
    public final dagger.internal.e J;
    public final dagger.internal.c J2;
    public dagger.internal.c J3;
    public final dagger.internal.e J4;
    public final dagger.internal.c K;
    public final dagger.internal.c K2;
    public dagger.internal.c K3;
    public final o0 K4;
    public final dagger.internal.c L;
    public final dagger.internal.c L2;
    public dagger.internal.c L3;
    public final dagger.internal.e L4;
    public final o0 M;
    public final dagger.internal.c M2;
    public dagger.internal.c M3;
    public final o0 M4;
    public final dagger.internal.c N;
    public final dagger.internal.c N2;
    public dagger.internal.c N3;
    public final dagger.internal.e O;
    public final dagger.internal.c O2;
    public dagger.internal.c O3;
    public final dagger.internal.c P;
    public final o0 P2;
    public dagger.internal.c P3;
    public final dagger.internal.e Q;
    public final o0 Q2;
    public dagger.internal.c Q3;
    public final dagger.internal.e R;
    public final dagger.internal.c R2;
    public dagger.internal.c R3;
    public final dagger.internal.c S;
    public final dagger.internal.c S2;
    public dagger.internal.c S3;
    public final dagger.internal.c T;
    public final dagger.internal.c T1;
    public final dagger.internal.c T2;
    public dagger.internal.c T3;
    public final dagger.internal.c U;
    public final dagger.internal.c U1;
    public final dagger.internal.c U2;
    public dagger.internal.c U3;
    public final dagger.internal.c V;
    public final dagger.internal.c V1;
    public final dagger.internal.c V2;
    public dagger.internal.c V3;
    public final dagger.internal.e W;
    public final dagger.internal.c W1;
    public final dagger.internal.c W2;
    public dagger.internal.c W3;
    public final dagger.internal.e X;
    public final dagger.internal.c X1;
    public final dagger.internal.c X2;
    public dagger.internal.c X3;
    public final dagger.internal.c Y;
    public final dagger.internal.c Y1;
    public final o0 Y2;
    public dagger.internal.c Y3;
    public final dagger.internal.c Z;
    public final dagger.internal.c Z1;
    public final dagger.internal.c Z2;
    public o0 Z3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SplitPageOverlayFragment f40351a;
    public final dagger.internal.c a2;
    public final dagger.internal.c a3;
    public dagger.internal.c a4;
    public final w1 b;
    public final dagger.internal.c b2;
    public final dagger.internal.c b3;
    public dagger.internal.c b4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g1 f40352c;
    public final o0 c0;
    public final o0 c1;
    public final dagger.internal.c c2;
    public final dagger.internal.e c3;
    public dagger.internal.c c4;
    public final dagger.internal.c d2;
    public final dagger.internal.c d3;
    public dagger.internal.c d4;
    public final o0 e1;
    public final dagger.internal.c e2;
    public final dagger.internal.c e3;
    public dagger.internal.e e4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40355f;
    public final dagger.internal.c f2;
    public final dagger.internal.c f3;
    public o0 f4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40356g;
    public final o0 g1;
    public final o0 g2;
    public final dagger.internal.c g3;
    public dagger.internal.c g4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40357h;
    public final dagger.internal.e h2;
    public final dagger.internal.c h3;
    public dagger.internal.c h4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40358i;
    public final dagger.internal.e i2;
    public final dagger.internal.e i3;
    public dagger.internal.c i4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40359j;
    public final dagger.internal.c j2;
    public final dagger.internal.e j3;
    public dagger.internal.c j4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40360k;
    public final dagger.internal.c k2;
    public final dagger.internal.e k3;
    public dagger.internal.c k4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40361l;
    public final dagger.internal.c l2;
    public final dagger.internal.e l3;
    public dagger.internal.c l4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final o0 f40362m;
    public final dagger.internal.c m2;
    public final dagger.internal.c m3;
    public dagger.internal.c m4;
    public final o0 n;
    public final dagger.internal.c n2;
    public final dagger.internal.c n3;
    public dagger.internal.e n4;
    public final o0 o;
    public final dagger.internal.c o2;
    public final dagger.internal.c o3;
    public final dagger.internal.c o4;
    public final o0 p;
    public final dagger.internal.c p0;
    public final o0 p1;
    public final dagger.internal.c p2;
    public final dagger.internal.e p3;
    public final dagger.internal.e p4;
    public final dagger.internal.c q;
    public final dagger.internal.c q2;
    public final dagger.internal.c q3;
    public final dagger.internal.e q4;
    public final dagger.internal.c r;
    public final dagger.internal.c r2;
    public final dagger.internal.c r3;
    public final dagger.internal.e r4;
    public final dagger.internal.c s;
    public final dagger.internal.c s2;
    public final dagger.internal.c s3;
    public final o0 s4;
    public final dagger.internal.c t;
    public final o0 t2;
    public final dagger.internal.c t3;
    public final dagger.internal.e t4;
    public final dagger.internal.c u;
    public final dagger.internal.c u2;
    public final dagger.internal.c u3;
    public final o0 u4;
    public final o0 v;
    public final o0 v2;
    public dagger.internal.c v3;
    public final dagger.internal.e v4;
    public final dagger.internal.e w;
    public final dagger.internal.c w2;
    public dagger.internal.c w3;
    public final o0 w4;
    public final dagger.internal.e x;
    public final dagger.internal.c x1;
    public final dagger.internal.c x2;
    public dagger.internal.c x3;
    public final o0 x4;
    public final o0 y;
    public final dagger.internal.c y1;
    public final o0 y2;
    public dagger.internal.c y3;
    public final o0 y4;
    public final o0 z;
    public final dagger.internal.c z2;
    public dagger.internal.c z3;
    public final o0 z4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u0 f40353d = this;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.a f40354e = new dagger.internal.a();

    public u0(w1 w1Var, g1 g1Var, SplitPageOverlayFragment splitPageOverlayFragment) {
        this.b = w1Var;
        this.f40352c = g1Var;
        this.f40351a = splitPageOverlayFragment;
        this.f40355f = m0.m(w1Var, g1Var, this, 4);
        this.f40356g = m0.m(w1Var, g1Var, this, 6);
        this.f40357h = m0.m(w1Var, g1Var, this, 5);
        this.f40358i = m0.m(w1Var, g1Var, this, 7);
        this.f40359j = m0.m(w1Var, g1Var, this, 8);
        this.f40360k = m0.m(w1Var, g1Var, this, 9);
        this.f40361l = m0.m(w1Var, g1Var, this, 10);
        int i2 = 4;
        this.f40362m = new o0(w1Var, g1Var, this, 12, i2);
        this.n = new o0(w1Var, g1Var, this, 13, i2);
        this.o = new o0(w1Var, g1Var, this, 11, i2);
        this.p = new o0(w1Var, g1Var, this, 3, i2);
        this.q = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.t, w1Var.r, w1Var.N, w1Var.v, 0));
        this.r = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.t, w1Var.N, 1));
        this.s = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.t, w1Var.N, 0));
        this.t = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.t, w1Var.N, w1Var.r, 0));
        v1 v1Var = w1Var.r;
        this.u = l0.B(w1Var.t, w1Var.f40463h, v1Var, w1Var.f40467l);
        int i3 = 4;
        this.v = new o0(w1Var, g1Var, this, 14, i3);
        this.w = dagger.internal.f.a(new o0(w1Var, g1Var, this, 16, i3));
        this.x = dagger.internal.f.a(new o0(w1Var, g1Var, this, 17, i3));
        this.y = new o0(w1Var, g1Var, this, 15, i3);
        this.z = new o0(w1Var, g1Var, this, 20, i3);
        this.A = m0.m(w1Var, g1Var, this, 21);
        this.B = new o0(w1Var, g1Var, this, 22, i3);
        this.C = new o0(w1Var, g1Var, this, 19, i3);
        this.D = new o0(w1Var, g1Var, this, 18, i3);
        this.E = m0.m(w1Var, g1Var, this, 23);
        this.F = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
        this.G = m0.m(w1Var, g1Var, this, 24);
        int i4 = 4;
        this.H = new o0(w1Var, g1Var, this, 25, i4);
        this.I = new o0(w1Var, g1Var, this, 26, i4);
        dagger.internal.e eVarM = m0.m(w1Var, g1Var, this, 27);
        this.J = eVarM;
        this.K = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.t(this.f40354e, this.p, this.q, this.r, this.s, this.t, this.u, w1Var.r, w1Var.pb, this.v, this.y, w1Var.E3, w1Var.v, w1Var.G7, this.D, this.E, w1Var.Y, this.F, w1Var.o, w1Var.l3, this.G, this.C, w1Var.t, this.o, w1Var.N, this.H, this.I, eVarM));
        this.L = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, this.G, g1Var.W, w1Var.o, this.A, 3));
        o0 o0Var = new o0(w1Var, g1Var, this, 28, 4);
        this.M = o0Var;
        this.N = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.r, w1Var.t, o0Var, w1Var.Z, 22));
        dagger.internal.e eVarM2 = m0.m(w1Var, g1Var, this, 29);
        this.O = eVarM2;
        this.P = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.N, w1Var.K7, w1Var.L7, eVarM2, 13));
        this.Q = dagger.internal.b.b(new o0(w1Var, g1Var, this, 2, 4));
        this.R = m0.m(w1Var, g1Var, this, 31);
        this.S = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.O, this.M, g1Var.g1, this.A, w1Var.L9, 12));
        this.T = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.O, this.M, g1Var.g1, this.A, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.f40359j, this.J, 2));
        this.U = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.O, this.M, g1Var.g1, this.A, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.f40359j, this.J, 2));
        this.V = dagger.internal.c.a(dagger.internal.d.a());
        this.W = m0.m(w1Var, g1Var, this, 32);
        this.X = m0.m(w1Var, g1Var, this, 33);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11));
        this.Y = cVarA;
        this.Z = k0.h(in.swiggy.android.compose.screen.host.o6.k(cVarA, w1Var.N, w1Var.f40459d, g1Var.X), w1Var.r);
        o0 o0Var2 = new o0(w1Var, g1Var, this, 34, 4);
        this.c0 = o0Var2;
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, o0Var2, this.f40359j, g1Var.X, w1Var.Q, 2));
        this.p0 = cVarA2;
        this.A0 = k0.f(cVarA2);
        int i5 = 4;
        this.C0 = new o0(w1Var, g1Var, this, 35, i5);
        o0 o0Var3 = new o0(w1Var, g1Var, this, 36, i5);
        o0 o0Var4 = new o0(w1Var, g1Var, this, 37, i5);
        this.c1 = o0Var4;
        o0 o0Var5 = new o0(w1Var, g1Var, this, 38, i5);
        this.e1 = o0Var5;
        o0 o0Var6 = new o0(w1Var, g1Var, this, 39, i5);
        o0 o0Var7 = new o0(w1Var, g1Var, this, 40, i5);
        this.g1 = o0Var7;
        o0 o0Var8 = new o0(w1Var, g1Var, this, 41, i5);
        this.p1 = o0Var8;
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(o0Var3, o0Var4, w1Var.L7, g1Var.X, o0Var5, w1Var.U7, w1Var.f40465j, o0Var6, o0Var7, o0Var8, this.f40358i, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, 1));
        this.x1 = cVarA3;
        this.y1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.C0, cVarA3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, g1Var.X, w1Var.l3, this.f40359j, 3));
        this.A1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.C0, this.x1, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, g1Var.X, w1Var.l3, this.f40359j, 3));
        dagger.internal.c cVarA4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.C0, this.x1, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, g1Var.X, w1Var.l3, this.f40359j, 3));
        this.C1 = cVarA4;
        this.T1 = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.y1, this.A1, cVarA4));
        this.U1 = l0.j(w1Var.t);
        this.V1 = l0.p(w1Var.G5);
        this.W1 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.O, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.A, 2));
        dagger.internal.c cVarA5 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, new o0(w1Var, g1Var, this, 42, 4), this.O, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.X1 = cVarA5;
        this.Y1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.W1, cVarA5, new o0(w1Var, g1Var, this, 43, 4), w1Var.Ra, w1Var.f40463h));
        this.Z1 = k0.o(w1Var.l3, this.f40358i, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.a2 = cVarI;
        this.b2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.C0, this.W1, this.X1, this.Z1, this.x1, w1Var.K7, g1Var.W, w1Var.L7, cVarI, w1Var.s3));
        this.c2 = dagger.internal.c.a(dagger.internal.d.a());
        this.d2 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.f40358i);
        this.e2 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.f40358i);
        this.f2 = l0.A(this.A);
        this.g2 = new o0(w1Var, g1Var, this, 44, 4);
        this.h2 = m0.m(w1Var, g1Var, this, 45);
        dagger.internal.e eVarM3 = m0.m(w1Var, g1Var, this, 46);
        this.i2 = eVarM3;
        this.j2 = l0.o(g1Var.X, w1Var.r, w1Var.N, this.h2, eVarM3);
        dagger.internal.e eVarM4 = m0.m(w1Var, g1Var, this, 47);
        v1 v1Var2 = w1Var.r;
        o0 o0Var9 = this.g2;
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.e eVar2 = w1Var.r9;
        dagger.internal.e eVar3 = this.f40357h;
        dagger.internal.c cVarA6 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var2, o0Var9, eVar, eVar2, eVar3, w1Var.o, g1Var.X, eVar3, this.j2, g1Var.T, eVarM4, w1Var.N, w1Var.j9, this.f40359j, 1));
        this.k2 = cVarA6;
        this.l2 = k0.C(cVarA6);
        this.m2 = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, m0.m(w1Var, g1Var, this, 48), this.f40361l, 8)));
        this.n2 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.A);
        this.o2 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, this.B, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), g1Var.C0))), w1Var.K7, w1Var.L7, w1Var.N);
        this.p2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, g1Var.X, w1Var.o, w1Var.l3, 1));
        this.q2 = l0.g(this.p2, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, g1Var.X, w1Var.o, w1Var.l3, 0)));
        dagger.internal.c cVarX = k0.x(w1Var.t);
        this.r2 = cVarX;
        int i6 = 4;
        this.s2 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, g1Var.T, w1Var.o, g1Var.X, this.f40357h, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, this.h2, w1Var.s3, cVarX, new o0(w1Var, g1Var, this, 50, i6), new o0(w1Var, g1Var, this, 51, i6), new o0(w1Var, g1Var, this, 52, i6), new o0(w1Var, g1Var, this, 53, i6), this.c1, this.p1, this.e1, w1Var.f40465j, this.g1, w1Var.o9, w1Var.p9, w1Var.H5, g1Var.e1, this.i2, this.A, this.f40359j, new o0(w1Var, g1Var, this, 54, i6)));
        o0 o0Var10 = new o0(w1Var, g1Var, this, 55, 4);
        this.t2 = o0Var10;
        this.u2 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, o0Var10, this.r2, g1Var.e1, 1));
        int i7 = 4;
        this.v2 = new o0(w1Var, g1Var, this, 57, i7);
        this.w2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, g1Var.X, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.r2, new o0(w1Var, g1Var, this, 56, i7), 5));
        this.x2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.r2, new o0(w1Var, g1Var, this, 58, 4), 6));
        dagger.internal.c cVar = m6.f40001a;
        o0 o0Var11 = new o0(w1Var, g1Var, this, 59, 4);
        this.y2 = o0Var11;
        this.z2 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, g1Var.X, this.f40357h, w1Var.f40463h, this.r2, w1Var.s3, w1Var.f40465j, this.v2, cVar, o0Var11, 6));
        this.A2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(this.c0, w1Var.o, g1Var.X, w1Var.r9, this.f40357h, this.v2, this.r2, w1Var.f40463h, this.y2, g1Var.g1, 4));
        this.B2 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, this.c0, w1Var.o, g1Var.X, this.f40357h, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, g1Var.W, this.r2, this.f40358i, w1Var.ab, this.f40359j, new o0(w1Var, g1Var, this, 60, 4), 3));
        this.C2 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.Z, this.A0, this.T1, this.U1, this.V1, this.Y1, this.b2, this.c2, this.d2, this.e2, this.f2, this.l2, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.m2, w1Var.E3, this.n2, this.o2, g1Var.X, w1Var.I, w1Var.f40463h, this.a2, new o0(w1Var, g1Var, this, 49, 4), w1Var.l3, this.A, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.O);
        this.D2 = cVarH;
        this.E2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.f40357h, this.S, g1Var.X, g1Var.W, this.C2, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.F2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.O, this.M, g1Var.g1, this.A, w1Var.L9, 12));
        dagger.internal.c cVarA7 = dagger.internal.c.a(dagger.internal.d.a());
        o0 o0Var12 = new o0(w1Var, g1Var, this, 61, 4);
        this.G2 = o0Var12;
        this.H2 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.C2, cVarA7, w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, this.I, o0Var12, w1Var.Y, this.M, this.A, this.J, g1Var.g1, 1));
        this.I2 = m0.m(w1Var, g1Var, this, 62);
        this.J2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, this.f40362m, w1Var.N, w1Var.r, g1Var.X, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, this.C, w1Var.I, w1Var.La, this.A, 1));
        this.K2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, g1Var.X, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, this.C, this.f40362m, new o0(w1Var, g1Var, this, 63, 4), this.A, this.J, 2));
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var3 = w1Var.r;
        this.L2 = in.swiggy.android.compose.screen.host.o6.e(aVar, this.x1, this.J, this.A, v1Var3);
        this.M2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, g1Var.X, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, this.C, this.f40362m, w1Var.f40463h, this.A, this.J, 3));
        v1 v1Var4 = w1Var.K7;
        this.N2 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var4);
        v1 v1Var5 = w1Var.K7;
        this.O2 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, g1Var.X, v1Var5, w1Var.r);
        int i8 = 4;
        o0 o0Var13 = new o0(w1Var, g1Var, this, 64, i8);
        this.P2 = o0Var13;
        o0 o0Var14 = new o0(w1Var, g1Var, this, 65, i8);
        this.Q2 = o0Var14;
        this.R2 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(o0Var13, o0Var14, w1Var.r, 18)), w1Var.r);
        this.S2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.P2, this.Q2, w1Var.N, 17));
        this.T2 = in.swiggy.android.compose.screen.host.o6.d(w1Var.N);
        this.U2 = in.swiggy.android.compose.screen.host.o6.l(g1Var.X);
        this.V2 = in.swiggy.android.compose.screen.host.o6.l(g1Var.X);
        this.W2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, g1Var.W, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, 8));
        this.X2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, g1Var.W, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, 8));
        this.Y2 = new o0(w1Var, g1Var, this, 66, 4);
        this.Z2 = dagger.internal.c.a(dagger.internal.d.a());
        this.a3 = com.swiggy.assure.v1.x0.i(w1Var.r, w1Var.N, this.A);
        this.b3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.K7, w1Var.E3, w1Var.N, g1Var.X, w1Var.I, this.A, 9));
        this.c3 = dagger.internal.b.b(new o0(w1Var, g1Var, this, 30, 4));
        this.d3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.N, w1Var.t, w1Var.r, 20));
        dagger.internal.e eVar4 = w1Var.v;
        v1 v1Var6 = w1Var.w7;
        dagger.internal.e eVar5 = w1Var.x1;
        v1 v1Var7 = w1Var.m3;
        dagger.internal.e eVar6 = w1Var.I5;
        dagger.internal.e eVar7 = w1Var.o;
        dagger.internal.e eVar8 = w1Var.f40459d;
        v1 v1Var8 = w1Var.r;
        dagger.internal.a aVar2 = w1Var.N;
        dagger.internal.e eVar9 = w1Var.t;
        this.e3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar4, v1Var6, eVar5, v1Var7, eVar6, eVar7, eVar8, v1Var8, v1Var8, aVar2, eVar9, eVar9, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, aVar2, g1Var.X, 2));
        this.f3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.r, w1Var.u5, w1Var.t, w1Var.K7, w1Var.Y, w1Var.N, g1Var.X, 5));
        this.g3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.K7, g1Var.X, w1Var.N, w1Var.Y, 27));
        this.h3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, w1Var.N, w1Var.r, g1Var.X, w1Var.f40463h, this.f40359j, 17));
        this.i3 = dagger.internal.b.b(new o0(w1Var, g1Var, this, 67, 4));
        this.j3 = m0.m(w1Var, g1Var, this, 70);
        this.k3 = m0.m(w1Var, g1Var, this, 69);
        this.l3 = m0.m(w1Var, g1Var, this, 71);
        this.m3 = m0.d(w1Var.N, w1Var.t, m0.m(w1Var, g1Var, this, 72), w1Var.r);
        this.n3 = dagger.internal.c.a(dagger.internal.d.a());
        this.o3 = k0.e(w1Var.N, w1Var.r, w1Var.f40463h);
        dagger.internal.e eVarM5 = m0.m(w1Var, g1Var, this, 73);
        this.p3 = eVarM5;
        this.q3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.r, w1Var.K7, w1Var.L7, g1Var.X, w1Var.N, w1Var.t, eVarM5, w1Var.l3, 3));
        v1 v1Var9 = w1Var.K7;
        v1 v1Var10 = w1Var.L7;
        this.r3 = m0.f(w1Var.N, g1Var.X, v1Var9, v1Var10);
        this.s3 = k0.c(w1Var.N, w1Var.t);
        this.t3 = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.u3 = l0.q(w1Var.r, w1Var.N);
        e();
        f();
        int i9 = 4;
        dagger.internal.a.a(this.f40354e, new o0(w1Var, g1Var, this, 1, i9));
        this.o4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(this.G, w1Var.N, w1Var.l3, w1Var.f40463h, w1Var.Y, w1Var.t, w1Var.r, 2));
        this.p4 = dagger.internal.f.a(new o0(w1Var, g1Var, this, 81, i9));
        this.q4 = dagger.internal.f.a(new o0(w1Var, g1Var, this, 82, i9));
        this.r4 = dagger.internal.f.a(new o0(w1Var, g1Var, this, 83, i9));
        this.s4 = new o0(w1Var, g1Var, this, 80, i9);
        this.t4 = dagger.internal.f.a(new o0(w1Var, g1Var, this, 85, i9));
        this.u4 = new o0(w1Var, g1Var, this, 84, i9);
        this.v4 = dagger.internal.f.a(new o0(w1Var, g1Var, this, 86, i9));
        this.w4 = new o0(w1Var, g1Var, this, 88, i9);
        this.x4 = new o0(w1Var, g1Var, this, 87, i9);
        this.y4 = new o0(w1Var, g1Var, this, 79, i9);
        this.z4 = new o0(w1Var, g1Var, this, 89, i9);
        this.A4 = new o0(w1Var, g1Var, this, 91, i9);
        this.B4 = new o0(w1Var, g1Var, this, 90, i9);
        this.C4 = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.Aa, 16));
        this.D4 = new o0(w1Var, g1Var, this, 92, i9);
        this.E4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.f40354e, this.p, this.o, 19));
        int i10 = 4;
        this.F4 = new o0(w1Var, g1Var, this, 0, i10);
        this.G4 = m0.m(w1Var, g1Var, this, 95);
        this.H4 = m0.m(w1Var, g1Var, this, 96);
        this.I4 = m0.m(w1Var, g1Var, this, 97);
        this.J4 = m0.m(w1Var, g1Var, this, 98);
        this.K4 = new o0(w1Var, g1Var, this, 99, i10);
        this.L4 = m0.m(w1Var, g1Var, this, 94);
        this.M4 = new o0(w1Var, g1Var, this, 93, i10);
    }

    public static void a(u0 u0Var, in.swiggy.android.feature.listing.factories.c cVar) {
        cVar.W = (in.swiggy.android.apputils.d0) u0Var.b.l3.get();
    }

    public static void b(u0 u0Var, in.swiggy.android.mxn.instamart.crossitems.b bVar) {
        w1 w1Var = u0Var.b;
        in.swiggy.android.instamart.api.b bVarG = w1Var.G();
        in.swiggy.android.tejas.commons.transformers.c cVar = (in.swiggy.android.tejas.commons.transformers.c) u0Var.w.get();
        w1 w1Var2 = u0Var.b;
        bVar.f59789a = new androidx.camera.core.imagecapture.k(bVarG, new in.swiggy.android.instamart.transformers.b(cVar, (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), (in.swiggy.android.tejas.api.c) u0Var.x.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(false, 3));
        bVar.b = (in.swiggy.android.imCart.y) w1Var.E3.get();
        bVar.f59790c = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
        bVar.f59791d = (in.swiggy.android.viewmodelfactoryutils.l) u0Var.f40354e.get();
        bVar.f59792e = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
        bVar.f59793f = (IFeatureFlags) w1Var.f40463h.get();
        bVar.f59794g = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) u0Var.C.get();
        bVar.f59795h = (String) u0Var.f40355f.get();
    }

    public static void c(u0 u0Var, in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h hVar) {
        hVar.v = dagger.internal.b.a(u0Var.f40354e);
        w1 w1Var = u0Var.b;
        hVar.w = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
        hVar.x = (in.swiggy.android.repositories.listing.d) w1Var.G7.get();
        hVar.y = (dagger.b) u0Var.o4.f27364a;
        hVar.z = dagger.internal.b.a(u0Var.y);
        hVar.A = dagger.internal.b.a(u0Var.z4);
        hVar.B = dagger.internal.b.a(w1Var.r);
        hVar.C = dagger.internal.b.a(u0Var.B4);
        hVar.D = dagger.internal.b.a(w1Var.E3);
        hVar.E = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        hVar.F = (dagger.b) u0Var.F.f27364a;
        hVar.G = dagger.internal.b.a(u0Var.C4);
        hVar.H = dagger.internal.b.a(w1Var.o);
        hVar.I = dagger.internal.b.a(u0Var.D4);
        hVar.J = (dagger.b) u0Var.E4.f27364a;
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d d() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final void e() {
        w1 w1Var = this.b;
        this.v3 = in.swiggy.android.compose.screen.host.o6.z(w1Var.N, w1Var.r, w1Var.t);
        this.w3 = k0.l(w1Var.r, w1Var.N);
        this.x3 = k0.m(w1Var.r, w1Var.N, w1Var.t);
        this.y3 = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.z3 = m0.g(w1Var.N, w1Var.r, w1Var.u5);
        this.A3 = l0.z(w1Var.N, w1Var.r);
        g1 g1Var = this.f40352c;
        this.B3 = dagger.internal.b.b(new o0(w1Var, g1Var, this.f40353d, 74, 4));
        dagger.internal.c cVarV = k0.v(w1Var.N, w1Var.r);
        this.C3 = cVarV;
        dagger.internal.c cVar = this.v3;
        dagger.internal.c cVar2 = this.w3;
        dagger.internal.c cVar3 = this.x3;
        dagger.internal.c cVar4 = this.y3;
        dagger.internal.c cVar5 = this.z3;
        dagger.internal.c cVar6 = this.A3;
        v1 v1Var = w1Var.r;
        dagger.internal.e eVar = w1Var.f40459d;
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var2 = w1Var.K7;
        v1 v1Var3 = w1Var.L7;
        dagger.internal.e eVar2 = w1Var.g3;
        dagger.internal.e eVar3 = w1Var.s3;
        dagger.internal.e eVar4 = w1Var.f40463h;
        this.D3 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.t3, this.u3, cVar, cVar2, cVar3, cVar4, cVar5, cVar6, v1Var, eVar, aVar, v1Var2, v1Var3, eVar2, eVar3, eVar4, this.A, this.B3, this.I2, cVarV, w1Var.G7, eVar4, w1Var.f40467l));
        dagger.internal.c cVar7 = this.v3;
        dagger.internal.c cVar8 = this.w3;
        dagger.internal.c cVar9 = this.x3;
        dagger.internal.c cVar10 = this.y3;
        dagger.internal.c cVar11 = this.z3;
        dagger.internal.c cVar12 = this.A3;
        v1 v1Var4 = w1Var.r;
        dagger.internal.e eVar5 = w1Var.f40459d;
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var5 = w1Var.K7;
        v1 v1Var6 = w1Var.L7;
        dagger.internal.e eVar6 = w1Var.g3;
        dagger.internal.e eVar7 = w1Var.s3;
        dagger.internal.e eVar8 = w1Var.f40463h;
        this.E3 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.t3, this.u3, cVar7, cVar8, cVar9, cVar10, cVar11, cVar12, v1Var4, eVar5, aVar2, v1Var5, v1Var6, eVar6, eVar7, eVar8, this.B3, this.I2, this.C3, w1Var.G7, eVar8, w1Var.f40467l, aVar2, 0));
        dagger.internal.c cVar13 = this.v3;
        dagger.internal.c cVar14 = this.w3;
        dagger.internal.c cVar15 = this.x3;
        dagger.internal.c cVar16 = this.y3;
        dagger.internal.c cVar17 = this.z3;
        dagger.internal.c cVar18 = this.A3;
        v1 v1Var7 = w1Var.r;
        dagger.internal.e eVar9 = w1Var.f40459d;
        dagger.internal.a aVar3 = w1Var.N;
        v1 v1Var8 = w1Var.K7;
        v1 v1Var9 = w1Var.L7;
        dagger.internal.e eVar10 = w1Var.g3;
        dagger.internal.e eVar11 = w1Var.s3;
        dagger.internal.e eVar12 = w1Var.f40463h;
        this.F3 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.t3, this.u3, cVar13, cVar14, cVar15, cVar16, cVar17, cVar18, v1Var7, eVar9, aVar3, v1Var8, v1Var9, eVar10, eVar11, eVar12, this.B3, this.I2, this.C3, w1Var.G7, eVar12, w1Var.f40467l, aVar3, 1));
        v1 v1Var10 = w1Var.r;
        dagger.internal.e eVar13 = w1Var.t;
        v1 v1Var11 = w1Var.l3;
        dagger.internal.e eVar14 = this.f40359j;
        this.G3 = l0.n(eVar13, eVar14, v1Var10, v1Var11);
        this.H3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(this.t3, this.u3, this.v3, this.w3, this.x3, this.y3, this.z3, this.A3, w1Var.r, w1Var.f40459d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.g3, w1Var.s3, w1Var.f40463h, this.A, this.B3, 1));
        this.I3 = l0.l(w1Var.t, eVar14, w1Var.r);
        this.J3 = m0.c(w1Var.N, g1Var.X, this.O);
        this.K3 = k0.u(w1Var.N, g1Var.X);
        v1 v1Var12 = w1Var.u5;
        this.L3 = l0.e(w1Var.N, g1Var.X, v1Var12, w1Var.r);
        v1 v1Var13 = w1Var.u5;
        this.M3 = l0.e(w1Var.N, g1Var.X, v1Var13, w1Var.r);
        this.N3 = in.swiggy.android.compose.screen.host.o6.h(w1Var.N, w1Var.r, g1Var.X);
        this.O3 = l0.f(w1Var.N, w1Var.r);
        this.P3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.r, this.O, g1Var.X, this.f40357h, 4));
        this.Q3 = k0.d(w1Var.N, w1Var.t, w1Var.u5, w1Var.r);
        this.R3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.f40460e, w1Var.r, w1Var.U7, g1Var.X, 12));
        this.S3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.c0, this.f40359j, 5));
        this.T3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.c0, this.f40359j, 5));
    }

    public final void f() {
        w1 w1Var = this.b;
        this.U3 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.c0, this.f40359j, w1Var.K7, this.f40354e, w1Var.H7, this.o));
        v1 v1Var = w1Var.r;
        dagger.internal.e eVar = w1Var.t;
        v1 v1Var2 = w1Var.u5;
        dagger.internal.a aVar = w1Var.N;
        g1 g1Var = this.f40352c;
        this.V3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(v1Var, eVar, v1Var2, aVar, g1Var.X, w1Var.f40463h, 18));
        v1 v1Var3 = w1Var.r;
        this.W3 = m0.e(w1Var.N, w1Var.t, g1Var.X, v1Var3, w1Var.u5);
        v1 v1Var4 = w1Var.r;
        this.X3 = l0.d(w1Var.N, w1Var.t, g1Var.X, v1Var4, w1Var.u5);
        u0 u0Var = this.f40353d;
        this.Y3 = k0.k(dagger.internal.f.a(new o0(w1Var, g1Var, u0Var, 75, 4)), w1Var.o, w1Var.r, w1Var.N, g1Var.X);
        o0 o0Var = new o0(w1Var, g1Var, u0Var, 76, 4);
        this.Z3 = o0Var;
        dagger.internal.e eVar2 = w1Var.v;
        v1 v1Var5 = w1Var.w7;
        dagger.internal.e eVar3 = w1Var.x1;
        v1 v1Var6 = w1Var.m3;
        dagger.internal.e eVar4 = w1Var.I5;
        dagger.internal.e eVar5 = w1Var.o;
        dagger.internal.e eVar6 = w1Var.f40459d;
        v1 v1Var7 = w1Var.r;
        dagger.internal.a aVar2 = w1Var.N;
        dagger.internal.e eVar7 = w1Var.t;
        this.a4 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar2, v1Var5, eVar3, v1Var6, eVar4, eVar5, eVar6, v1Var7, v1Var7, aVar2, eVar7, eVar7, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, g1Var.X, o0Var, w1Var.Y, 1));
        this.b4 = l0.m(g1Var.X, w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d);
        this.c4 = k0.t(w1Var.N);
        this.d4 = k0.z(w1Var.r, w1Var.t);
        this.e4 = m0.m(w1Var, g1Var, u0Var, 78);
        this.f4 = new o0(w1Var, g1Var, u0Var, 77, 4);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.f40467l, w1Var.N, w1Var.f40466k, w1Var.r, w1Var.f40463h, w1Var.Y, w1Var.f40459d, w1Var.K7, w1Var.L7, w1Var.o, w1Var.f40465j, w1Var.s3, 1));
        this.g4 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(this.f40355f, (dagger.internal.e) w1Var.r, w1Var.t, (dagger.internal.e) w1Var.N, g1Var.X, (dagger.internal.e) this.d4, (dagger.internal.e) this.f4, cVarA, w1Var.f40466k, (dagger.internal.e) w1Var.Z, w1Var.f40463h, this.f40359j));
        this.h4 = l0.c(w1Var.N, w1Var.Y, w1Var.H7);
        dagger.internal.e eVar8 = w1Var.v;
        v1 v1Var8 = w1Var.w7;
        dagger.internal.e eVar9 = w1Var.x1;
        v1 v1Var9 = w1Var.m3;
        dagger.internal.e eVar10 = w1Var.I5;
        dagger.internal.e eVar11 = w1Var.o;
        dagger.internal.e eVar12 = w1Var.f40459d;
        v1 v1Var10 = w1Var.r;
        dagger.internal.a aVar3 = w1Var.N;
        dagger.internal.e eVar13 = w1Var.t;
        this.i4 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar8, v1Var8, eVar9, v1Var9, eVar10, eVar11, eVar12, v1Var10, v1Var10, aVar3, eVar13, eVar13, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, g1Var.X, this.Z3, w1Var.Y, 1));
        dagger.internal.c cVarT = l0.t(w1Var.L7, w1Var.K7, g1Var.T);
        dagger.internal.a aVar4 = w1Var.N;
        this.j4 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(aVar4, g1Var.X, this.x1, this.t2, cVarT, this.f40354e, w1Var.s9, w1Var.f40466k, w1Var.f40465j, w1Var.l3, this.f40357h, w1Var.u5, aVar4, w1Var.t9, w1Var.f40459d));
        this.k4 = l0.b(w1Var.N, g1Var.X);
        this.l4 = m0.b(w1Var.N, g1Var.X);
        this.m4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, this.p3, g1Var.X, w1Var.f40459d, w1Var.t, w1Var.r, 6));
        this.n4 = dagger.internal.b.b(new o0(w1Var, g1Var, u0Var, 68, 4));
    }

    public final in.swiggy.android.listingkit.utils.h g() {
        return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final in.swiggy.android.widget.instamart.item.dependencies.a h() {
        w1 w1Var = this.b;
        return new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), this.z, (IFeatureFlags) w1Var.f40463h.get(), dagger.internal.b.a(w1Var.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), this.A, w1Var.P0(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), w1Var.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), dagger.internal.b.a(w1Var.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) this.B.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), w1Var.n0(), w1Var.H(), w1Var.J0(), (in.swiggy.android.imCart.u) w1Var.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40352c.X.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var.y9.get(), w1Var.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get());
    }

    public final in.swiggy.android.instamart.alerts.b i() {
        return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        SplitPageOverlayFragment splitPageOverlayFragment = (SplitPageOverlayFragment) obj;
        g1 g1Var = this.f40352c;
        splitPageOverlayFragment.O = (dagger.android.c) g1Var.K.get();
        splitPageOverlayFragment.Q = this.F4;
        w1 w1Var = this.b;
        splitPageOverlayFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        splitPageOverlayFragment.Y = dagger.internal.b.a(w1Var.E2);
        splitPageOverlayFragment.x1 = dagger.internal.b.a(w1Var.Ba);
        splitPageOverlayFragment.y1 = dagger.internal.b.a(w1Var.r);
        splitPageOverlayFragment.A1 = dagger.internal.b.a(this.M4);
        splitPageOverlayFragment.C1 = dagger.internal.b.a(this.G);
        splitPageOverlayFragment.T1 = dagger.internal.b.a(g1Var.W);
        splitPageOverlayFragment.U1 = dagger.internal.b.a(w1Var.db);
    }

    public final in.swiggy.android.listingkit.utils.k j() {
        return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final Map k() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
        in.swiggy.android.dovoucher.factory.a aVar = new in.swiggy.android.dovoucher.factory.a(0);
        aVar.b = (dagger.b) this.q2.f27364a;
        in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA, GridSkuCollectionsSection.class, aVar);
        bVarN.f73057c = (dagger.b) this.s2.f27364a;
        w1 w1Var = this.b;
        bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        n0VarA.b(GridDishFirstSection.class, bVarN);
        in.swiggy.android.widget.grid.meals.b bVar = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
        bVar.f72382c = (dagger.b) this.u2.f27364a;
        in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA, GridMealsSection.class, bVar);
        aVarV.b = (dagger.b) this.w2.f27364a;
        in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
        aVarW.b = (dagger.b) this.x2.f27364a;
        aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA, GridSimilarRestaurantSection.class, aVarW);
        aVarA.f72949a = (dagger.b) this.z2.f27364a;
        aVarA.b = (dagger.b) this.A2.f27364a;
        aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        aVarA.f72957j = (SharedPreferences) w1Var.f40459d.get();
        in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
        aVarJ.b = (dagger.b) this.B2.f27364a;
        n0VarA.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
        in.swiggy.android.mvvm.h hVarC = da.c(w1Var);
        o0 o0Var = this.C;
        n0VarA.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(hVarC, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get()));
        n0VarA.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get()));
        n0VarA.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), da.c(w1Var)));
        n0VarA.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), 0));
        g1 g1Var = this.f40352c;
        n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), g()));
        n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), g()));
        n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), 1));
        n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
        n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(d(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), (dagger.b) this.x1.f27364a));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
        return n0VarA.a();
    }

    public final Map l() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(15);
        n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
        return n0VarA.a();
    }

    public final Map m() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(6);
        in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
        w1 w1Var = this.b;
        aVar.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVar.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVar.f79389c = (IFeatureFlags) w1Var.f40463h.get();
        aVar.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
        aVar.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        g1 g1Var = this.f40352c;
        aVar.f79392f = (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get();
        aVar.f79394h = (io.reactivex.internal.disposables.a) this.f40357h.get();
        aVar.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVar.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVar.f79397k = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVar.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get();
        aVar.f79399m = (io.reactivex.processors.b) this.f40358i.get();
        aVar.n = dagger.internal.b.a(w1Var.y9);
        aVar.o = (in.swiggy.android.mndutils.interfaces.p) g1Var.W.get();
        aVar.p = (SharedPreferences) w1Var.f40459d.get();
        aVar.f79393g = (in.swiggy.android.listingkit.handlers.a) this.f40359j.get();
        n0VarA.b(DinersoneRestaurantEntity.class, aVar);
        n0VarA.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) this.f40355f.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), dagger.internal.b.a(this.f40354e), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.handlers.b) this.f40360k.get()));
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        in.swiggy.android.menucommons.datamodel.h1 h1Var = (in.swiggy.android.menucommons.datamodel.h1) g1Var.p1.get();
        dagger.internal.e eVar = this.f40361l;
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a(kVar, cVar, h1Var, (in.swiggy.android.menu.impl.a) eVar.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), dagger.internal.b.a(this.o)));
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.menu.impl.a) eVar.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get()));
        return n0VarA.a();
    }

    public final Set n() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) this.O2.f27364a));
    }

    public final Set o() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) this.T2.f27364a));
    }

    public final Set p() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) this.S2.f27364a));
    }

    public final Set q() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) this.N2.f27364a));
    }

    public final Set r() {
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (dagger.b) this.U2.f27364a, (dagger.b) this.V2.f27364a));
    }

    public final Set s() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) this.M2.f27364a));
    }

    public final Set t() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) this.W2.f27364a, (dagger.b) this.X2.f27364a));
    }

    public final Set u() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) this.R2.f27364a));
    }

    public final Set v() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) this.b3.f27364a));
    }

    public final Set w() {
        return ImmutableSet.s((in.swiggy.android.viewmodelfactoryutils.e) this.Q.get(), (in.swiggy.android.viewmodelfactoryutils.e) this.c3.get(), (in.swiggy.android.viewmodelfactoryutils.e) this.i3.get(), (in.swiggy.android.viewmodelfactoryutils.e) this.n4.get());
    }

    public final Set x() {
        return ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]);
    }
}
