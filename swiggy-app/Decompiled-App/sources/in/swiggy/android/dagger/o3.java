package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.sheets.LiteModeHalfCardFragment;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.feature.calendar.CalendarBottomSheetFragment;
import in.swiggy.android.feature.kycDownloader.KycDownloaderBottomSheetFragment;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.instamartcommons.blockingloader.ImBlockingLoaderActivity;
import in.swiggy.android.menupage.subpages.couponcard.fragment.MenuV4CouponCardBottomSheetFragment;
import in.swiggy.android.menupage.subpages.pockethero.PocketHeroOfferPopUpFragment;
import in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.ProgressiveProfilingMenuBottomSheetFragment;
import in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.grouporder.GroupOrderInteractionFragment;
import okhttp3.OkHttpClient;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class o3 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40053a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f40054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40055d;

    public o3(w1 w1Var, int i2) {
        this.f40053a = i2;
        switch (i2) {
            case 20:
                this.b = w1Var;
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
                this.f40054c = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, w1Var.e1, w1Var.f40467l, 5));
                this.f40055d = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.f40465j, w1Var.f40463h, w1Var.f40467l, w1Var.o, dagger.internal.b.b(new com.bureau.backendconfig.di.c(15, w1Var, this)), w1Var.A8, w1Var.M5, w1Var.X, 6));
                break;
            default:
                this.b = w1Var;
                int i3 = 0;
                this.f40054c = new u3(w1Var, i3, i3);
                this.f40055d = dagger.internal.b.b(new u3(w1Var, 1, i3));
                break;
        }
    }

    public androidx.camera.view.c a() {
        w1 w1Var = (w1) this.b;
        return new androidx.camera.view.c((in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.A3), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.imCart.shipment.a) w1Var.B3.get(), dagger.internal.b.a(w1Var.y2));
    }

    public in.swiggy.android.searchresults.guidedsearch.d b() {
        int i2 = this.f40053a;
        Object obj = this.b;
        switch (i2) {
            case 17:
                w1 w1Var = (w1) obj;
                return new in.swiggy.android.searchresults.guidedsearch.d((in.swiggy.android.compass.defaulting.d) w1Var.x1.get(), (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            default:
                w1 w1Var2 = (w1) obj;
                return new in.swiggy.android.searchresults.guidedsearch.d((in.swiggy.android.compass.defaulting.d) w1Var2.x1.get(), (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var2.y1.get(), (in.swiggy.koordinates.compass.core.b) w1Var2.v.get());
        }
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40053a;
        Object obj2 = this.b;
        Object obj3 = this.f40054c;
        dagger.internal.e eVar = this.f40055d;
        switch (i2) {
            case 0:
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment = (V2ProgressiveCustomizationFragment) obj;
                v2ProgressiveCustomizationFragment.x1 = (dagger.android.c) ((v3) ((z3) obj3).K).get();
                v2ProgressiveCustomizationFragment.A1 = (k2) eVar;
                v2ProgressiveCustomizationFragment.f2 = (in.swiggy.android.commons.utils.a) ((w1) obj2).f40467l.get();
                break;
            case 1:
                SingleStepCustomizationFragment singleStepCustomizationFragment = (SingleStepCustomizationFragment) obj;
                singleStepCustomizationFragment.x1 = (dagger.android.c) ((v3) ((z3) obj3).K).get();
                singleStepCustomizationFragment.A1 = (k2) eVar;
                w1 w1Var = (w1) obj2;
                singleStepCustomizationFragment.e2 = (IFeatureFlags) w1Var.f40463h.get();
                singleStepCustomizationFragment.h2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 2:
                VegPopupSelectionFragment vegPopupSelectionFragment = (VegPopupSelectionFragment) obj;
                vegPopupSelectionFragment.N = (dagger.android.c) ((v3) ((z3) obj3).K).get();
                vegPopupSelectionFragment.P = (u) eVar;
                vegPopupSelectionFragment.R = (in.swiggy.android.commons.utils.a) ((w1) obj2).f40467l.get();
                break;
            case 3:
                InstamartVariantSelectionFragment instamartVariantSelectionFragment = (InstamartVariantSelectionFragment) obj;
                instamartVariantSelectionFragment.x1 = (dagger.android.c) ((s3) obj3).f40281k.get();
                instamartVariantSelectionFragment.A1 = (e0) eVar;
                break;
            case 4:
                ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet = (ItemQuantityHalfCardBottomSheet) obj;
                itemQuantityHalfCardBottomSheet.x1 = (dagger.android.c) ((s3) obj3).f40281k.get();
                itemQuantityHalfCardBottomSheet.A1 = (k2) eVar;
                break;
            case 5:
                ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet2 = (ItemQuantityHalfCardBottomSheet) obj;
                itemQuantityHalfCardBottomSheet2.x1 = (dagger.android.c) ((j1) obj3).B.get();
                itemQuantityHalfCardBottomSheet2.A1 = (k2) eVar;
                break;
            case 6:
                ImBlockingLoaderActivity imBlockingLoaderActivity = (ImBlockingLoaderActivity) obj;
                w1 w1Var2 = (w1) obj2;
                imBlockingLoaderActivity.f27359i = (dagger.android.c) w1Var2.o5.get();
                imBlockingLoaderActivity.f57505k = (u3) obj3;
                imBlockingLoaderActivity.q = (in.swiggy.android.commonsui.ui.arch.navigation.a) eVar.get();
                imBlockingLoaderActivity.r = dagger.internal.b.a(w1Var2.f40463h);
                imBlockingLoaderActivity.s = dagger.internal.b.a(w1Var2.E2);
                imBlockingLoaderActivity.t = dagger.internal.b.a(w1Var2.t);
                imBlockingLoaderActivity.v = dagger.internal.b.a(w1Var2.j3);
                break;
            case 7:
                KycDownloaderBottomSheetFragment kycDownloaderBottomSheetFragment = (KycDownloaderBottomSheetFragment) obj;
                kycDownloaderBottomSheetFragment.N = (dagger.android.c) ((y1) obj3).p.get();
                kycDownloaderBottomSheetFragment.O = (k2) eVar;
                break;
            case 8:
                KycDownloaderBottomSheetFragment kycDownloaderBottomSheetFragment2 = (KycDownloaderBottomSheetFragment) obj;
                kycDownloaderBottomSheetFragment2.N = (dagger.android.c) ((v3) ((y3) obj3).p).get();
                kycDownloaderBottomSheetFragment2.O = (k2) eVar;
                break;
            case 9:
                KycDownloaderBottomSheetFragment kycDownloaderBottomSheetFragment3 = (KycDownloaderBottomSheetFragment) obj;
                kycDownloaderBottomSheetFragment3.N = (dagger.android.c) ((v3) ((y3) obj3).p).get();
                kycDownloaderBottomSheetFragment3.O = (k2) eVar;
                break;
            case 10:
                KycDownloaderBottomSheetFragment kycDownloaderBottomSheetFragment4 = (KycDownloaderBottomSheetFragment) obj;
                kycDownloaderBottomSheetFragment4.N = (dagger.android.c) ((m3) obj3).C0.get();
                kycDownloaderBottomSheetFragment4.O = (k2) eVar;
                break;
            case 11:
                ((GroupOrderInteractionFragment) obj).V = (f3) eVar;
                break;
            case 12:
                ((GroupOrderInteractionFragment) obj).V = (f3) eVar;
                break;
            case 13:
                ((CalendarBottomSheetFragment) obj).W = (k2) eVar;
                break;
            case 14:
                V2CustomizationHalfFragment v2CustomizationHalfFragment = (V2CustomizationHalfFragment) obj;
                v2CustomizationHalfFragment.x1 = (dagger.android.c) ((v3) ((z3) obj3).L).get();
                v2CustomizationHalfFragment.A1 = (k2) eVar;
                w1 w1Var3 = (w1) obj2;
                v2CustomizationHalfFragment.e2 = (IFeatureFlags) w1Var3.f40463h.get();
                v2CustomizationHalfFragment.f2 = (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get();
                break;
            case 15:
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment2 = (V2ProgressiveCustomizationFragment) obj;
                v2ProgressiveCustomizationFragment2.x1 = (dagger.android.c) ((v3) ((z3) obj3).L).get();
                v2ProgressiveCustomizationFragment2.A1 = (k2) eVar;
                v2ProgressiveCustomizationFragment2.f2 = (in.swiggy.android.commons.utils.a) ((w1) obj2).f40467l.get();
                break;
            case 16:
                SingleStepCustomizationFragment singleStepCustomizationFragment2 = (SingleStepCustomizationFragment) obj;
                singleStepCustomizationFragment2.x1 = (dagger.android.c) ((v3) ((z3) obj3).L).get();
                singleStepCustomizationFragment2.A1 = (k2) eVar;
                w1 w1Var4 = (w1) obj2;
                singleStepCustomizationFragment2.e2 = (IFeatureFlags) w1Var4.f40463h.get();
                singleStepCustomizationFragment2.h2 = (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get();
                break;
            case 17:
                LynxFragment lynxFragment = (LynxFragment) obj;
                m3 m3Var = (m3) obj3;
                lynxFragment.N = (dagger.android.c) m3Var.C0.get();
                lynxFragment.Q = (com.bureau.backendconfig.di.c) eVar;
                w1 w1Var5 = (w1) obj2;
                OkHttpClient okHttpClient = (OkHttpClient) w1Var5.Q8.get();
                in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) w1Var5.o.get();
                in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) w1Var5.v.get();
                in.swiggy.android.analytics.impl.a aVar2 = (in.swiggy.android.analytics.impl.a) w1Var5.Q.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var5.f40459d.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) w1Var5.u5.get();
                in.swiggy.android.navigation.a aVar3 = (in.swiggy.android.navigation.a) m3Var.L3.get();
                IFoodCartMetadataService iFoodCartMetadataService = (IFoodCartMetadataService) w1Var5.a2.get();
                in.swiggy.android.repositories.saveablecontexts.g gVar = (in.swiggy.android.repositories.saveablecontexts.g) w1Var5.m3.get();
                in.swiggy.android.deeplink.c cVar2 = (in.swiggy.android.deeplink.c) w1Var5.j3.get();
                w1 w1Var6 = m3Var.f39975c;
                lynxFragment.T = new in.swiggy.android.swiggylynx.ui.fragment.di.a(okHttpClient, aVar, bVar, aVar2, sharedPreferences, cVar, dVar, aVar3, iFoodCartMetadataService, gVar, cVar2, new in.swiggy.android.notificationkit.utils.j((in.swiggy.android.mvvm.services.k) w1Var6.r.get(), (in.swiggy.android.apputils.bottombar.d) w1Var6.Q2.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var6.Z.get()), (in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (IFeatureFlags) w1Var5.f40463h.get(), w1Var5.u0(), (in.swiggy.android.swiggylynx.plugin.dinersCart.g) w1Var5.S.get(), b(), (in.swiggy.android.swiggylynx.plugin.dinersCart.i) w1Var5.R8.get(), (in.swiggy.android.swiggylynx.plugin.dinersCart.b) w1Var5.S8.get(), (in.swiggy.android.swiggylynx.plugin.dinersCart.a) w1Var5.T8.get(), w1Var5.K0(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var5.W1.get(), (in.swiggy.android.repositories.cart.interfaces.f) w1Var5.X1.get());
                lynxFragment.Y = w1Var5.K0();
                lynxFragment.Z = (in.swiggy.koordinates.compass.core.b) w1Var5.v.get();
                lynxFragment.c0 = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                lynxFragment.p0 = (SharedPreferences) w1Var5.f40459d.get();
                lynxFragment.A0 = (in.swiggy.android.repositories.interfaces.a) w1Var5.o.get();
                lynxFragment.C0 = (ICartServiceProvider) m3Var.w2.get();
                lynxFragment.c1 = (in.swiggy.android.dash.postorder.a) m3Var.N3.get();
                lynxFragment.e1 = (in.swiggy.android.dash.postorder.c) m3Var.O3.get();
                lynxFragment.g1 = (in.swiggy.android.dash.postorder.b) m3Var.P3.get();
                lynxFragment.p1 = m3Var.e();
                lynxFragment.x1 = (in.swiggy.android.repositories.interfaces.b) w1Var5.f40466k.get();
                lynxFragment.y1 = (in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get();
                lynxFragment.A1 = (in.swiggy.android.commons.utils.a) w1Var5.f40467l.get();
                lynxFragment.C1 = (in.swiggy.android.apputils.bottombar.c) w1Var5.O2.get();
                lynxFragment.T1 = (io.reactivex.processors.c) w1Var5.W8.get();
                lynxFragment.U1 = (io.reactivex.processors.c) w1Var5.X8.get();
                lynxFragment.V1 = (io.reactivex.processors.a) w1Var5.Y8.get();
                lynxFragment.W1 = (IFeatureFlags) w1Var5.f40463h.get();
                lynxFragment.X1 = new in.swiggy.android.swiggylynx.plugin.addressSorting.c(w1.r0(), (in.swiggy.android.repositories.interfaces.a) w1Var5.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var5.v.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get());
                lynxFragment.Y1 = (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var5.p3.get();
                lynxFragment.Z1 = (in.swiggy.android.feature.ozone.a) w1Var5.X.get();
                lynxFragment.a2 = (in.swiggy.android.payment.utility.inappupi.a) w1Var5.a9.get();
                w1Var5.z0();
                lynxFragment.b2 = (in.swiggy.android.commons.ozone.a) w1Var5.M5.get();
                lynxFragment.c2 = (in.swiggy.android.web.utility.a) w1Var5.b9.get();
                lynxFragment.d2 = (in.swiggy.android.tejas.feature.irctc.a) w1Var5.Z1.get();
                lynxFragment.e2 = (in.swiggy.android.tejas.feature.overlay.a) w1Var5.c9.get();
                lynxFragment.f2 = (in.swiggy.android.deeplink.interfaces.a) w1Var5.V2.get();
                lynxFragment.g2 = (in.swiggy.android.cappingsdk.b) w1Var5.U7.get();
                lynxFragment.h2 = w1Var5.e0();
                lynxFragment.i2 = (in.swiggy.android.utils.s) w1Var5.d9.get();
                w1Var5.t0();
                lynxFragment.j2 = "1487664751476151";
                lynxFragment.k2 = (in.swiggy.android.apputils.c0) w1Var5.s3.get();
                lynxFragment.l2 = (in.swiggy.android.commons.remoteConfig.a) w1Var5.f40464i.get();
                lynxFragment.m2 = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                lynxFragment.n2 = b();
                lynxFragment.o2 = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                lynxFragment.p2 = (in.swiggy.android.repositories.address.a) w1Var5.n.get();
                lynxFragment.q2 = dagger.internal.b.a(w1Var5.e9);
                lynxFragment.r2 = (in.swiggy.android.dataencryption.userdetails.g) w1Var5.P.get();
                lynxFragment.s2 = (in.swiggy.android.feature.loyalty.a) w1Var5.G.get();
                lynxFragment.t2 = (in.swiggy.android.swiggylocation.base.a) w1Var5.f40468m.get();
                lynxFragment.u2 = w1Var5.u0();
                lynxFragment.v2 = (in.swiggy.android.instamart.repository.k) w1Var5.Y.get();
                lynxFragment.x2 = (in.swiggy.android.repositories.cart.interfaces.c) w1Var5.W1.get();
                lynxFragment.y2 = (in.swiggy.android.repositories.cart.interfaces.f) w1Var5.X1.get();
                break;
            case 18:
                LynxFragment lynxFragment2 = (LynxFragment) obj;
                l lVar = (l) obj3;
                lynxFragment2.N = (dagger.android.c) ((a2) lVar.f39851f).get();
                lynxFragment2.Q = (com.bureau.backendconfig.di.c) eVar;
                w1 w1Var7 = (w1) obj2;
                OkHttpClient okHttpClient2 = (OkHttpClient) w1Var7.Q8.get();
                in.swiggy.android.repositories.interfaces.a aVar4 = (in.swiggy.android.repositories.interfaces.a) w1Var7.o.get();
                in.swiggy.koordinates.compass.core.b bVar2 = (in.swiggy.koordinates.compass.core.b) w1Var7.v.get();
                in.swiggy.android.analytics.impl.a aVar5 = (in.swiggy.android.analytics.impl.a) w1Var7.Q.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var7.f40459d.get();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get();
                in.swiggy.android.commonsui.view.fonts.d dVar2 = (in.swiggy.android.commonsui.view.fonts.d) w1Var7.u5.get();
                in.swiggy.android.navigation.a aVar6 = (in.swiggy.android.navigation.a) lVar.f39848c.get();
                IFoodCartMetadataService iFoodCartMetadataService2 = (IFoodCartMetadataService) w1Var7.a2.get();
                in.swiggy.android.repositories.saveablecontexts.g gVar2 = (in.swiggy.android.repositories.saveablecontexts.g) w1Var7.m3.get();
                in.swiggy.android.deeplink.c cVar4 = (in.swiggy.android.deeplink.c) w1Var7.j3.get();
                w1 w1Var8 = lVar.b;
                lynxFragment2.T = new in.swiggy.android.swiggylynx.ui.fragment.di.a(okHttpClient2, aVar4, bVar2, aVar5, sharedPreferences2, cVar3, dVar2, aVar6, iFoodCartMetadataService2, gVar2, cVar4, new in.swiggy.android.notificationkit.utils.j((in.swiggy.android.mvvm.services.k) w1Var8.r.get(), (in.swiggy.android.apputils.bottombar.d) w1Var8.Q2.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var8.Z.get()), (in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get(), (in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (IFeatureFlags) w1Var7.f40463h.get(), a(), (in.swiggy.android.swiggylynx.plugin.dinersCart.g) w1Var7.S.get(), b(), (in.swiggy.android.swiggylynx.plugin.dinersCart.i) w1Var7.R8.get(), (in.swiggy.android.swiggylynx.plugin.dinersCart.b) w1Var7.S8.get(), (in.swiggy.android.swiggylynx.plugin.dinersCart.a) w1Var7.T8.get(), w1Var7.K0(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var7.W1.get(), (in.swiggy.android.repositories.cart.interfaces.f) w1Var7.X1.get());
                lynxFragment2.Y = w1Var7.K0();
                lynxFragment2.Z = (in.swiggy.koordinates.compass.core.b) w1Var7.v.get();
                lynxFragment2.c0 = (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get();
                lynxFragment2.p0 = (SharedPreferences) w1Var7.f40459d.get();
                lynxFragment2.A0 = (in.swiggy.android.repositories.interfaces.a) w1Var7.o.get();
                lynxFragment2.C0 = (ICartServiceProvider) lVar.f39849d.get();
                lynxFragment2.c1 = (in.swiggy.android.dash.postorder.a) lVar.f39853h.get();
                lynxFragment2.e1 = (in.swiggy.android.dash.postorder.c) lVar.f39854i.get();
                lynxFragment2.g1 = (in.swiggy.android.dash.postorder.b) lVar.f39855j.get();
                lynxFragment2.p1 = new in.swiggy.android.accounts.fragmentservices.impl.e((in.swiggy.android.navigation.a) lVar.f39848c.get(), (SharedPreferences) w1Var8.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var8.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var8.x1.get());
                lynxFragment2.x1 = (in.swiggy.android.repositories.interfaces.b) w1Var7.f40466k.get();
                lynxFragment2.y1 = (in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get();
                lynxFragment2.A1 = (in.swiggy.android.commons.utils.a) w1Var7.f40467l.get();
                lynxFragment2.C1 = (in.swiggy.android.apputils.bottombar.c) w1Var7.O2.get();
                lynxFragment2.T1 = (io.reactivex.processors.c) w1Var7.W8.get();
                lynxFragment2.U1 = (io.reactivex.processors.c) w1Var7.X8.get();
                lynxFragment2.V1 = (io.reactivex.processors.a) w1Var7.Y8.get();
                lynxFragment2.W1 = (IFeatureFlags) w1Var7.f40463h.get();
                lynxFragment2.X1 = new in.swiggy.android.swiggylynx.plugin.addressSorting.c(w1.r0(), (in.swiggy.android.repositories.interfaces.a) w1Var7.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var7.v.get(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get());
                lynxFragment2.Y1 = (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var7.p3.get();
                lynxFragment2.Z1 = (in.swiggy.android.feature.ozone.a) w1Var7.X.get();
                lynxFragment2.a2 = (in.swiggy.android.payment.utility.inappupi.a) w1Var7.a9.get();
                w1Var7.z0();
                lynxFragment2.b2 = (in.swiggy.android.commons.ozone.a) w1Var7.M5.get();
                lynxFragment2.c2 = (in.swiggy.android.web.utility.a) w1Var7.b9.get();
                lynxFragment2.d2 = (in.swiggy.android.tejas.feature.irctc.a) w1Var7.Z1.get();
                lynxFragment2.e2 = (in.swiggy.android.tejas.feature.overlay.a) w1Var7.c9.get();
                lynxFragment2.f2 = (in.swiggy.android.deeplink.interfaces.a) w1Var7.V2.get();
                lynxFragment2.g2 = (in.swiggy.android.cappingsdk.b) w1Var7.U7.get();
                lynxFragment2.h2 = w1Var7.e0();
                lynxFragment2.i2 = (in.swiggy.android.utils.s) w1Var7.d9.get();
                w1Var7.t0();
                lynxFragment2.j2 = "1487664751476151";
                lynxFragment2.k2 = (in.swiggy.android.apputils.c0) w1Var7.s3.get();
                lynxFragment2.l2 = (in.swiggy.android.commons.remoteConfig.a) w1Var7.f40464i.get();
                lynxFragment2.m2 = (in.swiggy.android.mvvm.services.k) w1Var7.r.get();
                lynxFragment2.n2 = b();
                lynxFragment2.o2 = (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get();
                lynxFragment2.p2 = (in.swiggy.android.repositories.address.a) w1Var7.n.get();
                lynxFragment2.q2 = dagger.internal.b.a(w1Var7.e9);
                lynxFragment2.r2 = (in.swiggy.android.dataencryption.userdetails.g) w1Var7.P.get();
                lynxFragment2.s2 = (in.swiggy.android.feature.loyalty.a) w1Var7.G.get();
                lynxFragment2.t2 = (in.swiggy.android.swiggylocation.base.a) w1Var7.f40468m.get();
                lynxFragment2.u2 = a();
                lynxFragment2.v2 = (in.swiggy.android.instamart.repository.k) w1Var7.Y.get();
                lynxFragment2.x2 = (in.swiggy.android.repositories.cart.interfaces.c) w1Var7.W1.get();
                lynxFragment2.y2 = (in.swiggy.android.repositories.cart.interfaces.f) w1Var7.X1.get();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                LiteModeHalfCardFragment liteModeHalfCardFragment = (LiteModeHalfCardFragment) obj;
                liteModeHalfCardFragment.x1 = (dagger.android.c) ((m3) obj3).C0.get();
                liteModeHalfCardFragment.A1 = (u) eVar;
                break;
            case 20:
                LoginLimitErrorActivity loginLimitErrorActivity = (LoginLimitErrorActivity) obj;
                w1 w1Var9 = (w1) obj2;
                loginLimitErrorActivity.f27359i = (dagger.android.c) w1Var9.o5.get();
                loginLimitErrorActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var9.t.get();
                loginLimitErrorActivity.n = dagger.internal.b.a(w1Var9.N);
                loginLimitErrorActivity.o = dagger.internal.b.a(w1Var9.o);
                dagger.internal.b.a(w1Var9.Q);
                loginLimitErrorActivity.p = (SharedPreferences) w1Var9.f40459d.get();
                loginLimitErrorActivity.q = (in.swiggy.android.commons.utils.a) w1Var9.f40467l.get();
                loginLimitErrorActivity.r = w1Var9.M0();
                loginLimitErrorActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var9.E2.get();
                loginLimitErrorActivity.t = (IFeatureFlags) w1Var9.f40463h.get();
                loginLimitErrorActivity.u = dagger.internal.b.a(w1Var9.t);
                loginLimitErrorActivity.v = (dagger.b) w1Var9.x7.f27364a;
                loginLimitErrorActivity.F = (dagger.b) ((dagger.internal.c) obj3).f27364a;
                loginLimitErrorActivity.G = (dagger.b) ((dagger.internal.c) eVar).f27364a;
                loginLimitErrorActivity.H = (io.reactivex.processors.c) w1Var9.B8.get();
                loginLimitErrorActivity.I = new in.swiggy.android.commonapp.navigator.d(12);
                break;
            case 21:
                MenuV4CouponCardBottomSheetFragment menuV4CouponCardBottomSheetFragment = (MenuV4CouponCardBottomSheetFragment) obj;
                menuV4CouponCardBottomSheetFragment.x1 = (dagger.android.c) ((v2) obj3).R.get();
                menuV4CouponCardBottomSheetFragment.A1 = (g4) eVar;
                break;
            case 22:
                PocketHeroOfferPopUpFragment pocketHeroOfferPopUpFragment = (PocketHeroOfferPopUpFragment) obj;
                pocketHeroOfferPopUpFragment.N = (dagger.android.c) ((v2) obj3).R.get();
                pocketHeroOfferPopUpFragment.O = (g4) eVar;
                break;
            case 23:
                ProgressiveProfilingMenuBottomSheetFragment progressiveProfilingMenuBottomSheetFragment = (ProgressiveProfilingMenuBottomSheetFragment) obj;
                progressiveProfilingMenuBottomSheetFragment.x1 = (dagger.android.c) ((v2) obj2).R.get();
                progressiveProfilingMenuBottomSheetFragment.A1 = (f3) eVar;
                break;
            case 24:
                MenuV4CouponCardBottomSheetFragment menuV4CouponCardBottomSheetFragment2 = (MenuV4CouponCardBottomSheetFragment) obj;
                menuV4CouponCardBottomSheetFragment2.x1 = (dagger.android.c) ((l4) obj3).o.get();
                menuV4CouponCardBottomSheetFragment2.A1 = (g4) eVar;
                break;
            case 25:
                V2CustomizationHalfFragment v2CustomizationHalfFragment2 = (V2CustomizationHalfFragment) obj;
                v2CustomizationHalfFragment2.x1 = (dagger.android.c) ((l4) obj3).o.get();
                v2CustomizationHalfFragment2.A1 = (g4) eVar;
                w1 w1Var10 = (w1) obj2;
                v2CustomizationHalfFragment2.e2 = (IFeatureFlags) w1Var10.f40463h.get();
                v2CustomizationHalfFragment2.f2 = (in.swiggy.android.commons.utils.a) w1Var10.f40467l.get();
                break;
            case 26:
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment3 = (V2ProgressiveCustomizationFragment) obj;
                v2ProgressiveCustomizationFragment3.x1 = (dagger.android.c) ((l4) obj3).o.get();
                v2ProgressiveCustomizationFragment3.A1 = (g4) eVar;
                v2ProgressiveCustomizationFragment3.f2 = (in.swiggy.android.commons.utils.a) ((w1) obj2).f40467l.get();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                SingleStepCustomizationFragment singleStepCustomizationFragment3 = (SingleStepCustomizationFragment) obj;
                singleStepCustomizationFragment3.x1 = (dagger.android.c) ((l4) obj3).o.get();
                singleStepCustomizationFragment3.A1 = (g4) eVar;
                w1 w1Var11 = (w1) obj2;
                singleStepCustomizationFragment3.e2 = (IFeatureFlags) w1Var11.f40463h.get();
                singleStepCustomizationFragment3.h2 = (in.swiggy.android.commons.utils.a) w1Var11.f40467l.get();
                break;
            case 28:
                ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet3 = (ItemQuantityHalfCardBottomSheet) obj;
                itemQuantityHalfCardBottomSheet3.x1 = (dagger.android.c) ((v3) ((w3) obj3).D).get();
                itemQuantityHalfCardBottomSheet3.A1 = (g4) eVar;
                break;
            default:
                ((GroupOrderInteractionFragment) obj).V = (f3) eVar;
                break;
        }
    }

    public o3(w1 w1Var, j1 j1Var) {
        this.f40053a = 5;
        this.b = w1Var;
        this.f40054c = j1Var;
        this.f40055d = new k2(this, 19);
    }

    public o3(w1 w1Var, j1 j1Var, v2 v2Var, int i2) {
        this.f40053a = i2;
        switch (i2) {
            case 22:
                this.b = w1Var;
                this.f40054c = v2Var;
                this.f40055d = new g4(this, 2);
                break;
            case 23:
                this.b = v2Var;
                int i3 = 12;
                this.f40054c = new f3(w1Var, j1Var, this, 1, i3);
                this.f40055d = new f3(w1Var, j1Var, this, 0, i3);
                break;
            default:
                this.b = w1Var;
                this.f40054c = v2Var;
                this.f40055d = new g4(this, 0);
                break;
        }
    }

    public o3(w1 w1Var, s3 s3Var, int i2) {
        this.f40053a = i2;
        this.b = w1Var;
        this.f40054c = s3Var;
        switch (i2) {
            case 4:
                this.f40055d = new k2(this, 18);
                break;
            default:
                this.f40055d = new e0(4, this, w1Var, s3Var);
                break;
        }
    }

    public o3(w1 w1Var, w3 w3Var) {
        this.f40053a = 28;
        this.b = w1Var;
        this.f40054c = w3Var;
        this.f40055d = new g4(this, 9);
    }

    public o3(w1 w1Var, y3 y3Var, int i2) {
        this.f40053a = i2;
        this.b = w1Var;
        switch (i2) {
            case 12:
                this.f40054c = new f3(w1Var, y3Var, this, 1, 10);
                this.f40055d = new f3(w1Var, y3Var, this, 0, 10);
                break;
            default:
                this.f40054c = y3Var;
                this.f40055d = new k2(this, 21);
                break;
        }
    }

    public o3(w1 w1Var, y3 y3Var, int i2, boolean z) {
        this.f40053a = i2;
        this.b = w1Var;
        switch (i2) {
            case 11:
                int i3 = 9;
                this.f40054c = new f3(w1Var, y3Var, this, 1, i3);
                this.f40055d = new f3(w1Var, y3Var, this, 0, i3);
                break;
            default:
                this.f40054c = y3Var;
                this.f40055d = new k2(this, 22);
                break;
        }
    }

    public o3(w1 w1Var, z3 z3Var, int i2) {
        this.f40053a = i2;
        this.b = w1Var;
        this.f40054c = z3Var;
        switch (i2) {
            case 1:
                this.f40055d = new k2(this, 14);
                break;
            case 2:
                this.f40055d = new u(w1Var, 15);
                break;
            default:
                this.f40055d = new k2(this, 13);
                break;
        }
    }

    public o3(w1 w1Var, z3 z3Var, int i2, boolean z) {
        this.f40053a = i2;
        this.b = w1Var;
        this.f40054c = z3Var;
        switch (i2) {
            case 14:
                this.f40055d = new k2(this, 27);
                break;
            case 15:
                this.f40055d = new k2(this, 28);
                break;
            case 16:
                this.f40055d = new k2(this, 29);
                break;
            default:
                this.f40055d = new k2(this, 25);
                break;
        }
    }

    public o3(w1 w1Var, n4 n4Var) {
        this.f40053a = 29;
        this.b = w1Var;
        this.f40054c = new f3(w1Var, n4Var, this, 1, 14);
        this.f40055d = new f3(w1Var, n4Var, this, 0, 14);
    }

    public o3(w1 w1Var, n4 n4Var, l4 l4Var, int i2) {
        this.f40053a = i2;
        this.b = w1Var;
        this.f40054c = l4Var;
        switch (i2) {
            case 25:
                this.f40055d = new g4(this, 5);
                break;
            case 26:
                this.f40055d = new g4(this, 7);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                this.f40055d = new g4(this, 8);
                break;
            default:
                this.f40055d = new g4(this, 3);
                break;
        }
    }

    public o3(w1 w1Var, l lVar) {
        this.f40053a = 18;
        this.b = w1Var;
        this.f40054c = lVar;
        this.f40055d = new com.bureau.backendconfig.di.c(14, w1Var, this);
    }

    public o3(w1 w1Var, m3 m3Var, int i2) {
        this.f40053a = i2;
        switch (i2) {
            case 17:
                this.b = w1Var;
                this.f40054c = m3Var;
                this.f40055d = new com.bureau.backendconfig.di.c(13, w1Var, this);
                break;
            case 18:
            default:
                this.b = w1Var;
                this.f40054c = m3Var;
                this.f40055d = new k2(this, 23);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                this.b = w1Var;
                this.f40054c = m3Var;
                this.f40055d = new u(w1Var, 17);
                break;
        }
    }

    public o3(w1 w1Var, y1 y1Var) {
        this.f40053a = 7;
        this.b = w1Var;
        this.f40054c = y1Var;
        this.f40055d = new k2(this, 20);
    }
}
