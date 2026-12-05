package in.swiggy.android.nux.loginsignup.giftreveal.viewmodel;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.android.play.core.splitinstall.o;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.apputils.deeplink.DeeplinkSource;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.grid.nativemxn.i;
import in.swiggy.android.nux.onboarding.p;
import in.swiggy.android.nux.onboarding.x;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.oldapi.network.responses.m;
import in.swiggy.android.tejas.oldapi.network.responses.z;
import in.swiggy.android.viewmodelfactoryutils.f;
import in.swiggy.koordinates.compass.core.dataModels.j;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.mvvm.aarch.a {
    public final MutableLiveData A;
    public final ObservableField B;
    public final int C;
    public final int D;
    public final ObservableField E;
    public final ObservableField F;
    public final ObservableField G;
    public final ObservableField H;
    public final ObservableField I;
    public final Lazy J;
    public final MutableLiveData K;
    public final MutableLiveData L;
    public final MutableLiveData M;
    public final MutableLiveData N;
    public final Lazy O;
    public final MutableLiveData P;
    public final MutableLiveData Q;
    public dagger.b R;
    public dagger.b S;
    public in.swiggy.android.tejas.feature.home.launchconfig.d T;
    public in.swiggy.android.feature.fingerprint.bureau.a U;
    public final f V;
    public in.swiggy.android.viewmodelfactoryutils.error.e W;
    public final Lazy X;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a f60696d = new in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.compass.defaulting.d f60697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.fragmentservices.impl.e f60698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.nux.loginsignup.analytics.locationpermission.a f60699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f60700h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f60701i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f60702j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public k f60703k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.b f60704l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f60705m;
    public in.swiggy.android.commons.utils.contextservice.c n;
    public in.swiggy.android.repositories.interfaces.b o;
    public SharedPreferences p;
    public io.reactivex.processors.a q;
    public in.swiggy.android.feature.location.a r;
    public in.swiggy.android.repositories.interfaces.a s;
    public in.swiggy.android.discovery.pageskeleton.request.b t;
    public in.swiggy.android.eventMigration.b u;
    public in.swiggy.android.analytics.newrelic.b v;
    public final Lazy w;
    public final MutableLiveData x;
    public final MutableLiveData y;
    public final MutableLiveData z;

    public e(in.swiggy.android.compass.defaulting.d dVar, in.swiggy.android.fragmentservices.impl.e eVar, in.swiggy.android.nux.loginsignup.analytics.locationpermission.a aVar, in.swiggy.android.differentialapps.b bVar, IFeatureFlags iFeatureFlags) {
        this.f60697e = dVar;
        this.f60698f = eVar;
        this.f60699g = aVar;
        this.f60700h = iFeatureFlags;
        final int i2 = 0;
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                e eVar2 = this.b;
                switch (i3) {
                    case 0:
                        e eVar3 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(eVar3);
                        in.swiggy.android.compass.defaulting.d dVar2 = eVar3.f60697e;
                        in.swiggy.android.feature.location.a aVar2 = eVar3.r;
                        if (aVar2 == null) {
                            Intrinsics.l("checkForLocationFetchUtil");
                            throw null;
                        }
                        in.swiggy.koordinates.compass.core.b bVar2 = eVar3.f60704l;
                        if (bVar2 == null) {
                            Intrinsics.l("locationContext");
                            throw null;
                        }
                        SharedPreferences sharedPreferencesW3 = eVar3.W3();
                        in.swiggy.android.repositories.interfaces.a aVar3 = eVar3.s;
                        if (aVar3 == null) {
                            Intrinsics.l("mUser");
                            throw null;
                        }
                        io.reactivex.processors.a aVar4 = eVar3.q;
                        if (aVar4 == null) {
                            Intrinsics.l("deeplinkProcessor");
                            throw null;
                        }
                        in.swiggy.android.discovery.pageskeleton.request.b bVar3 = eVar3.t;
                        if (bVar3 == null) {
                            Intrinsics.l("skeletonRequester");
                            throw null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar4 = eVar3.v;
                        if (bVar4 == null) {
                            Intrinsics.l("newrelicPerformanceUtils");
                            throw null;
                        }
                        MutableLiveData mutableLiveData = eVar3.x;
                        MutableLiveData mutableLiveData2 = eVar3.K;
                        in.swiggy.android.fragmentservices.impl.e eVar4 = eVar3.f60698f;
                        in.swiggy.android.eventMigration.b bVar5 = eVar3.u;
                        if (bVar5 == null) {
                            Intrinsics.l("eventPauseResumeUseCase");
                            throw null;
                        }
                        GiftRevealFragmentViewModel$locationPermissionHandler$2$1 giftRevealFragmentViewModel$locationPermissionHandler$2$1 = new GiftRevealFragmentViewModel$locationPermissionHandler$2$1(eVar3, e.class, "isSignUpFlow", "isSignUpFlow()Z", 0);
                        GiftRevealFragmentViewModel$locationPermissionHandler$2$2 giftRevealFragmentViewModel$locationPermissionHandler$2$2 = new GiftRevealFragmentViewModel$locationPermissionHandler$2$2(0, eVar3, e.class, "launchNextScreen", "launchNextScreen()V", 0);
                        in.swiggy.android.tejas.feature.home.launchconfig.d dVar3 = eVar3.T;
                        if (dVar3 == null) {
                            Intrinsics.l("launchConfigUseCase");
                            throw null;
                        }
                        in.swiggy.android.feature.fingerprint.bureau.a aVar5 = eVar3.U;
                        if (aVar5 != null) {
                            return o.F(viewModelScope, dVar2, aVar2, bVar2, sharedPreferencesW3, aVar3, aVar4, bVar3, bVar4, mutableLiveData, mutableLiveData2, eVar4, bVar5, giftRevealFragmentViewModel$locationPermissionHandler$2$1, giftRevealFragmentViewModel$locationPermissionHandler$2$2, dVar3, aVar5, eVar3.f60700h);
                        }
                        Intrinsics.l("bureauSDKInitializer");
                        throw null;
                    case 1:
                        k kVar = eVar2.f60703k;
                        if (kVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iIntValue = h.green_placeholder;
                        Integer num = com.bumptech.glide.d.f14991h;
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                        return kVar.f(iIntValue);
                    case 2:
                        return new MutableLiveData((in.swiggy.android.dls.button.c) eVar2.X.getF87262a());
                    default:
                        ButtonType buttonType = ButtonType.Primary;
                        k kVar2 = eVar2.f60703k;
                        if (kVar2 != null) {
                            return new in.swiggy.android.dls.button.c(buttonType, kVar2.getString(in.swiggy.android.nux_kit.c.explore_swiggy), null, null, true, null, 96);
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                }
            }
        });
        Boolean bool = Boolean.FALSE;
        MutableLiveData mutableLiveData = new MutableLiveData(bool);
        this.x = mutableLiveData;
        this.y = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData(bool);
        this.z = mutableLiveData2;
        this.A = mutableLiveData2;
        this.B = new ObservableField(8);
        in.swiggy.android.differentialapps.c cVar = (in.swiggy.android.differentialapps.c) bVar;
        this.C = cVar.a().f41495i;
        this.D = cVar.a().f41496j;
        this.E = new ObservableField(8);
        this.F = new ObservableField(8);
        this.G = new ObservableField();
        this.H = new ObservableField();
        this.I = new ObservableField();
        final int i3 = 1;
        this.J = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                e eVar2 = this.b;
                switch (i4) {
                    case 0:
                        e eVar3 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(eVar3);
                        in.swiggy.android.compass.defaulting.d dVar2 = eVar3.f60697e;
                        in.swiggy.android.feature.location.a aVar2 = eVar3.r;
                        if (aVar2 == null) {
                            Intrinsics.l("checkForLocationFetchUtil");
                            throw null;
                        }
                        in.swiggy.koordinates.compass.core.b bVar2 = eVar3.f60704l;
                        if (bVar2 == null) {
                            Intrinsics.l("locationContext");
                            throw null;
                        }
                        SharedPreferences sharedPreferencesW3 = eVar3.W3();
                        in.swiggy.android.repositories.interfaces.a aVar3 = eVar3.s;
                        if (aVar3 == null) {
                            Intrinsics.l("mUser");
                            throw null;
                        }
                        io.reactivex.processors.a aVar4 = eVar3.q;
                        if (aVar4 == null) {
                            Intrinsics.l("deeplinkProcessor");
                            throw null;
                        }
                        in.swiggy.android.discovery.pageskeleton.request.b bVar3 = eVar3.t;
                        if (bVar3 == null) {
                            Intrinsics.l("skeletonRequester");
                            throw null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar4 = eVar3.v;
                        if (bVar4 == null) {
                            Intrinsics.l("newrelicPerformanceUtils");
                            throw null;
                        }
                        MutableLiveData mutableLiveData3 = eVar3.x;
                        MutableLiveData mutableLiveData4 = eVar3.K;
                        in.swiggy.android.fragmentservices.impl.e eVar4 = eVar3.f60698f;
                        in.swiggy.android.eventMigration.b bVar5 = eVar3.u;
                        if (bVar5 == null) {
                            Intrinsics.l("eventPauseResumeUseCase");
                            throw null;
                        }
                        GiftRevealFragmentViewModel$locationPermissionHandler$2$1 giftRevealFragmentViewModel$locationPermissionHandler$2$1 = new GiftRevealFragmentViewModel$locationPermissionHandler$2$1(eVar3, e.class, "isSignUpFlow", "isSignUpFlow()Z", 0);
                        GiftRevealFragmentViewModel$locationPermissionHandler$2$2 giftRevealFragmentViewModel$locationPermissionHandler$2$2 = new GiftRevealFragmentViewModel$locationPermissionHandler$2$2(0, eVar3, e.class, "launchNextScreen", "launchNextScreen()V", 0);
                        in.swiggy.android.tejas.feature.home.launchconfig.d dVar3 = eVar3.T;
                        if (dVar3 == null) {
                            Intrinsics.l("launchConfigUseCase");
                            throw null;
                        }
                        in.swiggy.android.feature.fingerprint.bureau.a aVar5 = eVar3.U;
                        if (aVar5 != null) {
                            return o.F(viewModelScope, dVar2, aVar2, bVar2, sharedPreferencesW3, aVar3, aVar4, bVar3, bVar4, mutableLiveData3, mutableLiveData4, eVar4, bVar5, giftRevealFragmentViewModel$locationPermissionHandler$2$1, giftRevealFragmentViewModel$locationPermissionHandler$2$2, dVar3, aVar5, eVar3.f60700h);
                        }
                        Intrinsics.l("bureauSDKInitializer");
                        throw null;
                    case 1:
                        k kVar = eVar2.f60703k;
                        if (kVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iIntValue = h.green_placeholder;
                        Integer num = com.bumptech.glide.d.f14991h;
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                        return kVar.f(iIntValue);
                    case 2:
                        return new MutableLiveData((in.swiggy.android.dls.button.c) eVar2.X.getF87262a());
                    default:
                        ButtonType buttonType = ButtonType.Primary;
                        k kVar2 = eVar2.f60703k;
                        if (kVar2 != null) {
                            return new in.swiggy.android.dls.button.c(buttonType, kVar2.getString(in.swiggy.android.nux_kit.c.explore_swiggy), null, null, true, null, 96);
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                }
            }
        });
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this.K = mutableLiveData3;
        this.L = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this.M = mutableLiveData4;
        this.N = mutableLiveData4;
        final int i4 = 2;
        this.O = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                e eVar2 = this.b;
                switch (i5) {
                    case 0:
                        e eVar3 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(eVar3);
                        in.swiggy.android.compass.defaulting.d dVar2 = eVar3.f60697e;
                        in.swiggy.android.feature.location.a aVar2 = eVar3.r;
                        if (aVar2 == null) {
                            Intrinsics.l("checkForLocationFetchUtil");
                            throw null;
                        }
                        in.swiggy.koordinates.compass.core.b bVar2 = eVar3.f60704l;
                        if (bVar2 == null) {
                            Intrinsics.l("locationContext");
                            throw null;
                        }
                        SharedPreferences sharedPreferencesW3 = eVar3.W3();
                        in.swiggy.android.repositories.interfaces.a aVar3 = eVar3.s;
                        if (aVar3 == null) {
                            Intrinsics.l("mUser");
                            throw null;
                        }
                        io.reactivex.processors.a aVar4 = eVar3.q;
                        if (aVar4 == null) {
                            Intrinsics.l("deeplinkProcessor");
                            throw null;
                        }
                        in.swiggy.android.discovery.pageskeleton.request.b bVar3 = eVar3.t;
                        if (bVar3 == null) {
                            Intrinsics.l("skeletonRequester");
                            throw null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar4 = eVar3.v;
                        if (bVar4 == null) {
                            Intrinsics.l("newrelicPerformanceUtils");
                            throw null;
                        }
                        MutableLiveData mutableLiveData5 = eVar3.x;
                        MutableLiveData mutableLiveData6 = eVar3.K;
                        in.swiggy.android.fragmentservices.impl.e eVar4 = eVar3.f60698f;
                        in.swiggy.android.eventMigration.b bVar5 = eVar3.u;
                        if (bVar5 == null) {
                            Intrinsics.l("eventPauseResumeUseCase");
                            throw null;
                        }
                        GiftRevealFragmentViewModel$locationPermissionHandler$2$1 giftRevealFragmentViewModel$locationPermissionHandler$2$1 = new GiftRevealFragmentViewModel$locationPermissionHandler$2$1(eVar3, e.class, "isSignUpFlow", "isSignUpFlow()Z", 0);
                        GiftRevealFragmentViewModel$locationPermissionHandler$2$2 giftRevealFragmentViewModel$locationPermissionHandler$2$2 = new GiftRevealFragmentViewModel$locationPermissionHandler$2$2(0, eVar3, e.class, "launchNextScreen", "launchNextScreen()V", 0);
                        in.swiggy.android.tejas.feature.home.launchconfig.d dVar3 = eVar3.T;
                        if (dVar3 == null) {
                            Intrinsics.l("launchConfigUseCase");
                            throw null;
                        }
                        in.swiggy.android.feature.fingerprint.bureau.a aVar5 = eVar3.U;
                        if (aVar5 != null) {
                            return o.F(viewModelScope, dVar2, aVar2, bVar2, sharedPreferencesW3, aVar3, aVar4, bVar3, bVar4, mutableLiveData5, mutableLiveData6, eVar4, bVar5, giftRevealFragmentViewModel$locationPermissionHandler$2$1, giftRevealFragmentViewModel$locationPermissionHandler$2$2, dVar3, aVar5, eVar3.f60700h);
                        }
                        Intrinsics.l("bureauSDKInitializer");
                        throw null;
                    case 1:
                        k kVar = eVar2.f60703k;
                        if (kVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iIntValue = h.green_placeholder;
                        Integer num = com.bumptech.glide.d.f14991h;
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                        return kVar.f(iIntValue);
                    case 2:
                        return new MutableLiveData((in.swiggy.android.dls.button.c) eVar2.X.getF87262a());
                    default:
                        ButtonType buttonType = ButtonType.Primary;
                        k kVar2 = eVar2.f60703k;
                        if (kVar2 != null) {
                            return new in.swiggy.android.dls.button.c(buttonType, kVar2.getString(in.swiggy.android.nux_kit.c.explore_swiggy), null, null, true, null, 96);
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                }
            }
        });
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        this.P = mutableLiveData5;
        this.Q = mutableLiveData5;
        this.V = new f(h.connection_error, null);
        final int i5 = 3;
        this.X = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                e eVar2 = this.b;
                switch (i6) {
                    case 0:
                        e eVar3 = this.b;
                        d0 viewModelScope = ViewModelKt.getViewModelScope(eVar3);
                        in.swiggy.android.compass.defaulting.d dVar2 = eVar3.f60697e;
                        in.swiggy.android.feature.location.a aVar2 = eVar3.r;
                        if (aVar2 == null) {
                            Intrinsics.l("checkForLocationFetchUtil");
                            throw null;
                        }
                        in.swiggy.koordinates.compass.core.b bVar2 = eVar3.f60704l;
                        if (bVar2 == null) {
                            Intrinsics.l("locationContext");
                            throw null;
                        }
                        SharedPreferences sharedPreferencesW3 = eVar3.W3();
                        in.swiggy.android.repositories.interfaces.a aVar3 = eVar3.s;
                        if (aVar3 == null) {
                            Intrinsics.l("mUser");
                            throw null;
                        }
                        io.reactivex.processors.a aVar4 = eVar3.q;
                        if (aVar4 == null) {
                            Intrinsics.l("deeplinkProcessor");
                            throw null;
                        }
                        in.swiggy.android.discovery.pageskeleton.request.b bVar3 = eVar3.t;
                        if (bVar3 == null) {
                            Intrinsics.l("skeletonRequester");
                            throw null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar4 = eVar3.v;
                        if (bVar4 == null) {
                            Intrinsics.l("newrelicPerformanceUtils");
                            throw null;
                        }
                        MutableLiveData mutableLiveData6 = eVar3.x;
                        MutableLiveData mutableLiveData7 = eVar3.K;
                        in.swiggy.android.fragmentservices.impl.e eVar4 = eVar3.f60698f;
                        in.swiggy.android.eventMigration.b bVar5 = eVar3.u;
                        if (bVar5 == null) {
                            Intrinsics.l("eventPauseResumeUseCase");
                            throw null;
                        }
                        GiftRevealFragmentViewModel$locationPermissionHandler$2$1 giftRevealFragmentViewModel$locationPermissionHandler$2$1 = new GiftRevealFragmentViewModel$locationPermissionHandler$2$1(eVar3, e.class, "isSignUpFlow", "isSignUpFlow()Z", 0);
                        GiftRevealFragmentViewModel$locationPermissionHandler$2$2 giftRevealFragmentViewModel$locationPermissionHandler$2$2 = new GiftRevealFragmentViewModel$locationPermissionHandler$2$2(0, eVar3, e.class, "launchNextScreen", "launchNextScreen()V", 0);
                        in.swiggy.android.tejas.feature.home.launchconfig.d dVar3 = eVar3.T;
                        if (dVar3 == null) {
                            Intrinsics.l("launchConfigUseCase");
                            throw null;
                        }
                        in.swiggy.android.feature.fingerprint.bureau.a aVar5 = eVar3.U;
                        if (aVar5 != null) {
                            return o.F(viewModelScope, dVar2, aVar2, bVar2, sharedPreferencesW3, aVar3, aVar4, bVar3, bVar4, mutableLiveData6, mutableLiveData7, eVar4, bVar5, giftRevealFragmentViewModel$locationPermissionHandler$2$1, giftRevealFragmentViewModel$locationPermissionHandler$2$2, dVar3, aVar5, eVar3.f60700h);
                        }
                        Intrinsics.l("bureauSDKInitializer");
                        throw null;
                    case 1:
                        k kVar = eVar2.f60703k;
                        if (kVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iIntValue = h.green_placeholder;
                        Integer num = com.bumptech.glide.d.f14991h;
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                        return kVar.f(iIntValue);
                    case 2:
                        return new MutableLiveData((in.swiggy.android.dls.button.c) eVar2.X.getF87262a());
                    default:
                        ButtonType buttonType = ButtonType.Primary;
                        k kVar2 = eVar2.f60703k;
                        if (kVar2 != null) {
                            return new in.swiggy.android.dls.button.c(buttonType, kVar2.getString(in.swiggy.android.nux_kit.c.explore_swiggy), null, null, true, null, 96);
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                }
            }
        });
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) {
        if (i2 == 151 && i3 == -1) {
            in.swiggy.android.commons.utils.contextservice.c cVar = this.n;
            if (cVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            if (((in.swiggy.android.commons.utils.contextservice.b) cVar).K()) {
                e4();
            } else {
                this.K.setValue(new l(p.f60890a));
            }
        }
    }

    public final void R3() {
        boolean z = this.f60701i;
        ObservableField observableField = this.B;
        MutableLiveData mutableLiveData = this.P;
        if (z) {
            observableField.f(0);
            mutableLiveData.postValue(in.swiggy.android.nux.loginsignup.giftreveal.navigation.b.f60674a);
        } else {
            W3().edit().remove("signupGiftJourneyInProgress").apply();
            observableField.f(0);
            mutableLiveData.postValue(in.swiggy.android.nux.loginsignup.giftreveal.navigation.a.f60673a);
        }
    }

    public final in.swiggy.android.composer.feature.onboarding.data.c S3() {
        in.swiggy.android.composer.feature.onboarding.data.d dVar = new in.swiggy.android.composer.feature.onboarding.data.d("", "", "", "");
        in.swiggy.android.composer.feature.onboarding.data.e eVar = new in.swiggy.android.composer.feature.onboarding.data.e(false, 0L, "");
        in.swiggy.android.composer.feature.onboarding.data.a aVar = new in.swiggy.android.composer.feature.onboarding.data.a("", "");
        k kVar = this.f60703k;
        if (kVar != null) {
            return new in.swiggy.android.composer.feature.onboarding.data.c("", "", "", "", null, dVar, eVar, aVar, new in.swiggy.android.composer.feature.onboarding.data.b("", "", kVar.getString(in.swiggy.android.nux_kit.c.explore_swiggy)), null, new in.swiggy.android.dosplitbill.presentation.ui.c(21));
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final MutableLiveData T3() {
        return this.Q;
    }

    public final MutableLiveData U3() {
        return this.N;
    }

    public final MutableLiveData V3() {
        return this.L;
    }

    public final SharedPreferences W3() {
        SharedPreferences sharedPreferences = this.p;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("mSharedPreferences");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a X3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f60705m;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final MutableLiveData Y3() {
        return this.y;
    }

    public final MutableLiveData Z3() {
        return this.A;
    }

    public final void a4(s sVar) {
        this.B.f(8);
        this.F.f(0);
        in.swiggy.android.viewmodelfactoryutils.error.e eVar = this.W;
        if (eVar != null) {
            in.swiggy.android.viewmodelfactoryutils.error.e.f(eVar, sVar, null, null, false, 14);
        }
    }

    public final void b4(z zVar) {
        String str;
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        m giftRevealErrorData = zVar != null ? zVar.getGiftRevealErrorData() : null;
        if (giftRevealErrorData != null) {
            String type = giftRevealErrorData.getType();
            if (Intrinsics.e(type, "inline")) {
                this.f60702j = giftRevealErrorData.getTitle();
                this.P.postValue(in.swiggy.android.nux.loginsignup.giftreveal.navigation.c.f60675a);
                return;
            }
            if (Intrinsics.e(type, "fullScreen")) {
                this.E.f(0);
                this.H.f(giftRevealErrorData.getTitle());
                this.I.f(giftRevealErrorData.getSubTitle());
                in.swiggy.android.commons.utils.contextservice.c cVar = this.n;
                if (cVar == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                this.G.f(((in.swiggy.android.commons.utils.contextservice.b) cVar).A(((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), giftRevealErrorData.getImageId()));
                ((MutableLiveData) this.O.getF87262a()).setValue(new in.swiggy.android.dls.button.c(ButtonType.Primary, giftRevealErrorData.getCtaTxt(), null, null, true, null, 224));
                String title = giftRevealErrorData.getTitle();
                title.getClass();
                in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar2 = this.f60696d;
                aVar2.getClass();
                try {
                    JSONObject jSONObject = new JSONObject("{}");
                    jSONObject.put("error", title);
                    String string = JSONObjectInstrumentation.toString(jSONObject);
                    string.getClass();
                    str = string;
                } catch (JSONException e2) {
                    w.l("NuxExtensions", e2);
                    str = "{}";
                }
                in.swiggy.android.analytics.interfaces.a aVar3 = aVar2.f39125a;
                if (aVar3 != null && (cVarF = aVar3.f(9999, "onboarding-gift-reveal", "impression-error-card", "-", str)) != null && (aVar = aVar2.f39125a) != null) {
                    aVar.a(cVarF);
                }
                io.reactivex.processors.a aVar4 = this.q;
                if (aVar4 != null) {
                    aVar4.onNext(new in.swiggy.android.apputils.deeplink.a("", DeeplinkSource.NORMAL_DEEPLINK));
                } else {
                    Intrinsics.l("deeplinkProcessor");
                    throw null;
                }
            }
        }
    }

    public final void c4(in.swiggy.android.analytics.interfaces.a aVar) {
        this.f60696d.f39125a = aVar;
    }

    public final boolean d4() {
        in.swiggy.koordinates.compass.core.b bVar = this.f60704l;
        if (bVar == null) {
            Intrinsics.l("locationContext");
            throw null;
        }
        in.swiggy.koordinates.core.e eVar = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
        eVar.getClass();
        return !(eVar.f85061a == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && eVar.b == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    }

    public final void e4() {
        Bundle bundle = this.f57508a;
        boolean z = bundle != null ? bundle.getBoolean("relaunch_home") : true;
        MutableLiveData mutableLiveData = this.K;
        if (z) {
            mutableLiveData.postValue(new l(in.swiggy.android.nux.onboarding.l.f60882a));
        }
        mutableLiveData.setValue(new l(x.f60997a));
    }

    public final void f4() {
        this.K.postValue(new l(new in.swiggy.android.nux.onboarding.m()));
    }

    public final void g4() {
        if (!d4()) {
            f4();
        } else {
            this.K.postValue(new l(in.swiggy.android.nux.onboarding.l.f60882a));
        }
    }

    public final void h4() {
        if (d4()) {
            e4();
        } else {
            in.swiggy.android.repositories.interfaces.b bVar = this.o;
            if (bVar == null) {
                Intrinsics.l("xpContext");
                throw null;
            }
            if (((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("enable_new_nu_du_flow", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true")) {
                this.z.setValue(Boolean.TRUE);
            } else {
                f4();
            }
        }
        W3().edit().remove("nuxGiftRevealSetupInProgress").apply();
    }

    public final void i4(boolean z) {
        this.f60701i = z;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        dagger.b bVar = this.R;
        if (bVar == null) {
            Intrinsics.l("illustrationsVmMembersInjector");
            throw null;
        }
        f fVar = this.V;
        bVar.injectMembers(fVar);
        in.swiggy.android.viewmodelfactoryutils.error.e eVar = new in.swiggy.android.viewmodelfactoryutils.error.e(fVar, new i(15), new GiftRevealFragmentViewModel$baseInit$2(0, this, e.class, "retryBtnClick", "retryBtnClick()V", 0), "GiftRevealFragmentViewModel");
        this.W = eVar;
        dagger.b bVar2 = this.S;
        if (bVar2 == null) {
            Intrinsics.l("errorVmFactoryMembersInjector");
            throw null;
        }
        bVar2.injectMembers(eVar);
        if (d4()) {
            return;
        }
        W3().edit().putBoolean("nuxLocationSetupInProgress", true).apply();
    }
}
