package in.swiggy.android.accounts.fragmentservices.impl;

import android.content.SharedPreferences;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.k;
import in.swiggy.android.dagger.v1;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements dagger.b {
    public final dagger.internal.e A;
    public final dagger.internal.e B;
    public final dagger.internal.e C;
    public final dagger.internal.e D;
    public final dagger.internal.e E;
    public final dagger.internal.e F;
    public final dagger.internal.e G;
    public final dagger.internal.e H;
    public final dagger.internal.e I;
    public final k J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.e f29603a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f29604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f29605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f29606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f29607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f29608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f29609h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f29610i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f29611j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f29612k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f29613l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f29614m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;
    public final dagger.internal.e v;
    public final dagger.internal.e w;
    public final dagger.internal.e x;
    public final dagger.internal.e y;
    public final dagger.internal.e z;

    public g(dagger.internal.e eVar, dagger.internal.e eVar2, v1 v1Var, dagger.internal.e eVar3, v1 v1Var2, v1 v1Var3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, v1 v1Var4, dagger.internal.e eVar9, v1 v1Var5, v1 v1Var6, v1 v1Var7, v1 v1Var8, v1 v1Var9, v1 v1Var10, v1 v1Var11, v1 v1Var12, dagger.internal.a aVar, dagger.internal.e eVar10, v1 v1Var13, dagger.internal.e eVar11, dagger.internal.e eVar12, v1 v1Var14, v1 v1Var15, v1 v1Var16, dagger.internal.e eVar13, v1 v1Var17, k kVar, dagger.internal.e eVar14, dagger.internal.e eVar15, dagger.internal.e eVar16, k kVar2) {
        this.f29603a = eVar;
        this.b = eVar2;
        this.f29604c = v1Var;
        this.f29605d = eVar3;
        this.f29606e = v1Var2;
        this.f29607f = v1Var3;
        this.f29608g = eVar4;
        this.f29609h = eVar5;
        this.f29610i = eVar6;
        this.f29611j = eVar7;
        this.f29612k = eVar8;
        this.f29613l = v1Var4;
        this.f29614m = eVar9;
        this.n = v1Var5;
        this.o = v1Var6;
        this.p = v1Var7;
        this.q = v1Var8;
        this.r = v1Var9;
        this.s = v1Var10;
        this.t = v1Var11;
        this.u = v1Var12;
        this.v = aVar;
        this.w = eVar10;
        this.x = v1Var13;
        this.y = eVar11;
        this.z = eVar12;
        this.A = v1Var14;
        this.B = v1Var15;
        this.C = v1Var16;
        this.D = eVar13;
        this.E = v1Var17;
        this.F = kVar;
        this.G = eVar14;
        this.H = eVar15;
        this.I = eVar16;
        this.J = kVar2;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        f fVar = (f) obj;
        fVar.b = (in.swiggy.android.analytics.newrelic.b) this.f29603a.get();
        fVar.f12630c = (IFeatureFlags) this.b.get();
        fVar.f12631d = (in.swiggy.android.commons.utils.a) this.f29604c.get();
        fVar.f55585e = (SharedPreferences) this.f29605d.get();
        fVar.f55586f = (in.swiggy.android.mvvm.services.k) this.f29606e.get();
        fVar.f55587g = (in.swiggy.android.worker.a) this.f29607f.get();
        fVar.f55588h = (in.swiggy.android.navigation.a) this.f29608g.get();
        fVar.f55589i = (in.swiggy.android.commons.ozone.a) this.f29609h.get();
        fVar.f55590j = dagger.internal.b.a(this.f29611j);
        fVar.n = (in.swiggy.android.repositories.interfaces.a) this.f29612k.get();
        fVar.o = (in.swiggy.android.mvvm.services.k) this.f29613l.get();
        fVar.p = (in.swiggy.android.worker.a) this.n.get();
        fVar.q = (in.swiggy.android.feature.payment.services.interfaces.a) this.o.get();
        fVar.r = (in.swiggy.android.commons.utils.a) this.p.get();
        fVar.s = (in.swiggy.android.ratingkit.interfaces.a) this.q.get();
        fVar.t = (l) this.u.get();
        fVar.u = (in.swiggy.android.commoninterfaces.e) this.v.get();
        fVar.v = (in.swiggy.android.apputils.e) this.x.get();
        fVar.w = (in.swiggy.android.listingkit.interfaces.k) this.y.get();
        fVar.y = (in.swiggy.android.commoninterfaces.d) this.A.get();
        fVar.z = (in.swiggy.android.feature.logout.b) this.B.get();
        fVar.A = (in.swiggy.android.feature.navigator.a) this.C.get();
        fVar.B = (SharedPreferences) this.D.get();
        fVar.C = (in.swiggy.android.apputils.swiggymoneywallet.d) this.E.get();
        fVar.D = dagger.internal.b.a(this.F);
        fVar.E = dagger.internal.b.a(this.G);
        fVar.F = (IFeatureFlags) this.H.get();
        fVar.G = (in.swiggy.android.differentialapps.b) this.I.get();
        fVar.H = dagger.internal.b.a(this.J);
    }
}
