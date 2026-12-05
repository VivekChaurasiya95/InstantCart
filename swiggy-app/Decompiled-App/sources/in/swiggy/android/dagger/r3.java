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
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class r3 implements dagger.android.b {
    public final dagger.internal.c A;
    public final dagger.internal.c A0;
    public final dagger.internal.c A1;
    public final dagger.internal.c A2;
    public dagger.internal.c A3;
    public final dagger.internal.e A4;
    public final dagger.internal.e B;
    public final dagger.internal.c B2;
    public dagger.internal.c B3;
    public final dagger.internal.e B4;
    public final dagger.internal.e C;
    public final dagger.internal.c C0;
    public final dagger.internal.c C1;
    public final dagger.internal.e C2;
    public dagger.internal.c C3;
    public final dagger.internal.e C4;
    public final dagger.internal.c D;
    public final dagger.internal.e D2;
    public dagger.internal.c D3;
    public final dagger.internal.e D4;
    public final dagger.internal.c E;
    public final dagger.internal.e E2;
    public dagger.internal.c E3;
    public final dagger.internal.e E4;
    public final dagger.internal.c F;
    public final dagger.internal.e F2;
    public dagger.internal.e F3;
    public final dagger.internal.e F4;
    public final dagger.internal.c G;
    public final dagger.internal.c G2;
    public dagger.internal.c G3;
    public final dagger.internal.e G4;
    public final dagger.internal.e H;
    public final dagger.internal.c H2;
    public dagger.internal.e H3;
    public final dagger.internal.e H4;
    public final dagger.internal.e I;
    public final dagger.internal.c I2;
    public dagger.internal.e I3;
    public final dagger.internal.e I4;
    public final dagger.internal.c J;
    public final dagger.internal.e J2;
    public final dagger.internal.e J3;
    public final dagger.internal.e J4;
    public final dagger.internal.c K;
    public final dagger.internal.c K2;
    public final dagger.internal.e K3;
    public final dagger.internal.e K4;
    public final dagger.internal.c L;
    public final dagger.internal.c L2;
    public final dagger.internal.e L3;
    public final dagger.internal.c M;
    public final dagger.internal.c M2;
    public final dagger.internal.c M3;
    public final dagger.internal.c N;
    public final dagger.internal.c N2;
    public final dagger.internal.c N3;
    public final dagger.internal.c O;
    public final dagger.internal.c O2;
    public final dagger.internal.c O3;
    public final dagger.internal.c P;
    public final dagger.internal.c P2;
    public final dagger.internal.e P3;
    public final dagger.internal.c Q;
    public final dagger.internal.c Q2;
    public final dagger.internal.e Q3;
    public final dagger.internal.c R;
    public final dagger.internal.c R2;
    public final dagger.internal.e R3;
    public final dagger.internal.c S;
    public final dagger.internal.c S2;
    public final dagger.internal.e S3;
    public final dagger.internal.c T;
    public final dagger.internal.c T1;
    public dagger.internal.c T2;
    public final dagger.internal.e T3;
    public final dagger.internal.c U;
    public final dagger.internal.c U1;
    public dagger.internal.c U2;
    public final dagger.android.b U3;
    public final dagger.internal.c V;
    public final dagger.internal.c V1;
    public dagger.internal.e V2;
    public final dagger.internal.c W;
    public final dagger.internal.c W1;
    public dagger.internal.c W2;
    public final dagger.internal.e W3;
    public final dagger.internal.c X;
    public final dagger.internal.c X1;
    public dagger.internal.c X2;
    public final dagger.internal.e X3;
    public final dagger.internal.c Y;
    public final dagger.internal.c Y1;
    public dagger.internal.c Y2;
    public final dagger.internal.e Y3;
    public final dagger.internal.c Z;
    public final dagger.internal.c Z1;
    public dagger.internal.c Z2;
    public final dagger.internal.e Z3;
    public final dagger.internal.c a2;
    public dagger.internal.c a3;
    public final dagger.internal.e a4;
    public final SplitPageOverlayFragment b;
    public final dagger.internal.c b2;
    public dagger.internal.c b3;
    public final dagger.internal.e b4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w1 f40227c;
    public final dagger.internal.c c0;
    public final dagger.internal.c c1;
    public final dagger.internal.c c2;
    public dagger.internal.c c3;
    public final dagger.internal.e c4;
    public final dagger.internal.c d2;
    public dagger.internal.c d3;
    public final dagger.internal.e d4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40229e;
    public final dagger.internal.c e1;
    public final dagger.internal.c e2;
    public dagger.internal.c e3;
    public final dagger.internal.e e4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40230f;
    public final dagger.internal.e f2;
    public dagger.internal.c f3;
    public final dagger.internal.e f4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40231g;
    public final dagger.internal.c g1;
    public final dagger.internal.c g2;
    public dagger.internal.c g3;
    public final dagger.internal.e g4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40232h;
    public final dagger.internal.c h2;
    public dagger.internal.c h3;
    public final dagger.internal.e h4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40233i;
    public final dagger.internal.c i2;
    public dagger.internal.c i3;
    public final dagger.internal.e i4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40234j;
    public final dagger.internal.c j2;
    public dagger.internal.c j3;
    public final dagger.internal.e j4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.c f40235k;
    public final dagger.internal.c k2;
    public dagger.internal.c k3;
    public final dagger.internal.e k4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.c f40236l;
    public final dagger.internal.c l2;
    public dagger.internal.c l3;
    public final dagger.internal.e l4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.c f40237m;
    public final dagger.internal.c m2;
    public dagger.internal.c m3;
    public final dagger.internal.e m4;
    public final dagger.internal.c n;
    public final dagger.internal.c n2;
    public dagger.internal.c n3;
    public final dagger.internal.e n4;
    public final dagger.internal.c o;
    public final dagger.internal.c o2;
    public dagger.internal.c o3;
    public final dagger.internal.e o4;
    public final dagger.internal.e p;
    public final dagger.internal.c p0;
    public final dagger.internal.c p1;
    public final dagger.internal.c p2;
    public dagger.internal.c p3;
    public final dagger.internal.e p4;
    public final dagger.internal.e q;
    public final dagger.internal.c q2;
    public dagger.internal.c q3;
    public final dagger.internal.e q4;
    public final dagger.internal.e r;
    public final dagger.internal.c r2;
    public dagger.internal.c r3;
    public final dagger.internal.e r4;
    public final dagger.internal.e s;
    public final dagger.internal.c s2;
    public dagger.internal.c s3;
    public final dagger.internal.e s4;
    public final dagger.internal.c t;
    public final dagger.internal.c t2;
    public dagger.internal.c t3;
    public final dagger.internal.e t4;
    public final dagger.internal.e u;
    public final dagger.internal.c u2;
    public dagger.internal.c u3;
    public final dagger.internal.e u4;
    public final dagger.internal.e v;
    public final dagger.internal.c v2;
    public dagger.internal.c v3;
    public final dagger.internal.e v4;
    public final dagger.internal.c w;
    public final dagger.internal.e w2;
    public dagger.internal.c w3;
    public final dagger.internal.e w4;
    public final dagger.internal.c x;
    public final dagger.internal.c x1;
    public final dagger.internal.c x2;
    public dagger.internal.e x3;
    public dagger.internal.e x4;
    public final dagger.internal.c y;
    public final dagger.internal.c y1;
    public final dagger.internal.c y2;
    public dagger.internal.c y3;
    public dagger.internal.e y4;
    public final dagger.internal.e z;
    public final dagger.internal.c z2;
    public dagger.internal.c z3;
    public final dagger.internal.e z4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40226a = 0;
    public final dagger.android.b V3 = this;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.a f40228d = new dagger.internal.a();

    public r3(w1 w1Var, w3 w3Var, SplitPageOverlayFragment splitPageOverlayFragment) {
        this.f40227c = w1Var;
        this.U3 = w3Var;
        this.b = splitPageOverlayFragment;
        this.f40229e = j4.g(w1Var, w3Var, this, 4);
        this.f40230f = j4.g(w1Var, w3Var, this, 6);
        this.f40231g = j4.g(w1Var, w3Var, this, 5);
        this.f40232h = j4.g(w1Var, w3Var, this, 7);
        this.f40233i = j4.g(w1Var, w3Var, this, 8);
        this.f40234j = j4.g(w1Var, w3Var, this, 9);
        int i2 = 13;
        this.W3 = new f3(w1Var, w3Var, this, 11, i2);
        this.X3 = new f3(w1Var, w3Var, this, 12, i2);
        this.Y3 = new f3(w1Var, w3Var, this, 10, i2);
        this.Z3 = new f3(w1Var, w3Var, this, 3, i2);
        this.f40235k = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.t, w1Var.r, w1Var.N, w1Var.v, 0));
        this.f40236l = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.t, w1Var.N, 1));
        int i3 = 0;
        this.f40237m = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.t, w1Var.N, i3));
        this.n = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.t, w1Var.N, w1Var.r, i3));
        v1 v1Var = w1Var.r;
        this.o = l0.B(w1Var.t, w1Var.f40463h, v1Var, w1Var.f40467l);
        int i4 = 13;
        this.a4 = new f3(w1Var, w3Var, this, 13, i4);
        this.p = dagger.internal.f.a(new f3(w1Var, w3Var, this, 15, i4));
        this.q = dagger.internal.f.a(new f3(w1Var, w3Var, this, 16, i4));
        this.b4 = new f3(w1Var, w3Var, this, 14, i4);
        this.c4 = new f3(w1Var, w3Var, this, 19, i4);
        this.r = j4.g(w1Var, w3Var, this, 20);
        this.d4 = new f3(w1Var, w3Var, this, 21, i4);
        this.e4 = new f3(w1Var, w3Var, this, 18, i4);
        this.f4 = new f3(w1Var, w3Var, this, 17, i4);
        this.s = j4.g(w1Var, w3Var, this, 22);
        this.t = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
        this.u = j4.g(w1Var, w3Var, this, 23);
        this.g4 = new f3(w1Var, w3Var, this, 24, i4);
        this.h4 = new f3(w1Var, w3Var, this, 25, i4);
        dagger.internal.e eVarG = j4.g(w1Var, w3Var, this, 26);
        this.v = eVarG;
        this.w = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.t(this.f40228d, (f3) this.Z3, this.f40235k, this.f40236l, this.f40237m, this.n, this.o, w1Var.r, w1Var.pb, (f3) this.a4, (f3) this.b4, w1Var.E3, w1Var.v, w1Var.G7, (f3) this.f4, this.s, w1Var.Y, this.t, w1Var.o, w1Var.l3, this.u, (f3) this.e4, w1Var.t, (f3) this.Y3, w1Var.N, (f3) this.g4, (f3) this.h4, eVarG));
        this.x = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, this.u, w3Var.f40485f, w1Var.o, this.r, 3));
        f3 f3Var = new f3(w1Var, w3Var, this, 27, 13);
        this.i4 = f3Var;
        this.y = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.r, w1Var.t, f3Var, w1Var.Z, 22));
        dagger.internal.e eVarG2 = j4.g(w1Var, w3Var, this, 28);
        this.z = eVarG2;
        this.A = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.N, w1Var.K7, w1Var.L7, eVarG2, 13));
        this.B = dagger.internal.b.b(new f3(w1Var, w3Var, this, 2, 13));
        this.C = j4.g(w1Var, w3Var, this, 30);
        this.D = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.z, (f3) this.i4, w3Var.f40487h, this.r, w1Var.L9, 12));
        int i5 = 2;
        this.E = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.z, (f3) this.i4, w3Var.f40487h, this.r, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.f40233i, this.v, i5));
        this.F = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.z, (f3) this.i4, w3Var.f40487h, this.r, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.f40233i, this.v, i5));
        this.G = dagger.internal.c.a(dagger.internal.d.a());
        this.H = j4.g(w1Var, w3Var, this, 31);
        this.I = j4.g(w1Var, w3Var, this, 32);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11));
        this.J = cVarA;
        this.K = k0.h(in.swiggy.android.compose.screen.host.o6.k(cVarA, w1Var.N, w1Var.f40459d, w3Var.f40486g), w1Var.r);
        f3 f3Var2 = new f3(w1Var, w3Var, this, 33, 13);
        this.j4 = f3Var2;
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, f3Var2, this.f40233i, w3Var.f40486g, w1Var.Q, 2));
        this.L = cVarA2;
        this.M = k0.f(cVarA2);
        int i6 = 13;
        this.k4 = new f3(w1Var, w3Var, this, 34, i6);
        f3 f3Var3 = new f3(w1Var, w3Var, this, 35, i6);
        f3 f3Var4 = new f3(w1Var, w3Var, this, 36, i6);
        this.l4 = f3Var4;
        f3 f3Var5 = new f3(w1Var, w3Var, this, 37, i6);
        this.m4 = f3Var5;
        f3 f3Var6 = new f3(w1Var, w3Var, this, 38, i6);
        f3 f3Var7 = new f3(w1Var, w3Var, this, 39, i6);
        this.n4 = f3Var7;
        f3 f3Var8 = new f3(w1Var, w3Var, this, 40, i6);
        this.o4 = f3Var8;
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(f3Var3, f3Var4, w1Var.L7, w3Var.f40486g, f3Var5, w1Var.U7, w1Var.f40465j, f3Var6, f3Var7, f3Var8, this.f40232h, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, 1));
        this.N = cVarA3;
        this.O = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0((f3) this.k4, cVarA3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, w3Var.f40486g, w1Var.l3, this.f40233i, 3));
        int i7 = 3;
        this.P = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0((f3) this.k4, this.N, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, w3Var.f40486g, w1Var.l3, this.f40233i, i7));
        dagger.internal.c cVarA4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0((f3) this.k4, this.N, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, w3Var.f40486g, w1Var.l3, this.f40233i, i7));
        this.Q = cVarA4;
        this.R = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.O, this.P, cVarA4));
        this.S = l0.j(w1Var.t);
        this.T = l0.p(w1Var.G5);
        this.U = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.z, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.r, 2));
        dagger.internal.c cVarA5 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, new f3(w1Var, w3Var, this, 41, 13), this.z, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.V = cVarA5;
        this.W = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.U, cVarA5, new f3(w1Var, w3Var, this, 42, 13), w1Var.Ra, w1Var.f40463h));
        this.X = k0.o(w1Var.l3, this.f40232h, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.Y = cVarI;
        this.Z = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, (f3) this.k4, this.U, this.V, this.X, this.N, w1Var.K7, w3Var.f40485f, w1Var.L7, cVarI, w1Var.s3));
        this.c0 = dagger.internal.c.a(dagger.internal.d.a());
        this.p0 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.f40232h);
        this.A0 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.f40232h);
        this.C0 = l0.A(this.r);
        this.p4 = new f3(w1Var, w3Var, this, 43, 13);
        dagger.internal.c cVarO = l0.o(w3Var.f40486g, w1Var.r, w1Var.N, w3Var.f40488i, w3Var.f40489j);
        v1 v1Var2 = w1Var.r;
        f3 f3Var9 = (f3) this.p4;
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.e eVar2 = w1Var.r9;
        dagger.internal.e eVar3 = this.f40231g;
        dagger.internal.c cVarA6 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var2, f3Var9, eVar, eVar2, eVar3, w1Var.o, w3Var.f40486g, eVar3, cVarO, w3Var.f40490k, w3Var.f40491l, w1Var.N, w1Var.j9, this.f40233i, 1));
        this.c1 = cVarA6;
        this.e1 = k0.C(cVarA6);
        this.g1 = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, j4.g(w1Var, w3Var, this, 44), w3Var.f40492m, 8)));
        this.p1 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.r);
        this.x1 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, (f3) this.d4, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), w3Var.p))), w1Var.K7, w1Var.L7, w1Var.N);
        this.y1 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, w3Var.f40486g, w1Var.o, w1Var.l3, 1));
        this.A1 = l0.g(this.y1, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, w3Var.f40486g, w1Var.o, w1Var.l3, 0)));
        dagger.internal.c cVarX = k0.x(w1Var.t);
        this.C1 = cVarX;
        int i8 = 13;
        this.T1 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, w3Var.f40490k, w1Var.o, w3Var.f40486g, this.f40231g, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, w3Var.f40488i, w1Var.s3, cVarX, new f3(w1Var, w3Var, this, 46, i8), new f3(w1Var, w3Var, this, 47, i8), new f3(w1Var, w3Var, this, 48, i8), new f3(w1Var, w3Var, this, 49, i8), (f3) this.l4, (f3) this.o4, (f3) this.m4, w1Var.f40465j, (f3) this.n4, w1Var.o9, w1Var.p9, w1Var.H5, w3Var.r, w3Var.f40489j, this.r, this.f40233i, new f3(w1Var, w3Var, this, 50, i8)));
        f3 f3Var10 = new f3(w1Var, w3Var, this, 51, 13);
        this.q4 = f3Var10;
        this.U1 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, f3Var10, this.C1, w3Var.r, 1));
        int i9 = 13;
        this.r4 = new f3(w1Var, w3Var, this, 53, i9);
        this.V1 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, w3Var.f40486g, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.C1, new f3(w1Var, w3Var, this, 52, i9), 5));
        this.W1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.C1, new f3(w1Var, w3Var, this, 54, 13), 6));
        dagger.internal.c cVar = m6.f40001a;
        f3 f3Var11 = new f3(w1Var, w3Var, this, 55, 13);
        this.s4 = f3Var11;
        this.X1 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, w3Var.f40486g, this.f40231g, w1Var.f40463h, this.C1, w1Var.s3, w1Var.f40465j, (f3) this.r4, cVar, f3Var11, 6));
        this.Y1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0((f3) this.j4, w1Var.o, w3Var.f40486g, w1Var.r9, this.f40231g, (f3) this.r4, this.C1, w1Var.f40463h, (f3) this.s4, w3Var.f40487h, 4));
        this.Z1 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, (f3) this.j4, w1Var.o, w3Var.f40486g, this.f40231g, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, w3Var.f40485f, this.C1, this.f40232h, w1Var.ab, this.f40233i, new f3(w1Var, w3Var, this, 56, 13), 3));
        this.a2 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.K, this.M, this.R, this.S, this.T, this.W, this.Z, this.c0, this.p0, this.A0, this.C0, this.e1, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.g1, w1Var.E3, this.p1, this.x1, w3Var.f40486g, w1Var.I, w1Var.f40463h, this.Y, new f3(w1Var, w3Var, this, 45, 13), w1Var.l3, this.r, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.z);
        this.b2 = cVarH;
        this.c2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.f40231g, this.D, w3Var.f40486g, w3Var.f40485f, this.a2, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.d2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.z, (f3) this.i4, w3Var.f40487h, this.r, w1Var.L9, 12));
        dagger.internal.c cVarA7 = dagger.internal.c.a(dagger.internal.d.a());
        f3 f3Var12 = new f3(w1Var, w3Var, this, 57, 13);
        this.t4 = f3Var12;
        this.e2 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.a2, cVarA7, w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, (f3) this.h4, f3Var12, w1Var.Y, (f3) this.i4, this.r, this.v, w3Var.f40487h, 1));
        this.f2 = j4.g(w1Var, w3Var, this, 58);
        this.g2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, (f3) this.W3, w1Var.N, w1Var.r, w3Var.f40486g, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, (f3) this.e4, w1Var.I, w1Var.La, this.r, 1));
        this.h2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, w3Var.f40486g, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, (f3) this.e4, (f3) this.W3, new f3(w1Var, w3Var, this, 59, 13), this.r, this.v, 2));
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var3 = w1Var.r;
        this.i2 = in.swiggy.android.compose.screen.host.o6.e(aVar, this.N, this.v, this.r, v1Var3);
        this.j2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, w3Var.f40486g, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, (f3) this.e4, (f3) this.W3, w1Var.f40463h, this.r, this.v, 3));
        v1 v1Var4 = w1Var.K7;
        this.k2 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var4);
        v1 v1Var5 = w1Var.K7;
        this.l2 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, w3Var.f40486g, v1Var5, w1Var.r);
        int i10 = 13;
        f3 f3Var13 = new f3(w1Var, w3Var, this, 60, i10);
        this.u4 = f3Var13;
        f3 f3Var14 = new f3(w1Var, w3Var, this, 61, i10);
        this.v4 = f3Var14;
        this.m2 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(f3Var13, f3Var14, w1Var.r, 18)), w1Var.r);
        this.n2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p((f3) this.u4, (f3) this.v4, w1Var.N, 17));
        this.o2 = in.swiggy.android.compose.screen.host.o6.d(w1Var.N);
        this.p2 = in.swiggy.android.compose.screen.host.o6.l(w3Var.f40486g);
        this.q2 = in.swiggy.android.compose.screen.host.o6.l(w3Var.f40486g);
        int i11 = 8;
        this.r2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, w3Var.f40485f, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i11));
        this.s2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, w3Var.f40485f, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i11));
        this.w4 = new f3(w1Var, w3Var, this, 62, 13);
        this.t2 = dagger.internal.c.a(dagger.internal.d.a());
        this.u2 = com.swiggy.assure.v1.x0.i(w1Var.r, w1Var.N, this.r);
        this.v2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.K7, w1Var.E3, w1Var.N, w3Var.f40486g, w1Var.I, this.r, 9));
        this.w2 = dagger.internal.b.b(new f3(w1Var, w3Var, this, 29, 13));
        this.x2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.N, w1Var.t, w1Var.r, 20));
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
        this.y2 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar4, v1Var6, eVar5, v1Var7, eVar6, eVar7, eVar8, v1Var8, v1Var8, aVar2, eVar9, eVar9, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, aVar2, w3Var.f40486g, 2));
        this.z2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.r, w1Var.u5, w1Var.t, w1Var.K7, w1Var.Y, w1Var.N, w3Var.f40486g, 5));
        this.A2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.K7, w3Var.f40486g, w1Var.N, w1Var.Y, 27));
        this.B2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, w1Var.N, w1Var.r, w3Var.f40486g, w1Var.f40463h, this.f40233i, 17));
        this.C2 = dagger.internal.b.b(new f3(w1Var, w3Var, this, 63, 13));
        this.D2 = j4.g(w1Var, w3Var, this, 66);
        this.E2 = j4.g(w1Var, w3Var, this, 65);
        this.F2 = j4.g(w1Var, w3Var, this, 67);
        this.G2 = m0.d(w1Var.N, w1Var.t, j4.g(w1Var, w3Var, this, 68), w1Var.r);
        this.H2 = dagger.internal.c.a(dagger.internal.d.a());
        this.I2 = k0.e(w1Var.N, w1Var.r, w1Var.f40463h);
        dagger.internal.e eVarG3 = j4.g(w1Var, w3Var, this, 69);
        this.J2 = eVarG3;
        this.K2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.r, w1Var.K7, w1Var.L7, w3Var.f40486g, w1Var.N, w1Var.t, eVarG3, w1Var.l3, 3));
        v1 v1Var9 = w1Var.K7;
        v1 v1Var10 = w1Var.L7;
        this.L2 = m0.f(w1Var.N, w3Var.f40486g, v1Var9, v1Var10);
        this.M2 = k0.c(w1Var.N, w1Var.t);
        this.N2 = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.O2 = l0.q(w1Var.r, w1Var.N);
        this.P2 = in.swiggy.android.compose.screen.host.o6.z(w1Var.N, w1Var.r, w1Var.t);
        this.Q2 = k0.l(w1Var.r, w1Var.N);
        this.R2 = k0.m(w1Var.r, w1Var.N, w1Var.t);
        this.S2 = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        g();
        i();
        int i12 = 13;
        this.J3 = dagger.internal.f.a(new f3(w1Var, w3Var, this, 79, i12));
        this.z4 = new f3(w1Var, w3Var, this, 76, i12);
        this.K3 = dagger.internal.f.a(new f3(w1Var, w3Var, this, 81, i12));
        this.A4 = new f3(w1Var, w3Var, this, 80, i12);
        this.L3 = dagger.internal.f.a(new f3(w1Var, w3Var, this, 82, i12));
        this.B4 = new f3(w1Var, w3Var, this, 84, i12);
        this.C4 = new f3(w1Var, w3Var, this, 83, i12);
        this.D4 = new f3(w1Var, w3Var, this, 75, i12);
        this.E4 = new f3(w1Var, w3Var, this, 85, i12);
        this.F4 = new f3(w1Var, w3Var, this, 87, i12);
        this.M3 = dagger.internal.c.a(dagger.internal.d.a());
        this.G4 = new f3(w1Var, w3Var, this, 86, i12);
        this.N3 = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.Aa, 16));
        this.H4 = new f3(w1Var, w3Var, this, 88, i12);
        this.O3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.f40228d, (f3) this.Z3, (f3) this.Y3, 19));
        int i13 = 13;
        this.I4 = new f3(w1Var, w3Var, this, 0, i13);
        this.P3 = j4.g(w1Var, w3Var, this, 91);
        this.Q3 = j4.g(w1Var, w3Var, this, 92);
        this.R3 = j4.g(w1Var, w3Var, this, 93);
        this.S3 = j4.g(w1Var, w3Var, this, 94);
        this.J4 = new f3(w1Var, w3Var, this, 95, i13);
        this.T3 = j4.g(w1Var, w3Var, this, 90);
        this.K4 = new f3(w1Var, w3Var, this, 89, i13);
    }

    public static void b(r3 r3Var, in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h hVar) {
        hVar.v = dagger.internal.b.a(r3Var.f40228d);
        w1 w1Var = r3Var.f40227c;
        hVar.w = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
        hVar.x = (in.swiggy.android.repositories.listing.d) w1Var.G7.get();
        hVar.y = (dagger.b) r3Var.G3.f27364a;
        hVar.z = dagger.internal.b.a((f3) r3Var.b4);
        hVar.A = dagger.internal.b.a((f3) r3Var.E4);
        hVar.B = dagger.internal.b.a(w1Var.r);
        hVar.C = dagger.internal.b.a((f3) r3Var.G4);
        hVar.D = dagger.internal.b.a(w1Var.E3);
        hVar.E = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        hVar.F = (dagger.b) r3Var.t.f27364a;
        hVar.G = dagger.internal.b.a(r3Var.N3);
        hVar.H = dagger.internal.b.a(w1Var.o);
        hVar.I = dagger.internal.b.a((f3) r3Var.H4);
        hVar.J = (dagger.b) r3Var.O3.f27364a;
    }

    public static void c(r3 r3Var, in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h hVar) {
        hVar.v = dagger.internal.b.a(r3Var.f40228d);
        w1 w1Var = r3Var.f40227c;
        hVar.w = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
        hVar.x = (in.swiggy.android.repositories.listing.d) w1Var.G7.get();
        hVar.y = (dagger.b) r3Var.G3.f27364a;
        hVar.z = dagger.internal.b.a((f3) r3Var.b4);
        hVar.A = dagger.internal.b.a((f3) r3Var.E4);
        hVar.B = dagger.internal.b.a(w1Var.r);
        hVar.C = dagger.internal.b.a((f3) r3Var.G4);
        hVar.D = dagger.internal.b.a(w1Var.E3);
        hVar.E = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        hVar.F = (dagger.b) r3Var.t.f27364a;
        hVar.G = dagger.internal.b.a(r3Var.N3);
        hVar.H = dagger.internal.b.a(w1Var.o);
        hVar.I = dagger.internal.b.a((f3) r3Var.H4);
        hVar.J = (dagger.b) r3Var.O3.f27364a;
    }

    public final Set A() {
        int i2 = this.f40226a;
        dagger.internal.c cVar = this.k2;
        switch (i2) {
            case 0:
                break;
        }
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) cVar.f27364a));
    }

    public final Set B() {
        int i2 = this.f40226a;
        dagger.internal.c cVar = this.h2;
        switch (i2) {
            case 0:
                break;
        }
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) cVar.f27364a));
    }

    public final Set C() {
        int i2 = this.f40226a;
        dagger.internal.c cVar = this.q2;
        dagger.internal.c cVar2 = this.p2;
        w1 w1Var = this.f40227c;
        switch (i2) {
            case 0:
                break;
        }
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (dagger.b) cVar2.f27364a, (dagger.b) cVar.f27364a));
    }

    public final Set D() {
        int i2 = this.f40226a;
        dagger.internal.c cVar = this.j2;
        switch (i2) {
            case 0:
                break;
        }
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) cVar.f27364a));
    }

    public final Set E() {
        int i2 = this.f40226a;
        dagger.internal.c cVar = this.s2;
        dagger.internal.c cVar2 = this.r2;
        switch (i2) {
            case 0:
                break;
        }
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) cVar2.f27364a, (dagger.b) cVar.f27364a));
    }

    public final Set F() {
        int i2 = this.f40226a;
        dagger.internal.c cVar = this.m2;
        switch (i2) {
            case 0:
                break;
        }
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) cVar.f27364a));
    }

    public final Set G() {
        int i2 = this.f40226a;
        dagger.internal.c cVar = this.v2;
        switch (i2) {
            case 0:
                break;
        }
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) cVar.f27364a));
    }

    public final Set H() {
        switch (this.f40226a) {
            case 0:
                break;
        }
        return ImmutableSet.s((in.swiggy.android.viewmodelfactoryutils.e) this.B.get(), (in.swiggy.android.viewmodelfactoryutils.e) this.w2.get(), (in.swiggy.android.viewmodelfactoryutils.e) this.C2.get(), (in.swiggy.android.viewmodelfactoryutils.e) this.F3.get());
    }

    public final Set I() {
        switch (this.f40226a) {
            case 0:
                return ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]);
            default:
                return ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]);
        }
    }

    public final in.swiggy.android.perfmetrics.l J() {
        switch (this.f40226a) {
            case 0:
                break;
        }
        return new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) this.f40227c.f40465j.get());
    }

    public final in.swiggy.android.mxn.analytics.c d() {
        switch (this.f40226a) {
            case 0:
                break;
        }
        return new in.swiggy.android.mxn.analytics.c((String) this.f40229e.get());
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d e() {
        int i2 = this.f40226a;
        w1 w1Var = this.f40227c;
        switch (i2) {
            case 0:
                break;
        }
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public void f() {
        w1 w1Var = this.f40227c;
        this.T2 = m0.g(w1Var.N, w1Var.r, w1Var.u5);
        this.U2 = l0.z(w1Var.N, w1Var.r);
        s3 s3Var = (s3) this.U3;
        this.V2 = dagger.internal.b.b(new f3(w1Var, s3Var, (r3) this.V3, 70, 5));
        dagger.internal.c cVarV = k0.v(w1Var.N, w1Var.r);
        this.W2 = cVarV;
        dagger.internal.c cVar = this.T2;
        dagger.internal.c cVar2 = this.U2;
        v1 v1Var = w1Var.r;
        dagger.internal.e eVar = w1Var.f40459d;
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var2 = w1Var.K7;
        v1 v1Var3 = w1Var.L7;
        dagger.internal.e eVar2 = w1Var.g3;
        dagger.internal.e eVar3 = w1Var.s3;
        dagger.internal.e eVar4 = w1Var.f40463h;
        this.X2 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.N2, this.O2, this.P2, this.Q2, this.R2, this.S2, cVar, cVar2, v1Var, eVar, aVar, v1Var2, v1Var3, eVar2, eVar3, eVar4, this.r, this.V2, this.f2, cVarV, w1Var.G7, eVar4, w1Var.f40467l));
        dagger.internal.c cVar3 = this.T2;
        dagger.internal.c cVar4 = this.U2;
        v1 v1Var4 = w1Var.r;
        dagger.internal.e eVar5 = w1Var.f40459d;
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var5 = w1Var.K7;
        v1 v1Var6 = w1Var.L7;
        dagger.internal.e eVar6 = w1Var.g3;
        dagger.internal.e eVar7 = w1Var.s3;
        dagger.internal.e eVar8 = w1Var.f40463h;
        this.Y2 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.N2, this.O2, this.P2, this.Q2, this.R2, this.S2, cVar3, cVar4, v1Var4, eVar5, aVar2, v1Var5, v1Var6, eVar6, eVar7, eVar8, this.V2, this.f2, this.W2, w1Var.G7, eVar8, w1Var.f40467l, aVar2, 0));
        dagger.internal.c cVar5 = this.T2;
        dagger.internal.c cVar6 = this.U2;
        v1 v1Var7 = w1Var.r;
        dagger.internal.e eVar9 = w1Var.f40459d;
        dagger.internal.a aVar3 = w1Var.N;
        v1 v1Var8 = w1Var.K7;
        v1 v1Var9 = w1Var.L7;
        dagger.internal.e eVar10 = w1Var.g3;
        dagger.internal.e eVar11 = w1Var.s3;
        dagger.internal.e eVar12 = w1Var.f40463h;
        this.Z2 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.N2, this.O2, this.P2, this.Q2, this.R2, this.S2, cVar5, cVar6, v1Var7, eVar9, aVar3, v1Var8, v1Var9, eVar10, eVar11, eVar12, this.V2, this.f2, this.W2, w1Var.G7, eVar12, w1Var.f40467l, aVar3, 1));
        v1 v1Var10 = w1Var.r;
        dagger.internal.e eVar13 = w1Var.t;
        v1 v1Var11 = w1Var.l3;
        dagger.internal.e eVar14 = this.f40233i;
        this.a3 = l0.n(eVar13, eVar14, v1Var10, v1Var11);
        this.b3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(this.N2, this.O2, this.P2, this.Q2, this.R2, this.S2, this.T2, this.U2, w1Var.r, w1Var.f40459d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.g3, w1Var.s3, w1Var.f40463h, this.r, this.V2, 1));
        this.c3 = l0.l(w1Var.t, eVar14, w1Var.r);
        this.d3 = m0.c(w1Var.N, s3Var.s, this.z);
        this.e3 = k0.u(w1Var.N, s3Var.s);
        v1 v1Var12 = w1Var.u5;
        this.f3 = l0.e(w1Var.N, s3Var.s, v1Var12, w1Var.r);
        v1 v1Var13 = w1Var.u5;
        this.g3 = l0.e(w1Var.N, s3Var.s, v1Var13, w1Var.r);
        this.h3 = in.swiggy.android.compose.screen.host.o6.h(w1Var.N, w1Var.r, s3Var.s);
        this.i3 = l0.f(w1Var.N, w1Var.r);
        this.j3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.r, this.z, s3Var.s, this.f40231g, 4));
        this.k3 = k0.d(w1Var.N, w1Var.t, w1Var.u5, w1Var.r);
        this.l3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.f40460e, w1Var.r, w1Var.U7, s3Var.s, 12));
        v1 v1Var14 = w1Var.l3;
        v1 v1Var15 = w1Var.r;
        dagger.internal.e eVar15 = w1Var.t;
        v1 v1Var16 = w1Var.u5;
        dagger.internal.a aVar4 = w1Var.N;
        dagger.internal.e eVar16 = w1Var.f40463h;
        dagger.internal.e eVar17 = this.j4;
        this.m3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(v1Var14, v1Var15, eVar15, v1Var16, aVar4, eVar16, (f3) eVar17, this.f40233i, 5));
        this.n3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, (f3) eVar17, this.f40233i, 5));
        this.o3 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, (f3) eVar17, this.f40233i, w1Var.K7, this.f40228d, w1Var.H7, (f3) this.Y3));
        this.p3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.u5, w1Var.N, s3Var.s, w1Var.f40463h, 18));
        v1 v1Var17 = w1Var.r;
        this.q3 = m0.e(w1Var.N, w1Var.t, s3Var.s, v1Var17, w1Var.u5);
        v1 v1Var18 = w1Var.r;
        this.r3 = l0.d(w1Var.N, w1Var.t, s3Var.s, v1Var18, w1Var.u5);
    }

    public void g() {
        w1 w1Var = this.f40227c;
        this.T2 = m0.g(w1Var.N, w1Var.r, w1Var.u5);
        this.U2 = l0.z(w1Var.N, w1Var.r);
        w3 w3Var = (w3) this.U3;
        this.V2 = dagger.internal.b.b(new f3(w1Var, w3Var, (r3) this.V3, 70, 13));
        dagger.internal.c cVarV = k0.v(w1Var.N, w1Var.r);
        this.W2 = cVarV;
        dagger.internal.c cVar = this.T2;
        dagger.internal.c cVar2 = this.U2;
        v1 v1Var = w1Var.r;
        dagger.internal.e eVar = w1Var.f40459d;
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var2 = w1Var.K7;
        v1 v1Var3 = w1Var.L7;
        dagger.internal.e eVar2 = w1Var.g3;
        dagger.internal.e eVar3 = w1Var.s3;
        dagger.internal.e eVar4 = w1Var.f40463h;
        this.X2 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.N2, this.O2, this.P2, this.Q2, this.R2, this.S2, cVar, cVar2, v1Var, eVar, aVar, v1Var2, v1Var3, eVar2, eVar3, eVar4, this.r, this.V2, this.f2, cVarV, w1Var.G7, eVar4, w1Var.f40467l));
        dagger.internal.c cVar3 = this.T2;
        dagger.internal.c cVar4 = this.U2;
        v1 v1Var4 = w1Var.r;
        dagger.internal.e eVar5 = w1Var.f40459d;
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var5 = w1Var.K7;
        v1 v1Var6 = w1Var.L7;
        dagger.internal.e eVar6 = w1Var.g3;
        dagger.internal.e eVar7 = w1Var.s3;
        dagger.internal.e eVar8 = w1Var.f40463h;
        this.Y2 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.N2, this.O2, this.P2, this.Q2, this.R2, this.S2, cVar3, cVar4, v1Var4, eVar5, aVar2, v1Var5, v1Var6, eVar6, eVar7, eVar8, this.V2, this.f2, this.W2, w1Var.G7, eVar8, w1Var.f40467l, aVar2, 0));
        dagger.internal.c cVar5 = this.T2;
        dagger.internal.c cVar6 = this.U2;
        v1 v1Var7 = w1Var.r;
        dagger.internal.e eVar9 = w1Var.f40459d;
        dagger.internal.a aVar3 = w1Var.N;
        v1 v1Var8 = w1Var.K7;
        v1 v1Var9 = w1Var.L7;
        dagger.internal.e eVar10 = w1Var.g3;
        dagger.internal.e eVar11 = w1Var.s3;
        dagger.internal.e eVar12 = w1Var.f40463h;
        this.Z2 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.N2, this.O2, this.P2, this.Q2, this.R2, this.S2, cVar5, cVar6, v1Var7, eVar9, aVar3, v1Var8, v1Var9, eVar10, eVar11, eVar12, this.V2, this.f2, this.W2, w1Var.G7, eVar12, w1Var.f40467l, aVar3, 1));
        v1 v1Var10 = w1Var.r;
        dagger.internal.e eVar13 = w1Var.t;
        v1 v1Var11 = w1Var.l3;
        dagger.internal.e eVar14 = this.f40233i;
        this.a3 = l0.n(eVar13, eVar14, v1Var10, v1Var11);
        this.b3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(this.N2, this.O2, this.P2, this.Q2, this.R2, this.S2, this.T2, this.U2, w1Var.r, w1Var.f40459d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.g3, w1Var.s3, w1Var.f40463h, this.r, this.V2, 1));
        this.c3 = l0.l(w1Var.t, eVar14, w1Var.r);
        this.d3 = m0.c(w1Var.N, w3Var.f40486g, this.z);
        this.e3 = k0.u(w1Var.N, w3Var.f40486g);
        v1 v1Var12 = w1Var.u5;
        this.f3 = l0.e(w1Var.N, w3Var.f40486g, v1Var12, w1Var.r);
        v1 v1Var13 = w1Var.u5;
        this.g3 = l0.e(w1Var.N, w3Var.f40486g, v1Var13, w1Var.r);
        this.h3 = in.swiggy.android.compose.screen.host.o6.h(w1Var.N, w1Var.r, w3Var.f40486g);
        this.i3 = l0.f(w1Var.N, w1Var.r);
        this.j3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.r, this.z, w3Var.f40486g, this.f40231g, 4));
        this.k3 = k0.d(w1Var.N, w1Var.t, w1Var.u5, w1Var.r);
        this.l3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.f40460e, w1Var.r, w1Var.U7, w3Var.f40486g, 12));
        v1 v1Var14 = w1Var.l3;
        v1 v1Var15 = w1Var.r;
        dagger.internal.e eVar15 = w1Var.t;
        v1 v1Var16 = w1Var.u5;
        dagger.internal.a aVar4 = w1Var.N;
        dagger.internal.e eVar16 = w1Var.f40463h;
        dagger.internal.e eVar17 = this.j4;
        this.m3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(v1Var14, v1Var15, eVar15, v1Var16, aVar4, eVar16, (f3) eVar17, this.f40233i, 5));
        this.n3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, (f3) eVar17, this.f40233i, 5));
        this.o3 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, (f3) eVar17, this.f40233i, w1Var.K7, this.f40228d, w1Var.H7, (f3) this.Y3));
        this.p3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w3Var.f40486g, w1Var.f40463h, 18));
        v1 v1Var17 = w1Var.r;
        this.q3 = m0.e(w1Var.N, w1Var.t, w3Var.f40486g, v1Var17, w1Var.u5);
        v1 v1Var18 = w1Var.r;
        this.r3 = l0.d(w1Var.N, w1Var.t, w3Var.f40486g, v1Var18, w1Var.u5);
    }

    public void h() {
        s3 s3Var = (s3) this.U3;
        r3 r3Var = (r3) this.V3;
        w1 w1Var = this.f40227c;
        this.s3 = k0.k(dagger.internal.f.a(new f3(w1Var, s3Var, r3Var, 71, 5)), w1Var.o, w1Var.r, w1Var.N, s3Var.s);
        f3 f3Var = new f3(w1Var, s3Var, r3Var, 72, 5);
        this.x4 = f3Var;
        dagger.internal.e eVar = w1Var.v;
        v1 v1Var = w1Var.w7;
        dagger.internal.e eVar2 = w1Var.x1;
        v1 v1Var2 = w1Var.m3;
        dagger.internal.e eVar3 = w1Var.I5;
        dagger.internal.e eVar4 = w1Var.o;
        dagger.internal.e eVar5 = w1Var.f40459d;
        v1 v1Var3 = w1Var.r;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.e eVar6 = w1Var.t;
        int i2 = 1;
        this.t3 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, s3Var.s, f3Var, w1Var.Y, i2));
        this.u3 = l0.m(s3Var.s, w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d);
        this.v3 = k0.t(w1Var.N);
        this.w3 = k0.z(w1Var.r, w1Var.t);
        this.x3 = n0.p(w1Var, s3Var, r3Var, 74);
        this.y4 = new f3(w1Var, s3Var, r3Var, 73, 5);
        this.y3 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(this.f40229e, (dagger.internal.e) w1Var.r, w1Var.t, (dagger.internal.e) w1Var.N, s3Var.s, (dagger.internal.e) this.w3, this.y4, dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.f40467l, w1Var.N, w1Var.f40466k, w1Var.r, w1Var.f40463h, w1Var.Y, w1Var.f40459d, w1Var.K7, w1Var.L7, w1Var.o, w1Var.f40465j, w1Var.s3, 1)), w1Var.f40466k, (dagger.internal.e) w1Var.Z, w1Var.f40463h, this.f40233i));
        this.z3 = l0.c(w1Var.N, w1Var.Y, w1Var.H7);
        dagger.internal.e eVar7 = w1Var.v;
        v1 v1Var4 = w1Var.w7;
        dagger.internal.e eVar8 = w1Var.x1;
        v1 v1Var5 = w1Var.m3;
        dagger.internal.e eVar9 = w1Var.I5;
        dagger.internal.e eVar10 = w1Var.o;
        dagger.internal.e eVar11 = w1Var.f40459d;
        v1 v1Var6 = w1Var.r;
        dagger.internal.a aVar2 = w1Var.N;
        dagger.internal.e eVar12 = w1Var.t;
        this.A3 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar7, v1Var4, eVar8, v1Var5, eVar9, eVar10, eVar11, v1Var6, v1Var6, aVar2, eVar12, eVar12, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, s3Var.s, (f3) this.x4, w1Var.Y, i2));
        dagger.internal.c cVarT = l0.t(w1Var.L7, w1Var.K7, s3Var.x);
        dagger.internal.a aVar3 = w1Var.N;
        this.B3 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(aVar3, s3Var.s, this.N, (f3) this.q4, cVarT, this.f40228d, w1Var.s9, w1Var.f40466k, w1Var.f40465j, w1Var.l3, this.f40231g, w1Var.u5, aVar3, w1Var.t9, w1Var.f40459d));
        this.C3 = l0.b(w1Var.N, s3Var.s);
        this.D3 = m0.b(w1Var.N, s3Var.s);
        this.E3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, this.J2, s3Var.s, w1Var.f40459d, w1Var.t, w1Var.r, 6));
        int i3 = 5;
        this.F3 = dagger.internal.b.b(new f3(w1Var, s3Var, r3Var, 64, i3));
        dagger.internal.a.a(this.f40228d, new f3(w1Var, s3Var, r3Var, 1, i3));
        this.G3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(this.u, w1Var.N, w1Var.l3, w1Var.f40463h, w1Var.Y, w1Var.t, w1Var.r, 2));
        int i4 = 5;
        this.H3 = dagger.internal.f.a(new f3(w1Var, s3Var, r3Var, 77, i4));
        this.I3 = dagger.internal.f.a(new f3(w1Var, s3Var, r3Var, 78, i4));
    }

    public void i() {
        w3 w3Var = (w3) this.U3;
        r3 r3Var = (r3) this.V3;
        w1 w1Var = this.f40227c;
        this.s3 = k0.k(dagger.internal.f.a(new f3(w1Var, w3Var, r3Var, 71, 13)), w1Var.o, w1Var.r, w1Var.N, w3Var.f40486g);
        f3 f3Var = new f3(w1Var, w3Var, r3Var, 72, 13);
        this.x4 = f3Var;
        dagger.internal.e eVar = w1Var.v;
        v1 v1Var = w1Var.w7;
        dagger.internal.e eVar2 = w1Var.x1;
        v1 v1Var2 = w1Var.m3;
        dagger.internal.e eVar3 = w1Var.I5;
        dagger.internal.e eVar4 = w1Var.o;
        dagger.internal.e eVar5 = w1Var.f40459d;
        v1 v1Var3 = w1Var.r;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.e eVar6 = w1Var.t;
        int i2 = 1;
        this.t3 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, w3Var.f40486g, f3Var, w1Var.Y, i2));
        this.u3 = l0.m(w3Var.f40486g, w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d);
        this.v3 = k0.t(w1Var.N);
        this.w3 = k0.z(w1Var.r, w1Var.t);
        this.x3 = j4.g(w1Var, w3Var, r3Var, 74);
        this.y4 = new f3(w1Var, w3Var, r3Var, 73, 13);
        this.y3 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(this.f40229e, (dagger.internal.e) w1Var.r, w1Var.t, (dagger.internal.e) w1Var.N, w3Var.f40486g, (dagger.internal.e) this.w3, this.y4, dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.f40467l, w1Var.N, w1Var.f40466k, w1Var.r, w1Var.f40463h, w1Var.Y, w1Var.f40459d, w1Var.K7, w1Var.L7, w1Var.o, w1Var.f40465j, w1Var.s3, 1)), w1Var.f40466k, (dagger.internal.e) w1Var.Z, w1Var.f40463h, this.f40233i));
        this.z3 = l0.c(w1Var.N, w1Var.Y, w1Var.H7);
        dagger.internal.e eVar7 = w1Var.v;
        v1 v1Var4 = w1Var.w7;
        dagger.internal.e eVar8 = w1Var.x1;
        v1 v1Var5 = w1Var.m3;
        dagger.internal.e eVar9 = w1Var.I5;
        dagger.internal.e eVar10 = w1Var.o;
        dagger.internal.e eVar11 = w1Var.f40459d;
        v1 v1Var6 = w1Var.r;
        dagger.internal.a aVar2 = w1Var.N;
        dagger.internal.e eVar12 = w1Var.t;
        this.A3 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar7, v1Var4, eVar8, v1Var5, eVar9, eVar10, eVar11, v1Var6, v1Var6, aVar2, eVar12, eVar12, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, w3Var.f40486g, (f3) this.x4, w1Var.Y, i2));
        dagger.internal.c cVarT = l0.t(w1Var.L7, w1Var.K7, w3Var.f40490k);
        dagger.internal.a aVar3 = w1Var.N;
        this.B3 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(aVar3, w3Var.f40486g, this.N, (f3) this.q4, cVarT, this.f40228d, w1Var.s9, w1Var.f40466k, w1Var.f40465j, w1Var.l3, this.f40231g, w1Var.u5, aVar3, w1Var.t9, w1Var.f40459d));
        this.C3 = l0.b(w1Var.N, w3Var.f40486g);
        this.D3 = m0.b(w1Var.N, w3Var.f40486g);
        this.E3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, this.J2, w3Var.f40486g, w1Var.f40459d, w1Var.t, w1Var.r, 6));
        int i3 = 13;
        this.F3 = dagger.internal.b.b(new f3(w1Var, w3Var, r3Var, 64, i3));
        dagger.internal.a.a(this.f40228d, new f3(w1Var, w3Var, r3Var, 1, i3));
        this.G3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(this.u, w1Var.N, w1Var.l3, w1Var.f40463h, w1Var.Y, w1Var.t, w1Var.r, 2));
        int i4 = 13;
        this.H3 = dagger.internal.f.a(new f3(w1Var, w3Var, r3Var, 77, i4));
        this.I3 = dagger.internal.f.a(new f3(w1Var, w3Var, r3Var, 78, i4));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40226a;
        dagger.internal.e eVar = this.u;
        dagger.internal.e eVar2 = this.K4;
        w1 w1Var = this.f40227c;
        dagger.internal.e eVar3 = this.I4;
        dagger.android.b bVar = this.U3;
        SplitPageOverlayFragment splitPageOverlayFragment = (SplitPageOverlayFragment) obj;
        switch (i2) {
            case 0:
                s3 s3Var = (s3) bVar;
                splitPageOverlayFragment.O = (dagger.android.c) s3Var.f40281k.get();
                splitPageOverlayFragment.Q = (f3) eVar3;
                splitPageOverlayFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                splitPageOverlayFragment.Y = dagger.internal.b.a(w1Var.E2);
                splitPageOverlayFragment.x1 = dagger.internal.b.a(w1Var.Ba);
                splitPageOverlayFragment.y1 = dagger.internal.b.a(w1Var.r);
                splitPageOverlayFragment.A1 = dagger.internal.b.a((f3) eVar2);
                splitPageOverlayFragment.C1 = dagger.internal.b.a(eVar);
                splitPageOverlayFragment.T1 = dagger.internal.b.a(s3Var.r);
                splitPageOverlayFragment.U1 = dagger.internal.b.a(w1Var.db);
                break;
            default:
                w3 w3Var = (w3) bVar;
                splitPageOverlayFragment.O = (dagger.android.c) ((v3) w3Var.D).get();
                splitPageOverlayFragment.Q = (f3) eVar3;
                splitPageOverlayFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                splitPageOverlayFragment.Y = dagger.internal.b.a(w1Var.E2);
                splitPageOverlayFragment.x1 = dagger.internal.b.a(w1Var.Ba);
                splitPageOverlayFragment.y1 = dagger.internal.b.a(w1Var.r);
                splitPageOverlayFragment.A1 = dagger.internal.b.a((f3) eVar2);
                splitPageOverlayFragment.C1 = dagger.internal.b.a(eVar);
                splitPageOverlayFragment.T1 = dagger.internal.b.a(w3Var.f40485f);
                splitPageOverlayFragment.U1 = dagger.internal.b.a(w1Var.db);
                break;
        }
    }

    public final in.swiggy.android.listingkit.utils.f j() {
        switch (this.f40226a) {
            case 0:
                break;
        }
        return new in.swiggy.android.listingkit.utils.f(k());
    }

    public final in.swiggy.android.listingkit.utils.h k() {
        switch (this.f40226a) {
            case 0:
                break;
        }
        return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) this.f40227c.f40465j.get());
    }

    public final in.swiggy.android.widget.instamart.item.dependencies.a l() {
        int i2 = this.f40226a;
        dagger.android.b bVar = this.U3;
        dagger.internal.e eVar = this.d4;
        dagger.internal.e eVar2 = this.c4;
        w1 w1Var = this.f40227c;
        switch (i2) {
            case 0:
                return new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (f3) eVar2, (IFeatureFlags) w1Var.f40463h.get(), dagger.internal.b.a(w1Var.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), this.r, w1Var.P0(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), w1Var.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), dagger.internal.b.a(w1Var.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) ((f3) eVar).get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), w1Var.n0(), w1Var.H(), w1Var.J0(), (in.swiggy.android.imCart.u) w1Var.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) ((s3) bVar).s.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var.y9.get(), w1Var.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get());
            default:
                return new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (f3) eVar2, (IFeatureFlags) w1Var.f40463h.get(), dagger.internal.b.a(w1Var.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), this.r, w1Var.P0(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), w1Var.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), dagger.internal.b.a(w1Var.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) ((f3) eVar).get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), w1Var.n0(), w1Var.H(), w1Var.J0(), (in.swiggy.android.imCart.u) w1Var.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) ((w3) bVar).f40486g.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var.y9.get(), w1Var.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get());
        }
    }

    public final in.swiggy.android.instamart.alerts.b m() {
        switch (this.f40226a) {
            case 0:
                break;
        }
        return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) this.f40227c.f40465j.get());
    }

    public final in.swiggy.android.listingkit.utils.k n() {
        switch (this.f40226a) {
            case 0:
                break;
        }
        return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) this.f40227c.f40465j.get());
    }

    public final Map o() {
        int i2 = this.f40226a;
        dagger.internal.c cVar = this.Z1;
        dagger.internal.c cVar2 = this.Y1;
        dagger.internal.c cVar3 = this.X1;
        dagger.internal.c cVar4 = this.W1;
        dagger.internal.c cVar5 = this.V1;
        dagger.internal.c cVar6 = this.U1;
        w1 w1Var = this.f40227c;
        dagger.internal.c cVar7 = this.T1;
        dagger.internal.c cVar8 = this.A1;
        dagger.internal.e eVar = this.e4;
        switch (i2) {
            case 0:
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
                in.swiggy.android.dovoucher.factory.a aVar = new in.swiggy.android.dovoucher.factory.a(0);
                aVar.b = (dagger.b) cVar8.f27364a;
                in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA, GridSkuCollectionsSection.class, aVar);
                bVarN.f73057c = (dagger.b) cVar7.f27364a;
                bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                n0VarA.b(GridDishFirstSection.class, bVarN);
                in.swiggy.android.widget.grid.meals.b bVar = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                bVar.f72382c = (dagger.b) cVar6.f27364a;
                in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA, GridMealsSection.class, bVar);
                aVarV.b = (dagger.b) cVar5.f27364a;
                in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
                aVarW.b = (dagger.b) cVar4.f27364a;
                aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA, GridSimilarRestaurantSection.class, aVarW);
                aVarA.f72949a = (dagger.b) cVar3.f27364a;
                aVarA.b = (dagger.b) cVar2.f27364a;
                aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                aVarA.f72957j = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
                aVarJ.b = (dagger.b) cVar.f27364a;
                n0VarA.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
                n0VarA.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get()));
                n0VarA.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get()));
                n0VarA.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), da.c(w1Var)));
                n0VarA.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get(), 0));
                s3 s3Var = (s3) this.U3;
                n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) s3Var.s.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get(), k()));
                n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) s3Var.s.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get(), k()));
                n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get(), 1));
                n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
                n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(e(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get(), (dagger.b) this.N.f27364a));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
                return n0VarA.a();
            default:
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(17);
                in.swiggy.android.dovoucher.factory.a aVar2 = new in.swiggy.android.dovoucher.factory.a(0);
                aVar2.b = (dagger.b) cVar8.f27364a;
                in.swiggy.android.widget.griddishfirst.b bVarN2 = in.swiggy.android.compose.screen.host.o6.n(n0VarA2, GridSkuCollectionsSection.class, aVar2);
                bVarN2.f73057c = (dagger.b) cVar7.f27364a;
                bVarN2.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                bVarN2.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                n0VarA2.b(GridDishFirstSection.class, bVarN2);
                in.swiggy.android.widget.grid.meals.b bVar2 = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                bVar2.f72382c = (dagger.b) cVar6.f27364a;
                in.swiggy.android.dovoucher.factory.a aVarV2 = l0.v(n0VarA2, GridMealsSection.class, bVar2);
                aVarV2.b = (dagger.b) cVar5.f27364a;
                in.swiggy.android.widget.grid.rxcards.similar.a aVarW2 = l0.w(n0VarA2, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV2);
                aVarW2.b = (dagger.b) cVar4.f27364a;
                aVarW2.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                aVarW2.f73019d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                aVarW2.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.widget.grid.rxcards.favourite.a aVarA2 = m0.A(n0VarA2, GridSimilarRestaurantSection.class, aVarW2);
                aVarA2.f72949a = (dagger.b) cVar3.f27364a;
                aVarA2.b = (dagger.b) cVar2.f27364a;
                aVarA2.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                aVarA2.f72951d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                aVarA2.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                aVarA2.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                aVarA2.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                aVarA2.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                aVarA2.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                aVarA2.f72957j = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.dovoucher.factory.a aVarJ2 = com.swiggy.assure.v1.x0.j(n0VarA2, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA2);
                aVarJ2.b = (dagger.b) cVar.f27364a;
                n0VarA2.b(GridGenericDinersoneRestaurantSection.class, aVarJ2);
                n0VarA2.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get()));
                n0VarA2.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get()));
                n0VarA2.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), da.c(w1Var)));
                n0VarA2.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get(), 0));
                w3 w3Var = (w3) this.U3;
                n0VarA2.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get(), k()));
                n0VarA2.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get(), k()));
                n0VarA2.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get(), 1));
                n0VarA2.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
                n0VarA2.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(e(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar).get(), (dagger.b) this.N.f27364a));
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
                return n0VarA2.a();
        }
    }

    public final Map p() {
        switch (this.f40226a) {
            case 0:
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(15);
                n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return n0VarA.a();
            default:
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(15);
                n0VarA2.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA2, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA2, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA2, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA2, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return n0VarA2.a();
        }
    }

    public final Map q() {
        int i2 = this.f40226a;
        dagger.internal.e eVar = this.Y3;
        dagger.internal.e eVar2 = this.f40234j;
        dagger.internal.a aVar = this.f40228d;
        dagger.internal.e eVar3 = this.f40229e;
        dagger.internal.e eVar4 = this.f40233i;
        dagger.internal.e eVar5 = this.f40232h;
        dagger.internal.e eVar6 = this.f40231g;
        dagger.android.b bVar = this.U3;
        w1 w1Var = this.f40227c;
        switch (i2) {
            case 0:
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(6);
                in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar2 = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
                aVar2.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                aVar2.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                aVar2.f79389c = (IFeatureFlags) w1Var.f40463h.get();
                aVar2.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
                aVar2.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                s3 s3Var = (s3) bVar;
                aVar2.f79392f = (in.swiggy.android.listingkit.interfaces.k) s3Var.s.get();
                aVar2.f79394h = (io.reactivex.internal.disposables.a) eVar6.get();
                aVar2.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                aVar2.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                aVar2.f79397k = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                aVar2.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get();
                aVar2.f79399m = (io.reactivex.processors.b) eVar5.get();
                aVar2.n = dagger.internal.b.a(w1Var.y9);
                aVar2.o = (in.swiggy.android.mndutils.interfaces.p) s3Var.r.get();
                aVar2.p = (SharedPreferences) w1Var.f40459d.get();
                aVar2.f79393g = (in.swiggy.android.listingkit.handlers.a) eVar4.get();
                n0VarA.b(DinersoneRestaurantEntity.class, aVar2);
                n0VarA.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) eVar3.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) s3Var.s.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
                n0VarA.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), dagger.internal.b.a(aVar), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) s3Var.s.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
                n0VarA.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) s3Var.s.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.handlers.b) eVar2.get()));
                n0VarA.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.menucommons.datamodel.h1) s3Var.F.get(), (in.swiggy.android.menu.impl.a) s3Var.z.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), dagger.internal.b.a((f3) eVar)));
                n0VarA.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.menu.impl.a) s3Var.z.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get()));
                return n0VarA.a();
            default:
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(6);
                in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar3 = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
                aVar3.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                aVar3.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                aVar3.f79389c = (IFeatureFlags) w1Var.f40463h.get();
                aVar3.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
                aVar3.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                w3 w3Var = (w3) bVar;
                aVar3.f79392f = (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get();
                aVar3.f79394h = (io.reactivex.internal.disposables.a) eVar6.get();
                aVar3.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                aVar3.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                aVar3.f79397k = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                aVar3.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get();
                aVar3.f79399m = (io.reactivex.processors.b) eVar5.get();
                aVar3.n = dagger.internal.b.a(w1Var.y9);
                aVar3.o = (in.swiggy.android.mndutils.interfaces.p) w3Var.f40485f.get();
                aVar3.p = (SharedPreferences) w1Var.f40459d.get();
                aVar3.f79393g = (in.swiggy.android.listingkit.handlers.a) eVar4.get();
                n0VarA2.b(DinersoneRestaurantEntity.class, aVar3);
                n0VarA2.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) eVar3.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
                n0VarA2.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), dagger.internal.b.a(aVar), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
                n0VarA2.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.handlers.b) eVar2.get()));
                n0VarA2.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.menucommons.datamodel.h1) w3Var.x.get(), (in.swiggy.android.menu.impl.a) w3Var.f40492m.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), dagger.internal.b.a((f3) eVar)));
                n0VarA2.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.menu.impl.a) w3Var.f40492m.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get()));
                return n0VarA2.a();
        }
    }

    public final ImmutableMap r() {
        switch (this.f40226a) {
            case 0:
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(10);
                k0.r(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST);
                k0.r(n0VarA, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                k0.B(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                in.swiggy.android.compose.screen.host.o6.u(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                in.swiggy.android.compose.screen.host.o6.C(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                in.swiggy.android.compose.screen.host.o6.B(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                k0.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                in.swiggy.android.compose.screen.host.o6.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                k0.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                return in.swiggy.android.compose.screen.host.o6.c(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
            default:
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(10);
                k0.r(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST);
                k0.r(n0VarA2, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                k0.B(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                in.swiggy.android.compose.screen.host.o6.u(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                in.swiggy.android.compose.screen.host.o6.C(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                in.swiggy.android.compose.screen.host.o6.B(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                k0.D(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                in.swiggy.android.compose.screen.host.o6.D(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                k0.D(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                return in.swiggy.android.compose.screen.host.o6.c(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
        }
    }

    public final in.swiggy.android.widget.compact.item.compose.factory.j s() {
        switch (this.f40226a) {
            case 0:
                break;
        }
        return new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) this.f40227c.f40463h.get());
    }

    public final in.swiggy.android.widget.grid.rxcards.items.factories.b t() {
        int i2 = this.f40226a;
        dagger.internal.e eVar = this.r4;
        int i3 = 0;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) eVar).get();
                aVar.getClass();
                bVar.b = aVar;
                return bVar;
            default:
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) eVar).get();
                aVar2.getClass();
                bVar2.b = aVar2;
                return bVar2;
        }
    }

    public final in.swiggy.android.widget.grid.rxcards.items.factories.b u() {
        int i2 = this.f40226a;
        dagger.internal.e eVar = this.r4;
        int i3 = 1;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) eVar).get();
                aVar.getClass();
                bVar.b = aVar;
                return bVar;
            default:
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) eVar).get();
                aVar2.getClass();
                bVar2.b = aVar2;
                return bVar2;
        }
    }

    public final Set v() {
        int i2 = this.f40226a;
        dagger.internal.c cVar = this.l2;
        switch (i2) {
            case 0:
                break;
        }
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) cVar.f27364a));
    }

    public final Set w() {
        int i2 = this.f40226a;
        dagger.internal.c cVar = this.g2;
        switch (i2) {
            case 0:
                break;
        }
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) cVar.f27364a));
    }

    public final Set x() {
        int i2 = this.f40226a;
        dagger.internal.c cVar = this.o2;
        switch (i2) {
            case 0:
                break;
        }
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) cVar.f27364a));
    }

    public final Set y() {
        int i2 = this.f40226a;
        w1 w1Var = this.f40227c;
        dagger.internal.e eVar = this.W3;
        dagger.android.b bVar = this.U3;
        dagger.internal.e eVar2 = this.e4;
        dagger.internal.c cVar = this.i2;
        switch (i2) {
            case 0:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(e(), (dagger.b) cVar.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar2).get(), (in.swiggy.android.listingkit.interfaces.k) ((s3) bVar).s.get(), (in.swiggy.android.gridsectionfactory.view.a) ((f3) eVar).get(), dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.La), (SharedPreferences) w1Var.I.get()));
            default:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(e(), (dagger.b) cVar.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar2).get(), (in.swiggy.android.listingkit.interfaces.k) ((w3) bVar).f40486g.get(), (in.swiggy.android.gridsectionfactory.view.a) ((f3) eVar).get(), dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.La), (SharedPreferences) w1Var.I.get()));
        }
    }

    public final Set z() {
        int i2 = this.f40226a;
        dagger.internal.c cVar = this.n2;
        switch (i2) {
            case 0:
                break;
        }
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) cVar.f27364a));
    }

    public r3(w1 w1Var, s3 s3Var, SplitPageOverlayFragment splitPageOverlayFragment) {
        int i2 = 0;
        this.f40227c = w1Var;
        this.U3 = s3Var;
        this.b = splitPageOverlayFragment;
        this.f40229e = n0.p(w1Var, s3Var, this, 4);
        this.f40230f = n0.p(w1Var, s3Var, this, 6);
        this.f40231g = n0.p(w1Var, s3Var, this, 5);
        this.f40232h = n0.p(w1Var, s3Var, this, 7);
        this.f40233i = n0.p(w1Var, s3Var, this, 8);
        this.f40234j = n0.p(w1Var, s3Var, this, 9);
        int i3 = 5;
        this.W3 = new f3(w1Var, s3Var, this, 11, i3);
        this.X3 = new f3(w1Var, s3Var, this, 12, i3);
        this.Y3 = new f3(w1Var, s3Var, this, 10, i3);
        this.Z3 = new f3(w1Var, s3Var, this, 3, i3);
        this.f40235k = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.t, w1Var.r, w1Var.N, w1Var.v, 0));
        this.f40236l = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.t, w1Var.N, 1));
        this.f40237m = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.t, w1Var.N, i2));
        this.n = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.t, w1Var.N, w1Var.r, i2));
        v1 v1Var = w1Var.r;
        this.o = l0.B(w1Var.t, w1Var.f40463h, v1Var, w1Var.f40467l);
        int i4 = 5;
        this.a4 = new f3(w1Var, s3Var, this, 13, i4);
        this.p = dagger.internal.f.a(new f3(w1Var, s3Var, this, 15, i4));
        this.q = dagger.internal.f.a(new f3(w1Var, s3Var, this, 16, i4));
        this.b4 = new f3(w1Var, s3Var, this, 14, i4);
        this.c4 = new f3(w1Var, s3Var, this, 19, i4);
        this.r = n0.p(w1Var, s3Var, this, 20);
        this.d4 = new f3(w1Var, s3Var, this, 21, i4);
        this.e4 = new f3(w1Var, s3Var, this, 18, i4);
        this.f4 = new f3(w1Var, s3Var, this, 17, i4);
        this.s = n0.p(w1Var, s3Var, this, 22);
        this.t = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
        this.u = n0.p(w1Var, s3Var, this, 23);
        this.g4 = new f3(w1Var, s3Var, this, 24, i4);
        this.h4 = new f3(w1Var, s3Var, this, 25, i4);
        dagger.internal.e eVarP = n0.p(w1Var, s3Var, this, 26);
        this.v = eVarP;
        this.w = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.t(this.f40228d, (f3) this.Z3, this.f40235k, this.f40236l, this.f40237m, this.n, this.o, w1Var.r, w1Var.pb, (f3) this.a4, (f3) this.b4, w1Var.E3, w1Var.v, w1Var.G7, (f3) this.f4, this.s, w1Var.Y, this.t, w1Var.o, w1Var.l3, this.u, (f3) this.e4, w1Var.t, (f3) this.Y3, w1Var.N, (f3) this.g4, (f3) this.h4, eVarP));
        this.x = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, this.u, s3Var.r, w1Var.o, this.r, 3));
        f3 f3Var = new f3(w1Var, s3Var, this, 27, 5);
        this.i4 = f3Var;
        this.y = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.r, w1Var.t, f3Var, w1Var.Z, 22));
        dagger.internal.e eVarP2 = n0.p(w1Var, s3Var, this, 28);
        this.z = eVarP2;
        this.A = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.N, w1Var.K7, w1Var.L7, eVarP2, 13));
        this.B = dagger.internal.b.b(new f3(w1Var, s3Var, this, 2, 5));
        this.C = n0.p(w1Var, s3Var, this, 30);
        this.D = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.z, (f3) this.i4, s3Var.u, this.r, w1Var.L9, 12));
        int i5 = 2;
        this.E = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.z, (f3) this.i4, s3Var.u, this.r, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.f40233i, this.v, i5));
        this.F = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.z, (f3) this.i4, s3Var.u, this.r, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.f40233i, this.v, i5));
        this.G = dagger.internal.c.a(dagger.internal.d.a());
        this.H = n0.p(w1Var, s3Var, this, 31);
        this.I = n0.p(w1Var, s3Var, this, 32);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11));
        this.J = cVarA;
        this.K = k0.h(in.swiggy.android.compose.screen.host.o6.k(cVarA, w1Var.N, w1Var.f40459d, s3Var.s), w1Var.r);
        f3 f3Var2 = new f3(w1Var, s3Var, this, 33, 5);
        this.j4 = f3Var2;
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, f3Var2, this.f40233i, s3Var.s, w1Var.Q, 2));
        this.L = cVarA2;
        this.M = k0.f(cVarA2);
        int i6 = 5;
        this.k4 = new f3(w1Var, s3Var, this, 34, i6);
        f3 f3Var3 = new f3(w1Var, s3Var, this, 35, i6);
        f3 f3Var4 = new f3(w1Var, s3Var, this, 36, i6);
        this.l4 = f3Var4;
        f3 f3Var5 = new f3(w1Var, s3Var, this, 37, i6);
        this.m4 = f3Var5;
        f3 f3Var6 = new f3(w1Var, s3Var, this, 38, i6);
        f3 f3Var7 = new f3(w1Var, s3Var, this, 39, i6);
        this.n4 = f3Var7;
        f3 f3Var8 = new f3(w1Var, s3Var, this, 40, i6);
        this.o4 = f3Var8;
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(f3Var3, f3Var4, w1Var.L7, s3Var.s, f3Var5, w1Var.U7, w1Var.f40465j, f3Var6, f3Var7, f3Var8, this.f40232h, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, 1));
        this.N = cVarA3;
        this.O = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0((f3) this.k4, cVarA3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, s3Var.s, w1Var.l3, this.f40233i, 3));
        int i7 = 3;
        this.P = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0((f3) this.k4, this.N, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, s3Var.s, w1Var.l3, this.f40233i, i7));
        dagger.internal.c cVarA4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0((f3) this.k4, this.N, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, s3Var.s, w1Var.l3, this.f40233i, i7));
        this.Q = cVarA4;
        this.R = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.O, this.P, cVarA4));
        this.S = l0.j(w1Var.t);
        this.T = l0.p(w1Var.G5);
        this.U = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.z, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.r, 2));
        dagger.internal.c cVarA5 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, new f3(w1Var, s3Var, this, 41, 5), this.z, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.V = cVarA5;
        this.W = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.U, cVarA5, new f3(w1Var, s3Var, this, 42, 5), w1Var.Ra, w1Var.f40463h));
        this.X = k0.o(w1Var.l3, this.f40232h, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.Y = cVarI;
        this.Z = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, (f3) this.k4, this.U, this.V, this.X, this.N, w1Var.K7, s3Var.r, w1Var.L7, cVarI, w1Var.s3));
        this.c0 = dagger.internal.c.a(dagger.internal.d.a());
        this.p0 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.f40232h);
        this.A0 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.f40232h);
        this.C0 = l0.A(this.r);
        this.p4 = new f3(w1Var, s3Var, this, 43, 5);
        dagger.internal.c cVarO = l0.o(s3Var.s, w1Var.r, w1Var.N, s3Var.v, s3Var.w);
        v1 v1Var2 = w1Var.r;
        f3 f3Var9 = (f3) this.p4;
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.e eVar2 = w1Var.r9;
        dagger.internal.e eVar3 = this.f40231g;
        dagger.internal.c cVarA6 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var2, f3Var9, eVar, eVar2, eVar3, w1Var.o, s3Var.s, eVar3, cVarO, s3Var.x, s3Var.y, w1Var.N, w1Var.j9, this.f40233i, 1));
        this.c1 = cVarA6;
        this.e1 = k0.C(cVarA6);
        this.g1 = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, n0.p(w1Var, s3Var, this, 44), s3Var.z, 8)));
        this.p1 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.r);
        this.x1 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, (f3) this.d4, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), s3Var.C))), w1Var.K7, w1Var.L7, w1Var.N);
        this.y1 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, s3Var.s, w1Var.o, w1Var.l3, 1));
        this.A1 = l0.g(this.y1, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, s3Var.s, w1Var.o, w1Var.l3, 0)));
        dagger.internal.c cVarX = k0.x(w1Var.t);
        this.C1 = cVarX;
        int i8 = 5;
        this.T1 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, s3Var.x, w1Var.o, s3Var.s, this.f40231g, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, s3Var.v, w1Var.s3, cVarX, new f3(w1Var, s3Var, this, 46, i8), new f3(w1Var, s3Var, this, 47, i8), new f3(w1Var, s3Var, this, 48, i8), new f3(w1Var, s3Var, this, 49, i8), (f3) this.l4, (f3) this.o4, (f3) this.m4, w1Var.f40465j, (f3) this.n4, w1Var.o9, w1Var.p9, w1Var.H5, s3Var.D, s3Var.w, this.r, this.f40233i, new f3(w1Var, s3Var, this, 50, i8)));
        f3 f3Var10 = new f3(w1Var, s3Var, this, 51, 5);
        this.q4 = f3Var10;
        this.U1 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, f3Var10, this.C1, s3Var.D, 1));
        int i9 = 5;
        this.r4 = new f3(w1Var, s3Var, this, 53, i9);
        this.V1 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, s3Var.s, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.C1, new f3(w1Var, s3Var, this, 52, i9), 5));
        this.W1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.C1, new f3(w1Var, s3Var, this, 54, 5), 6));
        dagger.internal.c cVar = m6.f40001a;
        f3 f3Var11 = new f3(w1Var, s3Var, this, 55, 5);
        this.s4 = f3Var11;
        this.X1 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, s3Var.s, this.f40231g, w1Var.f40463h, this.C1, w1Var.s3, w1Var.f40465j, (f3) this.r4, cVar, f3Var11, 6));
        this.Y1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0((f3) this.j4, w1Var.o, s3Var.s, w1Var.r9, this.f40231g, (f3) this.r4, this.C1, w1Var.f40463h, (f3) this.s4, s3Var.u, 4));
        this.Z1 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, (f3) this.j4, w1Var.o, s3Var.s, this.f40231g, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, s3Var.r, this.C1, this.f40232h, w1Var.ab, this.f40233i, new f3(w1Var, s3Var, this, 56, 5), 3));
        this.a2 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.K, this.M, this.R, this.S, this.T, this.W, this.Z, this.c0, this.p0, this.A0, this.C0, this.e1, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.g1, w1Var.E3, this.p1, this.x1, s3Var.s, w1Var.I, w1Var.f40463h, this.Y, new f3(w1Var, s3Var, this, 45, 5), w1Var.l3, this.r, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.z);
        this.b2 = cVarH;
        this.c2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.f40231g, this.D, s3Var.s, s3Var.r, this.a2, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.d2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.z, (f3) this.i4, s3Var.u, this.r, w1Var.L9, 12));
        dagger.internal.c cVarA7 = dagger.internal.c.a(dagger.internal.d.a());
        f3 f3Var12 = new f3(w1Var, s3Var, this, 57, 5);
        this.t4 = f3Var12;
        this.e2 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.a2, cVarA7, w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, (f3) this.h4, f3Var12, w1Var.Y, (f3) this.i4, this.r, this.v, s3Var.u, 1));
        this.f2 = n0.p(w1Var, s3Var, this, 58);
        this.g2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, (f3) this.W3, w1Var.N, w1Var.r, s3Var.s, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, (f3) this.e4, w1Var.I, w1Var.La, this.r, 1));
        this.h2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, s3Var.s, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, (f3) this.e4, (f3) this.W3, new f3(w1Var, s3Var, this, 59, 5), this.r, this.v, 2));
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var3 = w1Var.r;
        this.i2 = in.swiggy.android.compose.screen.host.o6.e(aVar, this.N, this.v, this.r, v1Var3);
        this.j2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, s3Var.s, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, (f3) this.e4, (f3) this.W3, w1Var.f40463h, this.r, this.v, 3));
        v1 v1Var4 = w1Var.K7;
        this.k2 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var4);
        v1 v1Var5 = w1Var.K7;
        this.l2 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, s3Var.s, v1Var5, w1Var.r);
        int i10 = 5;
        f3 f3Var13 = new f3(w1Var, s3Var, this, 60, i10);
        this.u4 = f3Var13;
        f3 f3Var14 = new f3(w1Var, s3Var, this, 61, i10);
        this.v4 = f3Var14;
        this.m2 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(f3Var13, f3Var14, w1Var.r, 18)), w1Var.r);
        this.n2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p((f3) this.u4, (f3) this.v4, w1Var.N, 17));
        this.o2 = in.swiggy.android.compose.screen.host.o6.d(w1Var.N);
        this.p2 = in.swiggy.android.compose.screen.host.o6.l(s3Var.s);
        this.q2 = in.swiggy.android.compose.screen.host.o6.l(s3Var.s);
        int i11 = 8;
        this.r2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, s3Var.r, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i11));
        this.s2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, s3Var.r, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i11));
        this.w4 = new f3(w1Var, s3Var, this, 62, 5);
        this.t2 = dagger.internal.c.a(dagger.internal.d.a());
        this.u2 = com.swiggy.assure.v1.x0.i(w1Var.r, w1Var.N, this.r);
        this.v2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.K7, w1Var.E3, w1Var.N, s3Var.s, w1Var.I, this.r, 9));
        this.w2 = dagger.internal.b.b(new f3(w1Var, s3Var, this, 29, 5));
        this.x2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.N, w1Var.t, w1Var.r, 20));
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
        this.y2 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar4, v1Var6, eVar5, v1Var7, eVar6, eVar7, eVar8, v1Var8, v1Var8, aVar2, eVar9, eVar9, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, aVar2, s3Var.s, 2));
        this.z2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.r, w1Var.u5, w1Var.t, w1Var.K7, w1Var.Y, w1Var.N, s3Var.s, 5));
        this.A2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.K7, s3Var.s, w1Var.N, w1Var.Y, 27));
        this.B2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, w1Var.N, w1Var.r, s3Var.s, w1Var.f40463h, this.f40233i, 17));
        this.C2 = dagger.internal.b.b(new f3(w1Var, s3Var, this, 63, 5));
        this.D2 = n0.p(w1Var, s3Var, this, 66);
        this.E2 = n0.p(w1Var, s3Var, this, 65);
        this.F2 = n0.p(w1Var, s3Var, this, 67);
        this.G2 = m0.d(w1Var.N, w1Var.t, n0.p(w1Var, s3Var, this, 68), w1Var.r);
        this.H2 = dagger.internal.c.a(dagger.internal.d.a());
        this.I2 = k0.e(w1Var.N, w1Var.r, w1Var.f40463h);
        dagger.internal.e eVarP3 = n0.p(w1Var, s3Var, this, 69);
        this.J2 = eVarP3;
        this.K2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.r, w1Var.K7, w1Var.L7, s3Var.s, w1Var.N, w1Var.t, eVarP3, w1Var.l3, 3));
        v1 v1Var9 = w1Var.K7;
        v1 v1Var10 = w1Var.L7;
        this.L2 = m0.f(w1Var.N, s3Var.s, v1Var9, v1Var10);
        this.M2 = k0.c(w1Var.N, w1Var.t);
        this.N2 = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.O2 = l0.q(w1Var.r, w1Var.N);
        this.P2 = in.swiggy.android.compose.screen.host.o6.z(w1Var.N, w1Var.r, w1Var.t);
        this.Q2 = k0.l(w1Var.r, w1Var.N);
        this.R2 = k0.m(w1Var.r, w1Var.N, w1Var.t);
        this.S2 = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        f();
        h();
        int i12 = 5;
        this.J3 = dagger.internal.f.a(new f3(w1Var, s3Var, this, 79, i12));
        this.z4 = new f3(w1Var, s3Var, this, 76, i12);
        this.K3 = dagger.internal.f.a(new f3(w1Var, s3Var, this, 81, i12));
        this.A4 = new f3(w1Var, s3Var, this, 80, i12);
        this.L3 = dagger.internal.f.a(new f3(w1Var, s3Var, this, 82, i12));
        this.B4 = new f3(w1Var, s3Var, this, 84, i12);
        this.C4 = new f3(w1Var, s3Var, this, 83, i12);
        this.D4 = new f3(w1Var, s3Var, this, 75, i12);
        this.E4 = new f3(w1Var, s3Var, this, 85, i12);
        this.F4 = new f3(w1Var, s3Var, this, 87, i12);
        this.M3 = dagger.internal.c.a(dagger.internal.d.a());
        this.G4 = new f3(w1Var, s3Var, this, 86, i12);
        this.N3 = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.Aa, 16));
        this.H4 = new f3(w1Var, s3Var, this, 88, i12);
        this.O3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.f40228d, (f3) this.Z3, (f3) this.Y3, 19));
        int i13 = 5;
        this.I4 = new f3(w1Var, s3Var, this, 0, i13);
        this.P3 = n0.p(w1Var, s3Var, this, 91);
        this.Q3 = n0.p(w1Var, s3Var, this, 92);
        this.R3 = n0.p(w1Var, s3Var, this, 93);
        this.S3 = n0.p(w1Var, s3Var, this, 94);
        this.J4 = new f3(w1Var, s3Var, this, 95, i13);
        this.T3 = n0.p(w1Var, s3Var, this, 90);
        this.K4 = new f3(w1Var, s3Var, this, 89, i13);
    }
}
