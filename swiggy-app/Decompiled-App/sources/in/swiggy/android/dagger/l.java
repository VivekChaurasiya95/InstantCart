package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import com.google.common.collect.ImmutableSet;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.accounts.activity.AccountContainerActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dash.orderdetails.OrderDetailsFragment;
import in.swiggy.android.deeplinks.processor.DineoutScenesLinkProcessor;
import in.swiggy.android.deeplinks.processor.ReelsLinkProcessor;
import in.swiggy.android.deeplinks.resolver.CollectionLinkResolver;
import in.swiggy.android.deeplinks.resolver.DineoutScenesLinkResolver;
import in.swiggy.android.deeplinks.resolver.ReelsLinkResolver;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.imPdp.giftcard.GiftCardCustomizationHybridFragment;
import in.swiggy.android.nux.fragments.V2ForgotPasswordOtpFragment;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftIntrigueFragment;
import in.swiggy.android.nux.loginsignup.ui.username.SignUpFragmentV3;
import in.swiggy.android.print.PrintDocumentActivity;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39847a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f39848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f39849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f39850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f39851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f39852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f39853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f39854i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f39855j;

    public l(w1 w1Var, int i2) {
        this.f39847a = i2;
        switch (i2) {
            case 7:
                this.b = w1Var;
                this.f39850e = new v3(w1Var, this, 1, 12);
                this.f39851f = new v3(w1Var, this, 0, 12);
                v3 v3Var = new v3(w1Var, this, 2, 12);
                v3 v3Var2 = new v3(w1Var, this, 3, 12);
                v3 v3Var3 = new v3(w1Var, this, 4, 12);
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
                this.f39852g = dagger.internal.c.a(new in.swiggy.android.feature.landing.viewmodel.l0(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, v3Var, v3Var2, v3Var3, w1Var.M, w1Var.q8, 1));
                this.f39848c = dagger.internal.f.a(new v3(w1Var, this, 5, 12));
                this.f39849d = dagger.internal.f.a(new v3(w1Var, this, 6, 12));
                this.f39853h = dagger.internal.f.a(new v3(w1Var, this, 7, 12));
                this.f39854i = dagger.internal.b.b(new v3(w1Var, this, 8, 12));
                this.f39855j = dagger.internal.b.b(new v3(w1Var, this, 9, 12));
                break;
            default:
                this.b = w1Var;
                this.f39850e = new a2(w1Var, this, 1, 3);
                this.f39851f = new a2(w1Var, this, 0, 3);
                this.f39852g = new a2(w1Var, this, 2, 3);
                this.f39848c = dagger.internal.b.b(new a2(w1Var, this, 3, 3));
                this.f39849d = dagger.internal.b.b(new a2(w1Var, this, 4, 3));
                this.f39853h = dagger.internal.b.b(new a2(w1Var, this, 5, 3));
                this.f39854i = dagger.internal.b.b(new a2(w1Var, this, 6, 3));
                this.f39855j = dagger.internal.b.b(new a2(w1Var, this, 7, 3));
                break;
        }
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f39847a;
        int i3 = 2;
        dagger.internal.e eVar = this.f39853h;
        int i4 = 1;
        dagger.internal.e eVar2 = this.f39849d;
        dagger.internal.e eVar3 = this.f39848c;
        dagger.internal.e eVar4 = this.f39854i;
        dagger.internal.e eVar5 = this.f39852g;
        dagger.internal.e eVar6 = this.f39855j;
        Object obj2 = this.f39851f;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                AccountContainerActivity accountContainerActivity = (AccountContainerActivity) obj;
                accountContainerActivity.f27359i = (dagger.android.c) ((k) eVar5).get();
                accountContainerActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                accountContainerActivity.n = dagger.internal.b.a(w1Var.N);
                accountContainerActivity.o = dagger.internal.b.a(w1Var.o);
                dagger.internal.b.a(w1Var.Q);
                accountContainerActivity.p = (SharedPreferences) w1Var.f40459d.get();
                accountContainerActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                accountContainerActivity.r = w1Var.M0();
                accountContainerActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
                accountContainerActivity.t = (IFeatureFlags) w1Var.f40463h.get();
                accountContainerActivity.u = dagger.internal.b.a(w1Var.t);
                accountContainerActivity.v = (dagger.b) w1Var.x7.f27364a;
                accountContainerActivity.A = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                break;
            case 1:
                DiscoveryWrapperFragment discoveryWrapperFragment = (DiscoveryWrapperFragment) obj;
                g1 g1Var = (g1) obj2;
                discoveryWrapperFragment.O = (dagger.android.c) g1Var.K.get();
                discoveryWrapperFragment.Q = (o0) eVar5;
                discoveryWrapperFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                discoveryWrapperFragment.Y = dagger.internal.b.a(w1Var.E2);
                discoveryWrapperFragment.c0 = dagger.internal.b.a((o0) eVar4);
                discoveryWrapperFragment.p0 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                discoveryWrapperFragment.A0 = dagger.internal.b.a(g1Var.U1);
                discoveryWrapperFragment.g1 = (in.swiggy.android.discovery.services.a) eVar3.get();
                discoveryWrapperFragment.p1 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                discoveryWrapperFragment.x1 = (in.swiggy.android.deeplink.interfaces.b) w1Var.U2.get();
                discoveryWrapperFragment.y1 = (in.swiggy.android.discovery.services.y) eVar2.get();
                discoveryWrapperFragment.A1 = dagger.internal.b.a((o0) eVar6);
                in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c cVar = new in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c(dagger.internal.b.a(w1Var.e2));
                in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c cVar2 = new in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c(w1Var.R0(), i3);
                in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.a aVar = new in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.a(w1Var.j(), (CollectionLinkResolver) w1Var.x3.get());
                in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.b bVar = new in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.b(w1Var.p(), w1Var.q());
                SwiggyApplication swiggyApplication = w1Var.f40457a;
                discoveryWrapperFragment.C1 = ImmutableSet.u(cVar, cVar2, aVar, bVar, new in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.d(new ReelsLinkProcessor(swiggyApplication, new ReelsLinkResolver())), new in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c(new DineoutScenesLinkProcessor(swiggyApplication, new DineoutScenesLinkResolver((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get())), i4), new in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c(w1Var.p(), w1Var.q()));
                discoveryWrapperFragment.T1 = dagger.internal.b.a(w1Var.f40463h);
                dagger.internal.b.a(w1Var.V2);
                discoveryWrapperFragment.V1 = dagger.internal.b.a(w1Var.E3);
                discoveryWrapperFragment.W1 = dagger.internal.b.a(w1Var.f40459d);
                discoveryWrapperFragment.X1 = dagger.internal.b.a(w1Var.r);
                discoveryWrapperFragment.Y1 = dagger.internal.b.a(w1Var.X7);
                discoveryWrapperFragment.Z1 = dagger.internal.b.a(w1Var.t);
                discoveryWrapperFragment.a2 = (in.swiggy.android.utils.s) w1Var.d9.get();
                discoveryWrapperFragment.b2 = dagger.internal.b.a(w1Var.f40465j);
                discoveryWrapperFragment.c2 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                discoveryWrapperFragment.d2 = dagger.internal.b.a(w1Var.Ba);
                break;
            case 2:
                OrderDetailsFragment orderDetailsFragment = (OrderDetailsFragment) obj;
                orderDetailsFragment.N = (dagger.android.c) ((y1) obj2).p.get();
                orderDetailsFragment.P = (in.swiggy.android.dash.orderdetails.viewmodels.t) eVar5.get();
                orderDetailsFragment.Q = (io.reactivex.disposables.a) eVar2.get();
                break;
            case 3:
                DynamicWidgetFragment dynamicWidgetFragment = (DynamicWidgetFragment) obj;
                dynamicWidgetFragment.N = (dagger.android.c) ((a2) obj2).get();
                dynamicWidgetFragment.k2 = (a2) eVar5;
                dynamicWidgetFragment.l2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                dynamicWidgetFragment.m2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                dynamicWidgetFragment.n2 = dagger.internal.b.a(w1Var.f40463h);
                dynamicWidgetFragment.p2 = (in.swiggy.android.commoninterfaces.l) w1Var.e1.get();
                dynamicWidgetFragment.q2 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                dynamicWidgetFragment.r2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                dynamicWidgetFragment.s2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                dynamicWidgetFragment.t2 = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
                dynamicWidgetFragment.u2 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                dynamicWidgetFragment.v2 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                dynamicWidgetFragment.B2 = (SharedPreferences) w1Var.f40459d.get();
                break;
            case 4:
                GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment = (GiftCardCustomizationHybridFragment) obj;
                giftCardCustomizationHybridFragment.O = (dagger.android.c) ((s3) obj2).f40281k.get();
                giftCardCustomizationHybridFragment.Q = (o0) eVar6;
                giftCardCustomizationHybridFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                giftCardCustomizationHybridFragment.Y = dagger.internal.b.a(w1Var.E2);
                break;
            case 5:
                GiftIntrigueFragment giftIntrigueFragment = (GiftIntrigueFragment) obj;
                giftIntrigueFragment.O = (dagger.android.c) ((e4) obj2).f39544i.get();
                giftIntrigueFragment.Q = (a2) eVar6;
                giftIntrigueFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                giftIntrigueFragment.Y = dagger.internal.b.a(w1Var.E2);
                giftIntrigueFragment.c0 = (in.swiggy.android.nux.onboarding.services.c) eVar.get();
                giftIntrigueFragment.p0 = (in.swiggy.android.nux.onboarding.services.interfaces.a) eVar4.get();
                giftIntrigueFragment.A0 = (SharedPreferences) w1Var.f40459d.get();
                giftIntrigueFragment.C0 = (io.reactivex.processors.a) w1Var.M.get();
                giftIntrigueFragment.c1 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                giftIntrigueFragment.e1 = dagger.internal.b.a(w1Var.i9);
                giftIntrigueFragment.g1 = dagger.internal.b.a(w1Var.N);
                giftIntrigueFragment.p1 = dagger.internal.b.a(w1Var.f40463h);
                break;
            case 6:
                DiscoveryWrapperFragment discoveryWrapperFragment2 = (DiscoveryWrapperFragment) obj;
                m3 m3Var = (m3) obj2;
                discoveryWrapperFragment2.O = (dagger.android.c) m3Var.C0.get();
                discoveryWrapperFragment2.Q = (f3) eVar5;
                discoveryWrapperFragment2.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                discoveryWrapperFragment2.Y = dagger.internal.b.a(w1Var.E2);
                discoveryWrapperFragment2.c0 = dagger.internal.b.a((f3) eVar4);
                discoveryWrapperFragment2.p0 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                discoveryWrapperFragment2.A0 = dagger.internal.b.a(m3Var.c4);
                discoveryWrapperFragment2.g1 = (in.swiggy.android.discovery.services.a) eVar3.get();
                discoveryWrapperFragment2.p1 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                discoveryWrapperFragment2.x1 = (in.swiggy.android.deeplink.interfaces.b) w1Var.U2.get();
                discoveryWrapperFragment2.y1 = (in.swiggy.android.discovery.services.y) eVar2.get();
                discoveryWrapperFragment2.A1 = dagger.internal.b.a((f3) eVar6);
                in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c cVar3 = new in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c(dagger.internal.b.a(w1Var.e2));
                in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c cVar4 = new in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c(w1Var.R0(), i3);
                in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.a aVar2 = new in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.a(w1Var.j(), (CollectionLinkResolver) w1Var.x3.get());
                in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.b bVar2 = new in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.b(w1Var.p(), w1Var.q());
                SwiggyApplication swiggyApplication2 = w1Var.f40457a;
                discoveryWrapperFragment2.C1 = ImmutableSet.u(cVar3, cVar4, aVar2, bVar2, new in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.d(new ReelsLinkProcessor(swiggyApplication2, new ReelsLinkResolver())), new in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c(new DineoutScenesLinkProcessor(swiggyApplication2, new DineoutScenesLinkResolver((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get())), i4), new in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c(w1Var.p(), w1Var.q()));
                discoveryWrapperFragment2.T1 = dagger.internal.b.a(w1Var.f40463h);
                dagger.internal.b.a(w1Var.V2);
                discoveryWrapperFragment2.V1 = dagger.internal.b.a(w1Var.E3);
                discoveryWrapperFragment2.W1 = dagger.internal.b.a(w1Var.f40459d);
                discoveryWrapperFragment2.X1 = dagger.internal.b.a(w1Var.r);
                discoveryWrapperFragment2.Y1 = dagger.internal.b.a(w1Var.X7);
                discoveryWrapperFragment2.Z1 = dagger.internal.b.a(w1Var.t);
                discoveryWrapperFragment2.a2 = (in.swiggy.android.utils.s) w1Var.d9.get();
                discoveryWrapperFragment2.b2 = dagger.internal.b.a(w1Var.f40465j);
                discoveryWrapperFragment2.c2 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                discoveryWrapperFragment2.d2 = dagger.internal.b.a(w1Var.Ba);
                break;
            case 7:
                LoginActivity loginActivity = (LoginActivity) obj;
                loginActivity.f27359i = (dagger.android.c) ((v3) obj2).get();
                loginActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                loginActivity.n = dagger.internal.b.a(w1Var.N);
                loginActivity.o = dagger.internal.b.a(w1Var.o);
                dagger.internal.b.a(w1Var.Q);
                loginActivity.p = (SharedPreferences) w1Var.f40459d.get();
                loginActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                loginActivity.r = w1Var.M0();
                loginActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
                loginActivity.t = (IFeatureFlags) w1Var.f40463h.get();
                loginActivity.u = dagger.internal.b.a(w1Var.t);
                loginActivity.v = (dagger.b) w1Var.x7.f27364a;
                loginActivity.D = (dagger.b) ((dagger.internal.c) eVar5).f27364a;
                loginActivity.E = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                loginActivity.F = new in.swiggy.android.nux.network.b(new in.swiggy.android.tejas.feature.landing.d(in.swiggy.android.config.e.l((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get()), new in.swiggy.android.nux.network.a(new in.swiggy.android.nux.network.a(new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.l(new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.m((in.swiggy.android.tejas.commons.transformers.c) eVar3.get(), new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.d0(), new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.l0(), new in.swiggy.android.tejas.feature.home.transformers.config.splash.a(new in.swiggy.android.tejas.feature.home.transformers.config.splash.b())))), new in.swiggy.android.tejas.feature.listing.metadata.transformers.a(), new in.swiggy.android.tejas.feature.listing.pagination.transformer.a()), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) eVar2.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
                loginActivity.G = (IFeatureFlags) w1Var.f40463h.get();
                loginActivity.H = (in.swiggy.android.commonapp.providers.b) eVar4.get();
                break;
            case 8:
                PrintDocumentActivity printDocumentActivity = (PrintDocumentActivity) obj;
                printDocumentActivity.f27359i = (dagger.android.c) ((q4) eVar4).get();
                printDocumentActivity.f57505k = (q4) eVar6;
                printDocumentActivity.q = (in.swiggy.android.commonsui.ui.arch.navigation.a) eVar3.get();
                printDocumentActivity.r = dagger.internal.b.a(w1Var.f40463h);
                printDocumentActivity.s = dagger.internal.b.a(w1Var.E2);
                printDocumentActivity.t = dagger.internal.b.a(w1Var.t);
                printDocumentActivity.v = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                printDocumentActivity.w = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                printDocumentActivity.x = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
                printDocumentActivity.y = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                break;
            case 9:
                SignUpFragmentV3 signUpFragmentV3 = (SignUpFragmentV3) obj;
                signUpFragmentV3.O = (dagger.android.c) ((e4) obj2).f39544i.get();
                signUpFragmentV3.Q = (q4) eVar5;
                signUpFragmentV3.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                signUpFragmentV3.Y = dagger.internal.b.a(w1Var.E2);
                signUpFragmentV3.c0 = (in.swiggy.android.nux.onboarding.services.c) eVar4.get();
                signUpFragmentV3.p0 = (in.swiggy.android.nux.onboarding.services.interfaces.a) eVar6.get();
                break;
            default:
                V2ForgotPasswordOtpFragment v2ForgotPasswordOtpFragment = (V2ForgotPasswordOtpFragment) obj;
                v2ForgotPasswordOtpFragment.O = (dagger.android.c) ((a2) ((a0) obj2).f39301e).get();
                v2ForgotPasswordOtpFragment.Q = (k6) eVar6;
                v2ForgotPasswordOtpFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                v2ForgotPasswordOtpFragment.Y = dagger.internal.b.a(w1Var.E2);
                v2ForgotPasswordOtpFragment.c0 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                break;
        }
    }

    public l(w1 w1Var, s3 s3Var, GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment) {
        this.f39847a = 4;
        this.b = w1Var;
        this.f39851f = s3Var;
        this.f39850e = giftCardCustomizationHybridFragment;
        int i2 = 25;
        this.f39848c = dagger.internal.b.b(new o0(w1Var, s3Var, this, 1, i2));
        this.f39849d = dagger.internal.f.a(new o0(w1Var, s3Var, this, 3, i2));
        this.f39853h = dagger.internal.f.a(new o0(w1Var, s3Var, this, 4, i2));
        this.f39852g = new o0(w1Var, s3Var, this, 2, i2);
        this.f39854i = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
        this.f39855j = new o0(w1Var, s3Var, this, 0, 25);
    }

    public l(w1 w1Var, a0 a0Var, V2ForgotPasswordOtpFragment v2ForgotPasswordOtpFragment) {
        this.f39847a = 10;
        this.b = w1Var;
        this.f39851f = a0Var;
        this.f39850e = v2ForgotPasswordOtpFragment;
        this.f39852g = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.f40465j, w1Var.f40463h, w1Var.f40467l, w1Var.f40459d, w1Var.r, w1Var.j8, a0Var.f39300d, w1Var.M5, w1Var.X, w1Var.P, 1));
        this.f39848c = dagger.internal.b.b(new k6(w1Var, this, 1));
        this.f39849d = dagger.internal.b.b(new k6(w1Var, this, 2));
        this.f39854i = new k6(w1Var, this, 3);
        this.f39853h = dagger.internal.b.b(new k6(w1Var, this, 4));
        this.f39855j = new k6(w1Var, this, 0);
    }

    public l(w1 w1Var, AccountContainerActivity accountContainerActivity) {
        int i2 = 0;
        this.f39847a = 0;
        this.b = w1Var;
        this.f39850e = accountContainerActivity;
        this.f39851f = new k(w1Var, this, 1, i2);
        this.f39852g = new k(w1Var, this, i2, i2);
        this.f39848c = dagger.internal.b.b(new k(w1Var, this, 4, i2));
        this.f39849d = dagger.internal.b.b(new k(w1Var, this, 3, i2));
        this.f39853h = dagger.internal.b.b(new k(w1Var, this, 2, i2));
        this.f39854i = dagger.internal.b.b(new k(w1Var, this, 5, i2));
        this.f39855j = dagger.internal.b.b(new k(w1Var, this, 6, i2));
    }

    public l(w1 w1Var, g1 g1Var, DiscoveryWrapperFragment discoveryWrapperFragment) {
        this.f39847a = 1;
        this.b = w1Var;
        this.f39851f = g1Var;
        this.f39850e = discoveryWrapperFragment;
        int i2 = 3;
        this.f39852g = new o0(w1Var, g1Var, this, 0, i2);
        this.f39853h = new o0(w1Var, g1Var, this, 2, i2);
        this.f39854i = new o0(w1Var, g1Var, this, 1, i2);
        this.f39848c = dagger.internal.b.b(new o0(w1Var, g1Var, this, 3, i2));
        this.f39849d = dagger.internal.b.b(new o0(w1Var, g1Var, this, 4, i2));
        this.f39855j = new o0(w1Var, g1Var, this, 5, i2);
    }

    public l(w1 w1Var, PrintDocumentActivity printDocumentActivity) {
        this.f39847a = 8;
        this.b = w1Var;
        this.f39850e = printDocumentActivity;
        int i2 = 3;
        this.f39851f = new q4(w1Var, this, 1, i2);
        this.f39852g = new q4(w1Var, this, 2, i2);
        this.f39854i = new q4(w1Var, this, 0, i2);
        this.f39855j = new q4(w1Var, this, i2, i2);
        this.f39848c = dagger.internal.b.b(new q4(w1Var, this, 4, i2));
        this.f39849d = dagger.internal.b.b(new q4(w1Var, this, 6, i2));
        this.f39853h = dagger.internal.b.b(new q4(w1Var, this, 5, i2));
    }

    public l(w1 w1Var, e4 e4Var, SignUpFragmentV3 signUpFragmentV3) {
        this.f39847a = 9;
        this.b = w1Var;
        this.f39851f = e4Var;
        this.f39850e = signUpFragmentV3;
        int i2 = 29;
        this.f39848c = dagger.internal.b.b(new q4(w1Var, this, 1, i2));
        this.f39852g = new q4(w1Var, this, 0, i2);
        this.f39849d = dagger.internal.b.b(new q4(w1Var, this, 4, i2));
        this.f39853h = dagger.internal.b.b(new q4(w1Var, this, 3, i2));
        this.f39854i = dagger.internal.b.b(new q4(w1Var, this, 2, i2));
        this.f39855j = dagger.internal.b.b(new q4(w1Var, this, 5, i2));
    }

    public l(w1 w1Var, e4 e4Var, GiftIntrigueFragment giftIntrigueFragment) {
        this.f39847a = 5;
        this.b = w1Var;
        this.f39851f = e4Var;
        this.f39850e = giftIntrigueFragment;
        this.f39852g = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, 19));
        this.f39855j = new a2(w1Var, this, 0, 16);
        this.f39848c = dagger.internal.b.b(new a2(w1Var, this, 3, 16));
        this.f39849d = dagger.internal.b.b(new a2(w1Var, this, 2, 16));
        this.f39853h = dagger.internal.b.b(new a2(w1Var, this, 1, 16));
        this.f39854i = dagger.internal.b.b(new a2(w1Var, this, 4, 16));
    }

    public l(w1 w1Var, m3 m3Var, DiscoveryWrapperFragment discoveryWrapperFragment) {
        this.f39847a = 6;
        this.b = w1Var;
        this.f39851f = m3Var;
        this.f39850e = discoveryWrapperFragment;
        int i2 = 0;
        this.f39852g = new f3(w1Var, m3Var, this, 0, i2);
        this.f39853h = new f3(w1Var, m3Var, this, 2, i2);
        this.f39854i = new f3(w1Var, m3Var, this, 1, i2);
        this.f39848c = dagger.internal.b.b(new f3(w1Var, m3Var, this, 3, i2));
        this.f39849d = dagger.internal.b.b(new f3(w1Var, m3Var, this, 4, i2));
        this.f39855j = new f3(w1Var, m3Var, this, 5, i2);
    }

    public l(w1 w1Var, y1 y1Var, OrderDetailsFragment orderDetailsFragment) {
        this.f39847a = 2;
        this.b = w1Var;
        this.f39851f = y1Var;
        this.f39850e = orderDetailsFragment;
        int i2 = 19;
        this.f39848c = dagger.internal.b.b(new k(w1Var, this, 1, i2));
        this.f39849d = dagger.internal.b.b(new k(w1Var, this, 2, i2));
        this.f39853h = dagger.internal.b.b(new k(w1Var, this, 4, i2));
        this.f39854i = dagger.internal.b.b(new k(w1Var, this, 3, i2));
        this.f39855j = dagger.internal.b.b(new k(w1Var, this, 5, i2));
        this.f39852g = dagger.internal.b.b(new k(w1Var, this, 0, i2));
    }
}
