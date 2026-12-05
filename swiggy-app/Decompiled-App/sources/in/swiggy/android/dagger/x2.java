package in.swiggy.android.dagger;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.common.collect.ImmutableSet;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.ud;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.feature.search.api.dishadd.ISearchMoreOptionsJsonApi;
import in.swiggy.android.tejas.feature.search.api.dishadd.ISearchMoreOptionsProtoApi;
import in.swiggy.android.tejas.feature.search.api.results.IAipSearchAPI;
import in.swiggy.android.tejas.feature.search.api.results.ISearchResultsJsonApi;
import in.swiggy.android.tejas.feature.search.api.results.ISearchResultsProtobufAPI;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchInlineAdsJsonApi;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchInlineAdsProtobufApi;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchSuggestionsApi;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchSuggestionsJsonApi;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchSuggestionsProtobufAPI;
import java.util.Optional;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class x2 {
    public final dagger.internal.e A;
    public final dagger.internal.e A0;
    public final dagger.internal.e B;
    public final dagger.internal.e B0;
    public final dagger.internal.e C;
    public final dagger.internal.e C0;
    public final dagger.internal.e D;
    public final o0 D0;
    public final dagger.internal.e E;
    public final dagger.internal.e E0;
    public final dagger.internal.e F;
    public final dagger.internal.e F0;
    public final dagger.internal.e G;
    public final o0 G0;
    public final dagger.internal.e H;
    public final o0 H0;
    public final dagger.internal.e I;
    public final dagger.internal.e I0;
    public final dagger.internal.e J;
    public final o0 J0;
    public final dagger.internal.e K;
    public final dagger.internal.e K0;
    public final dagger.internal.e L;
    public final dagger.internal.e L0;
    public final dagger.internal.e M;
    public final o0 M0;
    public final dagger.internal.e N;
    public final dagger.internal.e N0;
    public final dagger.internal.e O;
    public final dagger.internal.e O0;
    public final dagger.internal.e P;
    public final dagger.internal.e P0;
    public final dagger.internal.e Q;
    public final dagger.internal.c Q0;
    public final dagger.internal.e R;
    public final dagger.internal.e R0;
    public final dagger.internal.e S;
    public final dagger.internal.a T;
    public final dagger.internal.e U;
    public final dagger.internal.e V;
    public final o0 W;
    public final dagger.internal.e X;
    public final o0 Y;
    public final o0 Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchRoute f40540a;
    public final o0 a0;
    public final ComposeHostRoute b;
    public final o0 b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w1 f40541c;
    public final o0 c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j1 f40542d;
    public final dagger.internal.e d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40543e;
    public final o0 e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40544f;
    public final o0 f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.a f40545g;
    public final o0 g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40546h;
    public final o0 h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40547i;
    public final dagger.internal.e i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40548j;
    public final dagger.internal.e j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40549k;
    public final dagger.internal.e k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40550l;
    public final dagger.internal.e l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f40551m;
    public final dagger.internal.e m0;
    public final dagger.internal.e n;
    public final o0 n0;
    public final dagger.internal.e o;
    public final o0 o0;
    public final dagger.internal.e p;
    public final o0 p0;
    public final dagger.internal.e q;
    public final dagger.internal.c q0;
    public final dagger.internal.e r;
    public final dagger.internal.e r0;
    public final dagger.internal.e s;
    public final dagger.internal.e s0;
    public final dagger.internal.e t;
    public final dagger.internal.e t0;
    public final dagger.internal.e u;
    public final o0 u0;
    public final dagger.internal.e v;
    public final o0 v0;
    public final dagger.internal.e w;
    public final dagger.internal.e w0;
    public final dagger.internal.e x;
    public final dagger.internal.e x0;
    public final dagger.internal.e y;
    public final dagger.internal.e y0;
    public final dagger.internal.e z;
    public final o0 z0;

    public x2(w1 w1Var, j1 j1Var, SearchRoute searchRoute, ComposeHostRoute composeHostRoute) {
        this.f40541c = w1Var;
        this.f40542d = j1Var;
        this.f40540a = searchRoute;
        this.b = composeHostRoute;
        this.f40543e = m0.o(w1Var, j1Var, this, 1);
        this.f40544f = m0.o(w1Var, j1Var, this, 2);
        dagger.internal.a aVar = new dagger.internal.a();
        this.f40545g = aVar;
        int i2 = 23;
        dagger.internal.a.a(aVar, new o0(w1Var, j1Var, this, 0, i2));
        this.f40546h = dagger.internal.b.b(new o0(w1Var, j1Var, this, 4, i2));
        this.f40547i = m0.o(w1Var, j1Var, this, 8);
        this.f40548j = m0.o(w1Var, j1Var, this, 7);
        this.f40549k = m0.o(w1Var, j1Var, this, 9);
        this.f40550l = m0.o(w1Var, j1Var, this, 6);
        this.f40551m = m0.o(w1Var, j1Var, this, 5);
        this.n = m0.o(w1Var, j1Var, this, 10);
        this.o = dagger.internal.b.b(new o0(w1Var, j1Var, this, 11, i2));
        this.p = dagger.internal.b.b(new o0(w1Var, j1Var, this, 12, i2));
        this.q = dagger.internal.b.b(new o0(w1Var, j1Var, this, 13, i2));
        this.r = m0.o(w1Var, j1Var, this, 15);
        this.s = m0.o(w1Var, j1Var, this, 16);
        this.t = dagger.internal.b.b(new o0(w1Var, j1Var, this, 14, i2));
        this.u = m0.o(w1Var, j1Var, this, 19);
        this.v = m0.o(w1Var, j1Var, this, 18);
        this.w = m0.o(w1Var, j1Var, this, 21);
        this.x = m0.o(w1Var, j1Var, this, 20);
        this.y = dagger.internal.b.b(new o0(w1Var, j1Var, this, 17, i2));
        this.z = dagger.internal.b.b(new o0(w1Var, j1Var, this, 22, i2));
        this.A = m0.o(w1Var, j1Var, this, 23);
        this.B = dagger.internal.b.b(new o0(w1Var, j1Var, this, 24, i2));
        this.C = m0.o(w1Var, j1Var, this, 26);
        this.D = m0.o(w1Var, j1Var, this, 27);
        this.E = dagger.internal.b.b(new o0(w1Var, j1Var, this, 25, i2));
        this.F = m0.o(w1Var, j1Var, this, 29);
        this.G = m0.o(w1Var, j1Var, this, 28);
        this.H = dagger.internal.b.b(new o0(w1Var, j1Var, this, 30, i2));
        this.I = m0.o(w1Var, j1Var, this, 32);
        this.J = dagger.internal.f.a(new o0(w1Var, j1Var, this, 34, i2));
        this.K = m0.o(w1Var, j1Var, this, 33);
        this.L = m0.o(w1Var, j1Var, this, 36);
        this.M = m0.o(w1Var, j1Var, this, 35);
        this.N = m0.o(w1Var, j1Var, this, 31);
        this.O = m0.o(w1Var, j1Var, this, 38);
        this.P = m0.o(w1Var, j1Var, this, 39);
        this.Q = m0.o(w1Var, j1Var, this, 41);
        this.R = m0.o(w1Var, j1Var, this, 40);
        this.S = m0.o(w1Var, j1Var, this, 43);
        this.T = new dagger.internal.a();
        this.U = m0.o(w1Var, j1Var, this, 45);
        this.V = m0.o(w1Var, j1Var, this, 44);
        this.W = new o0(w1Var, j1Var, this, 46, i2);
        this.X = m0.o(w1Var, j1Var, this, 47);
        this.Y = new o0(w1Var, j1Var, this, 48, i2);
        this.Z = new o0(w1Var, j1Var, this, 49, i2);
        this.a0 = new o0(w1Var, j1Var, this, 50, i2);
        this.b0 = new o0(w1Var, j1Var, this, 51, i2);
        this.c0 = new o0(w1Var, j1Var, this, 52, i2);
        this.d0 = m0.o(w1Var, j1Var, this, 54);
        this.e0 = new o0(w1Var, j1Var, this, 57, i2);
        this.f0 = new o0(w1Var, j1Var, this, 58, i2);
        this.g0 = new o0(w1Var, j1Var, this, 59, i2);
        this.h0 = new o0(w1Var, j1Var, this, 56, i2);
        this.i0 = m0.o(w1Var, j1Var, this, 55);
        this.j0 = m0.o(w1Var, j1Var, this, 53);
        this.k0 = m0.o(w1Var, j1Var, this, 60);
        this.l0 = dagger.internal.f.a(new o0(w1Var, j1Var, this, 62, i2));
        this.m0 = dagger.internal.f.a(new o0(w1Var, j1Var, this, 63, i2));
        this.n0 = new o0(w1Var, j1Var, this, 61, i2);
        this.o0 = new o0(w1Var, j1Var, this, 64, i2);
        this.p0 = new o0(w1Var, j1Var, this, 65, i2);
        this.q0 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, this.f40548j, w1Var.U7, 2));
        this.r0 = m0.o(w1Var, j1Var, this, 66);
        int i3 = 23;
        dagger.internal.a.a(this.T, new o0(w1Var, j1Var, this, 42, i3));
        this.s0 = dagger.internal.b.b(new o0(w1Var, j1Var, this, 37, i3));
        this.t0 = m0.o(w1Var, j1Var, this, 67);
        this.u0 = new o0(w1Var, j1Var, this, 70, i3);
        this.v0 = new o0(w1Var, j1Var, this, 69, i3);
        this.w0 = dagger.internal.b.b(new o0(w1Var, j1Var, this, 68, i3));
        this.x0 = dagger.internal.b.b(new o0(w1Var, j1Var, this, 71, i3));
        this.y0 = dagger.internal.b.b(new o0(w1Var, j1Var, this, 72, i3));
        this.z0 = new o0(w1Var, j1Var, this, 74, i3);
        this.A0 = dagger.internal.b.b(new o0(w1Var, j1Var, this, 73, i3));
        this.B0 = dagger.internal.b.b(new o0(w1Var, j1Var, this, 75, i3));
        this.C0 = dagger.internal.b.b(new o0(w1Var, j1Var, this, 76, i3));
        this.D0 = new o0(w1Var, j1Var, this, 78, i3);
        this.E0 = m0.o(w1Var, j1Var, this, 77);
        this.F0 = m0.o(w1Var, j1Var, this, 79);
        this.G0 = new o0(w1Var, j1Var, this, 80, i3);
        this.H0 = new o0(w1Var, j1Var, this, 3, i3);
        this.I0 = m0.o(w1Var, j1Var, this, 82);
        this.J0 = new o0(w1Var, j1Var, this, 81, i3);
        this.K0 = m0.o(w1Var, j1Var, this, 84);
        this.L0 = m0.o(w1Var, j1Var, this, 85);
        this.M0 = new o0(w1Var, j1Var, this, 83, i3);
        this.N0 = dagger.internal.b.b(new o0(w1Var, j1Var, this, 86, i3));
        this.O0 = dagger.internal.b.b(new o0(w1Var, j1Var, this, 87, i3));
        this.P0 = m0.o(w1Var, j1Var, this, 88);
        this.Q0 = dagger.internal.c.a(new in.swiggy.android.feature.dbbpopup.view.viewmodel.g(this.h0, w1Var.p5, w1Var.N, w1Var.r, 1));
        this.R0 = m0.o(w1Var, j1Var, this, 89);
    }

    public final in.swiggy.android.widget.presearchquery.compose.factory.k A() {
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.presearchquery.compose.factory.k((SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
    }

    public final in.swiggy.android.widget.primary.filters.compose.factory.d B() {
        String str = (String) this.S.get();
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.primary.filters.compose.factory.d(str, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.widget.compose.kit.b2) this.w.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), new in.swiggy.android.commonapp.search.compose.result.l0(0));
    }

    public final in.swiggy.android.widget.quick.item.compose.factory.d C() {
        return new in.swiggy.android.widget.quick.item.compose.factory.d(D(), (String) this.S.get());
    }

    public final ud D() {
        w1 w1Var = this.f40541c;
        return new ud((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (ICartServiceProvider) this.I.get(), (in.swiggy.android.cartkit.interfaces.a) this.j0.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (in.swiggy.android.discovery.reorder.p) w1Var.j9.get(), (io.reactivex.internal.disposables.a) this.X.get(), (in.swiggy.android.widget.compose.kit.b2) this.w.get(), dagger.internal.b.a(w1Var.N), (p9) this.k0.get());
    }

    public final in.swiggy.android.widget.rdg.compose.factory.e E() {
        in.swiggy.android.widget.compose.kit.b2 b2Var = (in.swiggy.android.widget.compose.kit.b2) this.w.get();
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.rdg.compose.factory.e(b2Var, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), dagger.internal.b.a(this.I), (io.reactivex.internal.disposables.a) this.X.get(), new in.swiggy.android.commonapp.search.compose.result.l0(0), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get());
    }

    public final in.swiggy.android.widget.rdp.footer.compose.factory.b F() {
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.rdp.footer.compose.factory.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) this.w.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (dagger.b) this.q0.f27364a);
    }

    public final in.swiggy.android.searchlandingkit.repository.a G() {
        return new in.swiggy.android.searchlandingkit.repository.a((in.swiggy.android.searchlandingkit.db.a) this.f40541c.Nb.get(), this.f40542d.a());
    }

    public final in.swiggy.android.widget.removefilter.v3.compose.factory.b H() {
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.removefilter.v3.compose.factory.b((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40548j.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
    }

    public final in.swiggy.android.widget.restaurant.address.compose.factory.c I() {
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.restaurant.address.compose.factory.c((in.swiggy.android.mvvm.services.k) w1Var.r.get(), Optional.empty(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
    }

    public final in.swiggy.android.widget.restaurant.card.compose.factory.m J() {
        in.swiggy.android.commonapp.search.compose.result.l0 l0Var = new in.swiggy.android.commonapp.search.compose.result.l0(0);
        Optional optionalEmpty = Optional.empty();
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.restaurant.card.compose.factory.m(l0Var, optionalEmpty, in.swiggy.android.widget.grid.rxcards.view.di.a.n((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), w(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (io.reactivex.processors.c) w1Var.X8.get()), (in.swiggy.android.widget.compose.kit.b2) this.w.get(), (String) this.S.get());
    }

    public final in.swiggy.android.widget.restaurant.collection.header.compose.factory.b K() {
        in.swiggy.android.mxn_common.helpers.b bVar = new in.swiggy.android.mxn_common.helpers.b(24);
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.restaurant.collection.header.compose.factory.b(bVar, new in.swiggy.android.widget.restaurant.collection.header.compose.factory.e((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.commonapp.search.compose.result.l0(0), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final in.swiggy.android.widget.menu.cross.sell.compose.factory.b L() {
        return new in.swiggy.android.widget.menu.cross.sell.compose.factory.b((in.swiggy.android.apputils.d0) this.f40541c.l3.get());
    }

    public final in.swiggy.android.widget.restaurant.license.compose.factory.e M() {
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.restaurant.license.compose.factory.e((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.menucommons.datamodel.h1) this.f40542d.F.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
    }

    public final in.swiggy.android.widget.rig.compose.factory.m N() {
        in.swiggy.android.mxn.feature.dineout.entityTile.ui.f fVar = new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(25);
        w1 w1Var = this.f40541c;
        com.google.android.gms.maps.l lVar = new com.google.android.gms.maps.l((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), e(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), w());
        com.moengage.richnotification.internal.builder.d dVarO = O();
        com.moengage.richnotification.internal.builder.d dVar = new com.moengage.richnotification.internal.builder.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), e(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), w(), O());
        in.swiggy.android.widget.rig.compose.factory.f0 f0Var = new in.swiggy.android.widget.rig.compose.factory.f0((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), e(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get());
        androidx.appcompat.widget.h3 h3Var = new androidx.appcompat.widget.h3((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
        dagger.internal.e eVar = this.I;
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) eVar.get();
        dagger.internal.e eVar2 = this.O;
        in.swiggy.android.widget.compact.item.compose.factory.m mVar = new in.swiggy.android.widget.compact.item.compose.factory.m(h3Var, new in.swiggy.android.mndutils.n(iCartServiceProvider, (in.swiggy.android.listingkit.interfaces.x) eVar2.get()), new in.swiggy.android.widget.compact.item.compose.factory.j((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()), new in.swiggy.android.dochatbot.databinding.b(new in.swiggy.android.mndutils.n((ICartServiceProvider) eVar.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get()), 21), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.mxn.feature.floatingwidget.view.a(11));
        int i2 = 17;
        in.swiggy.android.widget.compact.item.v2.compose.factory.m mVar2 = new in.swiggy.android.widget.compact.item.v2.compose.factory.m(new androidx.camera.camera2.internal.f2((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), new in.swiggy.android.imshoppinglist.databinding.f(h(), i2)), h(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()), new in.swiggy.android.dls.titleBar.delegate.f(h(), 22), new in.swiggy.android.imshoppinglist.databinding.f(h(), i2), new in.swiggy.android.web.intentChooser.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(12)), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.mxn_common.helpers.b(11));
        in.swiggy.android.widget.explore.full.menu.compose.factory.a aVar = new in.swiggy.android.widget.explore.full.menu.compose.factory.a(new in.swiggy.android.widget.explore.full.menu.compose.factory.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        in.swiggy.android.widget.explore.full.menu.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.explore.full.menu.v2.compose.factory.a(new in.swiggy.android.widget.explore.full.menu.v2.compose.factory.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        androidx.constraintlayout.core.motion.utils.f fVar2 = new androidx.constraintlayout.core.motion.utils.f((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), new in.swiggy.android.imshoppinglist.databinding.f(w(), 18));
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a((ICartServiceProvider) eVar.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get());
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar4 = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar5 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a((ICartServiceProvider) eVar.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get()), (in.swiggy.android.smart_filters.f) w1Var.g3.get());
        in.swiggy.android.analytics.interfaces.a aVar6 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.mxn_common.helpers.b bVar = new in.swiggy.android.mxn_common.helpers.b(12);
        IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
        dagger.internal.e eVar3 = this.P;
        return new in.swiggy.android.widget.rig.compose.factory.m(fVar, lVar, dVarO, dVar, f0Var, mVar, mVar2, aVar, aVar2, new in.swiggy.android.widget.horizontal.menu.item.compose.factory.d(fVar2, aVar3, aVar4, aVar5, aVar6, bVar, iFeatureFlags, Optional.of((in.swiggy.android.widget.horizontal.menu.item.compose.factory.f) eVar3.get()), Optional.empty()), new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.d(new androidx.constraintlayout.core.motion.utils.f((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), new in.swiggy.android.dochatbot.databinding.b(w(), 23)), new com.airbnb.lottie.network.f((ICartServiceProvider) eVar.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get()), new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()), new com.google.net.cronet.okhttptransport.b(new com.airbnb.lottie.network.f((ICartServiceProvider) eVar.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get()), (in.swiggy.android.smart_filters.f) w1Var.g3.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(13), (IFeatureFlags) w1Var.f40463h.get(), Optional.of((in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.g) eVar3.get()), Optional.empty()), new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.d(new in.swiggy.android.accounts.fragmentservices.impl.e((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get()), new in.swiggy.android.mndutils.m((ICartServiceProvider) eVar.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get()), new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(new in.swiggy.android.mndutils.m((ICartServiceProvider) eVar.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get()), 12), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.mxn.feature.floatingwidget.view.a(13)), new in.swiggy.android.searchresults.guidedsearch.d((ICartServiceProvider) eVar.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get(), (in.swiggy.android.widget.rig.compose.factory.f) eVar3.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (SharedPreferences) w1Var.f40459d.get(), w(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), "explore", ((Boolean) this.F.get()).booleanValue(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final com.moengage.richnotification.internal.builder.d O() {
        w1 w1Var = this.f40541c;
        return new com.moengage.richnotification.internal.builder.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), e(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), w(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get());
    }

    public final in.swiggy.android.commonapp.search.compose.result.actions.b P() {
        w1 w1Var = this.f40541c;
        in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) w1Var.E3.get();
        IMroCartService iMroCartService = (IMroCartService) w1Var.p0.get();
        in.swiggy.android.tejas.im.feature.g gVar = (in.swiggy.android.tejas.im.feature.g) this.G0.get();
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
        return new in.swiggy.android.commonapp.search.compose.result.actions.b(yVar, iMroCartService, gVar, aVar, bVar);
    }

    public final x9 Q() {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f40541c.f40459d.get();
        sharedPreferences.getClass();
        return new x9(sharedPreferences, 0);
    }

    public final in.swiggy.android.compose.search.screen.d R() {
        w1 w1Var = this.f40541c;
        Context context = (Context) w1Var.f40460e.f27364a;
        IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
        context.getClass();
        iFeatureFlags.getClass();
        boolean z = false;
        boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("xp_search_sticky_filter"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        boolean z2 = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_search_collapsing_toolbar"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && Intrinsics.e(iFeatureFlags.getValue("search_hiding_scroll"), "all_hide");
        boolean zO2 = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_search_collapsing_toolbar"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        boolean zE = Intrinsics.e(iFeatureFlags.getValue("search_hiding_scroll"), "default");
        if (zO2 && !zE) {
            z = true;
        }
        return new in.swiggy.android.compose.search.screen.d(zO, z2, z, androidx.compose.ui.graphics.i0.b(context.getColor(in.swiggy.android.dish.d.shadow_ambient_1)), androidx.compose.ui.graphics.i0.b(context.getColor(in.swiggy.android.dish.d.shadow_spot_1)), androidx.compose.ui.graphics.i0.b(context.getColor(in.swiggy.android.dls.g.slateAlpha15)));
    }

    public final in.swiggy.android.tejas.feature.search.c S() {
        w1 w1Var = this.f40541c;
        Retrofit retrofit = (Retrofit) w1Var.k2.get();
        in.swiggy.android.tejas.feature.search.api.c cVar = in.swiggy.android.tejas.feature.search.api.c.INSTANCE;
        ISearchSuggestionsApi iSearchSuggestionsApi = (ISearchSuggestionsApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, ISearchSuggestionsApi.class);
        in.swiggy.android.tejas.feature.search.api.e eVarV = V();
        in.swiggy.android.tejas.feature.search.api.e eVarV2 = V();
        in.swiggy.android.tejas.feature.search.api.e eVarV3 = V();
        in.swiggy.android.tejas.feature.search.api.e eVarV4 = V();
        in.swiggy.android.tejas.feature.search.api.b bVar = new in.swiggy.android.tejas.feature.search.api.b((in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (IAipSearchAPI) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), IAipSearchAPI.class));
        j1 j1Var = this.f40542d;
        return new in.swiggy.android.tejas.feature.search.c(iSearchSuggestionsApi, eVarV, eVarV2, eVarV3, eVarV4, bVar, (in.swiggy.android.tejas.commons.transformers.c) j1Var.C.get(), (in.swiggy.android.tejas.api.c) j1Var.D.get(), (in.swiggy.android.tejas.commons.transformers.c) j1Var.E.get(), new in.swiggy.android.tejas.e());
    }

    public final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a T() {
        return new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a((in.swiggy.android.commonapp.search.compose.result.t) this.O.get(), (ICartServiceProvider) this.I.get());
    }

    public final in.swiggy.android.commonapp.search.compose.result.i0 U() {
        w9 w9Var = (w9) this.A.get();
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.commonapp.search.compose.result.i0(w9Var, (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.commonapp.search.compose.result.veg.b) this.G.get(), (in.swiggy.android.searchcommons.emoji.a) this.s.get(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final in.swiggy.android.tejas.feature.search.api.e V() {
        w1 w1Var = this.f40541c;
        Retrofit retrofit = (Retrofit) w1Var.Z2.get();
        in.swiggy.android.tejas.feature.search.api.c cVar = in.swiggy.android.tejas.feature.search.api.c.INSTANCE;
        return new in.swiggy.android.tejas.feature.search.api.e((ISearchResultsProtobufAPI) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, ISearchResultsProtobufAPI.class), (ISearchResultsJsonApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), ISearchResultsJsonApi.class), (ISearchMoreOptionsJsonApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), ISearchMoreOptionsJsonApi.class), (ISearchMoreOptionsProtoApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), ISearchMoreOptionsProtoApi.class), (ISearchSuggestionsJsonApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), ISearchSuggestionsJsonApi.class), (ISearchSuggestionsProtobufAPI) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), ISearchSuggestionsProtobufAPI.class), (ISearchInlineAdsJsonApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), ISearchInlineAdsJsonApi.class), (ISearchInlineAdsProtobufApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), ISearchInlineAdsProtobufApi.class), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
    }

    public final in.swiggy.android.widget.compact.item.compose.factory.j W() {
        IFeatureFlags iFeatureFlags = (IFeatureFlags) this.f40541c.f40463h.get();
        iFeatureFlags.getClass();
        SearchRoute searchRoute = this.f40540a;
        searchRoute.getClass();
        in.swiggy.android.searchutils.a aVar = SearchEntryPoint.Companion;
        String str = searchRoute.b;
        aVar.getClass();
        return new in.swiggy.android.widget.compact.item.compose.factory.j(iFeatureFlags, in.swiggy.android.searchutils.a.a(str));
    }

    public final t9 X() {
        w1 w1Var = this.f40541c;
        IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
        in.swiggy.android.repositories.interfaces.b bVar = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        iFeatureFlags.getClass();
        bVar.getClass();
        return new t9(iFeatureFlags, bVar, 1);
    }

    public final v9 Y() {
        IFeatureFlags iFeatureFlags = (IFeatureFlags) this.f40541c.f40463h.get();
        iFeatureFlags.getClass();
        return new v9(1, iFeatureFlags);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0103  */
    public final ImmutableSet Z() {
        Float fValueOf;
        Long lS0;
        dagger.internal.e eVar = this.w;
        in.swiggy.android.widget.compose.kit.b2 b2Var = (in.swiggy.android.widget.compose.kit.b2) eVar.get();
        w1 w1Var = this.f40541c;
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.cappingsdk.b bVar = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        in.swiggy.android.mxn_common.helpers.d dVar = (in.swiggy.android.mxn_common.helpers.d) w1Var.W7.get();
        IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
        dagger.internal.e eVar2 = this.O;
        in.swiggy.android.commonapp.search.compose.result.t tVar = (in.swiggy.android.commonapp.search.compose.result.t) eVar2.get();
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        b2Var.getClass();
        aVar.getClass();
        bVar.getClass();
        dVar.getClass();
        iFeatureFlags.getClass();
        tVar.getClass();
        cVar.getClass();
        in.swiggy.android.widget.image.compose.factory.a aVar2 = new in.swiggy.android.widget.image.compose.factory.a(b2Var, "explore", aVar, bVar, dVar, iFeatureFlags, tVar, cVar);
        in.swiggy.android.widget.compose.kit.b2 b2Var2 = (in.swiggy.android.widget.compose.kit.b2) eVar.get();
        in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.commonsui.utils.w wVarJ0 = w1Var.j0();
        IFeatureFlags iFeatureFlags2 = (IFeatureFlags) w1Var.f40463h.get();
        in.swiggy.android.mxn.utils.h hVar = new in.swiggy.android.mxn.utils.h(iFeatureFlags2, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        IFeatureFlags iFeatureFlags3 = (IFeatureFlags) w1Var.f40463h.get();
        in.swiggy.android.cappingsdk.b bVar2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        in.swiggy.android.commonapp.search.compose.result.t tVar2 = (in.swiggy.android.commonapp.search.compose.result.t) eVar2.get();
        in.swiggy.android.tejas.feature.home.grid.service.a aVar4 = (in.swiggy.android.tejas.feature.home.grid.service.a) this.W.get();
        b2Var2.getClass();
        aVar3.getClass();
        iFeatureFlags3.getClass();
        bVar2.getClass();
        tVar2.getClass();
        aVar4.getClass();
        boolean zA = wVarJ0.a();
        if (zA || !hVar.a()) {
            fValueOf = null;
        } else {
            String value = iFeatureFlags2.getValue("enable_lottie_viewport_optimisation_v3");
            if (value == null) {
                value = "true";
            }
            if (Boolean.parseBoolean(value)) {
                String value2 = iFeatureFlags3.getValue("minimum_viewport_visibility_for_lottie");
                fValueOf = Float.valueOf((((value2 == null || (lS0 = StringsKt.s0(10, value2)) == null) ? Long.parseLong("50") : lS0.longValue()) + 1) / 100.0f);
            } else {
                fValueOf = null;
            }
        }
        Float f2 = fValueOf;
        String value3 = iFeatureFlags3.getValue("grid_item_rive_use_swiggy_file_v2");
        boolean zO = com.facebook.appevents.j.O(value3 != null ? value3 : "true", true);
        io.reactivex.processors.a aVar5 = tVar2.b;
        aVar5.getClass();
        in.swiggy.android.widget.lottie.compose.factory.a aVar6 = new in.swiggy.android.widget.lottie.compose.factory.a(b2Var2, "explore", aVar3, zA, f2, bVar2, aVar4, zO, new io.reactivex.internal.operators.flowable.e0(aVar5, 1));
        dagger.internal.e eVar3 = this.S;
        return ImmutableSet.u(aVar2, aVar6, new in.swiggy.android.widget.grid.restaurant.collection.item.compose.factory.b((String) eVar3.get(), ((Boolean) this.F.get()).booleanValue(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (io.reactivex.internal.disposables.a) this.X.get(), e(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), Optional.empty()), new in.swiggy.android.widget.stores.compose.factory.b((in.swiggy.android.widget.compose.kit.b2) eVar.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), e()), new in.swiggy.android.widget.grid.open.item.v4.compose.factory.m((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) eVar3.get()), new in.swiggy.android.widget.stores.compose.factory.b((in.swiggy.android.widget.compose.kit.b2) eVar.get(), (String) eVar3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get()), new in.swiggy.android.widget.stores.compose.factory.b((in.swiggy.android.widget.compose.kit.b2) eVar.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) eVar3.get()), new in.swiggy.android.widget.reminder.nudge.v2.compose.factory.a((String) eVar3.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get()), new in.swiggy.android.widget.dynamic.banner.compose.factory.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get()), new in.swiggy.android.widget.dynamic.widget.compose.factory.g(dagger.internal.b.a(this.Y), dagger.internal.b.a(this.Z), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.a0.get(), dagger.internal.b.a(this.b0), dagger.internal.b.a(this.c0), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (String) eVar3.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get()));
    }

    public final in.swiggy.android.widget.animated.carousel.compose.factory.f a() {
        w1 w1Var = this.f40541c;
        in.swiggy.android.dynamicwidget.common.theme.d dVar = new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
        Context context = (Context) w1Var.f40460e.f27364a;
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        in.swiggy.android.cartkit.interfaces.a aVar = (in.swiggy.android.cartkit.interfaces.a) this.j0.get();
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) this.I.get();
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.widget.compose.kit.b2 b2Var = (in.swiggy.android.widget.compose.kit.b2) this.w.get();
        SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
        in.swiggy.android.repositories.interfaces.b bVar = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        in.swiggy.android.analytics.newrelic.b bVar2 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        io.reactivex.internal.disposables.a aVar3 = (io.reactivex.internal.disposables.a) this.X.get();
        ImmutableSet immutableSetO = ImmutableSet.o();
        dagger.a aVarA = dagger.internal.b.a(this.Y);
        dagger.a aVarA2 = dagger.internal.b.a(this.Z);
        in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar4 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.a0.get();
        dagger.a aVarA3 = dagger.internal.b.a(this.b0);
        dagger.a aVarA4 = dagger.internal.b.a(this.c0);
        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar5 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get();
        IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
        in.swiggy.android.cappingsdk.b bVar3 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        in.swiggy.android.dish.impl.a aVar6 = new in.swiggy.android.dish.impl.a();
        context.getClass();
        cVar.getClass();
        aVar.getClass();
        iCartServiceProvider.getClass();
        aVar2.getClass();
        b2Var.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        bVar2.getClass();
        aVar3.getClass();
        immutableSetO.getClass();
        aVarA.getClass();
        aVarA2.getClass();
        iVar.getClass();
        aVar4.getClass();
        aVarA3.getClass();
        aVarA4.getClass();
        aVar5.getClass();
        iFeatureFlags.getClass();
        bVar3.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        return new in.swiggy.android.widget.animated.carousel.compose.factory.f(dVar, applicationContext, cVar, aVar, iCartServiceProvider, aVar2, b2Var, sharedPreferences, bVar, bVar2, aVar3, "explore", immutableSetO, aVarA, aVarA2, iVar, aVar4, aVarA3, aVarA4, aVar5, iFeatureFlags, bVar3, aVar6);
    }

    public final ImmutableSet a0() {
        w1 w1Var = this.f40541c;
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        dagger.internal.e eVar = this.w;
        in.swiggy.android.widget.loud.offer.compose.factory.b bVar = new in.swiggy.android.widget.loud.offer.compose.factory.b(aVar, (in.swiggy.android.widget.compose.kit.b2) eVar.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get());
        in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b bVar2 = new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(Z(), 1);
        dagger.internal.e eVar2 = this.S;
        String str = (String) eVar2.get();
        boolean zBooleanValue = ((Boolean) this.F.get()).booleanValue();
        in.swiggy.android.widget.restaurant.commons.services.i iVar = (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get();
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        in.swiggy.android.widget.compose.kit.b2 b2Var = (in.swiggy.android.widget.compose.kit.b2) eVar.get();
        in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        dagger.internal.e eVar3 = this.X;
        in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory.d dVar = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory.d(new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory.g(str, zBooleanValue, iVar, kVar, aVar2, b2Var, aVar3, (io.reactivex.internal.disposables.a) eVar3.get(), e(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) eVar2.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get(), (IFeatureFlags) w1Var.f40463h.get());
        in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b bVar3 = new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(Z(), 0);
        in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        String str2 = (String) eVar2.get();
        dagger.internal.e eVar4 = this.I;
        return ImmutableSet.u(bVar, bVar2, dVar, bVar3, new in.swiggy.android.widget.grid.dish.first.compose.factory.t(aVar4, str2, (ICartServiceProvider) eVar4.get(), (IFeatureFlags) w1Var.f40463h.get(), new in.swiggy.android.accounts.fragmentservices.impl.e((ICartServiceProvider) eVar4.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get(), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(11), (io.reactivex.internal.disposables.a) eVar3.get()), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), new in.swiggy.android.dish.impl.a(), (in.swiggy.android.widget.compose.kit.b2) eVar.get(), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(11), (in.swiggy.android.differentialapps.b) w1Var.s.get(), new in.swiggy.android.mxn.feature.floatingwidget.view.a(12), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), l(), Optional.empty()), new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(Z(), 2), new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(Z(), 5), new in.swiggy.android.widget.discovery.card.compose.factory.b((Context) w1Var.f40460e.f27364a, (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get(), (String) eVar2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), new in.swiggy.android.widget.meals.compose.factory.c(new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), dagger.internal.b.a(this.Y), dagger.internal.b.a(this.Z), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.a0.get(), dagger.internal.b.a(this.b0), dagger.internal.b.a(this.c0), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), new in.swiggy.android.dish.impl.a(), (ICartServiceProvider) eVar4.get(), (String) eVar2.get()), new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(Z(), 4), new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(Z(), 3), new in.swiggy.android.widget.quick.item.compose.factory.i(D(), (String) eVar2.get()), new in.swiggy.android.widget.grid.compose.factory.b(Z()));
    }

    public final in.swiggy.android.widget.background.layout.compose.factory.g b() {
        dagger.a aVarA = dagger.internal.b.a(this.T);
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.background.layout.compose.factory.g(aVarA, new in.swiggy.android.imshoppinglist.databinding.f((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get()), new in.swiggy.android.widget.background.layout.compose.factory.c((Context) w1Var.f40460e.f27364a), (in.swiggy.android.tejas.feature.home.grid.service.a) this.W.get(), (in.swiggy.android.widget.compose.kit.b2) this.w.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (String) this.S.get(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final ImmutableSet b0() {
        in.swiggy.android.compose.search.result.filters.a aVar = (in.swiggy.android.compose.search.result.filters.a) this.f40543e.get();
        aVar.getClass();
        ba baVar = new ba(aVar);
        z9 z9Var = new z9(1);
        z9 z9Var2 = new z9(0);
        in.swiggy.android.widget.compose.kit.q0 q0Var = (in.swiggy.android.widget.compose.kit.q0) this.f40544f.get();
        dagger.internal.a aVar2 = this.f40545g;
        in.swiggy.android.widget.rig.compose.factory.v vVar = new in.swiggy.android.widget.rig.compose.factory.v(dagger.internal.b.a(aVar2));
        z9 z9Var3 = new z9(25);
        z9 z9Var4 = new z9(26);
        z9 z9Var5 = new z9(6);
        z9 z9Var6 = new z9(7);
        z9 z9Var7 = new z9(17);
        z9 z9Var8 = new z9(18);
        z9 z9Var9 = new z9(27);
        in.swiggy.android.widget.lottie.compose.factory.b bVar = new in.swiggy.android.widget.lottie.compose.factory.b(24);
        in.swiggy.android.widget.lottie.compose.factory.b bVar2 = new in.swiggy.android.widget.lottie.compose.factory.b(22);
        in.swiggy.android.widget.lottie.compose.factory.b bVar3 = new in.swiggy.android.widget.lottie.compose.factory.b(1);
        in.swiggy.android.widget.staggered.grid.compose.factory.d dVar = new in.swiggy.android.widget.staggered.grid.compose.factory.d(4);
        z9 z9Var10 = new z9(28);
        in.swiggy.android.widget.lottie.compose.factory.b bVar4 = new in.swiggy.android.widget.lottie.compose.factory.b(0);
        in.swiggy.android.widget.lottie.compose.factory.b bVar5 = new in.swiggy.android.widget.lottie.compose.factory.b(23);
        in.swiggy.android.widget.masthead.compose.factory.c cVar = new in.swiggy.android.widget.masthead.compose.factory.c(dagger.internal.b.a(aVar2));
        z9 z9Var11 = new z9(19);
        z9 z9Var12 = new z9(23);
        z9 z9Var13 = new z9(3);
        z9 z9Var14 = new z9(20);
        z9 z9Var15 = new z9(21);
        z9 z9Var16 = new z9(24);
        in.swiggy.android.widget.staggered.grid.compose.factory.d dVar2 = new in.swiggy.android.widget.staggered.grid.compose.factory.d(5);
        z9 z9Var17 = new z9(15);
        in.swiggy.android.widget.staggered.grid.compose.factory.d dVar3 = new in.swiggy.android.widget.staggered.grid.compose.factory.d(2);
        in.swiggy.android.widget.lottie.compose.factory.b bVar6 = new in.swiggy.android.widget.lottie.compose.factory.b(13);
        in.swiggy.android.widget.lottie.compose.factory.b bVar7 = new in.swiggy.android.widget.lottie.compose.factory.b(16);
        z9 z9Var18 = new z9(11);
        w1 w1Var = this.f40541c;
        return ImmutableSet.u(baVar, z9Var, z9Var2, q0Var, vVar, z9Var3, z9Var4, z9Var5, z9Var6, z9Var7, z9Var8, z9Var9, bVar, bVar2, bVar3, dVar, z9Var10, bVar4, bVar5, cVar, z9Var11, z9Var12, z9Var13, z9Var14, z9Var15, z9Var16, dVar2, z9Var17, dVar3, bVar6, bVar7, z9Var18, new in.swiggy.android.widget.discovery.facets.compose.factory.h((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), 0), new ba(dagger.internal.b.a(aVar2)), new z9(5), new in.swiggy.android.widget.rdg.compose.factory.f(dagger.internal.b.a(aVar2)), new z9(4), new in.swiggy.android.widget.background.layout.compose.factory.i(dagger.internal.b.a(aVar2), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get()), new in.swiggy.android.widget.staggered.grid.compose.factory.d(1), new in.swiggy.android.widget.lottie.compose.factory.b(12), new z9(8), new in.swiggy.android.widget.lottie.compose.factory.b(18), new in.swiggy.android.widget.lottie.compose.factory.b(19), new in.swiggy.android.widget.staggered.grid.compose.factory.d(3), new z9(13), new z9(16), new in.swiggy.android.widget.lottie.compose.factory.b(25), new z9(9), new in.swiggy.android.widget.staggered.grid.compose.factory.d(0), new in.swiggy.android.widget.lottie.compose.factory.b(15), new in.swiggy.android.widget.lottie.compose.factory.b(14), new z9(12), new z9(10), new in.swiggy.android.widget.lottie.compose.factory.b(20), new in.swiggy.android.widget.discovery.facets.compose.factory.h((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), 1), new in.swiggy.android.widget.lottie.compose.factory.b(5), new in.swiggy.android.widget.lottie.compose.factory.b(8), new in.swiggy.android.widget.lottie.compose.factory.b(2), new in.swiggy.android.widget.lottie.compose.factory.b(7), new in.swiggy.android.widget.lottie.compose.factory.b(9), new in.swiggy.android.widget.lottie.compose.factory.b(10), new in.swiggy.android.widget.lottie.compose.factory.b(21), new in.swiggy.android.widget.lottie.compose.factory.b(26), new in.swiggy.android.widget.lottie.compose.factory.b(3), new in.swiggy.android.widget.lottie.compose.factory.b(17), new z9(14), new in.swiggy.android.widget.grid.compose.factory.d(dagger.internal.b.a(aVar2)), new z9(29), new in.swiggy.android.widget.lottie.compose.factory.b(27), new in.swiggy.android.widget.searchlanding.loading.compose.factory.c(), new in.swiggy.android.widget.searchsuggestion.loading.compose.factory.c(), new in.swiggy.android.widget.lottie.compose.factory.b(29), new in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.factory.c(), new in.swiggy.android.widget.searchsuggestion.showall.v2.compose.factory.c(), new in.swiggy.android.widget.lottie.compose.factory.b(28));
    }

    public final in.swiggy.android.widget.paybill.generation.compose.factory.a c() {
        return new in.swiggy.android.widget.paybill.generation.compose.factory.a((in.swiggy.android.apputils.d0) this.f40541c.l3.get());
    }

    public final Set c0() {
        return ImmutableSet.p(new in.swiggy.android.commonapp.search.compose.result.f0(p()));
    }

    public final in.swiggy.android.widget.collection.masthead.compose.factory.c d() {
        return new in.swiggy.android.widget.collection.masthead.compose.factory.c((in.swiggy.android.commons.utils.contextservice.c) this.f40541c.t.get());
    }

    public final ImmutableSet d0() {
        w1 w1Var = this.f40541c;
        in.swiggy.android.widget.searchsuggestion.itemnew.compose.factory.b bVar = new in.swiggy.android.widget.searchsuggestion.itemnew.compose.factory.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), e());
        dagger.internal.e eVar = this.v;
        in.swiggy.android.commonapp.search.compose.suggestion.a0 a0Var = (in.swiggy.android.commonapp.search.compose.suggestion.a0) eVar.get();
        dagger.internal.e eVar2 = this.x;
        return ImmutableSet.u(new in.swiggy.android.commonapp.search.compose.suggestion.x(bVar, a0Var, (in.swiggy.android.commonapp.search.compose.suggestion.a) eVar2.get()), new in.swiggy.android.commonapp.search.compose.suggestion.j(p(), (in.swiggy.android.commonapp.search.compose.suggestion.a0) eVar.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get()), new in.swiggy.android.commonapp.search.compose.suggestion.c0(p(), (in.swiggy.android.commonapp.search.compose.suggestion.a0) eVar.get()), new in.swiggy.android.commonapp.search.compose.suggestion.x(new in.swiggy.android.widget.searchsuggestion.nudge.compose.factory.c((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get()), (in.swiggy.android.commonapp.search.compose.suggestion.a0) eVar.get(), (in.swiggy.android.commonapp.search.compose.suggestion.a) eVar2.get()), new in.swiggy.android.commonapp.search.compose.suggestion.c0(new in.swiggy.android.widget.searchsuggestion.showall.v2.compose.factory.b(), (in.swiggy.android.commonapp.search.compose.suggestion.a0) eVar.get(), (in.swiggy.android.commonapp.search.compose.suggestion.a) eVar2.get()), new in.swiggy.android.commonapp.search.compose.suggestion.c0(new in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.factory.b(), (in.swiggy.android.commonapp.search.compose.suggestion.a0) eVar.get(), (in.swiggy.android.commonapp.search.compose.suggestion.a) eVar2.get()), new in.swiggy.android.commonapp.search.compose.suggestion.s[0]);
    }

    public final in.swiggy.android.apputils.configurablerating.b e() {
        return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) this.f40541c.f40463h.get());
    }

    public final in.swiggy.android.smart_filters.repository.a e0() {
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.smart_filters.repository.a((in.swiggy.android.smart_filters.api.a) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), in.swiggy.android.smart_filters.api.a.class), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.tejas.commons.transformers.c) this.J.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
    }

    public final in.swiggy.android.widget.deal.and.offer.compose.factory.c f() {
        in.swiggy.android.widget.compose.kit.b2 b2Var = (in.swiggy.android.widget.compose.kit.b2) this.w.get();
        in.swiggy.android.commonapp.search.compose.result.l0 l0Var = new in.swiggy.android.commonapp.search.compose.result.l0(0);
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.deal.and.offer.compose.factory.c(b2Var, l0Var, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.mndutils.interfaces.p) this.f40547i.get());
    }

    public final in.swiggy.android.widget.stacked.widget.compose.factory.e f0() {
        in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) this.V.get();
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.stacked.widget.compose.factory.e(eVar, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) this.S.get(), a0(), (in.swiggy.android.widget.compose.kit.b2) this.w.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.instamart.repository.e) this.n0.get(), (in.swiggy.android.instamart.repository.b) this.o0.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(this.p0));
    }

    public final in.swiggy.android.widget.deal.note.compose.factory.b g() {
        return new in.swiggy.android.widget.deal.note.compose.factory.b((in.swiggy.android.analytics.interfaces.a) this.f40541c.N.get(), new in.swiggy.android.commonapp.search.compose.result.l0(0));
    }

    public final in.swiggy.android.widget.staggered.grid.compose.factory.c g0() {
        return new in.swiggy.android.widget.staggered.grid.compose.factory.c((in.swiggy.android.analytics.interfaces.a) this.f40541c.N.get(), (in.swiggy.android.widget.compose.kit.b2) this.w.get());
    }

    public final in.swiggy.android.web.intentChooser.b h() {
        return new in.swiggy.android.web.intentChooser.b((ICartServiceProvider) this.I.get(), (in.swiggy.android.listingkit.interfaces.x) this.O.get());
    }

    public final in.swiggy.android.widget.supersavings.card.compose.factory.a h0() {
        return new in.swiggy.android.widget.supersavings.card.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) this.w.get(), new in.swiggy.android.commonapp.search.compose.result.l0(0), (in.swiggy.android.analytics.interfaces.a) this.f40541c.N.get());
    }

    public final in.swiggy.android.widget.didyoumean.v3.compose.factory.c i() {
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.didyoumean.v3.compose.factory.c((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40548j.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
    }

    public final in.swiggy.android.widget.text.info.widget.compose.factory.b i0() {
        return new in.swiggy.android.widget.text.info.widget.compose.factory.b((in.swiggy.android.widget.compose.kit.b2) this.w.get(), new in.swiggy.android.commonapp.search.compose.result.l0(0), (in.swiggy.android.analytics.interfaces.a) this.f40541c.N.get());
    }

    public final in.swiggy.android.widget.discovery.facets.compose.factory.g j() {
        String str = (String) this.S.get();
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.discovery.facets.compose.factory.g(str, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) this.w.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.commonapp.search.compose.result.l0(0), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final in.swiggy.android.widget.unserviceable.restaurant.compose.factory.b j0() {
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.unserviceable.restaurant.compose.factory.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.x) this.O.get(), (Application) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
    }

    public final in.swiggy.android.widget.dish.compose.factory.m k() {
        w1 w1Var = this.f40541c;
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        dagger.internal.e eVar = this.S;
        String str = (String) eVar.get();
        r6 r6Var = (r6) this.r0.get();
        io.reactivex.internal.disposables.a aVar2 = (io.reactivex.internal.disposables.a) this.X.get();
        dagger.a aVarA = dagger.internal.b.a(this.T);
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        dagger.internal.e eVar2 = this.w;
        return new in.swiggy.android.widget.dish.compose.factory.m(aVar, str, r6Var, aVar2, aVarA, cVar, new in.swiggy.android.widget.menu.category.footer.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) eVar2.get(), aVar3, (String) eVar.get()), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.menucommons.datamodel.h1) this.f40542d.F.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (ICartServiceProvider) this.I.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), l(), Optional.empty(), (in.swiggy.android.widget.compose.kit.b2) eVar2.get());
    }

    public final in.swiggy.android.widget.dynamic.widget.compose.factory.c l() {
        dagger.a aVarA = dagger.internal.b.a(this.Y);
        dagger.a aVarA2 = dagger.internal.b.a(this.Z);
        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.a0.get();
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.dynamic.widget.compose.factory.c(aVarA, aVarA2, aVar, (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40548j.get(), (in.swiggy.android.widget.dynamic.widget.compose.factory.a) this.b0.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
    }

    public final in.swiggy.android.widget.entity.masthead.compose.factory.c m() {
        return new in.swiggy.android.widget.entity.masthead.compose.factory.c((in.swiggy.android.widget.compose.kit.b2) this.w.get(), (in.swiggy.android.analytics.interfaces.a) this.f40541c.N.get(), e());
    }

    public final in.swiggy.android.widget.faq.compose.factory.a n() {
        String str = (String) this.S.get();
        return new in.swiggy.android.widget.faq.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) this.w.get(), (in.swiggy.android.analytics.interfaces.a) this.f40541c.N.get(), str);
    }

    public final in.swiggy.android.widget.grid.compose.factory.c o() {
        ImmutableSet immutableSetA0 = a0();
        in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) this.V.get();
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.grid.compose.factory.c(immutableSetA0, eVar, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) this.S.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), (in.swiggy.android.widget.compose.kit.b2) this.w.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final in.swiggy.android.widget.label.compose.factory.b p() {
        return new in.swiggy.android.widget.label.compose.factory.b((in.swiggy.android.analytics.interfaces.a) this.f40541c.N.get(), (in.swiggy.android.widget.compose.kit.b2) this.w.get());
    }

    public final in.swiggy.android.widget.menu.combo.item.compose.factory.f q() {
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.menu.combo.item.compose.factory.f((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (ICartServiceProvider) this.I.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) this.X.get(), ImmutableSet.o());
    }

    public final in.swiggy.android.widget.menu.combo.item.compose.factory.g r() {
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.menu.combo.item.compose.factory.g((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (ICartServiceProvider) this.I.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.menucommons.datamodel.h1) this.f40542d.F.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) this.X.get(), ImmutableSet.o());
    }

    public final in.swiggy.android.widget.menu.filter.badge.compose.factory.c s() {
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.menu.filter.badge.compose.factory.c((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) this.w.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.menucommons.datamodel.h1) this.f40542d.F.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final in.swiggy.android.widget.menu.freebie.compose.factory.b t() {
        w1 w1Var = this.f40541c;
        return new in.swiggy.android.widget.menu.freebie.compose.factory.b((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (ICartServiceProvider) this.I.get(), (in.swiggy.android.menucommons.datamodel.h1) this.f40542d.F.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
    }

    public final in.swiggy.android.widget.menu.horizontal.carousel.compose.factory.a u() {
        return new in.swiggy.android.widget.menu.horizontal.carousel.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) this.w.get(), (in.swiggy.android.analytics.interfaces.a) this.f40541c.N.get(), (String) this.S.get());
    }

    public final in.swiggy.android.widget.menu.reorder.compose.factory.d v() {
        w1 w1Var = this.f40541c;
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        dagger.internal.e eVar = this.S;
        return new in.swiggy.android.widget.menu.reorder.compose.factory.d(aVar, (String) eVar.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), new in.swiggy.android.widget.menu.vertical.item.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) this.w.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) eVar.get()), (r6) this.r0.get(), (ICartServiceProvider) this.I.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.menucommons.datamodel.h1) this.f40542d.F.get(), (io.reactivex.internal.disposables.a) this.X.get(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final in.swiggy.android.apputils.usecase.d w() {
        return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) this.f40541c.f40465j.get());
    }

    public final in.swiggy.android.widget.page.section.navigator.compose.factory.c x() {
        return new in.swiggy.android.widget.page.section.navigator.compose.factory.c((in.swiggy.android.analytics.interfaces.a) this.f40541c.N.get(), new in.swiggy.android.commonapp.search.compose.result.l0(0));
    }

    public final in.swiggy.android.widget.presearchquery.compose.factory.d y() {
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) this.f40541c.N.get();
        in.swiggy.android.commonapp.search.compose.result.t tVar = (in.swiggy.android.commonapp.search.compose.result.t) this.O.get();
        in.swiggy.android.widget.presearchquery.compose.factory.k kVarA = A();
        aVar.getClass();
        tVar.getClass();
        return new in.swiggy.android.widget.presearchquery.compose.factory.d(aVar, tVar, kVarA);
    }

    public final in.swiggy.android.web.intentChooser.b z() {
        return new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) this.f40541c.N.get(), A());
    }
}
