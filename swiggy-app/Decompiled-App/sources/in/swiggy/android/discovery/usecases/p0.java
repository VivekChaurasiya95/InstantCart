package in.swiggy.android.discovery.usecases;

import android.content.SharedPreferences;
import in.swiggy.android.filters_kit.FilterUiType;

/* JADX INFO: loaded from: classes6.dex */
public final class p0 implements dagger.b {
    public final dagger.internal.e A;
    public final dagger.internal.e A0;
    public final dagger.internal.e B;
    public final dagger.internal.e C;
    public final dagger.internal.e C0;
    public final dagger.internal.e D;
    public final dagger.internal.e E;
    public final dagger.internal.e F;
    public final dagger.internal.e G;
    public final dagger.internal.e H;
    public final dagger.internal.e I;
    public final dagger.internal.e J;
    public final dagger.internal.e K;
    public final dagger.internal.e L;
    public final dagger.internal.e M;
    public final dagger.internal.e N;
    public final dagger.internal.e O;
    public final dagger.internal.e P;
    public final dagger.internal.e Q;
    public final dagger.internal.e R;
    public final dagger.internal.e S;
    public final dagger.internal.e T;
    public final dagger.internal.e U;
    public final dagger.internal.e V;
    public final dagger.internal.e W;
    public final dagger.internal.e X;
    public final dagger.internal.e Y;
    public final dagger.internal.e Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.e f42921a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f42922c;
    public final dagger.internal.e c0;
    public final dagger.internal.e c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f42923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f42924e;
    public final dagger.internal.e e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f42925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f42926g;
    public final dagger.internal.e g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f42927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f42928i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f42929j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f42930k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f42931l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f42932m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e p0;
    public final dagger.internal.e p1;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;
    public final dagger.internal.e v;
    public final dagger.internal.e w;
    public final dagger.internal.e x;
    public final dagger.internal.e x1;
    public final dagger.internal.e y;
    public final dagger.internal.c y1;
    public final dagger.internal.e z;

