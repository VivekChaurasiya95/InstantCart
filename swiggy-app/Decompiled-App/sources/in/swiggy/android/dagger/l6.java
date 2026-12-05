package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.repositories.cart.services.ICartPageLifecycleObserver;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import java.util.Optional;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes4.dex */
public final class l6 implements dagger.android.b {
    public final b6 A;
    public final b6 B;
    public final b6 C;
    public final b6 D;
    public final dagger.internal.e E;
    public final dagger.internal.e F;
    public final dagger.internal.c G;
    public final dagger.internal.e H;
    public final b6 I;
    public final b6 J;
    public final dagger.internal.c K;
    public final dagger.internal.e L;
    public final dagger.internal.e M;
    public final dagger.internal.e N;
    public final dagger.internal.e O;
    public final dagger.internal.e P;
    public final dagger.internal.c Q;
    public final dagger.internal.c R;
    public final dagger.internal.e S;
    public final dagger.internal.e T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewCartLynxActivity f39896a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b6 f39897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b6 f39898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b6 f39899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b6 f39900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b6 f39901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b6 f39902h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b6 f39903i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b6 f39904j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b6 f39905k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b6 f39906l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b6 f39907m;
    public final b6 n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.c r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;
    public final dagger.internal.e v;
    public final b6 w;
    public final b6 x;
    public final b6 y;
    public final b6 z;

