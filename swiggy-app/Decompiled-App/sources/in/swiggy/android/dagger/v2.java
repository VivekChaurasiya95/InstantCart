package in.swiggy.android.dagger;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.common.collect.ImmutableSet;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.compose.screen.host.jf;
import in.swiggy.android.compose.screen.host.oc;
import in.swiggy.android.compose.screen.host.pd;
import in.swiggy.android.compose.screen.host.tb;
import in.swiggy.android.compose.screen.host.ud;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.feature.menu.IMenuItemCollection;
import in.swiggy.android.tejas.feature.menu.IMenuListingAPI;
import in.swiggy.android.tejas.feature.menu.IMeuItemCollectionResultAPI;
import java.util.Optional;
import java.util.Set;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class v2 {
    public final o0 A;
    public final dagger.internal.e A0;
    public final o0 B;
    public final o0 B0;
    public final dagger.internal.e C;
    public final dagger.internal.e C0;
    public final dagger.internal.e D;
    public final dagger.internal.e D0;
    public final dagger.internal.e E;
    public final dagger.internal.e E0;
    public final o0 F;
    public final dagger.internal.e F0;
    public final o0 G;
    public final dagger.internal.e G0;
    public final o0 H;
    public final dagger.internal.e H0;
    public final o0 I;
    public final dagger.internal.e I0;
    public final o0 J;
    public final dagger.internal.e J0;
    public final o0 K;
    public final dagger.internal.e K0;
    public final o0 L;
    public final dagger.internal.e L0;
    public final o0 M;
    public final dagger.internal.e M0;
    public final o0 N;
    public final dagger.internal.e N0;
    public final o0 O;
    public final dagger.internal.e O0;
    public final o0 P;
    public final dagger.internal.e P0;
    public final o0 Q;
    public final dagger.internal.e Q0;
    public final o0 R;
    public final dagger.internal.e R0;
    public final dagger.internal.e S;
    public final dagger.internal.e S0;
    public final dagger.internal.e T;
    public final dagger.internal.e T0;
    public final dagger.internal.e U;
    public final dagger.internal.e U0;
    public final dagger.internal.e V;
    public final dagger.internal.e V0;
    public final dagger.internal.e W;
    public final dagger.internal.e W0;
    public final dagger.internal.e X;
    public final o0 Y;
    public final o0 Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuRoute f40413a;
    public final o0 a0;
    public final ComposeHostRoute b;
    public final dagger.internal.e b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w1 f40414c;
    public final dagger.internal.c c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j1 f40415d;
    public final dagger.internal.e d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o0 f40416e;
    public final dagger.internal.e e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40417f;
    public final dagger.internal.e f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40418g;
    public final dagger.internal.e g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40419h;
    public final dagger.internal.e h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40420i;
    public final dagger.internal.e i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40421j;
    public final dagger.internal.e j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40422k;
    public final dagger.internal.e k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40423l;
    public final o0 l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f40424m;
    public final dagger.internal.e m0;
    public final dagger.internal.e n;
    public final dagger.internal.e n0;
    public final dagger.internal.e o;
    public final dagger.internal.e o0;
    public final dagger.internal.e p;
    public final o0 p0;
    public final dagger.internal.e q;
    public final o0 q0;
    public final dagger.internal.a r = new dagger.internal.a();
    public final dagger.internal.e r0;
    public final dagger.internal.e s;
    public final dagger.internal.e s0;
    public final dagger.internal.e t;
    public final dagger.internal.e t0;
    public final o0 u;
    public final dagger.internal.c u0;
    public final dagger.internal.e v;
    public final dagger.internal.e v0;
    public final dagger.internal.e w;
    public final dagger.internal.e w0;
    public final o0 x;
    public final dagger.internal.e x0;
    public final o0 y;
    public final dagger.internal.e y0;
    public final o0 z;
    public final dagger.internal.e z0;

    public v2(w1 w1Var, j1 j1Var, MenuRoute menuRoute, ComposeHostRoute composeHostRoute) {
        this.f40414c = w1Var;
        this.f40415d = j1Var;
        this.f40413a = menuRoute;
        this.b = composeHostRoute;
        int i2 = 20;
        this.f40416e = new o0(w1Var, j1Var, this, 0, i2);
        this.f40417f = dagger.internal.f.a(new o0(w1Var, j1Var, this, 5, i2));
        this.f40418g = n0.h(w1Var, j1Var, this, 6);
        this.f40419h = n0.h(w1Var, j1Var, this, 8);
        this.f40420i = n0.h(w1Var, j1Var, this, 7);
        this.f40421j = dagger.internal.b.b(new o0(w1Var, j1Var, this, 4, i2));
        this.f40422k = dagger.internal.b.b(new o0(w1Var, j1Var, this, 3, i2));
        this.f40423l = n0.h(w1Var, j1Var, this, 9);
        this.f40424m = n0.h(w1Var, j1Var, this, 10);
        this.n = n0.h(w1Var, j1Var, this, 2);
        this.o = n0.h(w1Var, j1Var, this, 13);
        this.p = n0.h(w1Var, j1Var, this, 14);
        this.q = n0.h(w1Var, j1Var, this, 12);
        this.s = n0.h(w1Var, j1Var, this, 15);
        this.t = n0.h(w1Var, j1Var, this, 16);
        this.u = new o0(w1Var, j1Var, this, 17, i2);
        this.v = n0.h(w1Var, j1Var, this, 18);
        this.w = n0.h(w1Var, j1Var, this, 19);
        this.x = new o0(w1Var, j1Var, this, 20, i2);
        this.y = new o0(w1Var, j1Var, this, 21, i2);
        this.z = new o0(w1Var, j1Var, this, 22, i2);
        this.A = new o0(w1Var, j1Var, this, 23, i2);
        this.B = new o0(w1Var, j1Var, this, 24, i2);
        this.C = n0.h(w1Var, j1Var, this, 26);
        this.D = n0.h(w1Var, j1Var, this, 25);
        this.E = n0.h(w1Var, j1Var, this, 28);
        this.F = new o0(w1Var, j1Var, this, 31, i2);
        this.G = new o0(w1Var, j1Var, this, 32, i2);
        this.H = new o0(w1Var, j1Var, this, 33, i2);
        this.I = new o0(w1Var, j1Var, this, 34, i2);
        this.J = new o0(w1Var, j1Var, this, 35, i2);
        this.K = new o0(w1Var, j1Var, this, 36, i2);
        this.L = new o0(w1Var, j1Var, this, 37, i2);
        this.M = new o0(w1Var, j1Var, this, 38, i2);
        this.N = new o0(w1Var, j1Var, this, 39, i2);
        this.O = new o0(w1Var, j1Var, this, 40, i2);
        this.P = new o0(w1Var, j1Var, this, 41, i2);
        this.Q = new o0(w1Var, j1Var, this, 42, i2);
        this.R = new o0(w1Var, j1Var, this, 30, i2);
        this.S = n0.h(w1Var, j1Var, this, 29);
        this.T = n0.h(w1Var, j1Var, this, 27);
        this.U = n0.h(w1Var, j1Var, this, 44);
        this.V = n0.h(w1Var, j1Var, this, 43);
        this.W = dagger.internal.f.a(new o0(w1Var, j1Var, this, 46, i2));
        this.X = dagger.internal.f.a(new o0(w1Var, j1Var, this, 47, i2));
        this.Y = new o0(w1Var, j1Var, this, 45, i2);
        this.Z = new o0(w1Var, j1Var, this, 48, i2);
        this.a0 = new o0(w1Var, j1Var, this, 49, i2);
        this.b0 = n0.h(w1Var, j1Var, this, 50);
        this.c0 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, this.D, w1Var.U7, 2));
        this.d0 = n0.h(w1Var, j1Var, this, 51);
        this.e0 = n0.h(w1Var, j1Var, this, 53);
        this.f0 = n0.h(w1Var, j1Var, this, 52);
        int i3 = 20;
        dagger.internal.a.a(this.r, new o0(w1Var, j1Var, this, 11, i3));
        this.g0 = n0.h(w1Var, j1Var, this, 54);
        this.h0 = dagger.internal.b.b(new o0(w1Var, j1Var, this, 56, i3));
        this.i0 = n0.h(w1Var, j1Var, this, 55);
        this.j0 = n0.h(w1Var, j1Var, this, 57);
        this.k0 = n0.h(w1Var, j1Var, this, 58);
        this.l0 = new o0(w1Var, j1Var, this, 60, i3);
        this.m0 = n0.h(w1Var, j1Var, this, 59);
        this.n0 = n0.h(w1Var, j1Var, this, 61);
        this.o0 = n0.h(w1Var, j1Var, this, 62);
        this.p0 = new o0(w1Var, j1Var, this, 63, i3);
        this.q0 = new o0(w1Var, j1Var, this, 64, i3);
        this.r0 = n0.h(w1Var, j1Var, this, 65);
        this.s0 = n0.h(w1Var, j1Var, this, 66);
        this.t0 = n0.h(w1Var, j1Var, this, 67);
        this.u0 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, 19));
        this.v0 = n0.h(w1Var, j1Var, this, 68);
        this.w0 = n0.h(w1Var, j1Var, this, 69);
        int i4 = 20;
        this.x0 = dagger.internal.b.b(new o0(w1Var, j1Var, this, 71, i4));
        this.y0 = n0.h(w1Var, j1Var, this, 70);
        this.z0 = n0.h(w1Var, j1Var, this, 72);
        this.A0 = n0.h(w1Var, j1Var, this, 73);
        this.B0 = new o0(w1Var, j1Var, this, 1, i4);
        this.C0 = n0.h(w1Var, j1Var, this, 74);
        this.D0 = n0.h(w1Var, j1Var, this, 75);
        this.E0 = n0.h(w1Var, j1Var, this, 76);
        this.F0 = n0.h(w1Var, j1Var, this, 77);
        this.G0 = n0.h(w1Var, j1Var, this, 78);
        this.H0 = n0.h(w1Var, j1Var, this, 79);
        this.I0 = n0.h(w1Var, j1Var, this, 80);
        this.J0 = n0.h(w1Var, j1Var, this, 81);
        this.K0 = n0.h(w1Var, j1Var, this, 82);
        this.L0 = n0.h(w1Var, j1Var, this, 83);
        this.M0 = n0.h(w1Var, j1Var, this, 84);
        this.N0 = n0.h(w1Var, j1Var, this, 85);
        this.O0 = n0.h(w1Var, j1Var, this, 86);
        this.P0 = n0.h(w1Var, j1Var, this, 87);
        this.Q0 = n0.h(w1Var, j1Var, this, 88);
        this.R0 = n0.h(w1Var, j1Var, this, 89);
        this.S0 = n0.h(w1Var, j1Var, this, 90);
        this.T0 = n0.h(w1Var, j1Var, this, 91);
        this.U0 = n0.h(w1Var, j1Var, this, 92);
        this.V0 = n0.h(w1Var, j1Var, this, 93);
        this.W0 = n0.h(w1Var, j1Var, this, 94);
    }

    public final in.swiggy.android.compose.screen.host.prefetch.d A() {
        return new in.swiggy.android.compose.screen.host.prefetch.d((in.swiggy.android.tejas.commons.transformers.c) this.f40415d.C.get());
    }

    public final ud B() {
        w1 w1Var = this.f40414c;
        return new ud(dagger.internal.b.a(w1Var.ib), dagger.internal.b.a(w1Var.gb), dagger.internal.b.a(w1Var.kb), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) this.D.get(), dagger.internal.b.a(w1Var.hb), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get());
    }

    public final in.swiggy.android.widget.menu.reorder.compose.factory.d C() {
        w1 w1Var = this.f40414c;
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        dagger.internal.e eVar = this.o;
        return new in.swiggy.android.widget.menu.reorder.compose.factory.d(aVar, (String) eVar.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), new in.swiggy.android.widget.menu.vertical.item.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) this.s.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) eVar.get()), (r6) this.d0.get(), (ICartServiceProvider) this.f40423l.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.menucommons.datamodel.h1) this.f40415d.F.get(), (io.reactivex.internal.disposables.a) this.w.get(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final in.swiggy.android.compose.screen.host.v5 D() {
        return new in.swiggy.android.compose.screen.host.v5(this.f40413a, (ICartServiceProvider) this.f40423l.get());
    }

    public final jf E() {
        return new jf((in.swiggy.android.menucommons.datamodel.h1) this.f40415d.F.get(), this.f40413a, (ICartServiceProvider) this.f40423l.get());
    }

    public final in.swiggy.android.widget.presearchquery.compose.factory.d F() {
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.presearchquery.compose.factory.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) this.D.get(), new in.swiggy.android.widget.presearchquery.compose.factory.k((SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get()));
    }

    public final in.swiggy.android.widget.quick.item.compose.factory.d G() {
        return new in.swiggy.android.widget.quick.item.compose.factory.d(H(), (String) this.o.get());
    }

    public final ud H() {
        w1 w1Var = this.f40414c;
        return new ud((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (ICartServiceProvider) this.f40423l.get(), (in.swiggy.android.cartkit.interfaces.a) this.T.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (in.swiggy.android.discovery.reorder.p) w1Var.j9.get(), (io.reactivex.internal.disposables.a) this.w.get(), (in.swiggy.android.widget.compose.kit.b2) this.s.get(), dagger.internal.b.a(w1Var.N), (p9) this.V.get());
    }

    public final in.swiggy.android.widget.rdg.compose.factory.e I() {
        in.swiggy.android.widget.compose.kit.b2 b2Var = (in.swiggy.android.widget.compose.kit.b2) this.s.get();
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.rdg.compose.factory.e(b2Var, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), dagger.internal.b.a(this.f40423l), (io.reactivex.internal.disposables.a) this.w.get(), (in.swiggy.android.listingkit.interfaces.e) this.q.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get());
    }

    public final in.swiggy.android.widget.rdp.footer.compose.factory.b J() {
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.rdp.footer.compose.factory.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) this.s.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (dagger.b) this.c0.f27364a);
    }

    public final in.swiggy.android.widget.removefilter.v3.compose.factory.b K() {
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.removefilter.v3.compose.factory.b((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) this.D.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
    }

    public final in.swiggy.android.widget.restaurant.address.compose.factory.c L() {
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.restaurant.address.compose.factory.c((in.swiggy.android.mvvm.services.k) w1Var.r.get(), Optional.empty(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
    }

    public final in.swiggy.android.widget.restaurant.license.compose.factory.e M() {
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.restaurant.license.compose.factory.e((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.menucommons.datamodel.h1) this.f40415d.F.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
    }

    public final Set N() {
        return ImmutableSet.p((t7) this.b0.get());
    }

    public final ImmutableSet O() {
        dagger.internal.e eVar = this.s;
        in.swiggy.android.widget.compose.kit.b2 b2Var = (in.swiggy.android.widget.compose.kit.b2) eVar.get();
        dagger.internal.e eVar2 = this.o;
        String str = (String) eVar2.get();
        w1 w1Var = this.f40414c;
        return ImmutableSet.u(new in.swiggy.android.widget.image.compose.factory.a(b2Var, str, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (in.swiggy.android.mxn_common.helpers.d) w1Var.W7.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get()), new in.swiggy.android.widget.lottie.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) eVar.get(), (String) eVar2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (in.swiggy.android.tejas.feature.home.grid.service.a) this.u.get(), (IFeatureFlags) w1Var.f40463h.get()), new in.swiggy.android.widget.grid.restaurant.collection.item.compose.factory.b((String) eVar2.get(), ((Boolean) this.v.get()).booleanValue(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (io.reactivex.internal.disposables.a) this.w.get(), c(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), Optional.empty()), new in.swiggy.android.widget.stores.compose.factory.b((in.swiggy.android.widget.compose.kit.b2) eVar.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), c()), new in.swiggy.android.widget.grid.open.item.v4.compose.factory.m((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) eVar2.get()), new in.swiggy.android.widget.stores.compose.factory.b((in.swiggy.android.widget.compose.kit.b2) eVar.get(), (String) eVar2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get()), new in.swiggy.android.widget.stores.compose.factory.b((in.swiggy.android.widget.compose.kit.b2) eVar.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) eVar2.get()), new in.swiggy.android.widget.reminder.nudge.v2.compose.factory.a((String) eVar2.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get()), new in.swiggy.android.widget.dynamic.banner.compose.factory.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get()), new in.swiggy.android.widget.dynamic.widget.compose.factory.g(dagger.internal.b.a(this.x), dagger.internal.b.a(this.y), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.z.get(), dagger.internal.b.a(this.A), dagger.internal.b.a(this.B), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (String) eVar2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get()));
    }

    public final ImmutableSet P() {
        in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b bVar = new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(O(), 1);
        dagger.internal.e eVar = this.o;
        String str = (String) eVar.get();
        boolean zBooleanValue = ((Boolean) this.v.get()).booleanValue();
        w1 w1Var = this.f40414c;
        in.swiggy.android.widget.restaurant.commons.services.i iVar = (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get();
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        dagger.internal.e eVar2 = this.s;
        in.swiggy.android.widget.compose.kit.b2 b2Var = (in.swiggy.android.widget.compose.kit.b2) eVar2.get();
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        dagger.internal.e eVar3 = this.w;
        in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory.d dVar = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory.d(new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory.g(str, zBooleanValue, iVar, kVar, aVar, b2Var, aVar2, (io.reactivex.internal.disposables.a) eVar3.get(), c(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) eVar.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.widget.compose.kit.b2) eVar2.get(), (IFeatureFlags) w1Var.f40463h.get());
        in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b bVar2 = new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(O(), 0);
        in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        String str2 = (String) eVar.get();
        dagger.internal.e eVar4 = this.f40423l;
        return ImmutableSet.u(bVar, dVar, bVar2, new in.swiggy.android.widget.grid.dish.first.compose.factory.t(aVar3, str2, (ICartServiceProvider) eVar4.get(), (IFeatureFlags) w1Var.f40463h.get(), new in.swiggy.android.accounts.fragmentservices.impl.e((ICartServiceProvider) eVar4.get(), (in.swiggy.android.widget.compose.kit.b2) eVar2.get(), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(11), (io.reactivex.internal.disposables.a) eVar3.get()), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), new in.swiggy.android.dish.impl.a(), (in.swiggy.android.widget.compose.kit.b2) eVar2.get(), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(11), (in.swiggy.android.differentialapps.b) w1Var.s.get(), new in.swiggy.android.mxn.feature.floatingwidget.view.a(12), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), h(), Optional.empty()), new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(O(), 2), new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(O(), 5), new in.swiggy.android.widget.discovery.card.compose.factory.b((Context) w1Var.f40460e.f27364a, (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) eVar2.get(), (String) eVar.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), new in.swiggy.android.widget.meals.compose.factory.c(new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), dagger.internal.b.a(this.x), dagger.internal.b.a(this.y), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.z.get(), dagger.internal.b.a(this.A), dagger.internal.b.a(this.B), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) eVar2.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), new in.swiggy.android.dish.impl.a(), (ICartServiceProvider) eVar4.get(), (String) eVar.get()), new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(O(), 4), new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(O(), 3), new in.swiggy.android.widget.quick.item.compose.factory.i(H(), (String) eVar.get()), new in.swiggy.android.widget.loud.offer.compose.factory.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) eVar2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get()), new in.swiggy.android.widget.grid.compose.factory.b(O()));
    }

    public final ImmutableSet Q() {
        z9 z9Var = new z9(28);
        in.swiggy.android.widget.lottie.compose.factory.b bVar = new in.swiggy.android.widget.lottie.compose.factory.b(0);
        int i2 = 23;
        in.swiggy.android.widget.lottie.compose.factory.b bVar2 = new in.swiggy.android.widget.lottie.compose.factory.b(i2);
        o0 o0Var = this.f40416e;
        in.swiggy.android.widget.masthead.compose.factory.c cVar = new in.swiggy.android.widget.masthead.compose.factory.c(dagger.internal.b.a(o0Var));
        z9 z9Var2 = new z9(19);
        z9 z9Var3 = new z9(i2);
        z9 z9Var4 = new z9(3);
        z9 z9Var5 = new z9(20);
        z9 z9Var6 = new z9(21);
        z9 z9Var7 = new z9(24);
        in.swiggy.android.widget.staggered.grid.compose.factory.d dVar = new in.swiggy.android.widget.staggered.grid.compose.factory.d(5);
        z9 z9Var8 = new z9(15);
        in.swiggy.android.widget.staggered.grid.compose.factory.d dVar2 = new in.swiggy.android.widget.staggered.grid.compose.factory.d(2);
        in.swiggy.android.widget.lottie.compose.factory.b bVar3 = new in.swiggy.android.widget.lottie.compose.factory.b(13);
        in.swiggy.android.widget.lottie.compose.factory.b bVar4 = new in.swiggy.android.widget.lottie.compose.factory.b(16);
        z9 z9Var9 = new z9(11);
        w1 w1Var = this.f40414c;
        return ImmutableSet.u(z9Var, bVar, bVar2, cVar, z9Var2, z9Var3, z9Var4, z9Var5, z9Var6, z9Var7, dVar, z9Var8, dVar2, bVar3, bVar4, z9Var9, new in.swiggy.android.widget.discovery.facets.compose.factory.h((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), 0), new ba(dagger.internal.b.a(o0Var)), new z9(5), new in.swiggy.android.widget.rdg.compose.factory.f(dagger.internal.b.a(o0Var)), new z9(4), new in.swiggy.android.widget.background.layout.compose.factory.i(dagger.internal.b.a(o0Var), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get()), new in.swiggy.android.widget.staggered.grid.compose.factory.d(1), new in.swiggy.android.widget.lottie.compose.factory.b(12), new z9(8), new in.swiggy.android.widget.lottie.compose.factory.b(18), new in.swiggy.android.widget.lottie.compose.factory.b(19), new in.swiggy.android.widget.staggered.grid.compose.factory.d(3), new z9(13), new z9(16), new in.swiggy.android.widget.lottie.compose.factory.b(25), new z9(9), new in.swiggy.android.widget.staggered.grid.compose.factory.d(0), new in.swiggy.android.widget.lottie.compose.factory.b(15), new in.swiggy.android.widget.lottie.compose.factory.b(14), new z9(12), new z9(10), new in.swiggy.android.widget.lottie.compose.factory.b(20), new in.swiggy.android.widget.discovery.facets.compose.factory.h((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), 1), new in.swiggy.android.widget.lottie.compose.factory.b(5), new in.swiggy.android.widget.lottie.compose.factory.b(8), new in.swiggy.android.widget.lottie.compose.factory.b(2), new in.swiggy.android.widget.lottie.compose.factory.b(7), new in.swiggy.android.widget.lottie.compose.factory.b(9), new in.swiggy.android.widget.lottie.compose.factory.b(10), new in.swiggy.android.widget.lottie.compose.factory.b(21), new in.swiggy.android.widget.lottie.compose.factory.b(26), new in.swiggy.android.widget.lottie.compose.factory.b(3), new in.swiggy.android.widget.lottie.compose.factory.b(17), new z9(14), new in.swiggy.android.widget.lottie.compose.factory.b(1), new in.swiggy.android.widget.lottie.compose.factory.b(6), new in.swiggy.android.widget.lottie.compose.factory.b(4), new in.swiggy.android.widget.grid.compose.factory.d(dagger.internal.b.a(o0Var)));
    }

    public final in.swiggy.android.widget.stacked.widget.compose.factory.e R() {
        in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) this.t.get();
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.stacked.widget.compose.factory.e(eVar, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) this.o.get(), P(), (in.swiggy.android.widget.compose.kit.b2) this.s.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.instamart.repository.e) this.Y.get(), (in.swiggy.android.instamart.repository.b) this.Z.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(this.a0));
    }

    public final in.swiggy.android.widget.staggered.grid.compose.factory.c S() {
        return new in.swiggy.android.widget.staggered.grid.compose.factory.c((in.swiggy.android.analytics.interfaces.a) this.f40414c.N.get(), (in.swiggy.android.widget.compose.kit.b2) this.s.get());
    }

    public final in.swiggy.android.widget.text.info.widget.compose.factory.b T() {
        return new in.swiggy.android.widget.text.info.widget.compose.factory.b((in.swiggy.android.widget.compose.kit.b2) this.s.get(), (in.swiggy.android.listingkit.interfaces.e) this.q.get(), (in.swiggy.android.analytics.interfaces.a) this.f40414c.N.get());
    }

    public final in.swiggy.android.widget.animated.carousel.compose.factory.f a() {
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.animated.carousel.compose.factory.f(new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), (Context) w1Var.f40460e.f27364a, (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.cartkit.interfaces.a) this.T.get(), (ICartServiceProvider) this.f40423l.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) this.s.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (io.reactivex.internal.disposables.a) this.w.get(), (String) this.o.get(), (ImmutableSet) N(), dagger.internal.b.a(this.x), dagger.internal.b.a(this.y), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.z.get(), dagger.internal.b.a(this.A), dagger.internal.b.a(this.B), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), new in.swiggy.android.dish.impl.a());
    }

    public final in.swiggy.android.widget.background.layout.compose.factory.g b() {
        dagger.a aVarA = dagger.internal.b.a(this.r);
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.background.layout.compose.factory.g(aVarA, new in.swiggy.android.imshoppinglist.databinding.f((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get()), new in.swiggy.android.widget.background.layout.compose.factory.c((Context) w1Var.f40460e.f27364a), (in.swiggy.android.tejas.feature.home.grid.service.a) this.u.get(), (in.swiggy.android.widget.compose.kit.b2) this.s.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (String) this.o.get(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final in.swiggy.android.apputils.configurablerating.b c() {
        return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) this.f40414c.f40463h.get());
    }

    public final in.swiggy.android.widget.deal.and.offer.compose.factory.c d() {
        in.swiggy.android.widget.compose.kit.b2 b2Var = (in.swiggy.android.widget.compose.kit.b2) this.s.get();
        in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) this.q.get();
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.deal.and.offer.compose.factory.c(b2Var, eVar, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.mndutils.interfaces.p) this.C.get());
    }

    public final in.swiggy.android.widget.deal.note.compose.factory.b e() {
        return new in.swiggy.android.widget.deal.note.compose.factory.b((in.swiggy.android.analytics.interfaces.a) this.f40414c.N.get(), (in.swiggy.android.listingkit.interfaces.e) this.q.get());
    }

    public final in.swiggy.android.widget.didyoumean.v3.compose.factory.c f() {
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.didyoumean.v3.compose.factory.c((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.interfaces.k) this.D.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
    }

    public final in.swiggy.android.widget.dish.compose.factory.m g() {
        w1 w1Var = this.f40414c;
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        dagger.internal.e eVar = this.o;
        String str = (String) eVar.get();
        r6 r6Var = (r6) this.d0.get();
        io.reactivex.internal.disposables.a aVar2 = (io.reactivex.internal.disposables.a) this.w.get();
        dagger.a aVarA = dagger.internal.b.a(this.r);
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        dagger.internal.e eVar2 = this.s;
        return new in.swiggy.android.widget.dish.compose.factory.m(aVar, str, r6Var, aVar2, aVarA, cVar, new in.swiggy.android.widget.menu.category.footer.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) eVar2.get(), aVar3, (String) eVar.get()), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.menucommons.datamodel.h1) this.f40415d.F.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (ICartServiceProvider) this.f40423l.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), h(), Optional.of((in.swiggy.android.dish.impl.c) this.U.get()), (in.swiggy.android.widget.compose.kit.b2) eVar2.get());
    }

    public final in.swiggy.android.widget.dynamic.widget.compose.factory.c h() {
        dagger.a aVarA = dagger.internal.b.a(this.x);
        dagger.a aVarA2 = dagger.internal.b.a(this.y);
        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.z.get();
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.dynamic.widget.compose.factory.c(aVarA, aVarA2, aVar, (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) this.D.get(), (in.swiggy.android.widget.dynamic.widget.compose.factory.a) this.A.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
    }

    public final in.swiggy.android.widget.entity.masthead.compose.factory.c i() {
        return new in.swiggy.android.widget.entity.masthead.compose.factory.c((in.swiggy.android.widget.compose.kit.b2) this.s.get(), (in.swiggy.android.analytics.interfaces.a) this.f40414c.N.get(), c());
    }

    public final in.swiggy.android.widget.grid.compose.factory.c j() {
        ImmutableSet immutableSetP = P();
        in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) this.t.get();
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.grid.compose.factory.c(immutableSetP, eVar, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) this.o.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), (in.swiggy.android.widget.compose.kit.b2) this.s.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final in.swiggy.android.compose.screen.host.q8 k() {
        dagger.internal.e eVar = this.f40423l;
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) eVar.get();
        w1 w1Var = this.f40414c;
        in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        in.swiggy.android.repositories.interfaces.b bVar = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        dagger.internal.e eVar2 = this.k0;
        return new in.swiggy.android.compose.screen.host.q8(this.f40413a, iCartServiceProvider, aVar, bVar, aVar2, (l8) eVar2.get(), new in.swiggy.android.compose.screen.host.z7((ICartServiceProvider) eVar.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (c9) this.m0.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.dish.impl.c) this.U.get(), (l8) eVar2.get(), (n8) this.n0.get()));
    }

    public final in.swiggy.android.compose.screen.host.t9 l() {
        return new in.swiggy.android.compose.screen.host.t9(this.f40413a, (ICartServiceProvider) this.f40423l.get(), (in.swiggy.android.repositories.interfaces.a) this.f40414c.o.get(), (z8) this.f40424m.get());
    }

    public final in.swiggy.android.widget.menu.combo.item.compose.factory.f m() {
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.menu.combo.item.compose.factory.f((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (ICartServiceProvider) this.f40423l.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) this.w.get(), (ImmutableSet) N());
    }

    public final in.swiggy.android.widget.menu.combo.item.compose.factory.g n() {
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.menu.combo.item.compose.factory.g((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (ICartServiceProvider) this.f40423l.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.menucommons.datamodel.h1) this.f40415d.F.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) this.w.get(), (ImmutableSet) N());
    }

    public final in.swiggy.android.tejas.feature.menu.fixture.f o() {
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.tejas.feature.menu.fixture.f((Retrofit) w1Var.Z2.get(), new in.swiggy.android.tejas.feature.menu.fixture.d((Context) w1Var.f40460e.f27364a), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
    }

    public final in.swiggy.android.widget.menu.cross.sell.compose.factory.b p() {
        return new in.swiggy.android.widget.menu.cross.sell.compose.factory.b((in.swiggy.android.widget.menu.cross.sell.compose.factory.d) this.f0.get());
    }

    public final androidx.browser.customtabs.d q() {
        w1 w1Var = this.f40414c;
        return new androidx.browser.customtabs.d(this.f40413a, new in.swiggy.android.apputils.usecase.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final tb r() {
        return new tb(this.f40413a, (ICartServiceProvider) this.f40423l.get(), (in.swiggy.android.feature.landing.a) this.o0.get(), (in.swiggy.android.analytics.interfaces.a) this.f40414c.N.get());
    }

    public final in.swiggy.android.widget.menu.filter.badge.compose.factory.c s() {
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.menu.filter.badge.compose.factory.c((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) this.s.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.menucommons.datamodel.h1) this.f40415d.F.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final in.swiggy.android.widget.menu.freebie.compose.factory.b t() {
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.menu.freebie.compose.factory.b((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (ICartServiceProvider) this.f40423l.get(), (in.swiggy.android.menucommons.datamodel.h1) this.f40415d.F.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
    }

    public final oc u() {
        w1 w1Var = this.f40414c;
        in.swiggy.grouporder.m mVar = (in.swiggy.grouporder.m) w1Var.w3.get();
        in.swiggy.grouporder.a aVar = (in.swiggy.grouporder.a) w1Var.V1.get();
        in.swiggy.grouporder.data.usecase.b bVar = (in.swiggy.grouporder.data.usecase.b) this.p0.get();
        in.swiggy.grouporder.data.usecase.a aVar2 = new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var.v3.get(), 5);
        in.swiggy.grouporder.data.usecase.a aVar3 = new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var.v3.get(), 4);
        dagger.internal.e eVar = this.f40423l;
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) eVar.get();
        ICartServiceProvider iCartServiceProvider2 = (ICartServiceProvider) eVar.get();
        iCartServiceProvider2.getClass();
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar4 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
        aVar4.f73254a = iCartServiceProvider2;
        return new oc(this.f40413a, mVar, aVar, bVar, aVar2, aVar3, iCartServiceProvider, aVar4, (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.grouporder.analytics.a) this.q0.get(), (u8) this.r0.get());
    }

    public final in.swiggy.android.widget.menu.header.compose.factory.h v() {
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.widget.menu.header.compose.factory.h((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) this.s.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.grouporder.m) w1Var.w3.get(), (in.swiggy.grouporder.a) w1Var.V1.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) this.w.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.menucommons.datamodel.h1) this.f40415d.F.get(), h(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get());
    }

    public final in.swiggy.android.widget.menu.horizontal.carousel.compose.factory.a w() {
        return new in.swiggy.android.widget.menu.horizontal.carousel.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) this.s.get(), (in.swiggy.android.analytics.interfaces.a) this.f40414c.N.get(), (String) this.o.get());
    }

    public final in.swiggy.android.tejas.feature.menu.d x() {
        return new in.swiggy.android.tejas.feature.menu.d((IMenuItemCollection) this.f40419h.get(), (in.swiggy.android.commons.utils.a) this.f40414c.f40467l.get());
    }

    public final pd y() {
        return new pd(this.f40413a, (y8) this.n.get());
    }

    public final in.swiggy.android.tejas.feature.menu.f z() {
        j1 j1Var = this.f40415d;
        in.swiggy.android.tejas.commons.transformers.c cVar = (in.swiggy.android.tejas.commons.transformers.c) j1Var.C.get();
        in.swiggy.android.tejas.commons.transformers.c cVar2 = (in.swiggy.android.tejas.commons.transformers.c) this.f40417f.get();
        IMenuListingAPI iMenuListingAPI = (IMenuListingAPI) this.f40418g.get();
        IMeuItemCollectionResultAPI iMeuItemCollectionResultAPI = (IMeuItemCollectionResultAPI) this.f40420i.get();
        w1 w1Var = this.f40414c;
        return new in.swiggy.android.tejas.feature.menu.f(cVar, cVar2, iMenuListingAPI, iMeuItemCollectionResultAPI, in.swiggy.android.tejas.dinersone.feature.dineout.a.t((Retrofit) w1Var.G3.get()), (in.swiggy.android.tejas.api.c) j1Var.D.get(), (in.swiggy.android.tejas.commons.transformers.c) j1Var.E.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
    }
}
