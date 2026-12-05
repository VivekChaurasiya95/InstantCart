package in.swiggy.android.nux.loginsignup.phonenumber;

import android.content.SharedPreferences;
import androidx.appcompat.widget.a1;
import androidx.compose.runtime.w2;
import androidx.compose.ui.text.input.y;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.appsflyer.AdRevenueScheme;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.network.interceptors.v;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends in.swiggy.android.mvvm.aarch.a {
    public final MutableLiveData A;
    public long A0;
    public final Lazy B;
    public final ObservableField C;
    public final ObservableField D;
    public final ObservableBoolean E;
    public String F;
    public in.swiggy.android.commons.validation.d G;
    public final ObservableBoolean H;
    public final ObservableField I;
    public final ObservableField J;
    public final ObservableField K;
    public final ObservableField L;
    public final ObservableBoolean M;
    public final ObservableBoolean N;
    public boolean O;
    public final TextColor P;
    public final TextColor Q;
    public final MutableLiveData R;
    public final MutableLiveData S;
    public in.swiggy.android.logincommon.viewmodels.d T;
    public long U;
    public boolean V;
    public boolean W;
    public boolean X;
    public in.swiggy.android.commoninterfaces.l Y;
    public final Lazy Z;
    public final Lazy c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.moengage.core.internal.repository.e f60785d = new com.moengage.core.internal.repository.e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.nux.loginsignup.analytics.loginsingup.a f60786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f60787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f60788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f60789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.a f60790i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f60791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.compass.defaulting.d f60792k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.fragmentservices.impl.e f60793l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f60794m;
    public SharedPreferences n;
    public in.swiggy.android.repositories.interfaces.b o;
    public io.reactivex.processors.a p;
    public final ObservableBoolean p0;
    public in.swiggy.android.feature.location.a q;
    public in.swiggy.koordinates.compass.core.b r;
    public SharedPreferences s;
    public in.swiggy.android.repositories.interfaces.a t;
    public in.swiggy.android.discovery.pageskeleton.request.b u;
    public in.swiggy.android.eventMigration.b v;
    public in.swiggy.android.analytics.newrelic.b w;
    public in.swiggy.android.tejas.feature.home.launchconfig.d x;
    public in.swiggy.android.feature.fingerprint.bureau.a y;
    public final MutableLiveData z;

    public i(in.swiggy.android.tejas.apiServices.f fVar, in.swiggy.android.nux.loginsignup.analytics.loginsingup.a aVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.differentialapps.b bVar, dagger.a aVar3) {
        this.f60786e = aVar;
        this.f60787f = kVar;
        this.f60788g = aVar2;
        this.f60789h = bVar;
        this.f60790i = aVar3;
        Boolean bool = Boolean.FALSE;
        MutableLiveData mutableLiveData = new MutableLiveData(bool);
        this.z = mutableLiveData;
        this.A = mutableLiveData;
        final k kVar2 = (k) this;
        final int i2 = 0;
        this.B = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.nux.loginsignup.phonenumber.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                k kVar3 = kVar2;
                switch (i3) {
                    case 0:
                        d0 viewModelScope = ViewModelKt.getViewModelScope(kVar3);
                        in.swiggy.android.compass.defaulting.d dVar = kVar3.f60792k;
                        if (dVar == null) {
                            Intrinsics.l("appDefaultingContext");
                            throw null;
                        }
                        in.swiggy.android.feature.location.a aVar4 = kVar3.q;
                        if (aVar4 == null) {
                            Intrinsics.l("checkForLocationFetchUtil");
                            throw null;
                        }
                        in.swiggy.koordinates.compass.core.b bVar2 = kVar3.r;
                        if (bVar2 == null) {
                            Intrinsics.l("locationContext");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = kVar3.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.a aVar5 = kVar3.t;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.processors.a aVar6 = kVar3.p;
                        if (aVar6 == null) {
                            Intrinsics.l("deeplinkProcessor");
                            throw null;
                        }
                        in.swiggy.android.discovery.pageskeleton.request.b bVar3 = kVar3.u;
                        if (bVar3 == null) {
                            Intrinsics.l("skeletonRequester");
                            throw null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar4 = kVar3.w;
                        if (bVar4 == null) {
                            Intrinsics.l("newrelicPerformanceUtils");
                            throw null;
                        }
                        MutableLiveData mutableLiveData2 = kVar3.z;
                        MutableLiveData mutableLiveData3 = kVar3.R;
                        in.swiggy.android.fragmentservices.impl.e eVar = kVar3.f60793l;
                        if (eVar == null) {
                            Intrinsics.l("locationComponentService");
                            throw null;
                        }
                        in.swiggy.android.eventMigration.b bVar5 = kVar3.v;
                        if (bVar5 == null) {
                            Intrinsics.l("eventPauseResumeUseCase");
                            throw null;
                        }
                        in.swiggy.android.mxn.grid.nativemxn.i iVar = new in.swiggy.android.mxn.grid.nativemxn.i(17);
                        PhoneNumberFragmentViewModel$locationPermissionHandler$2$2 phoneNumberFragmentViewModel$locationPermissionHandler$2$2 = new PhoneNumberFragmentViewModel$locationPermissionHandler$2$2(kVar3);
                        in.swiggy.android.tejas.feature.home.launchconfig.d dVar2 = kVar3.x;
                        if (dVar2 == null) {
                            Intrinsics.l("launchConfigUseCase");
                            throw null;
                        }
                        in.swiggy.android.feature.fingerprint.bureau.a aVar7 = kVar3.y;
                        if (aVar7 == null) {
                            Intrinsics.l("bureauSDKInitializer");
                            throw null;
                        }
                        Object obj = kVar3.f60790i.get();
                        obj.getClass();
                        return com.google.android.play.core.splitinstall.o.F(viewModelScope, dVar, aVar4, bVar2, sharedPreferences, aVar5, aVar6, bVar3, bVar4, mutableLiveData2, mutableLiveData3, eVar, bVar5, iVar, phoneNumberFragmentViewModel$locationPermissionHandler$2$2, dVar2, aVar7, (IFeatureFlags) obj);
                    case 1:
                        return new in.swiggy.android.dls.button.c(ButtonType.Primary, kVar3.f60787f.getString(in.swiggy.android.nux_kit.c.get_otp), null, null, true, null, 224);
                    default:
                        kVar3.f60789h.getClass();
                        return Boolean.TRUE;
                }
            }
        });
        this.C = new ObservableField("");
        this.D = new ObservableField("");
        this.E = new ObservableBoolean(false);
        this.G = new in.swiggy.android.commons.validation.d();
        this.H = new ObservableBoolean(false);
        this.I = new ObservableField();
        this.J = new ObservableField();
        this.K = new ObservableField(bool);
        this.L = new ObservableField(Boolean.TRUE);
        this.M = new ObservableBoolean(false);
        this.N = new ObservableBoolean(false);
        String strF = in.swiggy.android.commons.utils.p.f("text_color_high_emphasis");
        int iF = in.swiggy.android.dlsutils.e.f(strF == null ? "text_highest_emphasis" : strF, "button_background_primary");
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        this.P = in.swiggy.android.dlsutils.e.g(iF, textColor);
        String strF2 = in.swiggy.android.commons.utils.p.f("text_color_med_emphasis");
        this.Q = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF2 != null ? strF2 : "text_highest_emphasis", "button_background_primary"), textColor);
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.R = mutableLiveData2;
        this.S = mutableLiveData2;
        final int i3 = 1;
        this.Z = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.nux.loginsignup.phonenumber.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                k kVar3 = kVar2;
                switch (i4) {
                    case 0:
                        d0 viewModelScope = ViewModelKt.getViewModelScope(kVar3);
                        in.swiggy.android.compass.defaulting.d dVar = kVar3.f60792k;
                        if (dVar == null) {
                            Intrinsics.l("appDefaultingContext");
                            throw null;
                        }
                        in.swiggy.android.feature.location.a aVar4 = kVar3.q;
                        if (aVar4 == null) {
                            Intrinsics.l("checkForLocationFetchUtil");
                            throw null;
                        }
                        in.swiggy.koordinates.compass.core.b bVar2 = kVar3.r;
                        if (bVar2 == null) {
                            Intrinsics.l("locationContext");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = kVar3.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.a aVar5 = kVar3.t;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.processors.a aVar6 = kVar3.p;
                        if (aVar6 == null) {
                            Intrinsics.l("deeplinkProcessor");
                            throw null;
                        }
                        in.swiggy.android.discovery.pageskeleton.request.b bVar3 = kVar3.u;
                        if (bVar3 == null) {
                            Intrinsics.l("skeletonRequester");
                            throw null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar4 = kVar3.w;
                        if (bVar4 == null) {
                            Intrinsics.l("newrelicPerformanceUtils");
                            throw null;
                        }
                        MutableLiveData mutableLiveData3 = kVar3.z;
                        MutableLiveData mutableLiveData4 = kVar3.R;
                        in.swiggy.android.fragmentservices.impl.e eVar = kVar3.f60793l;
                        if (eVar == null) {
                            Intrinsics.l("locationComponentService");
                            throw null;
                        }
                        in.swiggy.android.eventMigration.b bVar5 = kVar3.v;
                        if (bVar5 == null) {
                            Intrinsics.l("eventPauseResumeUseCase");
                            throw null;
                        }
                        in.swiggy.android.mxn.grid.nativemxn.i iVar = new in.swiggy.android.mxn.grid.nativemxn.i(17);
                        PhoneNumberFragmentViewModel$locationPermissionHandler$2$2 phoneNumberFragmentViewModel$locationPermissionHandler$2$2 = new PhoneNumberFragmentViewModel$locationPermissionHandler$2$2(kVar3);
                        in.swiggy.android.tejas.feature.home.launchconfig.d dVar2 = kVar3.x;
                        if (dVar2 == null) {
                            Intrinsics.l("launchConfigUseCase");
                            throw null;
                        }
                        in.swiggy.android.feature.fingerprint.bureau.a aVar7 = kVar3.y;
                        if (aVar7 == null) {
                            Intrinsics.l("bureauSDKInitializer");
                            throw null;
                        }
                        Object obj = kVar3.f60790i.get();
                        obj.getClass();
                        return com.google.android.play.core.splitinstall.o.F(viewModelScope, dVar, aVar4, bVar2, sharedPreferences, aVar5, aVar6, bVar3, bVar4, mutableLiveData3, mutableLiveData4, eVar, bVar5, iVar, phoneNumberFragmentViewModel$locationPermissionHandler$2$2, dVar2, aVar7, (IFeatureFlags) obj);
                    case 1:
                        return new in.swiggy.android.dls.button.c(ButtonType.Primary, kVar3.f60787f.getString(in.swiggy.android.nux_kit.c.get_otp), null, null, true, null, 224);
                    default:
                        kVar3.f60789h.getClass();
                        return Boolean.TRUE;
                }
            }
        });
        final int i4 = 2;
        this.c0 = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.nux.loginsignup.phonenumber.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                k kVar3 = kVar2;
                switch (i5) {
                    case 0:
                        d0 viewModelScope = ViewModelKt.getViewModelScope(kVar3);
                        in.swiggy.android.compass.defaulting.d dVar = kVar3.f60792k;
                        if (dVar == null) {
                            Intrinsics.l("appDefaultingContext");
                            throw null;
                        }
                        in.swiggy.android.feature.location.a aVar4 = kVar3.q;
                        if (aVar4 == null) {
                            Intrinsics.l("checkForLocationFetchUtil");
                            throw null;
                        }
                        in.swiggy.koordinates.compass.core.b bVar2 = kVar3.r;
                        if (bVar2 == null) {
                            Intrinsics.l("locationContext");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = kVar3.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.a aVar5 = kVar3.t;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.processors.a aVar6 = kVar3.p;
                        if (aVar6 == null) {
                            Intrinsics.l("deeplinkProcessor");
                            throw null;
                        }
                        in.swiggy.android.discovery.pageskeleton.request.b bVar3 = kVar3.u;
                        if (bVar3 == null) {
                            Intrinsics.l("skeletonRequester");
                            throw null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar4 = kVar3.w;
                        if (bVar4 == null) {
                            Intrinsics.l("newrelicPerformanceUtils");
                            throw null;
                        }
                        MutableLiveData mutableLiveData3 = kVar3.z;
                        MutableLiveData mutableLiveData4 = kVar3.R;
                        in.swiggy.android.fragmentservices.impl.e eVar = kVar3.f60793l;
                        if (eVar == null) {
                            Intrinsics.l("locationComponentService");
                            throw null;
                        }
                        in.swiggy.android.eventMigration.b bVar5 = kVar3.v;
                        if (bVar5 == null) {
                            Intrinsics.l("eventPauseResumeUseCase");
                            throw null;
                        }
                        in.swiggy.android.mxn.grid.nativemxn.i iVar = new in.swiggy.android.mxn.grid.nativemxn.i(17);
                        PhoneNumberFragmentViewModel$locationPermissionHandler$2$2 phoneNumberFragmentViewModel$locationPermissionHandler$2$2 = new PhoneNumberFragmentViewModel$locationPermissionHandler$2$2(kVar3);
                        in.swiggy.android.tejas.feature.home.launchconfig.d dVar2 = kVar3.x;
                        if (dVar2 == null) {
                            Intrinsics.l("launchConfigUseCase");
                            throw null;
                        }
                        in.swiggy.android.feature.fingerprint.bureau.a aVar7 = kVar3.y;
                        if (aVar7 == null) {
                            Intrinsics.l("bureauSDKInitializer");
                            throw null;
                        }
                        Object obj = kVar3.f60790i.get();
                        obj.getClass();
                        return com.google.android.play.core.splitinstall.o.F(viewModelScope, dVar, aVar4, bVar2, sharedPreferences, aVar5, aVar6, bVar3, bVar4, mutableLiveData3, mutableLiveData4, eVar, bVar5, iVar, phoneNumberFragmentViewModel$locationPermissionHandler$2$2, dVar2, aVar7, (IFeatureFlags) obj);
                    case 1:
                        return new in.swiggy.android.dls.button.c(ButtonType.Primary, kVar3.f60787f.getString(in.swiggy.android.nux_kit.c.get_otp), null, null, true, null, 224);
                    default:
                        kVar3.f60789h.getClass();
                        return Boolean.TRUE;
                }
            }
        });
        this.p0 = new ObservableBoolean(false);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        this.X = false;
    }

    public final in.swiggy.android.commons.utils.contextservice.c R3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f60791j;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a S3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f60794m;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final boolean T3() {
        in.swiggy.android.repositories.interfaces.b bVar = this.o;
        if (bVar == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        if (!((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("whatsapp_default_otp_v2", "fallback").equals("variant1")) {
            return false;
        }
        SharedPreferences sharedPreferences = this.n;
        if (sharedPreferences != null) {
            return v.t(sharedPreferences, "android_whatsapp_default_otp_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        }
        Intrinsics.l("mSharedPreferences");
        throw null;
    }

    public final void U3(boolean z) throws JSONException {
        String str = this.O ? "Continue" : "-";
        k kVar = (k) this;
        JSONObject jSONObjectP = com.appsflyer.internal.k.p("OnboardingFlowType", "ExpressOnboarding");
        if (z) {
            jSONObjectP.put("click_type", "Auto_submit");
        }
        jSONObjectP.put(AdRevenueScheme.COUNTRY, kVar.q2);
        ObservableField observableField = kVar.C;
        jSONObjectP.put(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, observableField.b);
        w2 w2Var = (w2) kVar.t2;
        in.swiggy.android.analytics.gtm.c cVarF = S3().f(9999, "login", "click-login", str, a1.o(jSONObjectP, jSONObjectP, "country_code", ((y) w2Var.getValue()).f8540a.b));
        cVarF.getClass();
        S3().d(cVarF);
        if (!kVar.w2 || System.currentTimeMillis() - kVar.U <= 250) {
            return;
        }
        kVar.U = System.currentTimeMillis();
        if (!((in.swiggy.android.commons.utils.contextservice.b) kVar.R3()).J() || !kVar.H.b) {
            kVar.D.f(kVar.f60787f.getString(in.swiggy.android.nux_kit.c.network_not_available_message));
            return;
        }
        String strM = (String) observableField.b;
        if (strM == null) {
            return;
        }
        boolean z2 = true;
        kVar.g1.f(true);
        Integer num = kVar.r2;
        if (num != null && num.intValue() == 91) {
            z2 = false;
        }
        boolean z3 = z2;
        in.swiggy.android.tejas.coroutineUtils.e eVar = z3 ? kVar.c1 : kVar.C0;
        if (z3) {
            strM = w.m(((y) w2Var.getValue()).f8540a.b, "-", strM);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(kVar), null, null, new PhoneNumberFragmentViewModelV3$makeApiCallForOTP$1(eVar, strM, kVar, z3, null), 3);
    }
}
