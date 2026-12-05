package in.swiggy.android.swiggylynx.ui;

import android.content.SharedPreferences;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.swiggylynx.plugin.overlayplugin.OverlayOpenResponsePayload;
import in.swiggy.android.swiggylynx.plugin.restempathy.RestEmpathyResponsePayload;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class x {
    /* JADX WARN: Code duplicated, block: B:39:0x017b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0203  */
    /* JADX WARN: Code duplicated, block: B:44:0x0210  */
    /* JADX WARN: Code duplicated, block: B:46:0x022d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0245  */
    /* JADX WARN: Code duplicated, block: B:50:0x0249  */
    /* JADX WARN: Code duplicated, block: B:52:0x026f  */
    /* JADX WARN: Code duplicated, block: B:54:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:56:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:58:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:60:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:62:0x0313  */
    /* JADX WARN: Code duplicated, block: B:64:0x0319  */
    /* JADX WARN: Code duplicated, block: B:66:0x031f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0325  */
    /* JADX WARN: Code duplicated, block: B:70:0x032b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0331  */
    /* JADX WARN: Code duplicated, block: B:74:0x0337  */
    /* JADX WARN: Code duplicated, block: B:76:0x033b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0341  */
    /* JADX WARN: Code duplicated, block: B:80:0x0347  */
    public static final void a(LynxActivity lynxActivity, ArrayList arrayList, WebView webView, io.reactivex.processors.c cVar, Map map, in.swiggy.android.cappingsdk.b bVar, String str, String str2, ArrayList arrayList2, in.swiggy.android.commons.remoteConfig.a aVar, in.swiggy.android.repositories.address.a aVar2, Function0 function0, d dVar, d dVar2, in.swiggy.android.repositories.cart.interfaces.c cVar2, in.swiggy.android.repositories.cart.interfaces.f fVar) {
        in.swiggy.android.instamart.repository.k kVar;
        LynxPluginHelperKt$createImCartCloseCallback$1 lynxPluginHelperKt$createImCartCloseCallback$1;
        SharedPreferences sharedPreferencesF1;
        String str3;
        in.swiggy.android.swiggylynx.plugin.tns.c cVarA;
        in.swiggy.android.swiggylynx.plugin.addressSorting.d dVar3;
        IFeatureFlags iFeatureFlagsK0;
        in.swiggy.android.swiggylynx.plugin.addressSorting.c cVar3;
        in.swiggy.android.dependencyconfig.g gVarT0;
        io.reactivex.disposables.a aVarK1;
        in.swiggy.android.repositories.interfaces.a aVarS1;
        in.swiggy.android.swiggylynx.headers.b bVar2;
        in.swiggy.android.feature.ozone.a aVar3;
        in.swiggy.android.commons.ozone.a aVar4;
        io.reactivex.processors.a aVar5;
        dagger.a aVar6;
        in.swiggy.android.swiggylynx.plugin.dinersCart.g gVar;
        in.swiggy.koordinates.compass.core.b bVarN0;
        in.swiggy.android.analytics.newrelic.b bVarY0;
        in.swiggy.android.dependencyconfig.g gVarT1;
        dagger.a aVar7;
        in.swiggy.android.swiggylynx.plugin.dinersCart.i iVar;
        IFeatureFlags iFeatureFlagsK1;
        dagger.a aVar8;
        in.swiggy.android.swiggylynx.plugin.dinersCart.b bVar3;
        dagger.a aVar9;
        map.getClass();
        bVar.getClass();
        in.swiggy.android.deeplink.c cVarJ0 = lynxActivity.J0();
        in.swiggy.android.repositories.interfaces.a aVarS2 = lynxActivity.s1();
        in.swiggy.koordinates.compass.core.b bVarN1 = lynxActivity.N0();
        in.swiggy.android.analytics.impl.a aVar10 = lynxActivity.w;
        if (aVar10 == null) {
            Intrinsics.l("mSwiggyEventLogger");
            throw null;
        }
        SharedPreferences sharedPreferencesF2 = lynxActivity.f1();
        in.swiggy.android.commons.utils.contextservice.c cVarH0 = lynxActivity.H0();
        in.swiggy.android.navigation.a aVarW0 = lynxActivity.W0();
        LynxPluginHelperKt$initCorePlugin$plugin$1 lynxPluginHelperKt$initCorePlugin$plugin$1 = new LynxPluginHelperKt$initCorePlugin$plugin$1(0, lynxActivity, LynxActivity.class, "onPluginClose", "onPluginClose()V", 0);
        IFoodCartMetadataService iFoodCartMetadataService = lynxActivity.s;
        if (iFoodCartMetadataService == null) {
            Intrinsics.l("foodCartMetadataService");
            throw null;
        }
        String str4 = lynxActivity.G2;
        if (str4 == null) {
            Intrinsics.l("webFlow");
            throw null;
        }
        String strR1 = lynxActivity.r1();
        io.reactivex.disposables.a aVarK2 = lynxActivity.k1();
        in.swiggy.android.repositories.saveablecontexts.g gVar2 = lynxActivity.B;
        if (gVar2 == null) {
            Intrinsics.l("userLocationManager");
            throw null;
        }
        String str5 = lynxActivity.R2;
        String str6 = lynxActivity.S2;
        String str7 = lynxActivity.U2;
        in.swiggy.android.dependencyconfig.g gVarT2 = lynxActivity.T0();
        in.swiggy.android.repositories.interfaces.b bVarU1 = lynxActivity.u1();
        in.swiggy.android.analytics.newrelic.b bVarY1 = lynxActivity.Y0();
        com.google.net.cronet.okhttptransport.b bVar4 = lynxActivity.O;
        if (bVar4 == null) {
            Intrinsics.l("crossPollinationDataManager");
            throw null;
        }
        in.swiggy.android.swiggylynx.state.b bVarI1 = lynxActivity.i1();
        in.swiggy.android.commons.utils.a aVarE0 = lynxActivity.E0();
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lynxActivity);
        in.swiggy.android.feature.ozone.a aVar11 = lynxActivity.R;
        if (aVar11 == null) {
            Intrinsics.l("ozoneStorageManager");
            throw null;
        }
        IFeatureFlags iFeatureFlagsK2 = lynxActivity.K0();
        String strA1 = lynxActivity.a1();
        boolean zW = ((in.swiggy.android.discovery.datamanager.c) lynxActivity.d1()).w();
        boolean zC = ((in.swiggy.android.discovery.datamanager.c) lynxActivity.d1()).C();
        androidx.camera.view.c cVar4 = lynxActivity.U;
        if (cVar4 == null) {
            Intrinsics.l("imLynxUtils");
            throw null;
        }
        dagger.a aVar12 = (dagger.a) cVar4.f1980f;
        in.swiggy.android.utils.s sVar = lynxActivity.b2;
        if (sVar == null) {
            Intrinsics.l("launcherIconsUtility");
            throw null;
        }
        in.swiggy.android.permission.b bVar5 = lynxActivity.s2;
        in.swiggy.android.permission.b bVar6 = lynxActivity.t2;
        in.swiggy.android.permission.b bVar7 = lynxActivity.y2;
        c0 c0Var = lynxActivity.d2;
        if (c0Var == null) {
            Intrinsics.l("swiggyDataSourceHandler");
            throw null;
        }
        in.swiggy.android.searchresults.guidedsearch.d dVar4 = lynxActivity.f2;
        if (dVar4 == null) {
            Intrinsics.l("r1FinalAddressUtil");
            throw null;
        }
        in.swiggy.android.permission.b bVar8 = lynxActivity.x2;
        in.swiggy.android.discovery.datamanager.c cVar5 = (in.swiggy.android.discovery.datamanager.c) lynxActivity.d1();
        String strC = cVar5.b.c(cVar5.p());
        strC.getClass();
        in.swiggy.android.dataencryption.userdetails.g gVar3 = lynxActivity.i2;
        if (gVar3 == null) {
            Intrinsics.l("userDetailsUseCase");
            throw null;
        }
        in.swiggy.android.swiggylocation.base.a aVar13 = lynxActivity.k2;
        if (aVar13 == null) {
            Intrinsics.l("addressPresentation");
            throw null;
        }
        in.swiggy.android.instamart.repository.k kVar2 = lynxActivity.T;
        if (kVar2 == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        if (lynxActivity.O2 && lynxActivity.P2) {
            kVar = kVar2;
            if (com.facebook.appevents.j.O(lynxActivity.K0().getValue("android_im_cart_location_change_refresh_enabled"), com.facebook.appevents.j.O("true", false))) {
                lynxPluginHelperKt$createImCartCloseCallback$1 = new LynxPluginHelperKt$createImCartCloseCallback$1(0, lynxActivity, LynxActivity.class, "tryRedirectImCartToHome", "tryRedirectImCartToHome$swiggylynx()Z", 0);
            }
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i(lynxActivity, cVarJ0, webView, aVarS2, bVarN1, aVar10, LynxActivity.class, sharedPreferencesF2, cVarH0, aVarW0, lynxActivity, lynxPluginHelperKt$initCorePlugin$plugin$1, null, iFoodCartMetadataService, str4, null, strR1, aVarK2, gVar2, str5, str6, str7, gVarT2, bVarU1, bVarY1, bVar4, bVarI1, null, cVar, aVarE0, lifecycleScope, aVar11, iFeatureFlagsK2, str2, null, map, dVar, str, strA1, zW, zC, strC, arrayList2, aVar12, sVar, bVar5, bVar6, bVar7, c0Var, aVar, dVar4, bVar8, aVar2, function0, gVar3, aVar13, dVar2, kVar, cVar2, fVar, null, null, lynxPluginHelperKt$createImCartCloseCallback$1, 268435456, 1610612744));
            sharedPreferencesF1 = lynxActivity.f1();
            str3 = lynxActivity.p0;
            if (str3 != null) {
                Intrinsics.l("facebookAppId");
                throw null;
            }
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.d(lynxActivity, sharedPreferencesF1, str3));
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.addressplugin.d(lynxActivity, lynxActivity.N0(), lynxActivity.T0(), false, null, lynxActivity.y2));
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.contactsplugin.d(lynxActivity, lynxActivity.T0(), lynxActivity.z2, lynxActivity.S0()));
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.groupcart.b(lynxActivity.T0(), lynxActivity));
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.submitfeedback.d(lynxActivity, lynxActivity.J0(), new LynxPluginHelperKt$initCorePlugin$1(1, lynxActivity, LynxActivity.class, "onSubmitFeedback", "onSubmitFeedback(Ljava/lang/String;)V", 0)));
            in.swiggy.android.swiggylynx.plugin.tns.a aVar14 = in.swiggy.android.swiggylynx.plugin.tns.b.Companion;
            IFeatureFlags iFeatureFlagsK3 = lynxActivity.K0();
            SharedPreferences sharedPreferencesF3 = lynxActivity.f1();
            in.swiggy.koordinates.compass.core.b bVarN2 = lynxActivity.N0();
            in.swiggy.android.commons.utils.contextservice.c cVarH1 = lynxActivity.H0();
            aVar14.getClass();
            cVarA = in.swiggy.android.swiggylynx.plugin.tns.a.a(iFeatureFlagsK3, sharedPreferencesF3, bVarN2, cVarH1);
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
            dVar3 = in.swiggy.android.swiggylynx.plugin.addressSorting.e.Companion;
            iFeatureFlagsK0 = lynxActivity.K0();
            cVar3 = lynxActivity.V1;
            if (cVar3 != null) {
                Intrinsics.l("addressSortingPluginMapper");
                throw null;
            }
            dVar3.getClass();
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.addressSorting.a(iFeatureFlagsK0, cVar3));
            gVarT0 = lynxActivity.T0();
            aVarK1 = lynxActivity.k1();
            aVarS1 = lynxActivity.s1();
            bVar2 = lynxActivity.v;
            if (bVar2 != null) {
                Intrinsics.l("defaultHeaders");
                throw null;
            }
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.loginplugin.d(lynxActivity, gVarT0, aVarK1, aVarS1, bVar2));
            aVar3 = lynxActivity.R;
            if (aVar3 != null) {
                Intrinsics.l("ozoneStorageManager");
                throw null;
            }
            aVar4 = lynxActivity.S;
            if (aVar4 != null) {
                Intrinsics.l("ozoneTokenFetchAndRefreshManager");
                throw null;
            }
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.ozone.d(aVar3, aVar4, lynxActivity));
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.frequencyCapping.b(bVar));
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.dynamicXPWP.a(lynxActivity.f1(), lynxActivity.u1()));
            aVar5 = lynxActivity.I;
            if (aVar5 != null) {
                Intrinsics.l("quizFeedback");
                throw null;
            }
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.quizplugin.d(aVar5, lynxActivity, lynxActivity.W0(), new d(lynxActivity, 16)));
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.overlayplugin.d(new OverlayOpenResponsePayload(lynxActivity.c1().d(), lynxActivity.c1().e(), lynxActivity.c1().a()), new d(lynxActivity, 17), new e(lynxActivity, 2)));
            aVar6 = lynxActivity.W;
            if (aVar6 != null) {
                Intrinsics.l("eventsCartUtil");
                throw null;
            }
            Object obj = aVar6.get();
            obj.getClass();
            gVar = (in.swiggy.android.swiggylynx.plugin.dinersCart.g) obj;
            bVarN0 = lynxActivity.N0();
            bVarY0 = lynxActivity.Y0();
            gVarT1 = lynxActivity.T0();
            aVar7 = lynxActivity.X;
            if (aVar7 != null) {
                Intrinsics.l("menuConfigStore");
                throw null;
            }
            Object obj2 = aVar7.get();
            obj2.getClass();
            iVar = (in.swiggy.android.swiggylynx.plugin.dinersCart.i) obj2;
            iFeatureFlagsK1 = lynxActivity.K0();
            aVar8 = lynxActivity.Y;
            if (aVar8 != null) {
                Intrinsics.l("digitalMenuRefreshSignal");
                throw null;
            }
            Object obj3 = aVar8.get();
            obj3.getClass();
            bVar3 = (in.swiggy.android.swiggylynx.plugin.dinersCart.b) obj3;
            aVar9 = lynxActivity.Z;
            if (aVar9 != null) {
                Intrinsics.l("digitalMenuPinSync");
                throw null;
            }
            Object obj4 = aVar9.get();
            obj4.getClass();
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.dinersCart.d(lynxActivity, gVar, bVarN0, bVarY0, gVarT1, iVar, iFeatureFlagsK1, bVar3, (in.swiggy.android.swiggylynx.plugin.dinersCart.a) obj4));
        }
        kVar = kVar2;
        lynxPluginHelperKt$createImCartCloseCallback$1 = null;
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i(lynxActivity, cVarJ0, webView, aVarS2, bVarN1, aVar10, LynxActivity.class, sharedPreferencesF2, cVarH0, aVarW0, lynxActivity, lynxPluginHelperKt$initCorePlugin$plugin$1, null, iFoodCartMetadataService, str4, null, strR1, aVarK2, gVar2, str5, str6, str7, gVarT2, bVarU1, bVarY1, bVar4, bVarI1, null, cVar, aVarE0, lifecycleScope, aVar11, iFeatureFlagsK2, str2, null, map, dVar, str, strA1, zW, zC, strC, arrayList2, aVar12, sVar, bVar5, bVar6, bVar7, c0Var, aVar, dVar4, bVar8, aVar2, function0, gVar3, aVar13, dVar2, kVar, cVar2, fVar, null, null, lynxPluginHelperKt$createImCartCloseCallback$1, 268435456, 1610612744));
        sharedPreferencesF1 = lynxActivity.f1();
        str3 = lynxActivity.p0;
        if (str3 != null) {
            Intrinsics.l("facebookAppId");
            throw null;
        }
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.d(lynxActivity, sharedPreferencesF1, str3));
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.addressplugin.d(lynxActivity, lynxActivity.N0(), lynxActivity.T0(), false, null, lynxActivity.y2));
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.contactsplugin.d(lynxActivity, lynxActivity.T0(), lynxActivity.z2, lynxActivity.S0()));
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.groupcart.b(lynxActivity.T0(), lynxActivity));
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.submitfeedback.d(lynxActivity, lynxActivity.J0(), new LynxPluginHelperKt$initCorePlugin$1(1, lynxActivity, LynxActivity.class, "onSubmitFeedback", "onSubmitFeedback(Ljava/lang/String;)V", 0)));
        in.swiggy.android.swiggylynx.plugin.tns.a aVar15 = in.swiggy.android.swiggylynx.plugin.tns.b.Companion;
        IFeatureFlags iFeatureFlagsK4 = lynxActivity.K0();
        SharedPreferences sharedPreferencesF4 = lynxActivity.f1();
        in.swiggy.koordinates.compass.core.b bVarN3 = lynxActivity.N0();
        in.swiggy.android.commons.utils.contextservice.c cVarH2 = lynxActivity.H0();
        aVar15.getClass();
        cVarA = in.swiggy.android.swiggylynx.plugin.tns.a.a(iFeatureFlagsK4, sharedPreferencesF4, bVarN3, cVarH2);
        if (cVarA != null) {
            arrayList.add(cVarA);
        }
        dVar3 = in.swiggy.android.swiggylynx.plugin.addressSorting.e.Companion;
        iFeatureFlagsK0 = lynxActivity.K0();
        cVar3 = lynxActivity.V1;
        if (cVar3 != null) {
            Intrinsics.l("addressSortingPluginMapper");
            throw null;
        }
        dVar3.getClass();
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.addressSorting.a(iFeatureFlagsK0, cVar3));
        gVarT0 = lynxActivity.T0();
        aVarK1 = lynxActivity.k1();
        aVarS1 = lynxActivity.s1();
        bVar2 = lynxActivity.v;
        if (bVar2 != null) {
            Intrinsics.l("defaultHeaders");
            throw null;
        }
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.loginplugin.d(lynxActivity, gVarT0, aVarK1, aVarS1, bVar2));
        aVar3 = lynxActivity.R;
        if (aVar3 != null) {
            Intrinsics.l("ozoneStorageManager");
            throw null;
        }
        aVar4 = lynxActivity.S;
        if (aVar4 != null) {
            Intrinsics.l("ozoneTokenFetchAndRefreshManager");
            throw null;
        }
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.ozone.d(aVar3, aVar4, lynxActivity));
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.frequencyCapping.b(bVar));
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.dynamicXPWP.a(lynxActivity.f1(), lynxActivity.u1()));
        aVar5 = lynxActivity.I;
        if (aVar5 != null) {
            Intrinsics.l("quizFeedback");
            throw null;
        }
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.quizplugin.d(aVar5, lynxActivity, lynxActivity.W0(), new d(lynxActivity, 16)));
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.overlayplugin.d(new OverlayOpenResponsePayload(lynxActivity.c1().d(), lynxActivity.c1().e(), lynxActivity.c1().a()), new d(lynxActivity, 17), new e(lynxActivity, 2)));
        aVar6 = lynxActivity.W;
        if (aVar6 != null) {
            Intrinsics.l("eventsCartUtil");
            throw null;
        }
        Object obj5 = aVar6.get();
        obj5.getClass();
        gVar = (in.swiggy.android.swiggylynx.plugin.dinersCart.g) obj5;
        bVarN0 = lynxActivity.N0();
        bVarY0 = lynxActivity.Y0();
        gVarT1 = lynxActivity.T0();
        aVar7 = lynxActivity.X;
        if (aVar7 != null) {
            Intrinsics.l("menuConfigStore");
            throw null;
        }
        Object obj6 = aVar7.get();
        obj6.getClass();
        iVar = (in.swiggy.android.swiggylynx.plugin.dinersCart.i) obj6;
        iFeatureFlagsK1 = lynxActivity.K0();
        aVar8 = lynxActivity.Y;
        if (aVar8 != null) {
            Intrinsics.l("digitalMenuRefreshSignal");
            throw null;
        }
        Object obj7 = aVar8.get();
        obj7.getClass();
        bVar3 = (in.swiggy.android.swiggylynx.plugin.dinersCart.b) obj7;
        aVar9 = lynxActivity.Z;
        if (aVar9 != null) {
            Intrinsics.l("digitalMenuPinSync");
            throw null;
        }
        Object obj8 = aVar9.get();
        obj8.getClass();
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.dinersCart.d(lynxActivity, gVar, bVarN0, bVarY0, gVarT1, iVar, iFeatureFlagsK1, bVar3, (in.swiggy.android.swiggylynx.plugin.dinersCart.a) obj8));
    }

    public static final void b(LynxActivity lynxActivity, String str, ArrayList arrayList, String str2) {
        str.getClass();
        str2.getClass();
        SharedPreferences sharedPreferencesF1 = lynxActivity.f1();
        in.swiggy.android.analytics.impl.a aVar = lynxActivity.w;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventLogger");
            throw null;
        }
        in.swiggy.android.navigation.a aVarW0 = lynxActivity.W0();
        in.swiggy.koordinates.compass.core.b bVarN0 = lynxActivity.N0();
        in.swiggy.android.repositories.interfaces.a aVarS1 = lynxActivity.s1();
        io.reactivex.disposables.a aVarK1 = lynxActivity.k1();
        in.swiggy.android.swiggylynx.headers.b bVar = lynxActivity.v;
        if (bVar == null) {
            Intrinsics.l("defaultHeaders");
            throw null;
        }
        in.swiggy.android.analytics.newrelic.b bVarY0 = lynxActivity.Y0();
        ICartServiceProvider iCartServiceProvider = lynxActivity.r;
        if (iCartServiceProvider == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        IFoodCartMetadataService iFoodCartMetadataService = lynxActivity.s;
        if (iFoodCartMetadataService == null) {
            Intrinsics.l("foodCartMetadataService");
            throw null;
        }
        ICartService lastInteractedCartService$default = CartServiceProviderExtensionsKt.getLastInteractedCartService$default(iCartServiceProvider, iFoodCartMetadataService, (String) null, 2, (Object) null);
        androidx.camera.view.c cVar = lynxActivity.U;
        if (cVar == null) {
            Intrinsics.l("imLynxUtils");
            throw null;
        }
        in.swiggy.android.permission.b bVar2 = lynxActivity.w2;
        in.swiggy.android.swiggylocation.base.a aVar2 = lynxActivity.k2;
        if (aVar2 != null) {
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.dash.c(lynxActivity, lynxActivity, sharedPreferencesF1, aVar, aVarW0, bVarN0, aVarS1, aVarK1, bVar, str, bVarY0, lastInteractedCartService$default, cVar, bVar2, str2, aVar2, lynxActivity.T0()));
        } else {
            Intrinsics.l("addressPresentation");
            throw null;
        }
    }

    public static final void c(LynxActivity lynxActivity, String str, ArrayList arrayList, io.reactivex.disposables.a aVar, in.swiggy.android.dataencryption.userdetails.g gVar) {
        aVar.getClass();
        in.swiggy.android.repositories.interfaces.a aVarS1 = lynxActivity.s1();
        in.swiggy.android.analytics.newrelic.b bVarY0 = lynxActivity.Y0();
        SharedPreferences sharedPreferencesF1 = lynxActivity.f1();
        in.swiggy.android.payment.utility.inappupi.a aVar2 = lynxActivity.p;
        if (aVar2 == null) {
            Intrinsics.l("inAppUPIManager");
            throw null;
        }
        com.google.android.play.core.integrity.d dVar = lynxActivity.c0;
        if (dVar == null) {
            Intrinsics.l("juspayAnalyticsHandler");
            throw null;
        }
        in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.e eVar = new in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.e(lynxActivity, aVarS1, bVarY0, sharedPreferencesF1, aVar2, dVar, lynxActivity.K0());
        in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.utility.c cVar = new in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.utility.c(aVar, lynxActivity, lynxActivity.Y0(), lynxActivity.f1());
        in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.d dVar2 = new in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.d(lynxActivity.f1(), eVar, aVar);
        SharedPreferences sharedPreferencesF2 = lynxActivity.f1();
        in.swiggy.android.payment.utility.inappupi.a aVar3 = lynxActivity.p;
        if (aVar3 == null) {
            Intrinsics.l("inAppUPIManager");
            throw null;
        }
        in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.d dVar3 = new in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.d(sharedPreferencesF2, eVar, aVar3, aVar);
        ICartServiceProvider iCartServiceProvider = lynxActivity.r;
        if (iCartServiceProvider == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        IFoodCartMetadataService iFoodCartMetadataService = lynxActivity.s;
        if (iFoodCartMetadataService == null) {
            Intrinsics.l("foodCartMetadataService");
            throw null;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getLastInteractedCartService$default(iCartServiceProvider, iFoodCartMetadataService, (String) null, 2, (Object) null).getCart();
        cart.getClass();
        in.swiggy.android.analytics.impl.a aVar4 = lynxActivity.w;
        if (aVar4 == null) {
            Intrinsics.l("mSwiggyEventLogger");
            throw null;
        }
        SharedPreferences sharedPreferencesF3 = lynxActivity.f1();
        in.swiggy.android.analytics.newrelic.b bVarY1 = lynxActivity.Y0();
        in.swiggy.android.navigation.a aVarW0 = lynxActivity.W0();
        in.swiggy.android.deeplink.c cVarJ0 = lynxActivity.J0();
        in.swiggy.android.dash.postorder.a aVar5 = lynxActivity.J;
        if (aVar5 == null) {
            Intrinsics.l("dashPostHandler");
            throw null;
        }
        in.swiggy.android.dash.postorder.c cVar2 = lynxActivity.K;
        if (cVar2 == null) {
            Intrinsics.l("instamaxPostOrderHandler");
            throw null;
        }
        in.swiggy.android.dash.postorder.b bVar = lynxActivity.L;
        if (bVar == null) {
            Intrinsics.l("insanelygoodPostOrderHandler");
            throw null;
        }
        in.swiggy.android.accounts.fragmentservices.impl.e eVar2 = lynxActivity.M;
        if (eVar2 == null) {
            Intrinsics.l("giftingPostOrderHandler");
            throw null;
        }
        String strR1 = lynxActivity.r1();
        in.swiggy.android.repositories.interfaces.a aVarS2 = lynxActivity.s1();
        in.swiggy.android.tejas.feature.irctc.a aVar6 = lynxActivity.X1;
        if (aVar6 == null) {
            Intrinsics.l("irctcDataProvider");
            throw null;
        }
        c0 c0Var = lynxActivity.d2;
        if (c0Var == null) {
            Intrinsics.l("swiggyDataSourceHandler");
            throw null;
        }
        ICartServiceProvider iCartServiceProvider2 = lynxActivity.r;
        if (iCartServiceProvider2 == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.d dVar4 = new in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.d(lynxActivity, str, cart, aVar, aVar4, sharedPreferencesF3, bVarY1, aVarW0, null, false, cVarJ0, lynxActivity, aVar5, cVar2, bVar, eVar2, strR1, aVarS2, aVar6, c0Var, iCartServiceProvider2, new LynxPluginHelperKt$initPaymentPlugin$paymentCorePlugin$1(1, lynxActivity, LynxActivity.class, "triggerInAppRating", "triggerInAppRating(Z)V", 0), null, lynxActivity.E0(), lynxActivity.K0(), null, 33554432);
        in.swiggy.android.swiggylynx.plugin.payment.upiplugin.d dVar5 = new in.swiggy.android.swiggylynx.plugin.payment.upiplugin.d(lynxActivity, lynxActivity.f1(), lynxActivity.Y0(), false, null, lynxActivity.u1(), LifecycleOwnerKt.getLifecycleScope(lynxActivity));
        in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.b bVar2 = new in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.b(cVar, lynxActivity.f1(), lynxActivity.Y0());
        in.swiggy.android.swiggylynx.plugin.payment.phonepeplugin.d dVar6 = new in.swiggy.android.swiggylynx.plugin.payment.phonepeplugin.d(lynxActivity, lynxActivity.Y0(), false, null);
        in.swiggy.android.swiggylynx.plugin.payment.walletplugin.f fVar = new in.swiggy.android.swiggylynx.plugin.payment.walletplugin.f(lynxActivity, lynxActivity, lynxActivity.f1(), lynxActivity.Y0(), gVar, lynxActivity.K0());
        arrayList.add(dVar4);
        arrayList.add(dVar5);
        arrayList.add(dVar2);
        arrayList.add(dVar3);
        arrayList.add(bVar2);
        arrayList.add(dVar6);
        arrayList.add(fVar);
    }

    public static final void d(RestEmpathyResponsePayload restEmpathyResponsePayload, ArrayList arrayList) {
        restEmpathyResponsePayload.getClass();
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.restempathy.c(restEmpathyResponsePayload));
    }

    public static void e(SwiggyLynxWebView swiggyLynxWebView) {
        if (swiggyLynxWebView != null) {
            swiggyLynxWebView.evaluateJavascript("window.localStorage.setItem('__test_get_cart__','true');", null);
        }
    }
}