    public p0(dagger.internal.e eVar, dagger.internal.e eVar2, in.swiggy.android.dagger.v1 v1Var, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, in.swiggy.android.dagger.v1 v1Var2, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.a aVar, dagger.internal.e eVar12, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, in.swiggy.android.dagger.v1 v1Var3, dagger.internal.e eVar13, dagger.internal.e eVar14, dagger.internal.e eVar15, dagger.internal.a aVar2, dagger.internal.a aVar3, dagger.internal.c cVar9, dagger.internal.e eVar16, dagger.internal.e eVar17, dagger.internal.e eVar18, dagger.internal.e eVar19, dagger.internal.e eVar20, dagger.internal.e eVar21, in.swiggy.android.dagger.v1 v1Var4, dagger.internal.e eVar22, dagger.internal.a aVar4, dagger.internal.e eVar23, dagger.internal.e eVar24, dagger.internal.e eVar25, dagger.internal.e eVar26, dagger.internal.e eVar27, in.swiggy.android.dagger.v1 v1Var5, in.swiggy.android.dagger.v1 v1Var6, dagger.internal.e eVar28, dagger.internal.a aVar5, dagger.internal.e eVar29, dagger.internal.e eVar30, dagger.internal.e eVar31, dagger.internal.e eVar32, in.swiggy.android.dagger.v1 v1Var7, dagger.internal.e eVar33, dagger.internal.e eVar34, dagger.internal.e eVar35, dagger.internal.e eVar36, dagger.internal.e eVar37, in.swiggy.android.dagger.v1 v1Var8, dagger.internal.e eVar38, dagger.internal.c cVar10, dagger.internal.c cVar11) {
        this.f42921a = eVar;
        this.b = eVar2;
        this.f42922c = v1Var;
        this.f42923d = eVar3;
        this.f42924e = eVar4;
        this.f42925f = eVar5;
        this.f42926g = eVar6;
        this.f42927h = eVar7;
        this.f42928i = v1Var2;
        this.f42929j = eVar8;
        this.f42930k = eVar9;
        this.f42931l = eVar10;
        this.f42932m = eVar11;
        this.n = aVar;
        this.o = eVar12;
        this.p = cVar;
        this.q = cVar2;
        this.r = cVar3;
        this.s = cVar4;
        this.t = cVar5;
        this.u = cVar6;
        this.v = cVar7;
        this.w = cVar8;
        this.x = v1Var3;
        this.y = eVar13;
        this.z = eVar14;
        this.A = eVar15;
        this.B = aVar2;
        this.C = aVar3;
        this.D = cVar9;
        this.E = eVar16;
        this.F = eVar17;
        this.G = eVar18;
        this.H = eVar19;
        this.I = eVar20;
        this.J = eVar21;
        this.K = v1Var4;
        this.L = eVar22;
        this.M = aVar4;
        this.N = eVar23;
        this.O = eVar24;
        this.P = eVar25;
        this.Q = eVar26;
        this.R = eVar27;
        this.S = v1Var5;
        this.T = v1Var6;
        this.U = eVar28;
        this.V = aVar5;
        this.W = eVar29;
        this.X = eVar30;
        this.Y = eVar31;
        this.Z = eVar32;
        this.c0 = v1Var7;
        this.p0 = eVar33;
        this.A0 = eVar34;
        this.C0 = eVar35;
        this.c1 = eVar36;
        this.e1 = eVar37;
        this.g1 = v1Var8;
        this.p1 = eVar38;
        this.x1 = cVar10;
        this.y1 = cVar11;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        o0 o0Var = (o0) obj;
        o0Var.F = dagger.internal.b.a(this.f42921a);
        o0Var.G = (in.swiggy.android.discovery.utils.cache.f) this.b.get();
        dagger.internal.b.a(this.f42922c);
        dagger.internal.b.a(this.f42923d);
        o0Var.H = (in.swiggy.android.discovery.instamart.b) this.f42924e.get();
        o0Var.I = (in.swiggy.android.analytics.impl.a) this.f42925f.get();
        o0Var.J = dagger.internal.b.a(this.f42926g);
        o0Var.K = dagger.internal.b.a(this.f42927h);
        o0Var.L = (FilterUiType) this.f42928i.get();
        o0Var.M = (in.swiggy.android.discovery.reorder.p) this.f42930k.get();
        o0Var.N = (in.swiggy.android.itemcollection.quicks.analytics.a) this.f42931l.get();
        o0Var.O = (in.swiggy.android.repositories.interfaces.a) this.f42932m.get();
        o0Var.P = dagger.internal.b.a(this.n);
        o0Var.Q = dagger.internal.b.a(this.o);
        o0Var.R = (dagger.b) this.p.get();
        o0Var.S = (dagger.b) this.q.get();
        o0Var.T = (dagger.b) this.r.get();
        o0Var.U = (dagger.b) this.s.get();
        o0Var.V = (dagger.b) this.t.get();
        o0Var.W = (dagger.b) this.u.get();
        o0Var.X = (dagger.b) this.v.get();
        o0Var.Y = (in.swiggy.android.mvvm.services.k) this.x.get();
        o0Var.Z = (in.swiggy.android.instamart.repository.k) this.y.get();
        o0Var.c0 = (in.swiggy.android.instamart.repository.a) this.z.get();
        o0Var.p0 = dagger.internal.b.a(this.A);
        o0Var.A0 = dagger.internal.b.a(this.B);
        o0Var.C0 = dagger.internal.b.a(this.C);
        o0Var.c1 = (s) this.E.get();
        o0Var.e1 = dagger.internal.b.a(this.F);
        o0Var.g1 = (SharedPreferences) this.G.get();
        o0Var.p1 = dagger.internal.b.a(this.H);
        o0Var.x1 = (in.swiggy.android.mxn.grid.viewmodels.utils.a) this.I.get();
        o0Var.y1 = (in.swiggy.android.itemcollection.quicks.analytics.a) this.J.get();
        o0Var.A1 = dagger.internal.b.a(this.K);
        o0Var.C1 = (in.swiggy.android.repositories.listing.d) this.L.get();
        o0Var.T1 = (in.swiggy.android.analytics.interfaces.a) this.M.get();
        o0Var.U1 = (in.swiggy.android.discovery.reorder.n) this.N.get();
        dagger.internal.b.a(this.O);
        o0Var.V1 = dagger.internal.b.a(this.P);
        o0Var.W1 = dagger.internal.b.a(this.Q);
        o0Var.X1 = (in.swiggy.android.splashcommon.b) this.R.get();
        o0Var.Y1 = dagger.internal.b.a(this.S);
        o0Var.Z1 = dagger.internal.b.a(this.T);
        o0Var.a2 = (in.swiggy.android.discovery.models.d) this.U.get();
        o0Var.b2 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) this.V.get();
        o0Var.c2 = dagger.internal.b.a(this.W);
        o0Var.d2 = dagger.internal.b.a(this.X);
        o0Var.e2 = dagger.internal.b.a(this.Y);
        o0Var.f2 = dagger.internal.b.a(this.Z);
        o0Var.g2 = (in.swiggy.android.doutils.viewmodels.a) this.c0.get();
        dagger.internal.b.a(this.p0);
        o0Var.h2 = dagger.internal.b.a(this.A0);
        dagger.internal.b.a(this.C0);
        o0Var.i2 = dagger.internal.b.a(this.c1);
        o0Var.j2 = dagger.internal.b.a(this.e1);
        o0Var.k2 = (in.swiggy.android.deeplink.interfaces.b) this.g1.get();
        o0Var.l2 = dagger.internal.b.a(this.p1);
        o0Var.m4 = (dagger.b) this.x1.get();
        o0Var.M4 = (dagger.b) this.y1.f27364a;
    }
}
