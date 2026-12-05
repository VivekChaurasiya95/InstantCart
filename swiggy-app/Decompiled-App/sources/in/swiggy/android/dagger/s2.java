package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import com.google.common.collect.ImmutableSet;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingEntity;
import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingRoute;

/* JADX INFO: loaded from: classes4.dex */
public final class s2 {
    public final o0 A;
    public final dagger.internal.e B;
    public final dagger.internal.e C;
    public final dagger.internal.c D;
    public final dagger.internal.e E;
    public final dagger.internal.e F;
    public final dagger.internal.e G;
    public final dagger.internal.e H;
    public final o0 I;
    public final o0 J;
    public final o0 K;
    public final o0 L;
    public final o0 M;
    public final o0 N;
    public final dagger.internal.e O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InstamartDiscoveryLandingRoute f40260a;
    public final ComposeHostRoute b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w1 f40261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j1 f40262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o0 f40266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o0 f40267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o0 f40269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40270l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f40271m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final o0 p;
    public final o0 q;
    public final dagger.internal.e r;
    public final o0 s;
    public final o0 t;
    public final o0 u;
    public final o0 v;
    public final o0 w;
    public final o0 x;
    public final dagger.internal.e y;
    public final dagger.internal.e z;

    public s2(w1 w1Var, j1 j1Var, InstamartDiscoveryLandingRoute instamartDiscoveryLandingRoute, ComposeHostRoute composeHostRoute) {
        this.f40261c = w1Var;
        this.f40262d = j1Var;
        this.f40260a = instamartDiscoveryLandingRoute;
        this.b = composeHostRoute;
        int i2 = 17;
        this.f40263e = dagger.internal.b.b(new o0(w1Var, j1Var, this, 1, i2));
        this.f40264f = dagger.internal.f.a(new o0(w1Var, j1Var, this, 4, i2));
        this.f40265g = dagger.internal.f.a(new o0(w1Var, j1Var, this, 5, i2));
        this.f40266h = new o0(w1Var, j1Var, this, 3, i2);
        this.f40267i = new o0(w1Var, j1Var, this, 6, i2);
        this.f40268j = dagger.internal.b.b(new o0(w1Var, j1Var, this, 2, i2));
        this.f40269k = new o0(w1Var, j1Var, this, 7, i2);
        this.f40270l = dagger.internal.b.b(new o0(w1Var, j1Var, this, 8, i2));
        this.f40271m = dagger.internal.b.b(new o0(w1Var, j1Var, this, 11, i2));
        this.n = dagger.internal.b.b(new o0(w1Var, j1Var, this, 10, i2));
        this.o = dagger.internal.b.b(new o0(w1Var, j1Var, this, 12, i2));
        this.p = new o0(w1Var, j1Var, this, 9, i2);
        this.q = new o0(w1Var, j1Var, this, 13, i2);
        this.r = dagger.internal.b.b(new o0(w1Var, j1Var, this, 14, i2));
        this.s = new o0(w1Var, j1Var, this, 15, i2);
        this.t = new o0(w1Var, j1Var, this, 16, i2);
        this.u = new o0(w1Var, j1Var, this, 17, i2);
        this.v = new o0(w1Var, j1Var, this, 18, i2);
        this.w = new o0(w1Var, j1Var, this, 19, i2);
        this.x = new o0(w1Var, j1Var, this, 20, i2);
        this.y = dagger.internal.b.b(new o0(w1Var, j1Var, this, 22, i2));
        this.z = dagger.internal.b.b(new o0(w1Var, j1Var, this, 21, i2));
        this.A = new o0(w1Var, j1Var, this, 23, i2);
        this.B = dagger.internal.b.b(new o0(w1Var, j1Var, this, 24, i2));
        this.C = dagger.internal.b.b(new o0(w1Var, j1Var, this, 25, i2));
        this.D = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
        int i3 = 17;
        this.E = dagger.internal.b.b(new o0(w1Var, j1Var, this, 26, i3));
        this.F = dagger.internal.b.b(new o0(w1Var, j1Var, this, 27, i3));
        this.G = dagger.internal.b.b(new o0(w1Var, j1Var, this, 28, i3));
        this.H = dagger.internal.b.b(new o0(w1Var, j1Var, this, 29, i3));
        this.I = new o0(w1Var, j1Var, this, 0, i3);
        this.J = new o0(w1Var, j1Var, this, 30, i3);
        this.K = new o0(w1Var, j1Var, this, 31, i3);
        this.L = new o0(w1Var, j1Var, this, 32, i3);
        this.M = new o0(w1Var, j1Var, this, 35, i3);
        this.N = new o0(w1Var, j1Var, this, 34, i3);
        this.O = dagger.internal.b.b(new o0(w1Var, j1Var, this, 33, i3));
    }

