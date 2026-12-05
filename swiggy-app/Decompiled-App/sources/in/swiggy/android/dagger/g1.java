package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.collection.CollectionActivity;

/* JADX INFO: loaded from: classes4.dex */
public final class g1 implements dagger.android.b {
    public final k A;
    public final dagger.internal.e A0;
    public final dagger.internal.e A1;
    public final k B;
    public final k C;
    public final dagger.internal.e C0;
    public final dagger.internal.c C1;
    public final k D;
    public final k E;
    public final k F;
    public final k G;
    public final k H;
    public final k I;
    public final k J;
    public final k K;
    public final dagger.internal.e L;
    public final dagger.internal.e M;
    public final dagger.internal.c N;
    public final k O;
    public final k P;
    public final k Q;
    public final dagger.internal.e R;
    public final dagger.internal.e S;
    public final dagger.internal.e T;
    public final dagger.internal.c T1;
    public final dagger.internal.e U;
    public final dagger.internal.e U1;
    public final dagger.internal.e V;
    public final dagger.internal.c V1;
    public final dagger.internal.e W;
    public final dagger.internal.c W1;
    public final dagger.internal.e X;
    public final dagger.internal.c X1;
    public final dagger.internal.e Y;
    public final dagger.internal.e Y1;
    public final dagger.internal.e Z;
    public final dagger.internal.e Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moengage.core.internal.repository.e f39618a;
    public final dagger.internal.e a2;
    public final CollectionActivity b;
    public final dagger.internal.e b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w1 f39619c;
    public final dagger.internal.e c0;
    public final dagger.internal.e c1;
    public final dagger.internal.c c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f39620d;
    public final dagger.internal.e d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f39621e;
    public final dagger.internal.e e1;
    public final dagger.internal.e e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f39622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f39623g;
    public final dagger.internal.e g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f39624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f39625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f39626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k f39627k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k f39628l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k f39629m;
    public final k n;
    public final k o;
    public final k p;
    public final dagger.internal.e p0;
    public final dagger.internal.e p1;
    public final k q;
    public final k r;
    public final k s;
    public final k t;
    public final k u;
    public final k v;
    public final k w;
    public final k x;
    public final dagger.internal.e x1;
    public final k y;
    public final dagger.internal.e y1;
    public final k z;