    public l6(w1 w1Var, ViewCartLynxActivity viewCartLynxActivity) {
        this.b = w1Var;
        this.f39896a = viewCartLynxActivity;
        int i2 = 7;
        this.f39897c = new b6(w1Var, this, 1, i2);
        this.f39898d = new b6(w1Var, this, 2, i2);
        this.f39899e = new b6(w1Var, this, 3, i2);
        this.f39900f = new b6(w1Var, this, 4, i2);
        this.f39901g = new b6(w1Var, this, 5, i2);
        this.f39902h = new b6(w1Var, this, 6, i2);
        this.f39903i = new b6(w1Var, this, i2, i2);
        this.f39904j = new b6(w1Var, this, 8, i2);
        this.f39905k = new b6(w1Var, this, 9, i2);
        this.f39906l = new b6(w1Var, this, 10, i2);
        this.f39907m = new b6(w1Var, this, 11, i2);
        this.n = new b6(w1Var, this, 0, i2);
        this.o = dagger.internal.b.b(new b6(w1Var, this, 12, i2));
        this.p = dagger.internal.f.a(new b6(w1Var, this, 13, i2));
        this.q = dagger.internal.f.a(new b6(w1Var, this, 14, i2));
        dagger.internal.c cVarA = dagger.internal.c.a(viewCartLynxActivity);
        this.r = cVarA;
        this.s = dagger.internal.b.b(cVarA);
        this.t = dagger.internal.b.b(new b6(w1Var, this, 16, i2));
        this.u = dagger.internal.b.b(new b6(w1Var, this, 15, i2));
        this.v = dagger.internal.b.b(new b6(w1Var, this, 17, i2));
        this.w = new b6(w1Var, this, 18, i2);
        this.x = new b6(w1Var, this, 19, i2);
        this.y = new b6(w1Var, this, 21, i2);
        this.z = new b6(w1Var, this, 22, i2);
        this.A = new b6(w1Var, this, 23, i2);
        this.B = new b6(w1Var, this, 24, i2);
        this.C = new b6(w1Var, this, 25, i2);
        this.D = new b6(w1Var, this, 20, i2);
        this.E = dagger.internal.b.b(new b6(w1Var, this, 26, i2));
        this.F = dagger.internal.b.b(new b6(w1Var, this, 27, i2));
        this.G = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.u, this.v, this.w, this.x, w1Var.I5, w1Var.f40463h, w1Var.K7, w1Var.L7, w1Var.f40467l, w1Var.s, this.D, w1Var.s3, this.E, this.F, dagger.internal.b.b(this.r), 0));
        int i3 = 7;
        this.H = dagger.internal.b.b(new b6(w1Var, this, 28, i3));
        this.I = new b6(w1Var, this, 29, i3);
        this.J = new b6(w1Var, this, 30, i3);
        this.K = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.r, w1Var.t, w1Var.f40459d, w1Var.H5, w1Var.N, w1Var.u5, w1Var.o, w1Var.f40466k, this.H, this.I, this.J, this.E, dagger.internal.b.b(new b6(w1Var, this, 31, i3)), 0));
        this.L = dagger.internal.b.b(this.r);
        int i4 = 7;
        this.M = dagger.internal.b.b(new b6(w1Var, this, 33, i4));
        this.N = dagger.internal.b.b(new b6(w1Var, this, 32, i4));
        this.O = dagger.internal.b.b(new b6(w1Var, this, 35, i4));
        dagger.internal.e eVarB = dagger.internal.b.b(new b6(w1Var, this, 34, i4));
        this.P = eVarB;
        this.Q = dagger.internal.c.a(new in.swiggy.android.feature.landing.viewmodel.l0(w1Var.r, w1Var.p0, this.N, w1Var.N, w1Var.f40467l, this.u, w1Var.t, w1Var.f40466k, w1Var.f40459d, w1Var.H5, w1Var.J6, w1Var.u9, w1Var.s, w1Var.G5, eVarB, w1Var.f40463h, this.O, w1Var.o, w1Var.L7, w1Var.K7, w1Var.v9, 0));
        dagger.internal.c cVarA2 = dagger.internal.c.a(dagger.internal.d.a());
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
        this.R = dagger.internal.c.a(new in.swiggy.android.foodcart.viewmodels.c(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, w1Var.f40467l, w1Var.u2, this.p, this.q, this.G, this.K, this.Q, cVarA2, this.H, this.u));
        int i5 = 7;
        this.S = dagger.internal.b.b(new b6(w1Var, this, 36, i5));
        this.T = dagger.internal.b.b(new b6(w1Var, this, 37, i5));
    }

    public final in.swiggy.android.searchresults.guidedsearch.d a() {
        w1 w1Var = this.b;
        return new in.swiggy.android.searchresults.guidedsearch.d((in.swiggy.android.compass.defaulting.d) w1Var.x1.get(), (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        ViewCartLynxActivity viewCartLynxActivity = (ViewCartLynxActivity) obj;
        viewCartLynxActivity.f27359i = (dagger.android.c) this.n.get();
        w1 w1Var = this.b;
        viewCartLynxActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        viewCartLynxActivity.n = dagger.internal.b.a(w1Var.N);
        viewCartLynxActivity.o = dagger.internal.b.a(w1Var.o);
        dagger.internal.b.a(w1Var.Q);
        viewCartLynxActivity.p = (SharedPreferences) w1Var.f40459d.get();
        viewCartLynxActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        viewCartLynxActivity.r = w1Var.M0();
        viewCartLynxActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
        viewCartLynxActivity.t = (IFeatureFlags) w1Var.f40463h.get();
        viewCartLynxActivity.u = dagger.internal.b.a(w1Var.t);
        viewCartLynxActivity.v = (dagger.b) w1Var.x7.f27364a;
        viewCartLynxActivity.A = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
        viewCartLynxActivity.D = (in.swiggy.android.feature.payment.services.interfaces.a) w1Var.U1.get();
        viewCartLynxActivity.E = (SharedPreferences) w1Var.f40459d.get();
        viewCartLynxActivity.F = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        viewCartLynxActivity.G = (in.swiggy.android.swiggylynx.state.b) w1Var.wa.get();
        viewCartLynxActivity.H = (in.swiggy.android.discovery.timetracker.a) w1Var.oa.get();
        viewCartLynxActivity.J = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        viewCartLynxActivity.K = (IFeatureFlags) w1Var.f40463h.get();
        viewCartLynxActivity.L = (in.swiggy.android.navigation.a) this.o.get();
        viewCartLynxActivity.M = Optional.of(w1Var.q0());
        viewCartLynxActivity.N = (dagger.b) this.R.f27364a;
        viewCartLynxActivity.O = (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get();
        viewCartLynxActivity.P = (in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get();
        viewCartLynxActivity.Q = (ICartPageLifecycleObserver) w1Var.ob.get();
        viewCartLynxActivity.R = (IFoodCartMetadataService) w1Var.a2.get();
        viewCartLynxActivity.S = (ICartServiceProvider) this.N.get();
        viewCartLynxActivity.T = (in.swiggy.android.cartkit.interfaces.a) this.P.get();
        viewCartLynxActivity.U = a();
        viewCartLynxActivity.V = (in.swiggy.android.feature.loyalty.a) w1Var.G.get();
        viewCartLynxActivity.W = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        viewCartLynxActivity.X = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        viewCartLynxActivity.Y = (in.swiggy.android.commonapp.providers.b) this.S.get();
        com.bumptech.glide.manager.a aVar = new com.bumptech.glide.manager.a();
        aVar.f15496a = true;
        aVar.f15497c = EmptyList.f87280a;
        viewCartLynxActivity.Z = aVar;
        viewCartLynxActivity.c0 = dagger.internal.b.a(w1Var.yb);
    }
}
