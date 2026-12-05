package in.swiggy.android.mvvm.home.viewmodel;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.r1;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.mvvm.home.d1;
import in.swiggy.android.mvvm.home.f1;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57817a;
    public final /* synthetic */ w b;

    public /* synthetic */ b(w wVar, int i2) {
        this.f57817a = i2;
        this.b = wVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zP;
        int i2 = this.f57817a;
        String str = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        int i3 = 0;
        w wVar = this.b;
        switch (i2) {
            case 0:
                ObservableField observableField = wVar.W3;
                d1 d1VarR4 = wVar.R4();
                in.swiggy.android.commons.utils.contextservice.c cVarD4 = wVar.D4();
                in.swiggy.android.mvvm.services.k kVarK5 = wVar.k5();
                dagger.a aVar = wVar.S4;
                if (aVar == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                Object obj = wVar.a5().get();
                obj.getClass();
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) obj;
                in.swiggy.android.apputils.bottombar.d dVarW4 = wVar.w4();
                dagger.a aVar3 = wVar.T2;
                if (aVar3 == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                dagger.a aVar4 = wVar.U2;
                if (aVar4 == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                dagger.a aVar5 = wVar.K2;
                if (aVar5 != null) {
                    return new in.swiggy.android.feature.dbbpopup.provider.f(observableField, d1VarR4, cVarD4, kVarK5, aVar, aVar2, dVarW4, aVar3, aVar4, aVar5, wVar.g5(), wVar.d5(), new HomeActivityViewModel$bottomBarPopupProvider$2$1(wVar));
                }
                Intrinsics.l("bottomBarPopupDataManager");
                throw null;
            case 1:
                w wVar2 = this.b;
                dagger.a aVar6 = wVar2.f57863i;
                s sVar = new s(wVar2);
                Object obj2 = wVar2.a5().get();
                obj2.getClass();
                in.swiggy.android.overlays.trackCrouton.analytics.a aVar7 = new in.swiggy.android.overlays.trackCrouton.analytics.a((in.swiggy.android.analytics.interfaces.a) obj2, "ux4-home-page");
                HomeActivityViewModel$trackCroutonViewModel$2$2 homeActivityViewModel$trackCroutonViewModel$2$2 = new HomeActivityViewModel$trackCroutonViewModel$2$2(1, wVar2, w.class, "onTrackCroutonClick", "onTrackCroutonClick(Lin/swiggy/android/overlays/trackCrouton/dataSource/TrackCrouton;)V", 0);
                boolean zH0 = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) wVar2.m4().get())).a());
                dagger.a aVar8 = wVar2.o3;
                if (aVar8 == null) {
                    Intrinsics.l("croutonProvider");
                    throw null;
                }
                in.swiggy.android.overlays.trackCrouton.e eVar = new in.swiggy.android.overlays.trackCrouton.e(aVar6, sVar, aVar7, homeActivityViewModel$trackCroutonViewModel$2$2, zH0, (in.swiggy.android.croutonFramework.a) aVar8.get(), 48);
                dagger.a aVar9 = wVar2.Z1;
                if (aVar9 != null) {
                    ((dagger.b) aVar9.get()).injectMembers(eVar);
                    return eVar;
                }
                Intrinsics.l("trackCroutonViewModelInjector");
                throw null;
            case 2:
                wVar.G4();
                k0 k0Var = new k0(true, "ux4-home-page", true, wVar.v4, wVar.w4, wVar.r4, 192);
                dagger.a aVar10 = wVar.Y1;
                if (aVar10 == null) {
                    Intrinsics.l("viewCartViewModelInjector");
                    throw null;
                }
                ((dagger.b) aVar10.get()).injectMembers(k0Var);
                k0Var.c1.f(true);
                return k0Var;
            case 3:
                in.swiggy.android.mvvm.viewmodels.a0 a0Var = new in.swiggy.android.mvvm.viewmodels.a0(wVar, wVar.R4(), wVar.V3);
                dagger.a aVar11 = wVar.c2;
                if (aVar11 != null) {
                    ((dagger.b) aVar11.get()).injectMembers(a0Var);
                    return a0Var;
                }
                Intrinsics.l("paymentCroutonViewModelInjector");
                throw null;
            case 4:
                in.swiggy.android.mvvm.viewmodels.c cVar = new in.swiggy.android.mvvm.viewmodels.c(wVar, wVar.R4());
                dagger.a aVar12 = wVar.d2;
                if (aVar12 == null) {
                    Intrinsics.l("badFoodCroutonViewModelInjector");
                    throw null;
                }
                ((dagger.b) aVar12.get()).injectMembers(cVar);
                wVar.A3.f(true);
                return cVar;
            case 5:
                String value = wVar.L4().getValue("android_cart_crouton_over_track_enabled");
                if (value != null) {
                    str = value;
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(str, false));
            case 6:
                dagger.a aVarA5 = wVar.a5();
                kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(wVar);
                io.reactivex.disposables.a aVar13 = wVar.V3;
                in.swiggy.android.deeplink.interfaces.b bVar = wVar.g5;
                if (bVar == null) {
                    Intrinsics.l("deeplinkPreProcessor");
                    throw null;
                }
                MutableLiveData mutableLiveData = wVar.g4;
                dagger.a aVarD5 = wVar.d5();
                in.swiggy.android.splashcommon.b bVar2 = wVar.F;
                if (bVar2 == null) {
                    Intrinsics.l("splashRevampUseCase");
                    throw null;
                }
                c0 c0Var = new c0(aVarA5, viewModelScope, aVar13, bVar, mutableLiveData, aVarD5, bVar2, wVar.Q4(), new b(wVar, 23));
                dagger.a aVar14 = wVar.b2;
                if (aVar14 != null) {
                    ((dagger.b) aVar14.get()).injectMembers(c0Var);
                    return c0Var;
                }
                Intrinsics.l("homePageRevampStaticLayoutViewModelInjector");
                throw null;
            case 7:
                in.swiggy.android.feature.featureFlags.v2.usecase.b bVar3 = new in.swiggy.android.feature.featureFlags.v2.usecase.b(wVar.w2, ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) wVar.m4().get())).a(), wVar.a5(), new i(wVar, i3));
                dagger.a aVar15 = wVar.x2;
                if (aVar15 != null) {
                    ((dagger.b) aVar15.get()).injectMembers(bVar3);
                    return bVar3;
                }
                Intrinsics.l("toingRefereeUseCaseMembersInjector");
                throw null;
            case 8:
                dagger.a aVarH5 = wVar.h5();
                IFeatureFlags iFeatureFlagsL4 = wVar.L4();
                SharedPreferences sharedPreferencesZ4 = wVar.Z4();
                c0 c0VarT4 = wVar.T4();
                in.swiggy.android.deeplink.interfaces.b bVar4 = wVar.g5;
                if (bVar4 != null) {
                    return new in.swiggy.android.discovery.helpers.a(aVarH5, iFeatureFlagsL4, sharedPreferencesZ4, c0VarT4, bVar4);
                }
                Intrinsics.l("deeplinkPreProcessor");
                throw null;
            case 9:
                d1 d1VarR5 = wVar.R4();
                kotlinx.coroutines.d0 viewModelScope2 = ViewModelKt.getViewModelScope(wVar);
                in.swiggy.android.repositories.interfaces.a aVarB5 = wVar.b5();
                SharedPreferences sharedPreferencesZ5 = wVar.Z4();
                dagger.a aVar16 = wVar.T1;
                if (aVar16 != null) {
                    return new f1(viewModelScope2, aVarB5, sharedPreferencesZ5, aVar16, d1VarR5);
                }
                Intrinsics.l("chatV3PollingViewModel");
                throw null;
            case 10:
                Function0 function0 = wVar.K3;
                if (function0 != null) {
                    return (in.swiggy.android.feature.bottombar.a) function0.invoke();
                }
                return null;
            case 11:
                in.swiggy.android.mvvm.viewmodels.nux.b bVar5 = new in.swiggy.android.mvvm.viewmodels.nux.b(wVar.f57867m, wVar.r5, wVar.f57862h);
                dagger.a aVar17 = wVar.a2;
                if (aVar17 != null) {
                    ((dagger.b) aVar17.get()).injectMembers(bVar5);
                    return bVar5;
                }
                Intrinsics.l("preLaunchViewModelInjector");
                throw null;
            case 12:
                String value2 = wVar.L4().getValue("decx_chat_enabled");
                if (value2 != null) {
                    str = value2;
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(str, false));
            case 13:
                wVar.n4().f33062f = true;
                wVar.B2 = false;
                String str2 = wVar.s5;
                if (str2 != null) {
                    try {
                        String path = Uri.parse(str2).getPath();
                        if (path == null) {
                            path = str2;
                        }
                        String lowerCase = StringsKt.x0(path, IOUtils.DIR_SEPARATOR_UNIX).toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        zP = kotlin.text.x.p(lowerCase, "near-me", false);
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("HomeActivityViewModel", e2);
                        String lowerCase2 = StringsKt.x0(str2, IOUtils.DIR_SEPARATOR_UNIX).toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        zP = kotlin.text.x.p(lowerCase2, "near-me", false);
                    }
                    break;
                } else {
                    zP = false;
                }
                in.swiggy.android.analytics.gtm.c cVarF = ((in.swiggy.android.analytics.interfaces.a) wVar.a5().get()).f(9999, "onboarding_flow_trigger", "impression_onboarding_flow_trigger", "-", zP ? "SEO" : "-");
                cVarF.getClass();
                ((in.swiggy.android.analytics.interfaces.a) wVar.a5().get()).a(cVarF);
                wVar.R4().a(new in.swiggy.android.mvvm.home.p(false));
                wVar.R4().a(in.swiggy.android.mvvm.home.z.f57876a);
                return Unit.f87273a;
            case 14:
                final w wVar3 = this.b;
                SharedPreferences sharedPreferencesZ6 = wVar3.Z4();
                dagger.a aVar18 = wVar3.T2;
                if (aVar18 == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                dagger.a aVar19 = wVar3.U2;
                if (aVar19 == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                Function2 function2 = new Function2() { // from class: in.swiggy.android.mvvm.home.viewmodel.x
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        String str3 = (String) obj3;
                        String str4 = (String) obj4;
                        str3.getClass();
                        str4.getClass();
                        dagger.a aVar20 = wVar3.S4;
                        if (aVar20 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        Object obj5 = aVar20.get();
                        obj5.getClass();
                        in.swiggy.android.listingkit.interfaces.k.v((in.swiggy.android.listingkit.interfaces.k) obj5, str3, str4, null, 4);
                        return Unit.f87273a;
                    }
                };
                dagger.a aVar20 = wVar3.R2;
                if (aVar20 == null) {
                    Intrinsics.l("updateEngagementUseCase");
                    throw null;
                }
                Object obj3 = aVar20.get();
                obj3.getClass();
                in.swiggy.android.tejas.feature.crosspollination.usecase.c cVar2 = (in.swiggy.android.tejas.feature.crosspollination.usecase.c) obj3;
                kotlinx.coroutines.d0 viewModelScope3 = ViewModelKt.getViewModelScope(wVar3);
                Object obj4 = wVar3.a5().get();
                obj4.getClass();
                return new in.swiggy.android.crosspollination.feature.bottommediasheet.e(wVar3, sharedPreferencesZ6, aVar18, aVar19, function2, cVar2, viewModelScope3, new in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a((in.swiggy.android.analytics.interfaces.a) obj4, 0));
            case 15:
                return Boolean.valueOf(com.bumptech.glide.d.g0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) wVar.m4().get())).a()));
            case 16:
                if (!((Boolean) wVar.h3.getF87262a()).booleanValue()) {
                    return null;
                }
                dagger.a aVar21 = wVar.Z2;
                if (aVar21 == null) {
                    Intrinsics.l("getGroupCartUseCase");
                    throw null;
                }
                dagger.a aVar22 = wVar.X2;
                if (aVar22 == null) {
                    Intrinsics.l("groupCartSessionHandler");
                    throw null;
                }
                Object obj5 = aVar22.get();
                obj5.getClass();
                in.swiggy.grouporder.m mVar = (in.swiggy.grouporder.m) obj5;
                Object obj6 = wVar.f57865k.get();
                obj6.getClass();
                in.swiggy.android.overlays.groupOrderCrouton.store.a aVar23 = (in.swiggy.android.overlays.groupOrderCrouton.store.a) obj6;
                in.swiggy.android.mvvm.services.k kVarK6 = wVar.k5();
                in.swiggy.android.commons.utils.contextservice.c cVarD5 = wVar.D4();
                in.swiggy.android.repositories.interfaces.a aVarB6 = wVar.b5();
                dagger.a aVar24 = wVar.U2;
                if (aVar24 == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                Object obj7 = aVar24.get();
                obj7.getClass();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) obj7;
                dagger.a aVar25 = wVar.T2;
                if (aVar25 == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                Object obj8 = aVar25.get();
                obj8.getClass();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) obj8;
                dagger.a aVar26 = wVar.o3;
                if (aVar26 == null) {
                    Intrinsics.l("croutonProvider");
                    throw null;
                }
                Object obj9 = aVar26.get();
                obj9.getClass();
                return new in.swiggy.android.feature.groupcart.c(aVar21, mVar, aVar23, kVarK6, cVarD5, aVarB6, new e(wVar, 4), new b(wVar, 22), jVar, iVar, (in.swiggy.android.croutonFramework.a) obj9);
            case 17:
                return wVar.h4();
            case 18:
                return r1.b((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) wVar.m4().get()));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                wVar.G4();
                return Boolean.TRUE;
            case 20:
                float fR = com.facebook.appevents.j.R(1.0f, wVar.L4().getValue("splash_animation_duration_multiplier"));
                in.swiggy.android.splashcommon.models.a aVar27 = wVar.q3;
                if (aVar27 != null) {
                    return new in.swiggy.android.splashcommon.viewmodels.location.base.c(false, fR, aVar27, ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) wVar.m4().get())).a(), new in.swiggy.android.nux.feature.fraudDetection.a(20));
                }
                Intrinsics.l("splashAppAssetReference");
                throw null;
            case 21:
                return new ObservableField(Integer.valueOf(wVar.k5().a(in.swiggy.android.commonsui.ui.f.blackGrape10)));
            case 22:
                wVar.C5(true);
                return Unit.f87273a;
            case 23:
                return Boolean.valueOf(wVar.E5);
            case 24:
                in.swiggy.android.analytics.newrelic.b bVar6 = wVar.l2;
                if (bVar6 != null) {
                    return new in.swiggy.android.feature.featureFlags.v2.validation.a(new in.swiggy.android.feature.featureFlags.v2.validation.c(bVar6, 0));
                }
                Intrinsics.l("newRelicPerformanceUtils");
                throw null;
            default:
                return new d1(wVar.g4, ViewModelKt.getViewModelScope(wVar));
        }
    }
}
