package in.swiggy.android.nux.loginsignup.sharedlogin;

import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.ImageView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import com.google.android.play.core.splitinstall.o;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.compose.superbutton.v;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.nux.onboarding.n;
import in.swiggy.android.nux.onboarding.x;
import in.swiggy.android.repositories.saveablecontexts.h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.mvvm.aarch.a {
    public in.swiggy.android.analytics.newrelic.b A;
    public in.swiggy.android.tejas.feature.home.launchconfig.d B;
    public in.swiggy.android.feature.fingerprint.bureau.a C;
    public final ObservableField D;
    public final ObservableField E;
    public final ObservableField F;
    public final ObservableField G;
    public in.swiggy.android.logincommon.viewmodels.d H;
    public final ObservableBoolean I;
    public final Lazy J;
    public final Lazy K;
    public final Lazy L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f60811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f60812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f60813f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f60814g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.logincommon.sharedLogin.a f60815h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f60816i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f60817j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IFeatureFlags f60818k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f60819l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f60820m;
    public final MutableLiveData n;
    public final MutableLiveData o;
    public in.swiggy.android.repositories.interfaces.b p;
    public in.swiggy.android.compass.defaulting.d q;
    public in.swiggy.android.fragmentservices.impl.e r;
    public in.swiggy.android.analytics.interfaces.a s;
    public SharedPreferences t;
    public io.reactivex.processors.a u;
    public in.swiggy.android.feature.location.a v;
    public in.swiggy.koordinates.compass.core.b w;
    public SharedPreferences x;
    public in.swiggy.android.discovery.pageskeleton.request.b y;
    public in.swiggy.android.eventMigration.b z;

    public f(l lVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.logincommon.sharedLogin.a aVar2, in.swiggy.android.differentialapps.b bVar, in.swiggy.android.commons.utils.a aVar3, IFeatureFlags iFeatureFlags) {
        lVar.getClass();
        kVar.getClass();
        cVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        aVar3.getClass();
        iFeatureFlags.getClass();
        this.f60811d = lVar;
        this.f60812e = kVar;
        this.f60813f = cVar;
        this.f60814g = aVar;
        this.f60815h = aVar2;
        this.f60816i = bVar;
        this.f60817j = aVar3;
        this.f60818k = iFeatureFlags;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f60819l = mutableLiveData;
        this.f60820m = mutableLiveData;
        Boolean bool = Boolean.FALSE;
        MutableLiveData mutableLiveData2 = new MutableLiveData(bool);
        this.n = mutableLiveData2;
        this.o = mutableLiveData2;
        this.D = new ObservableField(kVar.f(((in.swiggy.android.differentialapps.c) bVar).a().f41488a));
        this.E = new ObservableField(ImageView.ScaleType.FIT_XY);
        this.F = new ObservableField(kVar.f(in.swiggy.android.nux.e.skip_btn_bg));
        this.G = new ObservableField(bool);
        final int i2 = 0;
        this.I = new ObservableBoolean(false);
        this.J = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.nux.loginsignup.sharedlogin.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        f fVar = this.b;
                        k kVar2 = fVar.f60812e;
                        String string = kVar2.getString(in.swiggy.android.nux_kit.c.onboarding_login_with_swiggy);
                        String string2 = kVar2.getString(in.swiggy.android.nux_kit.c.onboarding_login_with_swiggy);
                        SharedLoginOnboardingFragmentViewModel$loginViaSuperAppButtonState$2$1 sharedLoginOnboardingFragmentViewModel$loginViaSuperAppButtonState$2$1 = new SharedLoginOnboardingFragmentViewModel$loginViaSuperAppButtonState$2$1(0, fVar, f.class, "onClickLoginFromSuperApp", "onClickLoginFromSuperApp()V", 0);
                        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) fVar.f60817j;
                        BusinessLine businessLine = com.bumptech.glide.d.c0(dVar.a()) ? BusinessLine.Instamart : BusinessLine.Food;
                        AppType appTypeA = dVar.a();
                        ThemeType themeTypeU = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(dVar.a());
                        dVar.a();
                        return i.a(new in.swiggy.android.dlsutils.state.a(string, string2, sharedLoginOnboardingFragmentViewModel$loginViaSuperAppButtonState$2$1, null, null, null, null, null, null, businessLine, null, appTypeA, themeTypeU, 12272));
                    case 1:
                        f fVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(fVar2);
                        in.swiggy.android.compass.defaulting.d dVar2 = fVar2.q;
                        if (dVar2 == null) {
                            Intrinsics.l("appDefaultingContext");
                            throw null;
                        }
                        in.swiggy.android.feature.location.a aVar4 = fVar2.v;
                        if (aVar4 == null) {
                            Intrinsics.l("checkForLocationFetchUtil");
                            throw null;
                        }
                        in.swiggy.koordinates.compass.core.b bVar2 = fVar2.w;
                        if (bVar2 == null) {
                            Intrinsics.l("locationContext");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = fVar2.x;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.a aVar5 = fVar2.f60814g;
                        io.reactivex.processors.a aVar6 = fVar2.u;
                        if (aVar6 == null) {
                            Intrinsics.l("deeplinkProcessor");
                            throw null;
                        }
                        in.swiggy.android.discovery.pageskeleton.request.b bVar3 = fVar2.y;
                        if (bVar3 == null) {
                            Intrinsics.l("skeletonRequester");
                            throw null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar4 = fVar2.A;
                        if (bVar4 == null) {
                            Intrinsics.l("newrelicPerformanceUtils");
                            throw null;
                        }
                        MutableLiveData mutableLiveData3 = fVar2.n;
                        MutableLiveData mutableLiveData4 = fVar2.f60819l;
                        in.swiggy.android.fragmentservices.impl.e eVar = fVar2.r;
                        if (eVar == null) {
                            Intrinsics.l("locationComponentService");
                            throw null;
                        }
                        in.swiggy.android.eventMigration.b bVar5 = fVar2.z;
                        if (bVar5 == null) {
                            Intrinsics.l("eventPauseResumeUseCase");
                            throw null;
                        }
                        in.swiggy.android.cappingsdk.periodic.module.b bVar6 = new in.swiggy.android.cappingsdk.periodic.module.b(15);
                        SharedLoginOnboardingFragmentViewModel$locationPermissionHandler$2$2 sharedLoginOnboardingFragmentViewModel$locationPermissionHandler$2$2 = new SharedLoginOnboardingFragmentViewModel$locationPermissionHandler$2$2(0, fVar2, f.class, "launchNextScreen", "launchNextScreen()V", 0);
                        in.swiggy.android.tejas.feature.home.launchconfig.d dVar3 = fVar2.B;
                        if (dVar3 == null) {
                            Intrinsics.l("launchConfigUseCase");
                            throw null;
                        }
                        in.swiggy.android.feature.fingerprint.bureau.a aVar7 = fVar2.C;
                        if (aVar7 != null) {
                            return o.F(viewModelScope, dVar2, aVar4, bVar2, sharedPreferences, aVar5, aVar6, bVar3, bVar4, mutableLiveData3, mutableLiveData4, eVar, bVar5, bVar6, sharedLoginOnboardingFragmentViewModel$locationPermissionHandler$2$2, dVar3, aVar7, fVar2.f60818k);
                        }
                        Intrinsics.l("bureauSDKInitializer");
                        throw null;
                    default:
                        f fVar3 = this.b;
                        k kVar3 = fVar3.f60812e;
                        String string3 = kVar3.getString(in.swiggy.android.nux_kit.c.onboarding_login_with_phn_num);
                        String string4 = kVar3.getString(in.swiggy.android.nux_kit.c.onboarding_login_with_phn_num);
                        SharedLoginOnboardingFragmentViewModel$loginViaPhoneNumberState$2$1 sharedLoginOnboardingFragmentViewModel$loginViaPhoneNumberState$2$1 = new SharedLoginOnboardingFragmentViewModel$loginViaPhoneNumberState$2$1(0, fVar3, f.class, "onClickLoginWithPhoneNumber", "onClickLoginWithPhoneNumber()V", 0);
                        in.swiggy.android.dependencyconfig.d dVar4 = (in.swiggy.android.dependencyconfig.d) fVar3.f60817j;
                        return i.a(new in.swiggy.android.dlsutils.state.a(string3, string4, sharedLoginOnboardingFragmentViewModel$loginViaPhoneNumberState$2$1, null, null, null, null, null, in.swiggy.android.dls.cardcontainer.e.f44049l, com.bumptech.glide.d.c0(dVar4.a()) ? BusinessLine.Instamart : BusinessLine.Food, null, dVar4.a(), null, 108528));
                }
            }
        });
        final int i3 = 1;
        this.K = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.nux.loginsignup.sharedlogin.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        f fVar = this.b;
                        k kVar2 = fVar.f60812e;
                        String string = kVar2.getString(in.swiggy.android.nux_kit.c.onboarding_login_with_swiggy);
                        String string2 = kVar2.getString(in.swiggy.android.nux_kit.c.onboarding_login_with_swiggy);
                        SharedLoginOnboardingFragmentViewModel$loginViaSuperAppButtonState$2$1 sharedLoginOnboardingFragmentViewModel$loginViaSuperAppButtonState$2$1 = new SharedLoginOnboardingFragmentViewModel$loginViaSuperAppButtonState$2$1(0, fVar, f.class, "onClickLoginFromSuperApp", "onClickLoginFromSuperApp()V", 0);
                        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) fVar.f60817j;
                        BusinessLine businessLine = com.bumptech.glide.d.c0(dVar.a()) ? BusinessLine.Instamart : BusinessLine.Food;
                        AppType appTypeA = dVar.a();
                        ThemeType themeTypeU = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(dVar.a());
                        dVar.a();
                        return i.a(new in.swiggy.android.dlsutils.state.a(string, string2, sharedLoginOnboardingFragmentViewModel$loginViaSuperAppButtonState$2$1, null, null, null, null, null, null, businessLine, null, appTypeA, themeTypeU, 12272));
                    case 1:
                        f fVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(fVar2);
                        in.swiggy.android.compass.defaulting.d dVar2 = fVar2.q;
                        if (dVar2 == null) {
                            Intrinsics.l("appDefaultingContext");
                            throw null;
                        }
                        in.swiggy.android.feature.location.a aVar4 = fVar2.v;
                        if (aVar4 == null) {
                            Intrinsics.l("checkForLocationFetchUtil");
                            throw null;
                        }
                        in.swiggy.koordinates.compass.core.b bVar2 = fVar2.w;
                        if (bVar2 == null) {
                            Intrinsics.l("locationContext");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = fVar2.x;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.a aVar5 = fVar2.f60814g;
                        io.reactivex.processors.a aVar6 = fVar2.u;
                        if (aVar6 == null) {
                            Intrinsics.l("deeplinkProcessor");
                            throw null;
                        }
                        in.swiggy.android.discovery.pageskeleton.request.b bVar3 = fVar2.y;
                        if (bVar3 == null) {
                            Intrinsics.l("skeletonRequester");
                            throw null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar4 = fVar2.A;
                        if (bVar4 == null) {
                            Intrinsics.l("newrelicPerformanceUtils");
                            throw null;
                        }
                        MutableLiveData mutableLiveData3 = fVar2.n;
                        MutableLiveData mutableLiveData4 = fVar2.f60819l;
                        in.swiggy.android.fragmentservices.impl.e eVar = fVar2.r;
                        if (eVar == null) {
                            Intrinsics.l("locationComponentService");
                            throw null;
                        }
                        in.swiggy.android.eventMigration.b bVar5 = fVar2.z;
                        if (bVar5 == null) {
                            Intrinsics.l("eventPauseResumeUseCase");
                            throw null;
                        }
                        in.swiggy.android.cappingsdk.periodic.module.b bVar6 = new in.swiggy.android.cappingsdk.periodic.module.b(15);
                        SharedLoginOnboardingFragmentViewModel$locationPermissionHandler$2$2 sharedLoginOnboardingFragmentViewModel$locationPermissionHandler$2$2 = new SharedLoginOnboardingFragmentViewModel$locationPermissionHandler$2$2(0, fVar2, f.class, "launchNextScreen", "launchNextScreen()V", 0);
                        in.swiggy.android.tejas.feature.home.launchconfig.d dVar3 = fVar2.B;
                        if (dVar3 == null) {
                            Intrinsics.l("launchConfigUseCase");
                            throw null;
                        }
                        in.swiggy.android.feature.fingerprint.bureau.a aVar7 = fVar2.C;
                        if (aVar7 != null) {
                            return o.F(viewModelScope, dVar2, aVar4, bVar2, sharedPreferences, aVar5, aVar6, bVar3, bVar4, mutableLiveData3, mutableLiveData4, eVar, bVar5, bVar6, sharedLoginOnboardingFragmentViewModel$locationPermissionHandler$2$2, dVar3, aVar7, fVar2.f60818k);
                        }
                        Intrinsics.l("bureauSDKInitializer");
                        throw null;
                    default:
                        f fVar3 = this.b;
                        k kVar3 = fVar3.f60812e;
                        String string3 = kVar3.getString(in.swiggy.android.nux_kit.c.onboarding_login_with_phn_num);
                        String string4 = kVar3.getString(in.swiggy.android.nux_kit.c.onboarding_login_with_phn_num);
                        SharedLoginOnboardingFragmentViewModel$loginViaPhoneNumberState$2$1 sharedLoginOnboardingFragmentViewModel$loginViaPhoneNumberState$2$1 = new SharedLoginOnboardingFragmentViewModel$loginViaPhoneNumberState$2$1(0, fVar3, f.class, "onClickLoginWithPhoneNumber", "onClickLoginWithPhoneNumber()V", 0);
                        in.swiggy.android.dependencyconfig.d dVar4 = (in.swiggy.android.dependencyconfig.d) fVar3.f60817j;
                        return i.a(new in.swiggy.android.dlsutils.state.a(string3, string4, sharedLoginOnboardingFragmentViewModel$loginViaPhoneNumberState$2$1, null, null, null, null, null, in.swiggy.android.dls.cardcontainer.e.f44049l, com.bumptech.glide.d.c0(dVar4.a()) ? BusinessLine.Instamart : BusinessLine.Food, null, dVar4.a(), null, 108528));
                }
            }
        });
        final int i4 = 2;
        this.L = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.nux.loginsignup.sharedlogin.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        f fVar = this.b;
                        k kVar2 = fVar.f60812e;
                        String string = kVar2.getString(in.swiggy.android.nux_kit.c.onboarding_login_with_swiggy);
                        String string2 = kVar2.getString(in.swiggy.android.nux_kit.c.onboarding_login_with_swiggy);
                        SharedLoginOnboardingFragmentViewModel$loginViaSuperAppButtonState$2$1 sharedLoginOnboardingFragmentViewModel$loginViaSuperAppButtonState$2$1 = new SharedLoginOnboardingFragmentViewModel$loginViaSuperAppButtonState$2$1(0, fVar, f.class, "onClickLoginFromSuperApp", "onClickLoginFromSuperApp()V", 0);
                        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) fVar.f60817j;
                        BusinessLine businessLine = com.bumptech.glide.d.c0(dVar.a()) ? BusinessLine.Instamart : BusinessLine.Food;
                        AppType appTypeA = dVar.a();
                        ThemeType themeTypeU = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(dVar.a());
                        dVar.a();
                        return i.a(new in.swiggy.android.dlsutils.state.a(string, string2, sharedLoginOnboardingFragmentViewModel$loginViaSuperAppButtonState$2$1, null, null, null, null, null, null, businessLine, null, appTypeA, themeTypeU, 12272));
                    case 1:
                        f fVar2 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(fVar2);
                        in.swiggy.android.compass.defaulting.d dVar2 = fVar2.q;
                        if (dVar2 == null) {
                            Intrinsics.l("appDefaultingContext");
                            throw null;
                        }
                        in.swiggy.android.feature.location.a aVar4 = fVar2.v;
                        if (aVar4 == null) {
                            Intrinsics.l("checkForLocationFetchUtil");
                            throw null;
                        }
                        in.swiggy.koordinates.compass.core.b bVar2 = fVar2.w;
                        if (bVar2 == null) {
                            Intrinsics.l("locationContext");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = fVar2.x;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.a aVar5 = fVar2.f60814g;
                        io.reactivex.processors.a aVar6 = fVar2.u;
                        if (aVar6 == null) {
                            Intrinsics.l("deeplinkProcessor");
                            throw null;
                        }
                        in.swiggy.android.discovery.pageskeleton.request.b bVar3 = fVar2.y;
                        if (bVar3 == null) {
                            Intrinsics.l("skeletonRequester");
                            throw null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar4 = fVar2.A;
                        if (bVar4 == null) {
                            Intrinsics.l("newrelicPerformanceUtils");
                            throw null;
                        }
                        MutableLiveData mutableLiveData3 = fVar2.n;
                        MutableLiveData mutableLiveData4 = fVar2.f60819l;
                        in.swiggy.android.fragmentservices.impl.e eVar = fVar2.r;
                        if (eVar == null) {
                            Intrinsics.l("locationComponentService");
                            throw null;
                        }
                        in.swiggy.android.eventMigration.b bVar5 = fVar2.z;
                        if (bVar5 == null) {
                            Intrinsics.l("eventPauseResumeUseCase");
                            throw null;
                        }
                        in.swiggy.android.cappingsdk.periodic.module.b bVar6 = new in.swiggy.android.cappingsdk.periodic.module.b(15);
                        SharedLoginOnboardingFragmentViewModel$locationPermissionHandler$2$2 sharedLoginOnboardingFragmentViewModel$locationPermissionHandler$2$2 = new SharedLoginOnboardingFragmentViewModel$locationPermissionHandler$2$2(0, fVar2, f.class, "launchNextScreen", "launchNextScreen()V", 0);
                        in.swiggy.android.tejas.feature.home.launchconfig.d dVar3 = fVar2.B;
                        if (dVar3 == null) {
                            Intrinsics.l("launchConfigUseCase");
                            throw null;
                        }
                        in.swiggy.android.feature.fingerprint.bureau.a aVar7 = fVar2.C;
                        if (aVar7 != null) {
                            return o.F(viewModelScope, dVar2, aVar4, bVar2, sharedPreferences, aVar5, aVar6, bVar3, bVar4, mutableLiveData3, mutableLiveData4, eVar, bVar5, bVar6, sharedLoginOnboardingFragmentViewModel$locationPermissionHandler$2$2, dVar3, aVar7, fVar2.f60818k);
                        }
                        Intrinsics.l("bureauSDKInitializer");
                        throw null;
                    default:
                        f fVar3 = this.b;
                        k kVar3 = fVar3.f60812e;
                        String string3 = kVar3.getString(in.swiggy.android.nux_kit.c.onboarding_login_with_phn_num);
                        String string4 = kVar3.getString(in.swiggy.android.nux_kit.c.onboarding_login_with_phn_num);
                        SharedLoginOnboardingFragmentViewModel$loginViaPhoneNumberState$2$1 sharedLoginOnboardingFragmentViewModel$loginViaPhoneNumberState$2$1 = new SharedLoginOnboardingFragmentViewModel$loginViaPhoneNumberState$2$1(0, fVar3, f.class, "onClickLoginWithPhoneNumber", "onClickLoginWithPhoneNumber()V", 0);
                        in.swiggy.android.dependencyconfig.d dVar4 = (in.swiggy.android.dependencyconfig.d) fVar3.f60817j;
                        return i.a(new in.swiggy.android.dlsutils.state.a(string3, string4, sharedLoginOnboardingFragmentViewModel$loginViaPhoneNumberState$2$1, null, null, null, null, null, in.swiggy.android.dls.cardcontainer.e.f44049l, com.bumptech.glide.d.c0(dVar4.a()) ? BusinessLine.Instamart : BusinessLine.Food, null, dVar4.a(), null, 108528));
                }
            }
        });
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) {
        if (i2 == 151 && i3 == -1) {
            U3();
        } else if (i2 == 151 && i3 == 0) {
            this.f60819l.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.nux.onboarding.e.f60877a));
        }
    }

    public final MutableLiveData R3() {
        return this.f60820m;
    }

    public final MutableLiveData S3() {
        return this.o;
    }

    public final void T3(boolean z) {
        this.f60819l.setValue(new in.swiggy.android.commons.utils.l(new n(false, false, false, z, true)));
    }

    public final void U3() {
        SharedPreferences sharedPreferences = this.x;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        androidx.compose.ui.unit.a.s(sharedPreferences, "nuxLocationSetupInProgress");
        boolean zK = ((in.swiggy.android.commons.utils.contextservice.b) this.f60813f).K();
        MutableLiveData mutableLiveData = this.f60819l;
        if (!zK) {
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.nux.onboarding.o(false, in.swiggy.android.nux.f.sharedLoginFragment, in.swiggy.android.nux.f.action_sharedLoginFragment_to_notificationPermission)));
        } else {
            mutableLiveData.postValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.nux.onboarding.k.f60881a));
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(x.f60997a));
        }
    }

    public final void V3() {
        W3(EventType.CLICK, "click-login-with-swiggy", "-");
        this.f60815h.getClass();
        Lazy lazy = this.J;
        c0 c0Var = (c0) lazy.getF87262a();
        in.swiggy.android.dlsutils.state.a aVarA = in.swiggy.android.dlsutils.state.a.a((in.swiggy.android.dlsutils.state.a) ((q0) ((c0) lazy.getF87262a())).getValue(), null, null, v.f44518a, null, null, 131059);
        q0 q0Var = (q0) c0Var;
        q0Var.getClass();
        q0Var.l(null, aVarA);
        this.f60816i.getClass();
    }

    public final void W3(EventType eventType, String str, String str2) {
        in.swiggy.android.analytics.interfaces.a aVar = this.s;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarF = aVar.f(9999, "onboarding-with-swiggy-screen", str, "-", str2);
        int i2 = e.f60810a[eventType.ordinal()];
        if (i2 == 1) {
            in.swiggy.android.analytics.interfaces.a aVar2 = this.s;
            if (aVar2 != null) {
                aVar2.a(cVarF);
                return;
            } else {
                Intrinsics.l("eventHandler");
                throw null;
            }
        }
        if (i2 != 2) {
            p.j();
            return;
        }
        in.swiggy.android.analytics.interfaces.a aVar3 = this.s;
        if (aVar3 != null) {
            aVar3.d(cVarF);
        } else {
            Intrinsics.l("eventHandler");
            throw null;
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        SharedPreferences sharedPreferences = this.t;
        if (sharedPreferences == null) {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
        if (sharedPreferences.getBoolean("nuxLocationSetupInProgress", false)) {
            T3(false);
            return;
        }
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) this.f60817j;
        boolean zC0 = com.bumptech.glide.d.c0(dVar.a());
        ObservableField observableField = this.E;
        if (zC0) {
            observableField.f(ImageView.ScaleType.CENTER_CROP);
        } else if (com.bumptech.glide.d.h0(dVar.a())) {
            int i2 = ((in.swiggy.android.differentialapps.c) this.f60816i).a().f41488a;
            k kVar = this.f60812e;
            this.D.f(kVar.f(i2));
            this.F.f(kVar.f(in.swiggy.android.nux.e.skip_btn_bg_toing));
            observableField.f(ImageView.ScaleType.CENTER_CROP);
            this.G.f(Boolean.TRUE);
        }
        this.H = new in.swiggy.android.logincommon.viewmodels.d(this.f60811d, TextColor.TEXT_COLOR_MED_EMPHASIS, this.f60812e, this.f60817j, false, new a(this, 1), 32);
        in.swiggy.android.repositories.interfaces.b bVar = this.p;
        if (bVar == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        boolean zEquals = ((h) bVar).b("skip_button_visibility", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true");
        ObservableBoolean observableBoolean = this.I;
        observableBoolean.f(zEquals);
        EventType eventType = EventType.IMPRESSION;
        W3(eventType, "impression-login-with-swiggy", "-");
        W3(eventType, "impression-login", "-");
        if (observableBoolean.b) {
            W3(eventType, "impression-skip", "-");
        }
    }
}
