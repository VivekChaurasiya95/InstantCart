package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import com.google.common.collect.ImmutableSet;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.InstamartPrintComposeHostActivity;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivityTransparent;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public final class y3 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40613a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f40614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f40619h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f40620i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40621j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40622k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40623l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f40624m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;

    public y3(w1 w1Var, int i2) {
        this.f40613a = i2;
        int i3 = 11;
        int i4 = 10;
        int i5 = 9;
        int i6 = 8;
        int i7 = 7;
        int i8 = 6;
        int i9 = 5;
        int i10 = 4;
        int i11 = 3;
        int i12 = 2;
        int i13 = 1;
        int i14 = 0;
        this.b = w1Var;
        switch (i2) {
            case 2:
                int i15 = 15;
                this.f40619h = new v3(w1Var, this, i13, i15);
                this.f40620i = new v3(w1Var, this, i12, i15);
                this.f40621j = new v3(w1Var, this, i11, i15);
                this.f40622k = new v3(w1Var, this, i10, i15);
                this.f40623l = new v3(w1Var, this, i9, i15);
                this.f40624m = new v3(w1Var, this, i8, i15);
                this.n = new v3(w1Var, this, i7, i15);
                this.o = new v3(w1Var, this, i6, i15);
                this.p = new v3(w1Var, this, i14, i15);
                this.f40614c = dagger.internal.b.b(new v3(w1Var, this, i5, i15));
                dagger.internal.e eVarB = dagger.internal.b.b(new v3(w1Var, this, i4, i15));
                this.f40615d = eVarB;
                this.q = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.v, w1Var.J7, w1Var.o, w1Var.x5, w1Var.p3, w1Var.f40459d, eVarB, 8));
                this.f40616e = dagger.internal.b.b(new v3(w1Var, this, i3, i15));
                this.f40617f = dagger.internal.b.b(new v3(w1Var, this, 12, i15));
                this.f40618g = dagger.internal.b.b(new v3(w1Var, this, 13, i15));
                break;
            default:
                int i16 = 14;
                this.f40619h = new v3(w1Var, this, i13, i16);
                this.f40620i = new v3(w1Var, this, i12, i16);
                this.f40621j = new v3(w1Var, this, i11, i16);
                this.f40622k = new v3(w1Var, this, i10, i16);
                this.f40623l = new v3(w1Var, this, i9, i16);
                this.f40624m = new v3(w1Var, this, i8, i16);
                this.n = new v3(w1Var, this, i7, i16);
                this.o = new v3(w1Var, this, i6, i16);
                this.p = new v3(w1Var, this, i14, i16);
                this.f40614c = dagger.internal.b.b(new v3(w1Var, this, i5, i16));
                dagger.internal.e eVarB2 = dagger.internal.b.b(new v3(w1Var, this, i4, i16));
                this.f40615d = eVarB2;
                this.q = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.v, w1Var.J7, w1Var.o, w1Var.x5, w1Var.p3, w1Var.f40459d, eVarB2, 8));
                this.f40616e = dagger.internal.b.b(new v3(w1Var, this, i3, i16));
                this.f40617f = dagger.internal.b.b(new v3(w1Var, this, 12, i16));
                this.f40618g = dagger.internal.b.b(new v3(w1Var, this, 13, i16));
                break;
        }
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40613a;
        dagger.internal.e eVar = this.q;
        dagger.internal.e eVar2 = this.f40618g;
        dagger.internal.e eVar3 = this.f40617f;
        dagger.internal.e eVar4 = this.f40616e;
        w1 w1Var = this.b;
        dagger.internal.e eVar5 = this.f40615d;
        dagger.internal.e eVar6 = this.p;
        dagger.internal.e eVar7 = this.f40614c;
        switch (i2) {
            case 0:
                InstamartPrintComposeHostActivity instamartPrintComposeHostActivity = (InstamartPrintComposeHostActivity) obj;
                y3 y3Var = (y3) this.f40620i;
                in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(w1Var, y3Var, false, 16);
                in.swiggy.android.compose.screen.host.c2 c2Var = (in.swiggy.android.compose.screen.host.c2) eVar7.get();
                c2Var.getClass();
                in.swiggy.android.dagger.generated.b bVar = new in.swiggy.android.dagger.generated.b(c2Var, aVar, 6);
                in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = new in.swiggy.android.widget.compact.item.v2.compose.factory.j(16, w1Var, y3Var);
                in.swiggy.android.compose.screen.host.c2 c2Var2 = (in.swiggy.android.compose.screen.host.c2) eVar7.get();
                c2Var2.getClass();
                instamartPrintComposeHostActivity.n = ImmutableSet.q(bVar, new in.swiggy.android.dagger.generated.b(c2Var2, jVar, 7));
                instamartPrintComposeHostActivity.o = ImmutableSet.p(new in.swiggy.android.dagger.generated.a(1));
                instamartPrintComposeHostActivity.p = ImmutableSet.q(in.swiggy.android.commonapp.search.compose.routing.b.f31733a, in.swiggy.android.commonapp.menu.compose.routing.a.f31342a);
                instamartPrintComposeHostActivity.q = (in.swiggy.android.compose.screen.host.c2) eVar7.get();
                instamartPrintComposeHostActivity.r = (in.swiggy.android.compose.screen.host.a2) eVar4.get();
                instamartPrintComposeHostActivity.s = (in.swiggy.android.compose.screen.host.a2) eVar3.get();
                dagger.internal.b.a(w1Var.O2);
                instamartPrintComposeHostActivity.t = (in.swiggy.android.compose.navigation.b) eVar2.get();
                instamartPrintComposeHostActivity.u = (in.swiggy.android.compose.navigation.a) this.f40624m.get();
                instamartPrintComposeHostActivity.v = new in.swiggy.android.compose.navigation.i((in.swiggy.android.compose.navigation.d) eVar6.get());
                instamartPrintComposeHostActivity.w = (in.swiggy.android.compose.navigation.h) this.f40623l.get();
                instamartPrintComposeHostActivity.x = (in.swiggy.android.compose.navigation.d) eVar6.get();
                instamartPrintComposeHostActivity.y = (in.swiggy.android.compose.screen.host.w2) this.n.get();
                instamartPrintComposeHostActivity.z = dagger.internal.b.a(w1Var.o5);
                instamartPrintComposeHostActivity.C = dagger.internal.b.a(w1Var.t);
                break;
            case 1:
                LynxActivity lynxActivity = (LynxActivity) obj;
                lynxActivity.f27359i = (dagger.android.c) ((v3) eVar6).get();
                lynxActivity.f65916l = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                lynxActivity.f65917m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                lynxActivity.n = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                lynxActivity.o = (SharedPreferences) w1Var.f40459d.get();
                lynxActivity.p = (in.swiggy.android.payment.utility.inappupi.a) w1Var.a9.get();
                w1Var.z0();
                lynxActivity.q = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                lynxActivity.r = (ICartServiceProvider) eVar7.get();
                lynxActivity.s = (IFoodCartMetadataService) w1Var.a2.get();
                lynxActivity.t = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                lynxActivity.u = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                lynxActivity.v = (in.swiggy.android.swiggylynx.headers.b) w1Var.c0.get();
                lynxActivity.w = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                lynxActivity.x = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                lynxActivity.y = (in.swiggy.android.navigation.a) eVar5.get();
                lynxActivity.z = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                lynxActivity.A = (dagger.b) ((dagger.internal.c) eVar).f27364a;
                lynxActivity.B = (in.swiggy.android.repositories.saveablecontexts.g) w1Var.m3.get();
                lynxActivity.C = w1Var.K0();
                lynxActivity.D = (io.reactivex.processors.a) w1Var.F8.get();
                lynxActivity.E = (io.reactivex.processors.a) w1Var.N9.get();
                lynxActivity.F = (io.reactivex.processors.c) w1Var.B8.get();
                lynxActivity.G = (io.reactivex.processors.c) w1Var.W8.get();
                lynxActivity.H = (io.reactivex.processors.c) w1Var.X8.get();
                lynxActivity.I = (io.reactivex.processors.a) w1Var.Y8.get();
                lynxActivity.J = (in.swiggy.android.dash.postorder.a) eVar4.get();
                lynxActivity.K = (in.swiggy.android.dash.postorder.c) eVar3.get();
                lynxActivity.L = (in.swiggy.android.dash.postorder.b) eVar2.get();
                lynxActivity.M = new in.swiggy.android.accounts.fragmentservices.impl.e((in.swiggy.android.navigation.a) eVar5.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
                lynxActivity.N = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                lynxActivity.O = w1Var.k();
                lynxActivity.P = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                lynxActivity.Q = (in.swiggy.android.web.utility.a) w1Var.b9.get();
                lynxActivity.R = (in.swiggy.android.feature.ozone.a) w1Var.X.get();
                lynxActivity.S = (in.swiggy.android.commons.ozone.a) w1Var.M5.get();
                lynxActivity.T = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
                lynxActivity.U = w1Var.u0();
                lynxActivity.V = dagger.internal.b.a(w1Var.mb);
                lynxActivity.W = dagger.internal.b.a(w1Var.S);
                lynxActivity.X = dagger.internal.b.a(w1Var.R8);
                lynxActivity.Y = dagger.internal.b.a(w1Var.S8);
                lynxActivity.Z = dagger.internal.b.a(w1Var.T8);
                lynxActivity.c0 = w1Var.e0();
                w1Var.t0();
                lynxActivity.p0 = "1487664751476151";
                lynxActivity.A0 = dagger.internal.b.a(w1Var.Gb);
                lynxActivity.C1 = (OkHttpClient) w1Var.Q8.get();
                lynxActivity.T1 = (in.swiggy.android.swiggylynx.state.b) w1Var.wa.get();
                lynxActivity.U1 = (IFeatureFlags) w1Var.f40463h.get();
                lynxActivity.V1 = new in.swiggy.android.swiggylynx.plugin.addressSorting.c(w1.r0(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                lynxActivity.W1 = (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var.p3.get();
                lynxActivity.X1 = (in.swiggy.android.tejas.feature.irctc.a) w1Var.Z1.get();
                lynxActivity.Y1 = (in.swiggy.android.tejas.feature.overlay.a) w1Var.c9.get();
                lynxActivity.Z1 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                lynxActivity.a2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
                lynxActivity.b2 = (in.swiggy.android.utils.s) w1Var.d9.get();
                lynxActivity.c2 = (in.swiggy.android.lottieloader.k) w1Var.M2.get();
                lynxActivity.d2 = (in.swiggy.android.apputils.c0) w1Var.s3.get();
                lynxActivity.e2 = (in.swiggy.android.commons.remoteConfig.a) w1Var.f40464i.get();
                lynxActivity.f2 = new in.swiggy.android.searchresults.guidedsearch.d((in.swiggy.android.compass.defaulting.d) w1Var.x1.get(), (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
                lynxActivity.g2 = (in.swiggy.android.repositories.address.a) w1Var.n.get();
                lynxActivity.h2 = dagger.internal.b.a(w1Var.e9);
                lynxActivity.i2 = (in.swiggy.android.dataencryption.userdetails.g) w1Var.P.get();
                lynxActivity.j2 = (in.swiggy.android.feature.loyalty.a) w1Var.G.get();
                lynxActivity.k2 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
                lynxActivity.l2 = dagger.internal.b.a(w1Var.yb);
                lynxActivity.n2 = (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get();
                lynxActivity.o2 = dagger.internal.b.a(w1Var.X1);
                break;
            default:
                LynxActivityTransparent lynxActivityTransparent = (LynxActivityTransparent) obj;
                lynxActivityTransparent.f27359i = (dagger.android.c) ((v3) eVar6).get();
                lynxActivityTransparent.f65916l = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                lynxActivityTransparent.f65917m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                lynxActivityTransparent.n = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                lynxActivityTransparent.o = (SharedPreferences) w1Var.f40459d.get();
                lynxActivityTransparent.p = (in.swiggy.android.payment.utility.inappupi.a) w1Var.a9.get();
                w1Var.z0();
                lynxActivityTransparent.q = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                lynxActivityTransparent.r = (ICartServiceProvider) eVar7.get();
                lynxActivityTransparent.s = (IFoodCartMetadataService) w1Var.a2.get();
                lynxActivityTransparent.t = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                lynxActivityTransparent.u = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                lynxActivityTransparent.v = (in.swiggy.android.swiggylynx.headers.b) w1Var.c0.get();
                lynxActivityTransparent.w = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                lynxActivityTransparent.x = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                lynxActivityTransparent.y = (in.swiggy.android.navigation.a) eVar5.get();
                lynxActivityTransparent.z = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                lynxActivityTransparent.A = (dagger.b) ((dagger.internal.c) eVar).f27364a;
                lynxActivityTransparent.B = (in.swiggy.android.repositories.saveablecontexts.g) w1Var.m3.get();
                lynxActivityTransparent.C = w1Var.K0();
                lynxActivityTransparent.D = (io.reactivex.processors.a) w1Var.F8.get();
                lynxActivityTransparent.E = (io.reactivex.processors.a) w1Var.N9.get();
                lynxActivityTransparent.F = (io.reactivex.processors.c) w1Var.B8.get();
                lynxActivityTransparent.G = (io.reactivex.processors.c) w1Var.W8.get();
                lynxActivityTransparent.H = (io.reactivex.processors.c) w1Var.X8.get();
                lynxActivityTransparent.I = (io.reactivex.processors.a) w1Var.Y8.get();
                lynxActivityTransparent.J = (in.swiggy.android.dash.postorder.a) eVar4.get();
                lynxActivityTransparent.K = (in.swiggy.android.dash.postorder.c) eVar3.get();
                lynxActivityTransparent.L = (in.swiggy.android.dash.postorder.b) eVar2.get();
                lynxActivityTransparent.M = new in.swiggy.android.accounts.fragmentservices.impl.e((in.swiggy.android.navigation.a) eVar5.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
                lynxActivityTransparent.N = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                lynxActivityTransparent.O = w1Var.k();
                lynxActivityTransparent.P = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                lynxActivityTransparent.Q = (in.swiggy.android.web.utility.a) w1Var.b9.get();
                lynxActivityTransparent.R = (in.swiggy.android.feature.ozone.a) w1Var.X.get();
                lynxActivityTransparent.S = (in.swiggy.android.commons.ozone.a) w1Var.M5.get();
                lynxActivityTransparent.T = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
                lynxActivityTransparent.U = w1Var.u0();
                lynxActivityTransparent.V = dagger.internal.b.a(w1Var.mb);
                lynxActivityTransparent.W = dagger.internal.b.a(w1Var.S);
                lynxActivityTransparent.X = dagger.internal.b.a(w1Var.R8);
                lynxActivityTransparent.Y = dagger.internal.b.a(w1Var.S8);
                lynxActivityTransparent.Z = dagger.internal.b.a(w1Var.T8);
                lynxActivityTransparent.c0 = w1Var.e0();
                w1Var.t0();
                lynxActivityTransparent.p0 = "1487664751476151";
                lynxActivityTransparent.A0 = dagger.internal.b.a(w1Var.Gb);
                lynxActivityTransparent.C1 = (OkHttpClient) w1Var.Q8.get();
                lynxActivityTransparent.T1 = (in.swiggy.android.swiggylynx.state.b) w1Var.wa.get();
                lynxActivityTransparent.U1 = (IFeatureFlags) w1Var.f40463h.get();
                lynxActivityTransparent.V1 = new in.swiggy.android.swiggylynx.plugin.addressSorting.c(w1.r0(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                lynxActivityTransparent.W1 = (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var.p3.get();
                lynxActivityTransparent.X1 = (in.swiggy.android.tejas.feature.irctc.a) w1Var.Z1.get();
                lynxActivityTransparent.Y1 = (in.swiggy.android.tejas.feature.overlay.a) w1Var.c9.get();
                lynxActivityTransparent.Z1 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                lynxActivityTransparent.a2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
                lynxActivityTransparent.b2 = (in.swiggy.android.utils.s) w1Var.d9.get();
                lynxActivityTransparent.c2 = (in.swiggy.android.lottieloader.k) w1Var.M2.get();
                lynxActivityTransparent.d2 = (in.swiggy.android.apputils.c0) w1Var.s3.get();
                lynxActivityTransparent.e2 = (in.swiggy.android.commons.remoteConfig.a) w1Var.f40464i.get();
                lynxActivityTransparent.f2 = new in.swiggy.android.searchresults.guidedsearch.d((in.swiggy.android.compass.defaulting.d) w1Var.x1.get(), (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
                lynxActivityTransparent.g2 = (in.swiggy.android.repositories.address.a) w1Var.n.get();
                lynxActivityTransparent.h2 = dagger.internal.b.a(w1Var.e9);
                lynxActivityTransparent.i2 = (in.swiggy.android.dataencryption.userdetails.g) w1Var.P.get();
                lynxActivityTransparent.j2 = (in.swiggy.android.feature.loyalty.a) w1Var.G.get();
                lynxActivityTransparent.k2 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
                lynxActivityTransparent.l2 = dagger.internal.b.a(w1Var.yb);
                lynxActivityTransparent.n2 = (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get();
                lynxActivityTransparent.o2 = dagger.internal.b.a(w1Var.X1);
                break;
        }
    }

    public y3(w1 w1Var, InstamartPrintComposeHostActivity instamartPrintComposeHostActivity) {
        this.f40613a = 0;
        this.f40620i = this;
        this.b = w1Var;
        this.f40619h = instamartPrintComposeHostActivity;
        int i2 = 1;
        this.f40614c = dagger.internal.b.b(new v3(w1Var, this, 0, i2));
        this.f40615d = dagger.internal.b.b(new v3(w1Var, this, 2, i2));
        this.f40616e = dagger.internal.b.b(new v3(w1Var, this, i2, i2));
        this.f40617f = dagger.internal.b.b(new v3(w1Var, this, 3, i2));
        this.f40618g = dagger.internal.b.b(new v3(w1Var, this, 4, i2));
        this.f40621j = dagger.internal.b.b(new v3(w1Var, this, 8, i2));
        this.f40622k = dagger.internal.b.b(new v3(w1Var, this, 7, i2));
        this.f40623l = dagger.internal.b.b(new v3(w1Var, this, 6, i2));
        this.f40624m = dagger.internal.b.b(new v3(w1Var, this, 5, i2));
        this.n = dagger.internal.b.b(new v3(w1Var, this, 11, i2));
        this.o = dagger.internal.b.b(new v3(w1Var, this, 10, i2));
        this.p = dagger.internal.b.b(new v3(w1Var, this, 9, i2));
        this.q = dagger.internal.b.b(new v3(w1Var, this, 12, i2));
    }
}
