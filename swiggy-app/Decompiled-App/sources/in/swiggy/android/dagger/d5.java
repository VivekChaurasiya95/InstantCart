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
public final class d5 implements dagger.android.b {
    public final dagger.internal.e A;
    public final dagger.internal.c A0;
    public final dagger.internal.c A1;
    public final f3 A2;
    public dagger.internal.c A3;
    public final f3 A4;
    public final f3 B;
    public final dagger.internal.c B2;
    public dagger.internal.c B3;
    public final f3 B4;
    public final f3 C;
    public final f3 C0;
    public final dagger.internal.c C1;
    public final dagger.internal.c C2;
    public dagger.internal.c C3;
    public final f3 C4;
    public final f3 D;
    public final f3 D2;
    public dagger.internal.c D3;
    public final f3 D4;
    public final dagger.internal.e E;
    public final dagger.internal.c E2;
    public dagger.internal.c E3;
    public final f3 E4;
    public final dagger.internal.c F;
    public final dagger.internal.c F2;
    public dagger.internal.e F3;
    public final f3 F4;
    public final dagger.internal.e G;
    public final dagger.internal.c G2;
    public dagger.internal.c G3;
    public final dagger.internal.c G4;
    public final f3 H;
    public final dagger.internal.c H2;
    public dagger.internal.c H3;
    public final f3 H4;
    public final f3 I;
    public final dagger.internal.c I2;
    public dagger.internal.c I3;
    public final dagger.internal.c I4;
    public final dagger.internal.e J;
    public final dagger.internal.c J2;
    public dagger.internal.c J3;
    public final f3 J4;
    public final dagger.internal.c K;
    public final dagger.internal.c K2;
    public dagger.internal.c K3;
    public final dagger.internal.e K4;
    public final dagger.internal.c L;
    public final f3 L2;
    public dagger.internal.c L3;
    public final dagger.internal.e L4;
    public final f3 M;
    public final dagger.internal.c M2;
    public dagger.internal.c M3;
    public final dagger.internal.e M4;
    public final dagger.internal.c N;
    public final dagger.internal.c N2;
    public dagger.internal.c N3;
    public final dagger.internal.e N4;
    public final dagger.internal.e O;
    public final dagger.internal.c O2;
    public dagger.internal.c O3;
    public final f3 O4;
    public final dagger.internal.c P;
    public final dagger.internal.c P2;
    public dagger.internal.c P3;
    public final dagger.internal.e P4;
    public final dagger.internal.e Q;
    public final dagger.internal.c Q2;
    public dagger.internal.c Q3;
    public final f3 Q4;
    public final dagger.internal.e R;
    public final dagger.internal.c R2;
    public dagger.internal.c R3;
    public final dagger.internal.c S;
    public final dagger.internal.c S2;
    public dagger.internal.c S3;
    public final dagger.internal.c T;
    public final dagger.internal.c T1;
    public final f3 T2;
    public dagger.internal.c T3;
    public final dagger.internal.c U;
    public final dagger.internal.c U1;
    public final f3 U2;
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
    public final dagger.internal.c Y2;
    public dagger.internal.c Y3;
    public final dagger.internal.c Z;
    public final dagger.internal.c Z1;
    public final dagger.internal.c Z2;
    public dagger.internal.c Z3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SplitPageOverlayFragment f39467a;
    public final dagger.internal.c a2;
    public final dagger.internal.c a3;
    public dagger.internal.c a4;
    public final w1 b;
    public final dagger.internal.c b2;
    public final dagger.internal.c b3;
    public dagger.internal.c b4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y0 f39468c;
    public final f3 c0;
    public final f3 c1;
    public final dagger.internal.c c2;
    public final f3 c3;
    public dagger.internal.c c4;
    public final dagger.internal.c d2;
    public final dagger.internal.c d3;
    public f3 d4;
    public final f3 e1;
    public final dagger.internal.c e2;
    public final dagger.internal.c e3;
    public dagger.internal.c e4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f39471f;
    public final dagger.internal.c f2;
    public final dagger.internal.c f3;
    public dagger.internal.c f4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f39472g;
    public final f3 g1;
    public final f3 g2;
    public final dagger.internal.e g3;
    public dagger.internal.c g4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f39473h;
    public final dagger.internal.e h2;
    public final dagger.internal.c h3;
    public dagger.internal.c h4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f39474i;
    public final dagger.internal.e i2;
    public final dagger.internal.c i3;
    public dagger.internal.e i4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f39475j;
    public final dagger.internal.c j2;
    public final dagger.internal.c j3;
    public f3 j4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f39476k;
    public final dagger.internal.c k2;
    public final dagger.internal.c k3;
    public dagger.internal.c k4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39477l;
    public final dagger.internal.c l2;
    public final dagger.internal.c l3;
    public dagger.internal.c l4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f3 f39478m;
    public final dagger.internal.c m2;
    public final dagger.internal.e m3;
    public dagger.internal.c m4;
    public final f3 n;
    public final dagger.internal.c n2;
    public final dagger.internal.e n3;
    public dagger.internal.c n4;
    public final f3 o;
    public final dagger.internal.c o2;
    public final dagger.internal.e o3;
    public dagger.internal.c o4;
    public final f3 p;
    public final dagger.internal.c p0;
    public final f3 p1;
    public final dagger.internal.c p2;
    public final dagger.internal.e p3;
    public dagger.internal.c p4;
    public final dagger.internal.c q;
    public final dagger.internal.c q2;
    public final dagger.internal.c q3;
    public dagger.internal.c q4;
    public final dagger.internal.c r;
    public final dagger.internal.c r2;
    public final dagger.internal.c r3;
    public dagger.internal.e r4;
    public final dagger.internal.c s;
    public final f3 s2;
    public final dagger.internal.c s3;
    public final dagger.internal.c s4;
    public final dagger.internal.c t;
    public final f3 t2;
    public final dagger.internal.e t3;
    public final dagger.internal.e t4;
    public final dagger.internal.c u;
    public final f3 u2;
    public final dagger.internal.c u3;
    public final dagger.internal.e u4;
    public final f3 v;
    public final f3 v2;
    public final dagger.internal.c v3;
    public final dagger.internal.e v4;
    public final dagger.internal.e w;
    public final dagger.internal.e w2;
    public final dagger.internal.c w3;
    public final f3 w4;
    public final dagger.internal.e x;
    public final dagger.internal.c x1;
    public final dagger.internal.c x2;
    public final dagger.internal.c x3;
    public final dagger.internal.e x4;
    public final f3 y;
    public final dagger.internal.c y1;
    public final f3 y2;
    public final dagger.internal.c y3;
    public final f3 y4;
    public final f3 z;
    public final dagger.internal.c z2;
    public dagger.internal.c z3;
    public final dagger.internal.e z4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d5 f39469d = this;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.a f39470e = new dagger.internal.a();

