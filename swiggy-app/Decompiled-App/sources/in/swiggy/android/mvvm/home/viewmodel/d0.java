package in.swiggy.android.mvvm.home.viewmodel;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.v1;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.e f57831a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f57832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f57833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f57834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f57835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f57836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f57837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f57838i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f57839j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f57840k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f57841l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f57842m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;

    public d0(dagger.internal.e eVar, v1 v1Var, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, v1 v1Var2, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, v1 v1Var3, dagger.internal.e eVar9, dagger.internal.e eVar10, v1 v1Var4, v1 v1Var5, dagger.internal.a aVar, dagger.internal.c cVar, dagger.internal.e eVar11, v1 v1Var6) {
        this.f57831a = eVar;
        this.b = v1Var;
        this.f57832c = eVar2;
        this.f57833d = eVar3;
        this.f57834e = eVar4;
        this.f57835f = eVar5;
        this.f57836g = v1Var2;
        this.f57837h = eVar6;
        this.f57838i = eVar7;
        this.f57839j = eVar8;
        this.f57840k = v1Var3;
        this.f57841l = eVar9;
        this.f57842m = eVar10;
        this.n = v1Var4;
        this.o = v1Var5;
        this.p = aVar;
        this.q = cVar;
        this.r = eVar11;
        this.s = v1Var6;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        c0 c0Var = (c0) obj;
        c0Var.V = dagger.internal.b.a(this.f57831a);
        c0Var.W = (in.swiggy.android.apputils.d0) this.b.get();
        c0Var.X = dagger.internal.b.a(this.f57832c);
        c0Var.Y = (SharedPreferences) this.f57833d.get();
        c0Var.Z = (in.swiggy.android.commons.utils.contextservice.c) this.f57834e.get();
        c0Var.c0 = (IFeatureFlags) this.f57835f.get();
        c0Var.p0 = (in.swiggy.android.mvvm.services.k) this.f57836g.get();
        c0Var.A0 = (in.swiggy.koordinates.compass.core.b) this.f57837h.get();
        c0Var.C0 = (in.swiggy.android.repositories.interfaces.a) this.f57838i.get();
        c0Var.c1 = (in.swiggy.android.compass.defaulting.d) this.f57839j.get();
        c0Var.e1 = (in.swiggy.android.commons.utils.a) this.f57840k.get();
        c0Var.g1 = dagger.internal.b.a(this.f57841l);
        c0Var.p1 = dagger.internal.b.a(this.f57842m);
        c0Var.x1 = dagger.internal.b.a(this.n);
        c0Var.y1 = dagger.internal.b.a(this.o);
        c0Var.A1 = dagger.internal.b.a(this.p);
        c0Var.C1 = (dagger.b) this.q.get();
        c0Var.T1 = dagger.internal.b.a(this.r);
        c0Var.U1 = (in.swiggy.android.swiggylocation.base.a) this.s.get();
    }
}
