package in.swiggy.android.dagger;

import android.app.Application;
import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.nux.login.LoginActivityV2;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class e4 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f39537a;
    public final l3 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l3 f39538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l3 f39539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l3 f39540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l3 f39541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l3 f39542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l3 f39543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l3 f39544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.c f39545j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f39546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f39548m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;

    public e4(w1 w1Var) {
        this.f39537a = w1Var;
        this.b = new l3(w1Var, this, 1, 1);
        this.f39538c = new l3(w1Var, this, 2, 1);
        this.f39539d = new l3(w1Var, this, 3, 1);
        this.f39540e = new l3(w1Var, this, 4, 1);
        this.f39541f = new l3(w1Var, this, 5, 1);
        this.f39542g = new l3(w1Var, this, 6, 1);
        this.f39543h = new l3(w1Var, this, 7, 1);
        this.f39544i = new l3(w1Var, this, 0, 1);
        l3 l3Var = new l3(w1Var, this, 8, 1);
        l3 l3Var2 = new l3(w1Var, this, 9, 1);
        l3 l3Var3 = new l3(w1Var, this, 10, 1);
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
        this.f39545j = dagger.internal.c.a(new in.swiggy.android.feature.landing.viewmodel.l0(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, l3Var, l3Var2, l3Var3, w1Var.M, w1Var.q8, 1));
        this.f39546k = dagger.internal.f.a(new l3(w1Var, this, 11, 1));
        this.f39547l = dagger.internal.f.a(new l3(w1Var, this, 12, 1));
        this.f39548m = dagger.internal.f.a(new l3(w1Var, this, 13, 1));
        this.n = dagger.internal.b.b(new l3(w1Var, this, 14, 1));
        this.o = dagger.internal.b.b(new l3(w1Var, this, 15, 1));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        LoginActivityV2 loginActivityV2 = (LoginActivityV2) obj;
        loginActivityV2.f27359i = (dagger.android.c) this.f39544i.get();
        w1 w1Var = this.f39537a;
        loginActivityV2.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        loginActivityV2.n = dagger.internal.b.a(w1Var.N);
        loginActivityV2.o = dagger.internal.b.a(w1Var.o);
        dagger.internal.b.a(w1Var.Q);
        loginActivityV2.p = (SharedPreferences) w1Var.f40459d.get();
        loginActivityV2.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        loginActivityV2.r = w1Var.M0();
        loginActivityV2.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
        loginActivityV2.t = (IFeatureFlags) w1Var.f40463h.get();
        loginActivityV2.u = dagger.internal.b.a(w1Var.t);
        loginActivityV2.v = (dagger.b) w1Var.x7.f27364a;
        loginActivityV2.C = (dagger.b) this.f39545j.f27364a;
        loginActivityV2.D = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        loginActivityV2.E = (in.swiggy.android.eventMigration.b) w1Var.t8.get();
        loginActivityV2.F = (in.swiggy.android.differentialapps.b) w1Var.s.get();
        loginActivityV2.G = new in.swiggy.android.nux.network.b(new in.swiggy.android.tejas.feature.landing.d(in.swiggy.android.config.e.l((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get()), new in.swiggy.android.nux.network.a(new in.swiggy.android.nux.network.a(new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.l(new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.m((in.swiggy.android.tejas.commons.transformers.c) this.f39546k.get(), new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.d0(), new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.l0(), new in.swiggy.android.tejas.feature.home.transformers.config.splash.a(new in.swiggy.android.tejas.feature.home.transformers.config.splash.b())))), new in.swiggy.android.tejas.feature.listing.metadata.transformers.a(), new in.swiggy.android.tejas.feature.listing.pagination.transformer.a()), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) this.f39547l.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f39548m.get());
        loginActivityV2.H = (io.reactivex.processors.a) w1Var.M.get();
        loginActivityV2.I = (IFeatureFlags) w1Var.f40463h.get();
        loginActivityV2.J = dagger.internal.b.a(w1Var.E8);
        loginActivityV2.K = dagger.internal.b.a(w1Var.V6);
        loginActivityV2.L = new in.swiggy.android.nux.utils.c((Application) w1Var.f40460e.f27364a, dagger.internal.b.a(w1Var.f40459d), dagger.internal.b.a(w1Var.f40463h), dagger.internal.b.a(w1Var.f40465j));
        loginActivityV2.M = (in.swiggy.android.commonapp.providers.b) this.n.get();
    }
}