    public d5(w1 w1Var, y0 y0Var, SplitPageOverlayFragment splitPageOverlayFragment) {
        this.b = w1Var;
        this.f39468c = y0Var;
        this.f39467a = splitPageOverlayFragment;
        this.f39471f = n0.c(w1Var, y0Var, this, 4);
        this.f39472g = n0.c(w1Var, y0Var, this, 6);
        this.f39473h = n0.c(w1Var, y0Var, this, 5);
        this.f39474i = n0.c(w1Var, y0Var, this, 7);
        this.f39475j = n0.c(w1Var, y0Var, this, 8);
        this.f39476k = n0.c(w1Var, y0Var, this, 9);
        this.f39477l = n0.c(w1Var, y0Var, this, 10);
        int i2 = 24;
        this.f39478m = new f3(w1Var, y0Var, this, 12, i2);
        this.n = new f3(w1Var, y0Var, this, 13, i2);
        this.o = new f3(w1Var, y0Var, this, 11, i2);
        this.p = new f3(w1Var, y0Var, this, 3, i2);
        this.q = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.t, w1Var.r, w1Var.N, w1Var.v, 0));
        this.r = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.t, w1Var.N, 1));
        int i3 = 0;
        this.s = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.t, w1Var.N, i3));
        this.t = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.t, w1Var.N, w1Var.r, i3));
        v1 v1Var = w1Var.r;
        this.u = l0.B(w1Var.t, w1Var.f40463h, v1Var, w1Var.f40467l);
        int i4 = 24;
        this.v = new f3(w1Var, y0Var, this, 14, i4);
        this.w = dagger.internal.f.a(new f3(w1Var, y0Var, this, 16, i4));
        this.x = dagger.internal.f.a(new f3(w1Var, y0Var, this, 17, i4));
        this.y = new f3(w1Var, y0Var, this, 15, i4);
        this.z = new f3(w1Var, y0Var, this, 20, i4);
        this.A = n0.c(w1Var, y0Var, this, 21);
        this.B = new f3(w1Var, y0Var, this, 22, i4);
        this.C = new f3(w1Var, y0Var, this, 19, i4);
        this.D = new f3(w1Var, y0Var, this, 18, i4);
        this.E = n0.c(w1Var, y0Var, this, 23);
        this.F = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
        this.G = n0.c(w1Var, y0Var, this, 24);
        int i5 = 24;
        this.H = new f3(w1Var, y0Var, this, 25, i5);
        this.I = new f3(w1Var, y0Var, this, 26, i5);
        dagger.internal.e eVarC = n0.c(w1Var, y0Var, this, 27);
        this.J = eVarC;
        this.K = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.t(this.f39470e, this.p, this.q, this.r, this.s, this.t, this.u, w1Var.r, w1Var.pb, this.v, this.y, w1Var.E3, w1Var.v, w1Var.G7, this.D, this.E, w1Var.Y, this.F, w1Var.o, w1Var.l3, this.G, this.C, w1Var.t, this.o, w1Var.N, this.H, this.I, eVarC));
        this.L = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, this.G, y0Var.f40588f, w1Var.o, this.A, 3));
        f3 f3Var = new f3(w1Var, y0Var, this, 28, 24);
        this.M = f3Var;
        this.N = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.r, w1Var.t, f3Var, w1Var.Z, 22));
        dagger.internal.e eVarC2 = n0.c(w1Var, y0Var, this, 29);
        this.O = eVarC2;
        this.P = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.N, w1Var.K7, w1Var.L7, eVarC2, 13));
        this.Q = dagger.internal.b.b(new f3(w1Var, y0Var, this, 2, 24));
        this.R = n0.c(w1Var, y0Var, this, 31);
        this.S = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.O, this.M, y0Var.f40595m, this.A, w1Var.L9, 12));
        int i6 = 2;
        this.T = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.O, this.M, y0Var.f40595m, this.A, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.f39475j, this.J, i6));
        this.U = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.O, this.M, y0Var.f40595m, this.A, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.f39475j, this.J, i6));
        this.V = dagger.internal.c.a(dagger.internal.d.a());
        this.W = n0.c(w1Var, y0Var, this, 32);
        this.X = n0.c(w1Var, y0Var, this, 33);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11));
        this.Y = cVarA;
        this.Z = k0.h(in.swiggy.android.compose.screen.host.o6.k(cVarA, w1Var.N, w1Var.f40459d, y0Var.f40589g), w1Var.r);
        f3 f3Var2 = new f3(w1Var, y0Var, this, 34, 24);
        this.c0 = f3Var2;
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, f3Var2, this.f39475j, y0Var.f40589g, w1Var.Q, 2));
        this.p0 = cVarA2;
        this.A0 = k0.f(cVarA2);
        int i7 = 24;
        this.C0 = new f3(w1Var, y0Var, this, 35, i7);
        f3 f3Var3 = new f3(w1Var, y0Var, this, 36, i7);
        f3 f3Var4 = new f3(w1Var, y0Var, this, 37, i7);
        this.c1 = f3Var4;
        f3 f3Var5 = new f3(w1Var, y0Var, this, 38, i7);
        this.e1 = f3Var5;
        f3 f3Var6 = new f3(w1Var, y0Var, this, 39, i7);
        f3 f3Var7 = new f3(w1Var, y0Var, this, 40, i7);
        this.g1 = f3Var7;
        f3 f3Var8 = new f3(w1Var, y0Var, this, 41, i7);
        this.p1 = f3Var8;
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(f3Var3, f3Var4, w1Var.L7, y0Var.f40589g, f3Var5, w1Var.U7, w1Var.f40465j, f3Var6, f3Var7, f3Var8, this.f39474i, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, 1));
        this.x1 = cVarA3;
        this.y1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.C0, cVarA3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, y0Var.f40589g, w1Var.l3, this.f39475j, 3));
        int i8 = 3;
        this.A1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.C0, this.x1, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, y0Var.f40589g, w1Var.l3, this.f39475j, i8));
        dagger.internal.c cVarA4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.C0, this.x1, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, y0Var.f40589g, w1Var.l3, this.f39475j, i8));
        this.C1 = cVarA4;
        this.T1 = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.y1, this.A1, cVarA4));
        this.U1 = l0.j(w1Var.t);
        this.V1 = l0.p(w1Var.G5);
        this.W1 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.O, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.A, 2));
        dagger.internal.c cVarA5 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, new f3(w1Var, y0Var, this, 42, 24), this.O, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.X1 = cVarA5;
        this.Y1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.W1, cVarA5, new f3(w1Var, y0Var, this, 43, 24), w1Var.Ra, w1Var.f40463h));
        this.Z1 = k0.o(w1Var.l3, this.f39474i, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.a2 = cVarI;
        this.b2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.C0, this.W1, this.X1, this.Z1, this.x1, w1Var.K7, y0Var.f40588f, w1Var.L7, cVarI, w1Var.s3));
        this.c2 = dagger.internal.c.a(dagger.internal.d.a());
        this.d2 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.f39474i);
        this.e2 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.f39474i);
        this.f2 = l0.A(this.A);
        this.g2 = new f3(w1Var, y0Var, this, 44, 24);
        this.h2 = n0.c(w1Var, y0Var, this, 45);
        dagger.internal.e eVarC3 = n0.c(w1Var, y0Var, this, 46);
        this.i2 = eVarC3;
        this.j2 = l0.o(y0Var.f40589g, w1Var.r, w1Var.N, this.h2, eVarC3);
        dagger.internal.e eVarC4 = n0.c(w1Var, y0Var, this, 47);
        v1 v1Var2 = w1Var.r;
        f3 f3Var9 = this.g2;
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.e eVar2 = w1Var.r9;
        dagger.internal.e eVar3 = this.f39473h;
        dagger.internal.c cVarA6 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var2, f3Var9, eVar, eVar2, eVar3, w1Var.o, y0Var.f40589g, eVar3, this.j2, y0Var.f40593k, eVarC4, w1Var.N, w1Var.j9, this.f39475j, 1));
        this.k2 = cVarA6;
        this.l2 = k0.C(cVarA6);
        this.m2 = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, n0.c(w1Var, y0Var, this, 48), this.f39477l, 8)));
        this.n2 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.A);
        this.o2 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, this.B, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), y0Var.q))), w1Var.K7, w1Var.L7, w1Var.N);
        this.p2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, y0Var.f40589g, w1Var.o, w1Var.l3, 1));
        this.q2 = l0.g(this.p2, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, y0Var.f40589g, w1Var.o, w1Var.l3, 0)));
        this.r2 = k0.x(w1Var.t);
        int i9 = 24;
        this.s2 = new f3(w1Var, y0Var, this, 50, i9);
        this.t2 = new f3(w1Var, y0Var, this, 51, i9);
        this.u2 = new f3(w1Var, y0Var, this, 52, i9);
        this.v2 = new f3(w1Var, y0Var, this, 53, i9);
        dagger.internal.e eVarC5 = n0.c(w1Var, y0Var, this, 54);
        this.w2 = eVarC5;
        this.x2 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, y0Var.f40593k, w1Var.o, y0Var.f40589g, this.f39473h, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, this.h2, w1Var.s3, this.r2, this.s2, this.t2, this.u2, this.v2, this.c1, this.p1, this.e1, w1Var.f40465j, this.g1, w1Var.o9, w1Var.p9, w1Var.H5, eVarC5, this.i2, this.A, this.f39475j, new f3(w1Var, y0Var, this, 55, i9)));
        f3 f3Var10 = new f3(w1Var, y0Var, this, 56, 24);
        this.y2 = f3Var10;
        this.z2 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, f3Var10, this.r2, this.w2, 1));
        int i10 = 24;
        this.A2 = new f3(w1Var, y0Var, this, 58, i10);
        this.B2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, y0Var.f40589g, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.r2, new f3(w1Var, y0Var, this, 57, i10), 5));
        this.C2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.r2, new f3(w1Var, y0Var, this, 59, 24), 6));
        dagger.internal.c cVar = m6.f40001a;
        f3 f3Var11 = new f3(w1Var, y0Var, this, 60, 24);
        this.D2 = f3Var11;
        this.E2 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, y0Var.f40589g, this.f39473h, w1Var.f40463h, this.r2, w1Var.s3, w1Var.f40465j, this.A2, cVar, f3Var11, 6));
        this.F2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(this.c0, w1Var.o, y0Var.f40589g, w1Var.r9, this.f39473h, this.A2, this.r2, w1Var.f40463h, this.D2, y0Var.f40595m, 4));
        this.G2 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, this.c0, w1Var.o, y0Var.f40589g, this.f39473h, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, y0Var.f40588f, this.r2, this.f39474i, w1Var.ab, this.f39475j, new f3(w1Var, y0Var, this, 61, 24), 3));
        this.H2 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.Z, this.A0, this.T1, this.U1, this.V1, this.Y1, this.b2, this.c2, this.d2, this.e2, this.f2, this.l2, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.m2, w1Var.E3, this.n2, this.o2, y0Var.f40589g, w1Var.I, w1Var.f40463h, this.a2, new f3(w1Var, y0Var, this, 49, 24), w1Var.l3, this.A, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.O);
        this.I2 = cVarH;
        this.J2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.f39473h, this.S, y0Var.f40589g, y0Var.f40588f, this.H2, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.K2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.O, this.M, y0Var.f40595m, this.A, w1Var.L9, 12));
        dagger.internal.c cVarA7 = dagger.internal.c.a(dagger.internal.d.a());
        f3 f3Var12 = new f3(w1Var, y0Var, this, 62, 24);
        this.L2 = f3Var12;
        this.M2 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.H2, cVarA7, w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, this.I, f3Var12, w1Var.Y, this.M, this.A, this.J, y0Var.f40595m, 1));
        this.N2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, this.f39478m, w1Var.N, w1Var.r, y0Var.f40589g, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, this.C, w1Var.I, w1Var.La, this.A, 1));
        this.O2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, y0Var.f40589g, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, this.C, this.f39478m, new f3(w1Var, y0Var, this, 63, 24), this.A, this.J, 2));
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var3 = w1Var.r;
        this.P2 = in.swiggy.android.compose.screen.host.o6.e(aVar, this.x1, this.J, this.A, v1Var3);
        this.Q2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, y0Var.f40589g, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, this.C, this.f39478m, w1Var.f40463h, this.A, this.J, 3));
        v1 v1Var4 = w1Var.K7;
        this.R2 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var4);
        v1 v1Var5 = w1Var.K7;
        this.S2 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, y0Var.f40589g, v1Var5, w1Var.r);
        int i11 = 24;
        f3 f3Var13 = new f3(w1Var, y0Var, this, 64, i11);
        this.T2 = f3Var13;
        f3 f3Var14 = new f3(w1Var, y0Var, this, 65, i11);
        this.U2 = f3Var14;
        this.V2 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(f3Var13, f3Var14, w1Var.r, 18)), w1Var.r);
        this.W2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.T2, this.U2, w1Var.N, 17));
        this.X2 = in.swiggy.android.compose.screen.host.o6.d(w1Var.N);
        this.Y2 = in.swiggy.android.compose.screen.host.o6.l(y0Var.f40589g);
        this.Z2 = in.swiggy.android.compose.screen.host.o6.l(y0Var.f40589g);
        int i12 = 8;
        this.a3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, y0Var.f40588f, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i12));
        this.b3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, y0Var.f40588f, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i12));
        this.c3 = new f3(w1Var, y0Var, this, 66, 24);
        this.d3 = dagger.internal.c.a(dagger.internal.d.a());
        this.e3 = com.swiggy.assure.v1.x0.i(w1Var.r, w1Var.N, this.A);
        this.f3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.K7, w1Var.E3, w1Var.N, y0Var.f40589g, w1Var.I, this.A, 9));
        this.g3 = dagger.internal.b.b(new f3(w1Var, y0Var, this, 30, 24));
        this.h3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.N, w1Var.t, w1Var.r, 20));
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
        this.i3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar4, v1Var6, eVar5, v1Var7, eVar6, eVar7, eVar8, v1Var8, v1Var8, aVar2, eVar9, eVar9, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, aVar2, y0Var.f40589g, 2));
        this.j3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.r, w1Var.u5, w1Var.t, w1Var.K7, w1Var.Y, w1Var.N, y0Var.f40589g, 5));
        this.k3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.K7, y0Var.f40589g, w1Var.N, w1Var.Y, 27));
        this.l3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, w1Var.N, w1Var.r, y0Var.f40589g, w1Var.f40463h, this.f39475j, 17));
        this.m3 = dagger.internal.b.b(new f3(w1Var, y0Var, this, 67, 24));
        this.n3 = n0.c(w1Var, y0Var, this, 70);
        this.o3 = n0.c(w1Var, y0Var, this, 69);
        this.p3 = n0.c(w1Var, y0Var, this, 71);
        this.q3 = m0.d(w1Var.N, w1Var.t, n0.c(w1Var, y0Var, this, 72), w1Var.r);
        this.r3 = dagger.internal.c.a(dagger.internal.d.a());
        this.s3 = k0.e(w1Var.N, w1Var.r, w1Var.f40463h);
        dagger.internal.e eVarC6 = n0.c(w1Var, y0Var, this, 73);
        this.t3 = eVarC6;
        this.u3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.r, w1Var.K7, w1Var.L7, y0Var.f40589g, w1Var.N, w1Var.t, eVarC6, w1Var.l3, 3));
        v1 v1Var9 = w1Var.K7;
        v1 v1Var10 = w1Var.L7;
        this.v3 = m0.f(w1Var.N, y0Var.f40589g, v1Var9, v1Var10);
        this.w3 = k0.c(w1Var.N, w1Var.t);
        this.x3 = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.y3 = l0.q(w1Var.r, w1Var.N);
        f();
        g();
        int i13 = 24;
        dagger.internal.a.a(this.f39470e, new f3(w1Var, y0Var, this, 1, i13));
        this.s4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(this.G, w1Var.N, w1Var.l3, w1Var.f40463h, w1Var.Y, w1Var.t, w1Var.r, 2));
        this.t4 = dagger.internal.f.a(new f3(w1Var, y0Var, this, 81, i13));
        this.u4 = dagger.internal.f.a(new f3(w1Var, y0Var, this, 82, i13));
        this.v4 = dagger.internal.f.a(new f3(w1Var, y0Var, this, 83, i13));
        this.w4 = new f3(w1Var, y0Var, this, 80, i13);
        this.x4 = dagger.internal.f.a(new f3(w1Var, y0Var, this, 85, i13));
        this.y4 = new f3(w1Var, y0Var, this, 84, i13);
        this.z4 = dagger.internal.f.a(new f3(w1Var, y0Var, this, 86, i13));
        this.A4 = new f3(w1Var, y0Var, this, 88, i13);
        this.B4 = new f3(w1Var, y0Var, this, 87, i13);
        this.C4 = new f3(w1Var, y0Var, this, 79, i13);
        this.D4 = new f3(w1Var, y0Var, this, 89, i13);
        this.E4 = new f3(w1Var, y0Var, this, 91, i13);
        this.F4 = new f3(w1Var, y0Var, this, 90, i13);
        this.G4 = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.Aa, 16));
        this.H4 = new f3(w1Var, y0Var, this, 92, i13);
        this.I4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.f39470e, this.p, this.o, 19));
        int i14 = 24;
        this.J4 = new f3(w1Var, y0Var, this, 0, i14);
        this.K4 = n0.c(w1Var, y0Var, this, 95);
        this.L4 = n0.c(w1Var, y0Var, this, 96);
        this.M4 = n0.c(w1Var, y0Var, this, 97);
        this.N4 = n0.c(w1Var, y0Var, this, 98);
        this.O4 = new f3(w1Var, y0Var, this, 99, i14);
        this.P4 = n0.c(w1Var, y0Var, this, 94);
        this.Q4 = new f3(w1Var, y0Var, this, 93, i14);
    }

    public static void b(d5 d5Var, in.swiggy.android.feature.listing.factories.c cVar) {
        cVar.W = (in.swiggy.android.apputils.d0) d5Var.b.l3.get();
    }

    public static void c(d5 d5Var, in.swiggy.android.mxn.instamart.crossitems.b bVar) {
        w1 w1Var = d5Var.b;
        in.swiggy.android.instamart.api.b bVarG = w1Var.G();
        in.swiggy.android.tejas.commons.transformers.c cVar = (in.swiggy.android.tejas.commons.transformers.c) d5Var.w.get();
        w1 w1Var2 = d5Var.b;
        bVar.f59789a = new androidx.camera.core.imagecapture.k(bVarG, new in.swiggy.android.instamart.transformers.b(cVar, (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), (in.swiggy.android.tejas.api.c) d5Var.x.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(false, 3));
        bVar.b = (in.swiggy.android.imCart.y) w1Var.E3.get();
        bVar.f59790c = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
        bVar.f59791d = (in.swiggy.android.viewmodelfactoryutils.l) d5Var.f39470e.get();
        bVar.f59792e = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
        bVar.f59793f = (IFeatureFlags) w1Var.f40463h.get();
        bVar.f59794g = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) d5Var.C.get();
        bVar.f59795h = (String) d5Var.f39471f.get();
    }

    public static void d(d5 d5Var, in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h hVar) {
        hVar.v = dagger.internal.b.a(d5Var.f39470e);
        w1 w1Var = d5Var.b;
        hVar.w = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
        hVar.x = (in.swiggy.android.repositories.listing.d) w1Var.G7.get();
        hVar.y = (dagger.b) d5Var.s4.f27364a;
        hVar.z = dagger.internal.b.a(d5Var.y);
        hVar.A = dagger.internal.b.a(d5Var.D4);
        hVar.B = dagger.internal.b.a(w1Var.r);
        hVar.C = dagger.internal.b.a(d5Var.F4);
        hVar.D = dagger.internal.b.a(w1Var.E3);
        hVar.E = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        hVar.F = (dagger.b) d5Var.F.f27364a;
        hVar.G = dagger.internal.b.a(d5Var.G4);
        hVar.H = dagger.internal.b.a(w1Var.o);
        hVar.I = dagger.internal.b.a(d5Var.H4);
        hVar.J = (dagger.b) d5Var.I4.f27364a;
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d e() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final void f() {
        w1 w1Var = this.b;
        this.z3 = in.swiggy.android.compose.screen.host.o6.z(w1Var.N, w1Var.r, w1Var.t);
        this.A3 = k0.l(w1Var.r, w1Var.N);
        this.B3 = k0.m(w1Var.r, w1Var.N, w1Var.t);
        this.C3 = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.D3 = m0.g(w1Var.N, w1Var.r, w1Var.u5);
        this.E3 = l0.z(w1Var.N, w1Var.r);
        y0 y0Var = this.f39468c;
        this.F3 = dagger.internal.b.b(new f3(w1Var, y0Var, this.f39469d, 74, 24));
        dagger.internal.c cVarV = k0.v(w1Var.N, w1Var.r);
        this.G3 = cVarV;
        dagger.internal.c cVar = this.z3;
        dagger.internal.c cVar2 = this.A3;
        dagger.internal.c cVar3 = this.B3;
        dagger.internal.c cVar4 = this.C3;
        dagger.internal.c cVar5 = this.D3;
        dagger.internal.c cVar6 = this.E3;
        v1 v1Var = w1Var.r;
        dagger.internal.e eVar = w1Var.f40459d;
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var2 = w1Var.K7;
        v1 v1Var3 = w1Var.L7;
        dagger.internal.e eVar2 = w1Var.g3;
        dagger.internal.e eVar3 = w1Var.s3;
        dagger.internal.e eVar4 = w1Var.f40463h;
        this.H3 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.x3, this.y3, cVar, cVar2, cVar3, cVar4, cVar5, cVar6, v1Var, eVar, aVar, v1Var2, v1Var3, eVar2, eVar3, eVar4, this.A, this.F3, y0Var.u, cVarV, w1Var.G7, eVar4, w1Var.f40467l));
        dagger.internal.c cVar7 = this.z3;
        dagger.internal.c cVar8 = this.A3;
        dagger.internal.c cVar9 = this.B3;
        dagger.internal.c cVar10 = this.C3;
        dagger.internal.c cVar11 = this.D3;
        dagger.internal.c cVar12 = this.E3;
        v1 v1Var4 = w1Var.r;
        dagger.internal.e eVar5 = w1Var.f40459d;
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var5 = w1Var.K7;
        v1 v1Var6 = w1Var.L7;
        dagger.internal.e eVar6 = w1Var.g3;
        dagger.internal.e eVar7 = w1Var.s3;
        dagger.internal.e eVar8 = w1Var.f40463h;
        this.I3 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.x3, this.y3, cVar7, cVar8, cVar9, cVar10, cVar11, cVar12, v1Var4, eVar5, aVar2, v1Var5, v1Var6, eVar6, eVar7, eVar8, this.F3, y0Var.u, this.G3, w1Var.G7, eVar8, w1Var.f40467l, aVar2, 0));
        dagger.internal.c cVar13 = this.z3;
        dagger.internal.c cVar14 = this.A3;
        dagger.internal.c cVar15 = this.B3;
        dagger.internal.c cVar16 = this.C3;
        dagger.internal.c cVar17 = this.D3;
        dagger.internal.c cVar18 = this.E3;
        v1 v1Var7 = w1Var.r;
        dagger.internal.e eVar9 = w1Var.f40459d;
        dagger.internal.a aVar3 = w1Var.N;
        v1 v1Var8 = w1Var.K7;
        v1 v1Var9 = w1Var.L7;
        dagger.internal.e eVar10 = w1Var.g3;
        dagger.internal.e eVar11 = w1Var.s3;
        dagger.internal.e eVar12 = w1Var.f40463h;
        this.J3 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.x3, this.y3, cVar13, cVar14, cVar15, cVar16, cVar17, cVar18, v1Var7, eVar9, aVar3, v1Var8, v1Var9, eVar10, eVar11, eVar12, this.F3, y0Var.u, this.G3, w1Var.G7, eVar12, w1Var.f40467l, aVar3, 1));
        v1 v1Var10 = w1Var.r;
        dagger.internal.e eVar13 = w1Var.t;
        v1 v1Var11 = w1Var.l3;
        dagger.internal.e eVar14 = this.f39475j;
        this.K3 = l0.n(eVar13, eVar14, v1Var10, v1Var11);
        this.L3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(this.x3, this.y3, this.z3, this.A3, this.B3, this.C3, this.D3, this.E3, w1Var.r, w1Var.f40459d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.g3, w1Var.s3, w1Var.f40463h, this.A, this.F3, 1));
        this.M3 = l0.l(w1Var.t, eVar14, w1Var.r);
        this.N3 = m0.c(w1Var.N, y0Var.f40589g, this.O);
        this.O3 = k0.u(w1Var.N, y0Var.f40589g);
        v1 v1Var12 = w1Var.u5;
        this.P3 = l0.e(w1Var.N, y0Var.f40589g, v1Var12, w1Var.r);
        v1 v1Var13 = w1Var.u5;
        this.Q3 = l0.e(w1Var.N, y0Var.f40589g, v1Var13, w1Var.r);
        this.R3 = in.swiggy.android.compose.screen.host.o6.h(w1Var.N, w1Var.r, y0Var.f40589g);
        this.S3 = l0.f(w1Var.N, w1Var.r);
        this.T3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.r, this.O, y0Var.f40589g, this.f39473h, 4));
        this.U3 = k0.d(w1Var.N, w1Var.t, w1Var.u5, w1Var.r);
        this.V3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.f40460e, w1Var.r, w1Var.U7, y0Var.f40589g, 12));
        int i2 = 5;
        this.W3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.c0, this.f39475j, i2));
        this.X3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.c0, this.f39475j, i2));
    }

    public final void g() {
        w1 w1Var = this.b;
        this.Y3 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.c0, this.f39475j, w1Var.K7, this.f39470e, w1Var.H7, this.o));
        v1 v1Var = w1Var.r;
        dagger.internal.e eVar = w1Var.t;
        v1 v1Var2 = w1Var.u5;
        dagger.internal.a aVar = w1Var.N;
        y0 y0Var = this.f39468c;
        this.Z3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(v1Var, eVar, v1Var2, aVar, y0Var.f40589g, w1Var.f40463h, 18));
        v1 v1Var3 = w1Var.r;
        this.a4 = m0.e(w1Var.N, w1Var.t, y0Var.f40589g, v1Var3, w1Var.u5);
        v1 v1Var4 = w1Var.r;
        this.b4 = l0.d(w1Var.N, w1Var.t, y0Var.f40589g, v1Var4, w1Var.u5);
        d5 d5Var = this.f39469d;
        this.c4 = k0.k(dagger.internal.f.a(new f3(w1Var, y0Var, d5Var, 75, 24)), w1Var.o, w1Var.r, w1Var.N, y0Var.f40589g);
        f3 f3Var = new f3(w1Var, y0Var, d5Var, 76, 24);
        this.d4 = f3Var;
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
        int i2 = 1;
        this.e4 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar2, v1Var5, eVar3, v1Var6, eVar4, eVar5, eVar6, v1Var7, v1Var7, aVar2, eVar7, eVar7, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, y0Var.f40589g, f3Var, w1Var.Y, i2));
        this.f4 = l0.m(y0Var.f40589g, w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d);
        this.g4 = k0.t(w1Var.N);
        this.h4 = k0.z(w1Var.r, w1Var.t);
        this.i4 = n0.c(w1Var, y0Var, d5Var, 78);
        this.j4 = new f3(w1Var, y0Var, d5Var, 77, 24);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.f40467l, w1Var.N, w1Var.f40466k, w1Var.r, w1Var.f40463h, w1Var.Y, w1Var.f40459d, w1Var.K7, w1Var.L7, w1Var.o, w1Var.f40465j, w1Var.s3, 1));
        this.k4 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(this.f39471f, (dagger.internal.e) w1Var.r, w1Var.t, (dagger.internal.e) w1Var.N, y0Var.f40589g, (dagger.internal.e) this.h4, (dagger.internal.e) this.j4, cVarA, w1Var.f40466k, (dagger.internal.e) w1Var.Z, w1Var.f40463h, this.f39475j));
        this.l4 = l0.c(w1Var.N, w1Var.Y, w1Var.H7);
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
        this.m4 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar8, v1Var8, eVar9, v1Var9, eVar10, eVar11, eVar12, v1Var10, v1Var10, aVar3, eVar13, eVar13, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, y0Var.f40589g, this.d4, w1Var.Y, i2));
        dagger.internal.c cVarT = l0.t(w1Var.L7, w1Var.K7, y0Var.f40593k);
        dagger.internal.a aVar4 = w1Var.N;
        this.n4 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(aVar4, y0Var.f40589g, this.x1, this.y2, cVarT, this.f39470e, w1Var.s9, w1Var.f40466k, w1Var.f40465j, w1Var.l3, this.f39473h, w1Var.u5, aVar4, w1Var.t9, w1Var.f40459d));
        this.o4 = l0.b(w1Var.N, y0Var.f40589g);
        this.p4 = m0.b(w1Var.N, y0Var.f40589g);
        this.q4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, this.t3, y0Var.f40589g, w1Var.f40459d, w1Var.t, w1Var.r, 6));
        this.r4 = dagger.internal.b.b(new f3(w1Var, y0Var, d5Var, 68, 24));
    }

    public final in.swiggy.android.listingkit.utils.h h() {
        return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final in.swiggy.android.widget.instamart.item.dependencies.a i() {
        w1 w1Var = this.b;
        return new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), this.z, (IFeatureFlags) w1Var.f40463h.get(), dagger.internal.b.a(w1Var.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), this.A, w1Var.P0(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), w1Var.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), dagger.internal.b.a(w1Var.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) this.B.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), w1Var.n0(), w1Var.H(), w1Var.J0(), (in.swiggy.android.imCart.u) w1Var.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39468c.f40589g.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var.y9.get(), w1Var.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        SplitPageOverlayFragment splitPageOverlayFragment = (SplitPageOverlayFragment) obj;
        y0 y0Var = this.f39468c;
        splitPageOverlayFragment.O = (dagger.android.c) ((q4) y0Var.Y).get();
        splitPageOverlayFragment.Q = this.J4;
        w1 w1Var = this.b;
        splitPageOverlayFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        splitPageOverlayFragment.Y = dagger.internal.b.a(w1Var.E2);
        splitPageOverlayFragment.x1 = dagger.internal.b.a(w1Var.Ba);
        splitPageOverlayFragment.y1 = dagger.internal.b.a(w1Var.r);
        splitPageOverlayFragment.A1 = dagger.internal.b.a(this.Q4);
        splitPageOverlayFragment.C1 = dagger.internal.b.a(this.G);
        splitPageOverlayFragment.T1 = dagger.internal.b.a(y0Var.f40588f);
        splitPageOverlayFragment.U1 = dagger.internal.b.a(w1Var.db);
    }

    public final in.swiggy.android.instamart.alerts.b j() {
        return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final in.swiggy.android.listingkit.utils.k k() {
        return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final Map l() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
        in.swiggy.android.dovoucher.factory.a aVar = new in.swiggy.android.dovoucher.factory.a(0);
        aVar.b = (dagger.b) this.q2.f27364a;
        in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA, GridSkuCollectionsSection.class, aVar);
        bVarN.f73057c = (dagger.b) this.x2.f27364a;
        w1 w1Var = this.b;
        bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        n0VarA.b(GridDishFirstSection.class, bVarN);
        in.swiggy.android.widget.grid.meals.b bVar = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
        bVar.f72382c = (dagger.b) this.z2.f27364a;
        in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA, GridMealsSection.class, bVar);
        aVarV.b = (dagger.b) this.B2.f27364a;
        in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
        aVarW.b = (dagger.b) this.C2.f27364a;
        aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA, GridSimilarRestaurantSection.class, aVarW);
        aVarA.f72949a = (dagger.b) this.E2.f27364a;
        aVarA.b = (dagger.b) this.F2.f27364a;
        aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        aVarA.f72957j = (SharedPreferences) w1Var.f40459d.get();
        in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
        aVarJ.b = (dagger.b) this.G2.f27364a;
        n0VarA.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
        in.swiggy.android.mvvm.h hVarC = da.c(w1Var);
        f3 f3Var = this.C;
        n0VarA.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(hVarC, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get()));
        n0VarA.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get()));
        n0VarA.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), da.c(w1Var)));
        n0VarA.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get(), 0));
        y0 y0Var = this.f39468c;
        n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get(), h()));
        n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get(), h()));
        n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get(), 1));
        n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
        n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(e(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get(), (dagger.b) this.x1.f27364a));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
        return n0VarA.a();
    }

    public final Map m() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(15);
        n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
        return n0VarA.a();
    }

    public final Map n() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(6);
        in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
        w1 w1Var = this.b;
        aVar.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVar.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVar.f79389c = (IFeatureFlags) w1Var.f40463h.get();
        aVar.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
        aVar.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        y0 y0Var = this.f39468c;
        aVar.f79392f = (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get();
        aVar.f79394h = (io.reactivex.internal.disposables.a) this.f39473h.get();
        aVar.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVar.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVar.f79397k = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVar.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get();
        aVar.f79399m = (io.reactivex.processors.b) this.f39474i.get();
        aVar.n = dagger.internal.b.a(w1Var.y9);
        aVar.o = (in.swiggy.android.mndutils.interfaces.p) y0Var.f40588f.get();
        aVar.p = (SharedPreferences) w1Var.f40459d.get();
        aVar.f79393g = (in.swiggy.android.listingkit.handlers.a) this.f39475j.get();
        n0VarA.b(DinersoneRestaurantEntity.class, aVar);
        n0VarA.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) this.f39471f.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), dagger.internal.b.a(this.f39470e), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.handlers.b) this.f39476k.get()));
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        in.swiggy.android.menucommons.datamodel.h1 h1Var = (in.swiggy.android.menucommons.datamodel.h1) y0Var.f40594l.get();
        dagger.internal.e eVar = this.f39477l;
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a(kVar, cVar, h1Var, (in.swiggy.android.menu.impl.a) eVar.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), dagger.internal.b.a(this.o)));
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.menu.impl.a) eVar.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get()));
        return n0VarA.a();
    }

    public final Set o() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) this.S2.f27364a));
    }

    public final Set p() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) this.X2.f27364a));
    }

    public final Set q() {
        in.swiggy.android.dynamicwidget.common.theme.d dVarE = e();
        dagger.b bVar = (dagger.b) this.P2.f27364a;
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.C.get();
        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) this.f39468c.f40589g.get();
        in.swiggy.android.gridsectionfactory.view.a aVar2 = (in.swiggy.android.gridsectionfactory.view.a) this.f39478m.get();
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(dVarE, bVar, aVar, kVar, aVar2, dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.La), (SharedPreferences) w1Var.I.get()));
    }

    public final Set r() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) this.W2.f27364a));
    }

    public final Set s() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) this.R2.f27364a));
    }

    public final Set t() {
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (dagger.b) this.Y2.f27364a, (dagger.b) this.Z2.f27364a));
    }

    public final Set u() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) this.Q2.f27364a));
    }

    public final Set v() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) this.a3.f27364a, (dagger.b) this.b3.f27364a));
    }

    public final Set w() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) this.V2.f27364a));
    }

    public final Set x() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) this.f3.f27364a));
    }

    public final Set y() {
        return ImmutableSet.s((in.swiggy.android.viewmodelfactoryutils.e) this.Q.get(), (in.swiggy.android.viewmodelfactoryutils.e) this.g3.get(), (in.swiggy.android.viewmodelfactoryutils.e) this.m3.get(), (in.swiggy.android.viewmodelfactoryutils.e) this.r4.get());
    }

    public final Set z() {
        return ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]);
    }
}