    public g1(w1 w1Var, com.moengage.core.internal.repository.e eVar, CollectionActivity collectionActivity) {
        this.f39619c = w1Var;
        this.f39618a = eVar;
        this.b = collectionActivity;
        int i2 = 14;
        this.f39620d = new k(w1Var, this, 1, i2);
        this.f39621e = new k(w1Var, this, 2, i2);
        this.f39622f = new k(w1Var, this, 3, i2);
        this.f39623g = new k(w1Var, this, 4, i2);
        this.f39624h = new k(w1Var, this, 5, i2);
        this.f39625i = new k(w1Var, this, 6, i2);
        this.f39626j = new k(w1Var, this, 7, i2);
        this.f39627k = new k(w1Var, this, 8, i2);
        this.f39628l = new k(w1Var, this, 9, i2);
        this.f39629m = new k(w1Var, this, 10, i2);
        this.n = new k(w1Var, this, 11, i2);
        this.o = new k(w1Var, this, 12, i2);
        this.p = new k(w1Var, this, 13, i2);
        this.q = new k(w1Var, this, i2, i2);
        this.r = new k(w1Var, this, 15, i2);
        this.s = new k(w1Var, this, 16, i2);
        this.t = new k(w1Var, this, 17, i2);
        this.u = new k(w1Var, this, 18, i2);
        this.v = new k(w1Var, this, 19, i2);
        this.w = new k(w1Var, this, 20, i2);
        this.x = new k(w1Var, this, 21, i2);
        this.y = new k(w1Var, this, 22, i2);
        this.z = new k(w1Var, this, 23, i2);
        this.A = new k(w1Var, this, 24, i2);
        this.B = new k(w1Var, this, 25, i2);
        this.C = new k(w1Var, this, 26, i2);
        this.D = new k(w1Var, this, 27, i2);
        this.E = new k(w1Var, this, 28, i2);
        this.F = new k(w1Var, this, 29, i2);
        this.G = new k(w1Var, this, 30, i2);
        this.H = new k(w1Var, this, 31, i2);
        this.I = new k(w1Var, this, 32, i2);
        this.J = new k(w1Var, this, 33, i2);
        this.K = new k(w1Var, this, 0, i2);
        this.L = n0.e(w1Var, this, 34);
        this.M = n0.e(w1Var, this, 35);
        dagger.internal.e eVarE = n0.e(w1Var, this, 36);
        dagger.internal.e eVar2 = w1Var.v;
        v1 v1Var = w1Var.w7;
        dagger.internal.e eVar3 = w1Var.x1;
        v1 v1Var2 = w1Var.m3;
        dagger.internal.e eVar4 = w1Var.I5;
        dagger.internal.e eVar5 = w1Var.o;
        dagger.internal.e eVar6 = w1Var.f40459d;
        v1 v1Var3 = w1Var.r;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.e eVar7 = w1Var.t;
        this.N = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar2, v1Var, eVar3, v1Var2, eVar4, eVar5, eVar6, v1Var3, v1Var3, aVar, eVar7, eVar7, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, w1Var.A9, w1Var.f40467l, eVarE, 0));
        int i3 = 14;
        this.O = new k(w1Var, this, 38, i3);
        this.P = new k(w1Var, this, 37, i3);
        this.Q = new k(w1Var, this, 39, i3);
        this.R = dagger.internal.b.b(dagger.internal.c.a(collectionActivity));
        this.S = n0.e(w1Var, this, 41);
        this.T = n0.e(w1Var, this, 40);
        this.U = n0.e(w1Var, this, 42);
        int i4 = 14;
        this.V = dagger.internal.b.b(new k(w1Var, this, 43, i4));
        this.W = n0.e(w1Var, this, 45);
        this.X = dagger.internal.b.b(new k(w1Var, this, 44, i4));
        this.Y = n0.e(w1Var, this, 46);
        this.Z = n0.e(w1Var, this, 47);
        this.c0 = n0.e(w1Var, this, 48);
        this.p0 = n0.e(w1Var, this, 50);
        this.A0 = n0.e(w1Var, this, 51);
        this.C0 = n0.e(w1Var, this, 49);
        this.c1 = n0.e(w1Var, this, 53);
        this.e1 = dagger.internal.b.b(new k(w1Var, this, 52, 14));
        this.g1 = n0.e(w1Var, this, 54);
        this.p1 = n0.e(w1Var, this, 55);
        this.x1 = n0.e(w1Var, this, 56);
        this.y1 = n0.e(w1Var, this, 57);
        this.A1 = n0.e(w1Var, this, 58);
        dagger.internal.c cVarA = dagger.internal.c.a(dagger.internal.d.a());
        this.C1 = cVarA;
        this.T1 = dagger.internal.c.a(new in.swiggy.android.discovery.gifting.g(w1Var.r, w1Var.B9, w1Var.f40461f, w1Var.f40465j, cVarA, w1Var.v9));
        this.U1 = n0.e(w1Var, this, 59);
        this.V1 = dagger.internal.c.a(new in.swiggy.android.fragments.d(this.K, w1Var.M7, w1Var.J6, 0));
        this.W1 = dagger.internal.c.a(new in.swiggy.android.feature.themedrop.b(this.K, w1Var.z5, w1Var.r, w1Var.f40467l, w1Var.f40461f, 1));
        this.X1 = dagger.internal.c.a(new in.swiggy.android.feature.dbbpopup.view.viewmodel.g(this.K, w1Var.p5, w1Var.N, w1Var.r, 1));
        this.Y1 = n0.e(w1Var, this, 60);
        this.Z1 = n0.e(w1Var, this, 61);
        this.a2 = n0.e(w1Var, this, 62);
        this.b2 = n0.e(w1Var, this, 63);
        this.c2 = dagger.internal.c.a(new in.swiggy.android.feature.themedrop.b(this.K, w1Var.s5, w1Var.t, w1Var.j3, w1Var.N, 0));
        this.d2 = n0.e(w1Var, this, 64);
        this.e2 = n0.e(w1Var, this, 65);
    }

    public final in.swiggy.android.commonapp.navigator.c a() {
        w1 w1Var = this.f39619c;
        in.swiggy.android.commonapp.navigator.c cVar = new in.swiggy.android.commonapp.navigator.c(dagger.internal.b.a(w1Var.f40463h), dagger.internal.b.a(w1Var.d2), dagger.internal.b.a(w1Var.H3));
        cVar.f31351c = (dagger.b) this.X1.f27364a;
        cVar.f31352d = dagger.internal.b.a(w1Var.i3);
        cVar.f31353e = (in.swiggy.android.imOverlay.multivariant.a) w1Var.r5.get();
        cVar.f31354f = (dagger.b) this.c2.f27364a;
        cVar.f31355g = (dagger.b) this.W1.f27364a;
        return cVar;
    }

    public final in.swiggy.android.accounts.fragmentservices.impl.e b() {
        in.swiggy.android.navigation.a aVar = (in.swiggy.android.navigation.a) this.U.get();
        w1 w1Var = this.f39619c;
        return new in.swiggy.android.accounts.fragmentservices.impl.e(aVar, (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        CollectionActivity collectionActivity = (CollectionActivity) obj;
        k kVar = this.K;
        collectionActivity.f27359i = (dagger.android.c) kVar.get();
        w1 w1Var = this.f39619c;
        collectionActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        collectionActivity.n = dagger.internal.b.a(w1Var.N);
        collectionActivity.o = dagger.internal.b.a(w1Var.o);
        dagger.internal.b.a(w1Var.Q);
        collectionActivity.p = (SharedPreferences) w1Var.f40459d.get();
        collectionActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        collectionActivity.r = w1Var.M0();
        collectionActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
        collectionActivity.t = (IFeatureFlags) w1Var.f40463h.get();
        collectionActivity.u = dagger.internal.b.a(w1Var.t);
        collectionActivity.v = (dagger.b) w1Var.x7.f27364a;
        collectionActivity.A = (in.swiggy.android.commonsui.rv.b) this.L.get();
        collectionActivity.B = (dagger.android.c) kVar.get();
        collectionActivity.D = (in.swiggy.android.differentialapps.b) w1Var.s.get();
        collectionActivity.E = (in.swiggy.android.commonsui.rv.c) this.M.get();
        collectionActivity.F = (dagger.b) this.N.f27364a;
        collectionActivity.G = dagger.internal.b.a(this.P);
        collectionActivity.H = new in.swiggy.android.commonapp.navigator.a(0);
        collectionActivity.I = dagger.internal.b.a(this.Q);
    }
}