    public final in.swiggy.android.widget.grid.compose.factory.c a() {
        ImmutableSet immutableSetG = g();
        in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) this.z.get();
        w1 w1Var = this.f40261c;
        return new in.swiggy.android.widget.grid.compose.factory.c(immutableSetG, eVar, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) this.r.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), (in.swiggy.android.widget.compose.kit.b2) this.f40270l.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final in.swiggy.android.widget.im.cross.sell.compose.factory.d b() {
        in.swiggy.android.widget.grid.compose.factory.c cVarA = a();
        ImmutableSet immutableSetG = g();
        w1 w1Var = this.f40261c;
        return new in.swiggy.android.widget.im.cross.sell.compose.factory.d(new in.swiggy.android.widget.im.cross.sell.compose.factory.e(cVarA, immutableSetG, dagger.internal.b.a(w1Var.H7)), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), dagger.internal.b.a(w1Var.H7), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get());
    }

    public final in.swiggy.android.instamart.discovery.landing.compose.screen.e0 c() {
        InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity = (InstamartDiscoveryLandingEntity) this.f40263e.get();
        w1 w1Var = this.f40261c;
        return new in.swiggy.android.instamart.discovery.landing.compose.screen.e0(instamartDiscoveryLandingEntity, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), new in.swiggy.android.apputils.usecase.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get()), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final in.swiggy.android.widget.grid.open.item.v4.compose.factory.c0 d() {
        w1 w1Var = this.f40261c;
        return new in.swiggy.android.widget.grid.open.item.v4.compose.factory.c0((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.imCart.u) w1Var.Ia.get(), (in.swiggy.android.widget.compose.kit.b2) this.f40270l.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), this.p, (in.swiggy.android.widget.instamart.item.kit.analytics.a) this.q.get(), (String) this.r.get(), (IFeatureFlags) w1Var.f40463h.get(), (SharedPreferences) w1Var.I.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.widget.grid.open.item.v4.compose.factory.t((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get()), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var.Fa.get(), (in.swiggy.android.exoplayer.b) w1Var.y9.get());
    }

    public final ImmutableSet e() {
        in.swiggy.android.widget.grid.compose.factory.c cVarA = a();
        in.swiggy.android.widget.im.cross.sell.compose.factory.d dVarB = b();
        in.swiggy.android.widget.stacked.widget.compose.factory.e eVarI = i();
        w1 w1Var = this.f40261c;
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        dagger.internal.e eVar = this.f40270l;
        return ImmutableSet.t(cVarA, dVarB, eVarI, new in.swiggy.android.widget.label.compose.factory.b(aVar, (in.swiggy.android.widget.compose.kit.b2) eVar.get()), new in.swiggy.android.widget.discovery.facets.compose.factory.g((String) this.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.listingkit.interfaces.e) this.B.get(), (IFeatureFlags) w1Var.f40463h.get()));
    }

    public final ImmutableSet f() {
        w1 w1Var = this.f40261c;
        in.swiggy.android.widget.grid.open.item.v4.compose.factory.m mVar = new in.swiggy.android.widget.grid.open.item.v4.compose.factory.m(new in.swiggy.android.widget.grid.open.item.v4.compose.factory.s((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get()), d(), 0);
        in.swiggy.android.widget.grid.open.item.v4.compose.factory.m mVar2 = new in.swiggy.android.widget.grid.open.item.v4.compose.factory.m(new in.swiggy.android.widget.grid.open.item.v4.compose.factory.a0(new in.swiggy.android.widget.grid.open.item.v4.compose.factory.s((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get()), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), d()), d(), 1);
        dagger.a aVarA = dagger.internal.b.a(this.s);
        dagger.a aVarA2 = dagger.internal.b.a(this.t);
        in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.u.get();
        dagger.a aVarA3 = dagger.internal.b.a(this.v);
        dagger.a aVarA4 = dagger.internal.b.a(this.w);
        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar2 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get();
        IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
        in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        dagger.internal.e eVar = this.f40270l;
        in.swiggy.android.widget.compose.kit.b2 b2Var = (in.swiggy.android.widget.compose.kit.b2) eVar.get();
        in.swiggy.android.cappingsdk.b bVar2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        dagger.internal.e eVar2 = this.r;
        return ImmutableSet.t(mVar, mVar2, new in.swiggy.android.widget.dynamic.widget.compose.factory.g(aVarA, aVarA2, iVar, aVar, aVarA3, aVarA4, aVar2, iFeatureFlags, bVar, aVar3, b2Var, bVar2, (String) eVar2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get()), new in.swiggy.android.widget.image.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) eVar.get(), (String) eVar2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (in.swiggy.android.mxn_common.helpers.d) w1Var.W7.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get()), new in.swiggy.android.widget.lottie.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) eVar.get(), (String) eVar2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (in.swiggy.android.tejas.feature.home.grid.service.a) this.x.get(), (IFeatureFlags) w1Var.f40463h.get()));
    }

    public final ImmutableSet g() {
        in.swiggy.android.widget.grid.compose.factory.b bVar = new in.swiggy.android.widget.grid.compose.factory.b(f());
        ImmutableSet immutableSetF = f();
        w1 w1Var = this.f40261c;
        return ImmutableSet.q(bVar, new in.swiggy.android.widget.grid.open.item.v4.compose.factory.k(immutableSetF, new in.swiggy.android.widget.compact.item.v2.compose.factory.j((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get()), new in.swiggy.android.widget.compact.item.compose.factory.j((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get()), (in.swiggy.android.imCart.y) w1Var.E3.get()));
    }

    public final ImmutableSet h() {
        o0 o0Var = this.K;
        in.swiggy.android.widget.grid.compose.factory.d dVar = new in.swiggy.android.widget.grid.compose.factory.d(dagger.internal.b.a(o0Var));
        z9 z9Var = new z9(22);
        in.swiggy.android.widget.im.cross.sell.compose.factory.i iVar = new in.swiggy.android.widget.im.cross.sell.compose.factory.i(dagger.internal.b.a(o0Var));
        ba baVar = new ba(dagger.internal.b.a(o0Var));
        z9 z9Var2 = new z9(14);
        z9 z9Var3 = new z9(28);
        in.swiggy.android.widget.lottie.compose.factory.b bVar = new in.swiggy.android.widget.lottie.compose.factory.b(0);
        z9 z9Var4 = new z9(29);
        in.swiggy.android.widget.lottie.compose.factory.b bVar2 = new in.swiggy.android.widget.lottie.compose.factory.b(13);
        w1 w1Var = this.f40261c;
        return ImmutableSet.u(dVar, z9Var, iVar, baVar, z9Var2, z9Var3, bVar, z9Var4, bVar2, new in.swiggy.android.widget.discovery.facets.compose.factory.h((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), 0));
    }

    public final in.swiggy.android.widget.stacked.widget.compose.factory.e i() {
        in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) this.z.get();
        w1 w1Var = this.f40261c;
        return new in.swiggy.android.widget.stacked.widget.compose.factory.e(eVar, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) this.r.get(), g(), (in.swiggy.android.widget.compose.kit.b2) this.f40270l.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.instamart.repository.e) this.f40266h.get(), (in.swiggy.android.instamart.repository.b) this.f40267i.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(this.A));
    }
}
