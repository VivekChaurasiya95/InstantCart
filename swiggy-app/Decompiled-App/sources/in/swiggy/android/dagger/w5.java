package in.swiggy.android.dagger;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class w5 implements dagger.android.b {
    public final dagger.internal.c A;
    public final dagger.internal.c A0;
    public final y2 A1;
    public final dagger.internal.e A2;
    public final dagger.internal.c B;
    public final dagger.internal.c B2;
    public final dagger.internal.c C;
    public final y2 C0;
    public final y2 C1;
    public final dagger.internal.c C2;
    public final dagger.internal.c D;
    public final dagger.internal.c D2;
    public final dagger.internal.c E;
    public final dagger.internal.c E2;
    public final dagger.internal.c F;
    public final dagger.internal.c G;
    public final dagger.internal.c H;
    public final dagger.internal.c I;
    public final dagger.internal.c J;
    public final dagger.internal.c K;
    public final dagger.internal.c L;
    public final dagger.internal.c M;
    public final dagger.internal.c N;
    public final dagger.internal.c O;
    public final dagger.internal.c P;
    public final dagger.internal.c Q;
    public final y2 R;
    public final dagger.internal.c S;
    public final dagger.internal.c T;
    public final dagger.internal.c T1;
    public final dagger.internal.c U;
    public final dagger.internal.c U1;
    public final dagger.internal.c V;
    public final dagger.internal.c V1;
    public final y2 W;
    public final dagger.internal.c W1;
    public final dagger.internal.c X;
    public final dagger.internal.c X1;
    public final dagger.internal.c Y;
    public final dagger.internal.c Y1;
    public final dagger.internal.c Z;
    public final dagger.internal.c Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.searchlanding.y f40505a;
    public final dagger.internal.c a2;
    public final w1 b;
    public final dagger.internal.c b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y0 f40506c;
    public final dagger.internal.c c0;
    public final dagger.internal.c c1;
    public final dagger.internal.c c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u5 f40507d;
    public final dagger.internal.c d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w5 f40508e = this;
    public final dagger.internal.c e1;
    public final y2 e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y2 f40509f;
    public final y2 f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y2 f40510g;
    public final y2 g1;
    public final dagger.internal.c g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40511h;
    public final dagger.internal.c h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40512i;
    public final dagger.internal.c i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y2 f40513j;
    public final dagger.internal.c j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final y2 f40514k;
    public final dagger.internal.c k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.c f40515l;
    public final dagger.internal.c l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f40516m;
    public final dagger.internal.c m2;
    public final dagger.internal.c n;
    public final y2 n2;
    public final dagger.internal.c o;
    public final dagger.internal.c o2;
    public final dagger.internal.c p;
    public final dagger.internal.c p0;
    public final dagger.internal.c p1;
    public final dagger.internal.c p2;
    public final dagger.internal.e q;
    public final dagger.internal.c q2;
    public final dagger.internal.e r;
    public final dagger.internal.e r2;
    public final dagger.internal.c s;
    public final dagger.internal.e s2;
    public final y2 t;
    public final dagger.internal.c t2;
    public final dagger.internal.c u;
    public final dagger.internal.c u2;
    public final y2 v;
    public final dagger.internal.e v2;
    public final y2 w;
    public final dagger.internal.c w2;
    public final y2 x;
    public final dagger.internal.c x1;
    public final dagger.internal.c x2;
    public final y2 y;
    public final dagger.internal.c y1;
    public final dagger.internal.a y2;
    public final y2 z;
    public final dagger.internal.c z2;

    public w5(w1 w1Var, y0 y0Var, u5 u5Var, in.swiggy.android.searchlanding.y yVar) {
        this.b = w1Var;
        this.f40506c = y0Var;
        this.f40507d = u5Var;
        this.f40505a = yVar;
        this.f40509f = new y2(w1Var, y0Var, u5Var, this, 0, 3);
        this.f40510g = new y2(w1Var, y0Var, u5Var, this, 1, 3);
        this.f40511h = dagger.internal.b.b(new y2(w1Var, y0Var, u5Var, this, 5, 3));
        this.f40512i = dagger.internal.b.b(new y2(w1Var, y0Var, u5Var, this, 4, 3));
        this.f40513j = new y2(w1Var, y0Var, u5Var, this, 7, 3);
        y2 y2Var = new y2(w1Var, y0Var, u5Var, this, 6, 3);
        this.f40514k = y2Var;
        this.f40515l = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(u5Var.w2, y2Var, y0Var.f40595m, u5Var.z, w1Var.L9, 12));
        dagger.internal.e eVarB = dagger.internal.b.b(new y2(w1Var, y0Var, u5Var, this, 8, 3));
        this.f40516m = eVarB;
        this.n = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(u5Var.w2, this.f40514k, y0Var.f40595m, u5Var.z, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, eVarB, u5Var.o, 2));
        this.o = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(u5Var.w2, this.f40514k, y0Var.f40595m, u5Var.z, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.f40516m, u5Var.o, 2));
        this.p = dagger.internal.c.a(dagger.internal.d.a());
        this.q = dagger.internal.b.b(new y2(w1Var, y0Var, u5Var, this, 9, 3));
        this.r = dagger.internal.b.b(new y2(w1Var, y0Var, u5Var, this, 10, 3));
        this.s = k0.h(in.swiggy.android.compose.screen.host.o6.k(dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11)), w1Var.N, w1Var.f40459d, y0Var.f40589g), w1Var.r);
        y2 y2Var2 = new y2(w1Var, y0Var, u5Var, this, 11, 3);
        this.t = y2Var2;
        this.u = k0.f(dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, y2Var2, this.f40516m, y0Var.f40589g, w1Var.Q, 2)));
        this.v = new y2(w1Var, y0Var, u5Var, this, 12, 3);
        y2 y2Var3 = new y2(w1Var, y0Var, u5Var, this, 13, 3);
        y2 y2Var4 = new y2(w1Var, y0Var, u5Var, this, 14, 3);
        this.w = y2Var4;
        y2 y2Var5 = new y2(w1Var, y0Var, u5Var, this, 15, 3);
        this.x = y2Var5;
        y2 y2Var6 = new y2(w1Var, y0Var, u5Var, this, 16, 3);
        y2 y2Var7 = new y2(w1Var, y0Var, u5Var, this, 17, 3);
        this.y = y2Var7;
        y2 y2Var8 = new y2(w1Var, y0Var, u5Var, this, 18, 3);
        this.z = y2Var8;
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(y2Var3, y2Var4, w1Var.L7, y0Var.f40589g, y2Var5, w1Var.U7, w1Var.f40465j, y2Var6, y2Var7, y2Var8, u5Var.p, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, 1));
        this.A = cVarA;
        this.B = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.v, cVarA, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, y0Var.f40589g, w1Var.l3, this.f40516m, 3));
        this.C = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.v, this.A, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, y0Var.f40589g, w1Var.l3, this.f40516m, 3));
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.v, this.A, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, y0Var.f40589g, w1Var.l3, this.f40516m, 3));
        this.D = cVarA2;
        this.E = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.B, this.C, cVarA2));
        this.F = l0.j(w1Var.t);
        this.G = l0.p(w1Var.G5);
        this.H = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, u5Var.w2, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, u5Var.z, 2));
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, new y2(w1Var, y0Var, u5Var, this, 19, 3), u5Var.w2, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.I = cVarA3;
        this.J = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.H, cVarA3, new y2(w1Var, y0Var, u5Var, this, 20, 3), w1Var.Ra, w1Var.f40463h));
        this.K = k0.o(w1Var.l3, u5Var.p, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.L = cVarI;
        this.M = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.v, this.H, this.I, this.K, this.A, w1Var.K7, y0Var.f40588f, w1Var.L7, cVarI, w1Var.s3));
        this.N = dagger.internal.c.a(dagger.internal.d.a());
        this.O = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), u5Var.p);
        this.P = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), u5Var.p);
        this.Q = l0.A(u5Var.z);
        this.R = new y2(w1Var, y0Var, u5Var, this, 21, 3);
        this.S = l0.o(y0Var.f40589g, w1Var.r, w1Var.N, u5Var.e1, u5Var.y2);
        dagger.internal.e eVarB2 = dagger.internal.b.b(new y2(w1Var, y0Var, u5Var, this, 22, 3));
        v1 v1Var = w1Var.r;
        y2 y2Var9 = this.R;
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.e eVar2 = w1Var.r9;
        dagger.internal.e eVar3 = this.q;
        this.T = k0.C(dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var, y2Var9, eVar, eVar2, eVar3, w1Var.o, y0Var.f40589g, eVar3, this.S, y0Var.f40593k, eVarB2, w1Var.N, w1Var.j9, this.f40516m, 1)));
        this.U = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, u5Var.z2, u5Var.A2, 8)));
        this.V = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), u5Var.z);
        this.W = new y2(w1Var, y0Var, u5Var, this, 23, 3);
        this.X = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, this.W, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), y0Var.q))), w1Var.K7, w1Var.L7, w1Var.N);
        this.Y = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, y0Var.f40589g, w1Var.o, w1Var.l3, 1));
        this.Z = l0.g(this.Y, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, y0Var.f40589g, w1Var.o, w1Var.l3, 0)));
        dagger.internal.c cVarX = k0.x(w1Var.t);
        this.c0 = cVarX;
        this.p0 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, y0Var.f40593k, w1Var.o, y0Var.f40589g, this.q, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, u5Var.e1, w1Var.s3, cVarX, new y2(w1Var, y0Var, u5Var, this, 25, 3), new y2(w1Var, y0Var, u5Var, this, 26, 3), new y2(w1Var, y0Var, u5Var, this, 27, 3), new y2(w1Var, y0Var, u5Var, this, 28, 3), this.w, this.z, this.x, w1Var.f40465j, this.y, w1Var.o9, w1Var.p9, w1Var.H5, u5Var.H, u5Var.y2, u5Var.z, this.f40516m, new y2(w1Var, y0Var, u5Var, this, 29, 3)));
        this.A0 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, new y2(w1Var, y0Var, u5Var, this, 30, 3), this.c0, u5Var.H, 1));
        this.C0 = new y2(w1Var, y0Var, u5Var, this, 32, 3);
        this.c1 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, y0Var.f40589g, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.c0, new y2(w1Var, y0Var, u5Var, this, 31, 3), 5));
        this.e1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.c0, new y2(w1Var, y0Var, u5Var, this, 33, 3), 6));
        dagger.internal.c cVar = m6.f40001a;
        y2 y2Var10 = new y2(w1Var, y0Var, u5Var, this, 34, 3);
        this.g1 = y2Var10;
        this.p1 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, y0Var.f40589g, this.q, w1Var.f40463h, this.c0, w1Var.s3, w1Var.f40465j, this.C0, cVar, y2Var10, 6));
        this.x1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(this.t, w1Var.o, y0Var.f40589g, w1Var.r9, this.q, this.C0, this.c0, w1Var.f40463h, this.g1, y0Var.f40595m, 4));
        this.y1 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, this.t, w1Var.o, y0Var.f40589g, this.q, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, y0Var.f40588f, this.c0, u5Var.p, w1Var.ab, this.f40516m, new y2(w1Var, y0Var, u5Var, this, 35, 3), 3));
        this.A1 = new y2(w1Var, y0Var, u5Var, this, 37, 3);
        this.C1 = new y2(w1Var, y0Var, u5Var, this, 36, 3);
        this.T1 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.s, this.u, this.E, this.F, this.G, this.J, this.M, this.N, this.O, this.P, this.Q, this.T, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.U, w1Var.E3, this.V, this.X, y0Var.f40589g, w1Var.I, w1Var.f40463h, this.L, new y2(w1Var, y0Var, u5Var, this, 24, 3), w1Var.l3, u5Var.z, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(u5Var.w2);
        this.U1 = cVarH;
        this.V1 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.q, this.f40515l, y0Var.f40589g, y0Var.f40588f, this.T1, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.W1 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(u5Var.w2, this.f40514k, y0Var.f40595m, u5Var.z, w1Var.L9, 12));
        this.X1 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.T1, dagger.internal.c.a(dagger.internal.d.a()), w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, new y2(w1Var, y0Var, u5Var, this, 38, 3), u5Var.Z1, w1Var.Y, this.f40514k, u5Var.z, u5Var.o, y0Var.f40595m, 1));
        this.Y1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, this.f40513j, w1Var.N, w1Var.r, y0Var.f40589g, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, this.C1, w1Var.I, w1Var.La, u5Var.z, 1));
        this.Z1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, y0Var.f40589g, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, this.C1, this.f40513j, new y2(w1Var, y0Var, u5Var, this, 39, 3), u5Var.z, u5Var.o, 2));
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var2 = w1Var.r;
        this.a2 = in.swiggy.android.compose.screen.host.o6.e(aVar, this.A, u5Var.o, u5Var.z, v1Var2);
        this.b2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, y0Var.f40589g, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, this.C1, this.f40513j, w1Var.f40463h, u5Var.z, u5Var.o, 3));
        v1 v1Var3 = w1Var.K7;
        this.c2 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var3);
        v1 v1Var4 = w1Var.K7;
        this.d2 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, y0Var.f40589g, v1Var4, w1Var.r);
        y2 y2Var11 = new y2(w1Var, y0Var, u5Var, this, 40, 3);
        this.e2 = y2Var11;
        y2 y2Var12 = new y2(w1Var, y0Var, u5Var, this, 41, 3);
        this.f2 = y2Var12;
        this.g2 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(y2Var11, y2Var12, w1Var.r, 18)), w1Var.r);
        this.h2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.e2, this.f2, w1Var.N, 17));
        this.i2 = in.swiggy.android.compose.screen.host.o6.d(w1Var.N);
        this.j2 = in.swiggy.android.compose.screen.host.o6.l(y0Var.f40589g);
        this.k2 = in.swiggy.android.compose.screen.host.o6.l(y0Var.f40589g);
        this.l2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, y0Var.f40588f, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, 8));
        this.m2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, y0Var.f40588f, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, 8));
        this.n2 = new y2(w1Var, y0Var, u5Var, this, 42, 3);
        this.o2 = dagger.internal.c.a(dagger.internal.d.a());
        this.p2 = com.swiggy.assure.v1.x0.i(w1Var.r, w1Var.N, u5Var.z);
        this.q2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.K7, w1Var.E3, w1Var.N, y0Var.f40589g, w1Var.I, u5Var.z, 9));
        this.r2 = dagger.internal.b.b(new y2(w1Var, y0Var, u5Var, this, 3, 3));
        this.s2 = dagger.internal.b.b(new y2(w1Var, y0Var, u5Var, this, 43, 3));
        this.t2 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, y0Var.f40589g, w1Var.N, 4));
        this.u2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(y0Var.f40589g, w1Var.N, w1Var.r, 29));
        this.v2 = dagger.internal.b.b(new y2(w1Var, y0Var, u5Var, this, 44, 3));
        this.w2 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, y0Var.f40589g, w1Var.N, 3));
        this.x2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, y0Var.f40589g, w1Var.U7, 2)), w1Var.Q, w1Var.L7, w1Var.K7, y0Var.f40589g, w1Var.N, w1Var.t, w1Var.u5, w1Var.r, w1Var.s, w1Var.f40465j, 3));
        dagger.internal.a aVar2 = new dagger.internal.a();
        this.y2 = aVar2;
        this.z2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.K7, w1Var.L7, w1Var.t, w1Var.r, w1Var.f40459d, aVar2, this.f40514k, 7));
        dagger.internal.a.a(this.y2, new y2(w1Var, y0Var, u5Var, this, 2, 3));
        dagger.internal.e eVarB3 = dagger.internal.b.b(new y2(w1Var, y0Var, u5Var, this, 45, 3));
        this.A2 = eVarB3;
        this.B2 = dagger.internal.c.a(new in.swiggy.android.searchlanding.v(this.f40509f, this.f40510g, w1Var.v, w1Var.f40466k, this.y2, eVarB3, w1Var.r, w1Var.f40459d, w1Var.t, w1Var.Y, w1Var.tb, u5Var.f40390m, u5Var.X1, w1Var.E3, w1Var.f40463h, new y2(w1Var, y0Var, u5Var, this, 46, 3)));
        this.C2 = dagger.internal.c.a(new in.swiggy.android.accounts.servicelines.t(w1Var.N, this.f40509f, w1Var.f40463h, w1Var.r, w1Var.t, dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.N, y0Var.f40589g, 17)), this.A2));
        v1 v1Var5 = w1Var.r;
        this.D2 = l0.B(w1Var.t, w1Var.f40463h, v1Var5, w1Var.f40467l);
        this.E2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.f40466k, w1Var.f40465j, w1Var.U7, 9));
    }

    public final in.swiggy.android.dodineoutwidgets.factories.b a() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40506c.f40589g.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new in.swiggy.android.web.intentChooser.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (String) this.f40511h.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
    }

    public final in.swiggy.android.dodineoutwidgets.factories.p b() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.p((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40506c.f40589g.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())));
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d c() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final in.swiggy.android.listingkit.utils.h d() {
        return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final in.swiggy.android.tejas.feature.landing.a e() {
        u5 u5Var = this.f40507d;
        u5Var.getClass();
        w1 w1Var = u5Var.b;
        return new in.swiggy.android.tejas.feature.landing.a(new in.swiggy.android.tejas.feature.landing.d(in.swiggy.android.config.e.l((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) u5Var.a2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) u5Var.b2.get(), (in.swiggy.android.tejas.commons.transformers.c) u5Var.j2.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        in.swiggy.android.searchlanding.y yVar = (in.swiggy.android.searchlanding.y) obj;
        w1 w1Var = this.b;
        yVar.f63525f = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        yVar.f63526g = w1Var.u();
        yVar.f63527h = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        yVar.f63528i = (io.reactivex.processors.c) this.f40507d.q.get();
        in.swiggy.android.searchlandingkit.db.a aVar = (in.swiggy.android.searchlandingkit.db.a) w1Var.Nb.get();
        e();
        aVar.getClass();
        yVar.D = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        yVar.E = (dagger.b) this.B2.f27364a;
        yVar.F = (dagger.b) this.C2.f27364a;
        yVar.G = (dagger.b) this.D2.f27364a;
        yVar.H = (dagger.b) this.E2.f27364a;
        yVar.I = (in.swiggy.android.lottieloader.k) w1Var.M2.get();
        yVar.J = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        yVar.K = dagger.internal.b.a(w1Var.Y);
        yVar.L = dagger.internal.b.a(w1Var.La);
        dagger.internal.b.a(w1Var.f40467l);
        yVar.M = dagger.internal.b.a(w1Var.Ka);
        yVar.N = (IFeatureFlags) w1Var.f40463h.get();
    }
}
