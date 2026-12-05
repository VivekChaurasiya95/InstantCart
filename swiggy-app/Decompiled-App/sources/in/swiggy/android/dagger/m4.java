package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import com.google.common.collect.ImmutableSet;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class m4 implements dagger.android.b {
    public final y2 A;
    public final dagger.internal.c A0;
    public final y2 A1;
    public final dagger.internal.c A2;
    public final dagger.internal.c B;
    public final y2 B2;
    public final dagger.internal.e C;
    public final dagger.internal.c C0;
    public final dagger.internal.c C1;
    public final dagger.internal.c C2;
    public final y2 D;
    public final dagger.internal.c D2;
    public final y2 E;
    public final dagger.internal.c E2;
    public final dagger.internal.c F;
    public final dagger.internal.c F2;
    public final dagger.internal.e G;
    public final dagger.internal.c G2;
    public final dagger.internal.c H;
    public final dagger.internal.c H2;
    public final dagger.internal.c I;
    public final dagger.internal.c I2;
    public final dagger.internal.c J;
    public final dagger.internal.c J2;
    public final dagger.internal.e K;
    public final dagger.internal.e K2;
    public final dagger.internal.e L;
    public final dagger.internal.e L2;
    public final dagger.internal.c M;
    public final dagger.internal.c M2;
    public final dagger.internal.c N;
    public final dagger.internal.c N2;
    public final y2 O;
    public final dagger.internal.c O2;
    public final dagger.internal.c P;
    public final dagger.internal.c P2;
    public final dagger.internal.c Q;
    public final dagger.internal.c Q2;
    public final dagger.internal.c R;
    public final dagger.internal.e R2;
    public final dagger.internal.c S;
    public final dagger.internal.e S2;
    public final dagger.internal.c T;
    public final dagger.internal.c T1;
    public final dagger.internal.e T2;
    public final dagger.internal.c U;
    public final dagger.internal.c U1;
    public final y2 U2;
    public final dagger.internal.c V;
    public final dagger.internal.c V1;
    public final dagger.internal.c W;
    public final dagger.internal.c W1;
    public final dagger.internal.c X;
    public final dagger.internal.c X1;
    public final dagger.internal.c Y;
    public final y2 Y1;
    public final dagger.internal.c Z;
    public final dagger.internal.c Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f39986a;
    public final dagger.internal.c a2;
    public final n4 b;
    public final y2 b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l4 f39987c;
    public final dagger.internal.c c0;
    public final dagger.internal.c c1;
    public final dagger.internal.c c2;
    public final dagger.internal.c d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f39989e;
    public final y2 e1;
    public final dagger.internal.c e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f39990f;
    public final y2 f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f39991g;
    public final dagger.internal.c g1;
    public final y2 g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f39992h;
    public final dagger.internal.c h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f39993i;
    public final dagger.internal.c i2;
    public final dagger.internal.c j2;
    public final dagger.internal.c k2;
    public final dagger.internal.c l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f39997m;
    public final dagger.internal.c m2;
    public final dagger.internal.c n;
    public final dagger.internal.c n2;
    public final dagger.internal.c o;
    public final dagger.internal.c o2;
    public final dagger.internal.e p;
    public final dagger.internal.c p0;
    public final dagger.internal.c p1;
    public final dagger.internal.c p2;
    public final dagger.internal.c q;
    public final dagger.internal.c q2;
    public final dagger.internal.c r;
    public final dagger.internal.c r2;
    public final dagger.internal.c s;
    public final y2 s2;
    public final y2 t;
    public final y2 t2;
    public final y2 u;
    public final dagger.internal.c u2;
    public final y2 v;
    public final dagger.internal.c v2;
    public final y2 w;
    public final dagger.internal.c w2;
    public final y2 x;
    public final dagger.internal.c x1;
    public final dagger.internal.c x2;
    public final y2 y;
    public final dagger.internal.c y1;
    public final dagger.internal.c y2;
    public final dagger.internal.c z;
    public final dagger.internal.c z2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m4 f39988d = this;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.c f39994j = dagger.internal.c.a(dagger.internal.d.a());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.c f39995k = dagger.internal.c.a(dagger.internal.d.a());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.c f39996l = dagger.internal.c.a(dagger.internal.d.a());

    public m4(w1 w1Var, n4 n4Var, l4 l4Var) {
        this.f39986a = w1Var;
        this.b = n4Var;
        this.f39987c = l4Var;
        this.f39989e = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 3, 1));
        this.f39990f = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 4, 1));
        this.f39991g = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 2, 1));
        this.f39992h = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 5, 1));
        this.f39993i = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 6, 1));
        dagger.internal.e eVarB = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 7, 1));
        this.f39997m = eVarB;
        this.n = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, w1Var.N, w1Var.r, n4Var.w, w1Var.f40463h, eVarB, 17));
        this.o = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.t, w1Var.f40463h, w1Var.r, w1Var.H5, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.s, w1Var.f40467l, w1Var.o, 0));
        dagger.internal.e eVarB2 = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 8, 1));
        this.p = eVarB2;
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.c cVar = this.o;
        dagger.internal.e eVar2 = l4Var.p;
        dagger.internal.e eVar3 = n4Var.w;
        v1 v1Var = w1Var.r;
        this.q = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar, aVar, cVar, eVar2, eVar3, v1Var, n4Var.z, w1Var.f40466k, w1Var.f40459d, w1Var.f40463h, w1Var.H5, v1Var, w1Var.L7, w1Var.K7, w1Var.s, w1Var.f40467l, this.f39997m, eVarB2, 0));
        this.r = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.r, w1Var.t, n4Var.G, w1Var.f40459d, w1Var.N, w1Var.f40467l, w1Var.s, w1Var.f40463h, w1Var.o, 0));
        this.s = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.r, w1Var.t, w1Var.p0, w1Var.N, n4Var.A, 8));
        y2 y2Var = new y2(w1Var, n4Var, l4Var, this, 9, 1);
        y2 y2Var2 = new y2(w1Var, n4Var, l4Var, this, 10, 1);
        this.t = y2Var2;
        this.u = new y2(w1Var, n4Var, l4Var, this, 12, 1);
        this.v = new y2(w1Var, n4Var, l4Var, this, 13, 1);
        this.w = new y2(w1Var, n4Var, l4Var, this, 14, 1);
        this.x = new y2(w1Var, n4Var, l4Var, this, 15, 1);
        this.y = new y2(w1Var, n4Var, l4Var, this, 16, 1);
        this.z = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(n4Var.w, n4Var.A, y2Var, y2Var2, w1Var.I5, w1Var.f40463h, w1Var.K7, w1Var.L7, w1Var.f40467l, w1Var.s, new y2(w1Var, n4Var, l4Var, this, 11, 1), w1Var.s3, this.f39997m, l4Var.O, this.p, 0));
        y2 y2Var3 = new y2(w1Var, n4Var, l4Var, this, 17, 1);
        this.A = y2Var3;
        this.B = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.r, w1Var.t, w1Var.f40459d, w1Var.H5, w1Var.N, w1Var.u5, w1Var.o, w1Var.f40466k, n4Var.G, y2Var3, l4Var.P, this.f39997m, l4Var.s, 0));
        this.C = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 18, 1));
        this.D = new y2(w1Var, n4Var, l4Var, this, 20, 1);
        y2 y2Var4 = new y2(w1Var, n4Var, l4Var, this, 19, 1);
        this.E = y2Var4;
        this.F = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(l4Var.Q, y2Var4, n4Var.I, l4Var.O, w1Var.L9, 12));
        dagger.internal.e eVarB3 = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 21, 1));
        this.G = eVarB3;
        this.H = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(l4Var.Q, this.E, n4Var.I, l4Var.O, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.f39997m, eVarB3, 2));
        this.I = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(l4Var.Q, this.E, n4Var.I, l4Var.O, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.f39997m, this.G, 2));
        this.J = dagger.internal.c.a(dagger.internal.d.a());
        this.K = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 22, 1));
        this.L = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 23, 1));
        this.M = k0.h(in.swiggy.android.compose.screen.host.o6.k(dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11)), w1Var.N, w1Var.f40459d, n4Var.w), w1Var.r);
        this.N = k0.f(dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.A, this.f39997m, n4Var.w, w1Var.Q, 2)));
        this.O = new y2(w1Var, n4Var, l4Var, this, 24, 1);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(new y2(w1Var, n4Var, l4Var, this, 25, 1), this.v, w1Var.L7, n4Var.w, this.x, w1Var.U7, w1Var.f40465j, new y2(w1Var, n4Var, l4Var, this, 26, 1), this.y, this.w, l4Var.J, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, 1));
        this.P = cVarA;
        this.Q = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.O, cVarA, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, n4Var.w, w1Var.l3, this.f39997m, 3));
        this.R = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.O, this.P, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, n4Var.w, w1Var.l3, this.f39997m, 3));
        this.S = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.Q, this.R, dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.O, this.P, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, n4Var.w, w1Var.l3, this.f39997m, 3))));
        this.T = l0.j(w1Var.t);
        this.U = l0.p(w1Var.G5);
        this.V = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, l4Var.Q, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, l4Var.O, 2));
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, new y2(w1Var, n4Var, l4Var, this, 27, 1), l4Var.Q, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.W = cVarA2;
        this.X = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.V, cVarA2, new y2(w1Var, n4Var, l4Var, this, 28, 1), w1Var.Ra, w1Var.f40463h));
        this.Y = k0.o(w1Var.l3, l4Var.J, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.Z = cVarI;
        this.c0 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.O, this.V, this.W, this.Y, this.P, w1Var.K7, n4Var.v, w1Var.L7, cVarI, w1Var.s3));
        this.p0 = dagger.internal.c.a(dagger.internal.d.a());
        this.A0 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), l4Var.J);
        this.C0 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), l4Var.J);
        this.c1 = l0.A(l4Var.O);
        this.e1 = new y2(w1Var, n4Var, l4Var, this, 29, 1);
        this.g1 = l0.o(n4Var.w, w1Var.r, w1Var.N, n4Var.G, this.p);
        dagger.internal.e eVarB4 = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 30, 1));
        v1 v1Var2 = w1Var.r;
        y2 y2Var5 = this.e1;
        dagger.internal.e eVar4 = w1Var.t;
        dagger.internal.e eVar5 = w1Var.r9;
        dagger.internal.e eVar6 = l4Var.z;
        this.p1 = k0.C(dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var2, y2Var5, eVar4, eVar5, eVar6, w1Var.o, n4Var.w, eVar6, this.g1, n4Var.z, eVarB4, w1Var.N, w1Var.j9, this.f39997m, 1)));
        this.x1 = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 31, 1)), l4Var.q, 8)));
        this.y1 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), l4Var.O);
        this.A1 = new y2(w1Var, n4Var, l4Var, this, 32, 1);
        this.C1 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, this.A1, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), n4Var.L))), w1Var.K7, w1Var.L7, w1Var.N);
        this.T1 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, n4Var.w, w1Var.o, w1Var.l3, 1));
        this.U1 = l0.g(this.T1, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, n4Var.w, w1Var.o, w1Var.l3, 0)));
        dagger.internal.c cVarX = k0.x(w1Var.t);
        this.V1 = cVarX;
        this.W1 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, n4Var.z, w1Var.o, n4Var.w, l4Var.z, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, n4Var.G, w1Var.s3, cVarX, n4Var.H, new y2(w1Var, n4Var, l4Var, this, 34, 1), this.t, this.u, this.v, this.w, this.x, w1Var.f40465j, this.y, w1Var.o9, w1Var.p9, w1Var.H5, l4Var.p, this.p, l4Var.O, this.f39997m, new y2(w1Var, n4Var, l4Var, this, 35, 1)));
        this.X1 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, new y2(w1Var, n4Var, l4Var, this, 36, 1), this.V1, l4Var.p, 1));
        this.Y1 = new y2(w1Var, n4Var, l4Var, this, 38, 1);
        this.Z1 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, n4Var.w, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.V1, new y2(w1Var, n4Var, l4Var, this, 37, 1), 5));
        this.a2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.V1, new y2(w1Var, n4Var, l4Var, this, 39, 1), 6));
        dagger.internal.c cVar2 = m6.f40001a;
        y2 y2Var6 = new y2(w1Var, n4Var, l4Var, this, 40, 1);
        this.b2 = y2Var6;
        this.c2 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, n4Var.w, l4Var.z, w1Var.f40463h, this.V1, w1Var.s3, w1Var.f40465j, this.Y1, cVar2, y2Var6, 6));
        this.d2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(this.A, w1Var.o, n4Var.w, w1Var.r9, l4Var.z, this.Y1, this.V1, w1Var.f40463h, this.b2, n4Var.I, 4));
        this.e2 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, this.A, w1Var.o, n4Var.w, l4Var.z, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, n4Var.v, this.V1, l4Var.J, w1Var.ab, this.f39997m, new y2(w1Var, n4Var, l4Var, this, 41, 1), 3));
        this.f2 = new y2(w1Var, n4Var, l4Var, this, 43, 1);
        this.g2 = new y2(w1Var, n4Var, l4Var, this, 42, 1);
        this.h2 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.M, this.N, this.S, this.T, this.U, this.X, this.c0, this.p0, this.A0, this.C0, this.c1, this.p1, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.x1, w1Var.E3, this.y1, this.C1, n4Var.w, w1Var.I, w1Var.f40463h, this.Z, new y2(w1Var, n4Var, l4Var, this, 33, 1), w1Var.l3, l4Var.O, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(l4Var.Q);
        this.i2 = cVarH;
        this.j2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, l4Var.z, this.F, n4Var.w, n4Var.v, this.h2, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.k2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(l4Var.Q, this.E, n4Var.I, l4Var.O, w1Var.L9, 12));
        this.l2 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.h2, dagger.internal.c.a(dagger.internal.d.a()), w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, new y2(w1Var, n4Var, l4Var, this, 44, 1), new y2(w1Var, n4Var, l4Var, this, 45, 1), w1Var.Y, this.E, l4Var.O, this.G, n4Var.I, 1));
        this.m2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, this.D, w1Var.N, w1Var.r, n4Var.w, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, this.g2, w1Var.I, w1Var.La, l4Var.O, 1));
        this.n2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, n4Var.w, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, this.g2, this.D, new y2(w1Var, n4Var, l4Var, this, 46, 1), l4Var.O, this.G, 2));
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var3 = w1Var.r;
        this.o2 = in.swiggy.android.compose.screen.host.o6.e(aVar2, this.P, this.G, l4Var.O, v1Var3);
        this.p2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, n4Var.w, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, this.g2, this.D, w1Var.f40463h, l4Var.O, this.G, 3));
        v1 v1Var4 = w1Var.K7;
        this.q2 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var4);
        v1 v1Var5 = w1Var.K7;
        this.r2 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, n4Var.w, v1Var5, w1Var.r);
        y2 y2Var7 = new y2(w1Var, n4Var, l4Var, this, 47, 1);
        this.s2 = y2Var7;
        y2 y2Var8 = new y2(w1Var, n4Var, l4Var, this, 48, 1);
        this.t2 = y2Var8;
        this.u2 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(y2Var7, y2Var8, w1Var.r, 18)), w1Var.r);
        this.v2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.s2, this.t2, w1Var.N, 17));
        this.w2 = in.swiggy.android.compose.screen.host.o6.d(w1Var.N);
        this.x2 = in.swiggy.android.compose.screen.host.o6.l(n4Var.w);
        this.y2 = in.swiggy.android.compose.screen.host.o6.l(n4Var.w);
        this.z2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, n4Var.v, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, 8));
        this.A2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, n4Var.v, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, 8));
        this.B2 = new y2(w1Var, n4Var, l4Var, this, 49, 1);
        this.C2 = dagger.internal.c.a(dagger.internal.d.a());
        this.D2 = com.swiggy.assure.v1.x0.i(w1Var.r, w1Var.N, l4Var.O);
        this.E2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.K7, w1Var.E3, w1Var.N, n4Var.w, w1Var.I, l4Var.O, 9));
        this.F2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(n4Var.w, w1Var.N, w1Var.t, 22));
        this.G2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.r, w1Var.f40466k, w1Var.t, l4Var.q, w1Var.N, n4Var.A, this.f39997m, 6));
        this.H2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.N, w1Var.r, w1Var.t, w1Var.f40467l, this.f39997m, 7));
        this.I2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.K7, w1Var.L7, w1Var.N, w1Var.R8, n4Var.w, 5));
        this.J2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.K7, w1Var.L7, w1Var.N, 21));
        this.K2 = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 1, 1));
        this.L2 = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 50, 1));
        this.M2 = dagger.internal.c.a(dagger.internal.d.a());
        this.N2 = dagger.internal.c.a(dagger.internal.d.a());
        this.O2 = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.N, 0));
        this.P2 = dagger.internal.c.a(dagger.internal.d.a());
        this.Q2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.r, w1Var.N, n4Var.A, this.f39997m, 2));
        this.R2 = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 51, 1));
        this.S2 = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 52, 1));
        this.T2 = dagger.internal.b.b(new y2(w1Var, n4Var, l4Var, this, 53, 1));
        this.U2 = new y2(w1Var, n4Var, l4Var, this, 0, 1);
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d a() {
        w1 w1Var = this.f39986a;
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final in.swiggy.android.listingkit.utils.h b() {
        return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) this.f39986a.f40465j.get());
    }

    public final Set c() {
        in.swiggy.android.dynamicwidget.common.theme.d dVarA = a();
        dagger.b bVar = (dagger.b) this.o2.f27364a;
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.g2.get();
        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) this.b.w.get();
        in.swiggy.android.gridsectionfactory.view.a aVar2 = (in.swiggy.android.gridsectionfactory.view.a) this.D.get();
        w1 w1Var = this.f39986a;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(dVarA, bVar, aVar, kVar, aVar2, dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.La), (SharedPreferences) w1Var.I.get()));
    }

    public final Set d() {
        w1 w1Var = this.f39986a;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (dagger.b) this.x2.f27364a, (dagger.b) this.y2.f27364a));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        in.swiggy.android.menupage.viewmodel.v vVar = (in.swiggy.android.menupage.viewmodel.v) obj;
        w1 w1Var = this.f39986a;
        vVar.f56933e = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        l4 l4Var = this.f39987c;
        vVar.f56934f = (io.reactivex.internal.disposables.a) l4Var.z.get();
        vVar.f56935g = (in.swiggy.android.menucommons.datamodel.h1) this.b.A.get();
        vVar.f56936h = l4Var.a();
        vVar.f56937i = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        vVar.f56938j = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        vVar.f56939k = (IFeatureFlags) w1Var.f40463h.get();
        vVar.f56940l = (in.swiggy.android.menupage.service.b) l4Var.t.get();
        vVar.f56941m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        vVar.n = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        vVar.p = (SharedPreferences) w1Var.f40459d.get();
        vVar.q = (in.swiggy.grouporder.a) w1Var.V1.get();
        vVar.r = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
    }
}
