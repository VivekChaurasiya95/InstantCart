package in.swiggy.android.discovery.pageviewmodels;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.presentation.food.v2.PageType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.crouton.DiscoveryCardCroutonViewModel;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.usecases.v1;
import in.swiggy.android.mndutils.navigation.r0;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class w implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42280a;
    public final /* synthetic */ c0 b;

    public /* synthetic */ w(c0 c0Var, int i2) {
        this.f42280a = i2;
        this.b = c0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strT;
        String strK;
        int i2 = this.f42280a;
        c0 c0Var = this.b;
        switch (i2) {
            case 0:
                c0 c0Var2 = this.b;
                in.swiggy.android.repositories.interfaces.b bVar = c0Var2.c1;
                if (bVar == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                SharedPreferences sharedPreferences = c0Var2.f42191d;
                if (com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("search_fliptext", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false)) {
                    strT = com.facebook.appevents.j.T(sharedPreferences.getString("search_bar_placeholder_home_v3", "{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Vegetables'\",\"'Atta'\",\"'Pizza'\",\"'Fruits'\",\"'Biryani'\",\"'Cake'\"]}"), "{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Vegetables'\",\"'Atta'\",\"'Pizza'\",\"'Fruits'\",\"'Biryani'\",\"'Cake'\"]}");
                } else {
                    strT = com.facebook.appevents.j.O(c0Var2.h4().getValue("android_dynamic_placeholder_enable"), com.facebook.appevents.j.O("true", true)) ? com.facebook.appevents.j.T(sharedPreferences.getString("search_bar_placeholder_home_v2", "{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Pizza'\",\"'Biryani'\",\"'Cake'\",\"'Milk'\",\"'Bread'\"],\"staticPlaceholder\":\"Search for 'Pizza'\"}"), "{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Pizza'\",\"'Biryani'\",\"'Cake'\",\"'Milk'\",\"'Bread'\"],\"staticPlaceholder\":\"Search for 'Pizza'\"}") : com.facebook.appevents.j.T(sharedPreferences.getString("search_bar_placeholder_home", "Search for dishes, restaurants & groceries"), "{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Pizza'\",\"'Biryani'\",\"'Cake'\",\"'Milk'\",\"'Bread'\"],\"staticPlaceholder\":\"Search for 'Pizza'\"}");
                }
                String str = strT;
                MediatorLiveData mediatorLiveData = c0Var2.w;
                ObservableField observableField = c0Var2.H3;
                HomeDiscoveryFragmentViewModel$discoverySearchViewModel$2$1 homeDiscoveryFragmentViewModel$discoverySearchViewModel$2$1 = new HomeDiscoveryFragmentViewModel$discoverySearchViewModel$2$1(0, c0Var2, c0.class, "openVoiceSearchHalfCard", "openVoiceSearchHalfCard()V", 0);
                String str2 = c0Var2.t;
                in.swiggy.android.commons.utils.contextservice.c cVarY3 = c0Var2.Y3();
                Map map = (Map) c0Var2.p4.getValue();
                HomeDiscoveryFragmentViewModel$discoverySearchViewModel$2$2 homeDiscoveryFragmentViewModel$discoverySearchViewModel$2$2 = new HomeDiscoveryFragmentViewModel$discoverySearchViewModel$2$2(0, c0Var2, c0.class, "collapseAppBarLayout", "collapseAppBarLayout()V", 0);
                in.swiggy.android.discovery.usecases.e eVar = c0Var2.g1;
                if (eVar != null) {
                    return new in.swiggy.android.discovery.viewmodels.n(mediatorLiveData, observableField, str, homeDiscoveryFragmentViewModel$discoverySearchViewModel$2$1, str2, cVarY3, map, false, null, homeDiscoveryFragmentViewModel$discoverySearchViewModel$2$2, eVar, null, null, null, null, false, false, 129408);
                }
                Intrinsics.l("autoTransitionToSearchUsecase");
                throw null;
            case 1:
                c0 c0Var3 = this.b;
                in.swiggy.android.mvvm.services.k kVar = c0Var3.f42192e;
                in.swiggy.koordinates.compass.core.b bVar2 = c0Var3.f42193f;
                SharedPreferences sharedPreferences2 = c0Var3.f42191d;
                in.swiggy.android.repositories.interfaces.a aVarQ4 = c0Var3.q4();
                in.swiggy.android.swiggylocation.reverseGeocode.a aVar = c0Var3.f42194g;
                io.reactivex.disposables.a aVar2 = c0Var3.f2;
                in.swiggy.android.listingkit.interfaces.k kVarI = c0Var3.I();
                in.swiggy.android.commonsui.utils.dls.i iVar = c0Var3.d2;
                if (iVar == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                in.swiggy.android.commonsui.utils.dls.j jVar = c0Var3.c2;
                if (jVar == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                in.swiggy.android.feature.address.dormantNudges.a aVar3 = c0Var3.f42195h;
                in.swiggy.android.nudgeFramework.d dVar = c0Var3.f42196i;
                in.swiggy.android.compass.defaulting.d dVar2 = c0Var3.f42197j;
                kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(c0Var3);
                dagger.a aVar4 = c0Var3.z2;
                if (aVar4 == null) {
                    Intrinsics.l("addressPresentation");
                    throw null;
                }
                Object obj = aVar4.get();
                obj.getClass();
                in.swiggy.android.swiggylocation.base.a aVar5 = (in.swiggy.android.swiggylocation.base.a) obj;
                in.swiggy.android.commons.utils.a aVar6 = c0Var3.l2;
                if (aVar6 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                in.swiggy.android.discovery.viewmodels.i iVar2 = new in.swiggy.android.discovery.viewmodels.i(kVar, bVar2, sharedPreferences2, aVarQ4, aVar, aVar2, null, kVarI, iVar, jVar, aVar3, dVar, dVar2, null, viewModelScope, false, 0, null, aVar5, ((in.swiggy.android.dependencyconfig.d) aVar6).a(), c0Var3.f42200m, 966720);
                iVar2.y0 = new HomeDiscoveryFragmentViewModel$discoveryPageHeaderViewModel$2$1$1(0, c0Var3, c0.class, "showPopupIfRequiredAndSetFlags", "showPopupIfRequiredAndSetFlags()V", 0);
                return iVar2;
            case 2:
                c0 c0Var4 = this.b;
                in.swiggy.android.commons.utils.contextservice.c cVarY4 = c0Var4.Y3();
                BusinessLine businessLine = BusinessLine.Food;
                dagger.a aVar7 = c0Var4.r2;
                if (aVar7 != null) {
                    return new in.swiggy.android.clusterwidget.masthead.i(cVarY4, businessLine, c0Var4.f42192e, aVar7, new w(c0Var4, 16), c0Var4.h3, new HomeDiscoveryFragmentViewModel$mastheadUseCase$2$1(1, c0Var4, c0.class, "updateAccountIcon", "updateAccountIcon(Ljava/lang/String;)V", 0), null, c0Var4.f42191d, c0Var4.t4(), new in.swiggy.android.cappingsdk.periodic.module.b(15), c0Var4.l4(), c0Var4.v4(), null, null, null, null, 123008);
                }
                Intrinsics.l("lazyAppBarLayoutConfig");
                throw null;
            case 3:
                dagger.a aVar8 = c0Var.J;
                if (aVar8 == null) {
                    Intrinsics.l("widgetRegistry");
                    throw null;
                }
                HashMap map2 = ((in.swiggy.android.listingkit.widgets.c) aVar8.get()).f55492d;
                dagger.a aVar9 = c0Var.y2;
                if (aVar9 != null) {
                    map2.putAll(((in.swiggy.android.feature.search.j0) aVar9.get()).b());
                    return map2;
                }
                Intrinsics.l("searchViewProvider");
                throw null;
            case 4:
                MediatorLiveData mediatorLiveData2 = c0Var.w;
                SharedPreferences sharedPreferences3 = c0Var.f42191d;
                in.swiggy.android.mvvm.services.k kVar2 = c0Var.f42192e;
                in.swiggy.android.commons.utils.contextservice.c cVarY5 = c0Var.Y3();
                in.swiggy.android.apputils.relevance.a aVar10 = c0Var.Z1;
                if (aVar10 == null) {
                    Intrinsics.l("imagePreloader");
                    throw null;
                }
                in.swiggy.android.analytics.interfaces.a aVarP4 = c0Var.p4();
                String str3 = c0Var.t;
                BusinessLine businessLine2 = BusinessLine.Food;
                in.swiggy.android.clusterwidget.masthead.i iVarR4 = c0Var.r4();
                in.swiggy.android.cappingsdk.b bVar3 = c0Var.s2;
                if (bVar3 != null) {
                    return new in.swiggy.android.clusterwidget.themedrop.c(mediatorLiveData2, sharedPreferences3, kVar2, cVarY5, aVar10, aVarP4, str3, businessLine2, iVarR4, bVar3, (in.swiggy.android.mndutils.theming.f) null, c0Var.v4(), 3072);
                }
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            case 5:
                in.swiggy.android.discovery.renderer.a aVar11 = c0Var.z3;
                if (aVar11 == null) {
                    Intrinsics.l("renderer");
                    throw null;
                }
                dagger.b bVar4 = c0Var.M;
                if (bVar4 != null) {
                    return new v1(aVar11, bVar4, ViewModelKt.getViewModelScope(c0Var), PageType.PAGE_TYPE_HOME.INSTANCE, null);
                }
                Intrinsics.l("orchestratorProviderMembersInjector");
                throw null;
            case 6:
                SharedPreferences sharedPreferences4 = c0Var.f42191d;
                in.swiggy.android.analytics.interfaces.a aVarP5 = c0Var.p4();
                String str4 = c0Var.t;
                t tVar = c0Var.v3;
                kotlinx.coroutines.d0 viewModelScope2 = ViewModelKt.getViewModelScope(c0Var);
                MutableLiveData mutableLiveData = c0Var.p4;
                return new DiscoveryCardCroutonViewModel(sharedPreferences4, aVarP5, str4, tVar, viewModelScope2, (Map) (mutableLiveData != null ? mutableLiveData.getValue() : null));
            case 7:
                kotlinx.coroutines.d0 viewModelScope3 = ViewModelKt.getViewModelScope(c0Var);
                String str5 = c0Var.t;
                dagger.a aVar12 = c0Var.u2;
                if (aVar12 == null) {
                    Intrinsics.l("matchHourStatePollingUsecase");
                    throw null;
                }
                dagger.a aVar13 = c0Var.w2;
                if (aVar13 == null) {
                    Intrinsics.l("matchStateManagerFactory");
                    throw null;
                }
                Object obj2 = aVar13.get();
                obj2.getClass();
                in.swiggy.matchhours.state.c cVar = (in.swiggy.matchhours.state.c) obj2;
                dagger.a aVar14 = c0Var.x2;
                if (aVar14 == null) {
                    Intrinsics.l("matchStateEventHandler");
                    throw null;
                }
                IFeatureFlags iFeatureFlagsH4 = c0Var.h4();
                in.swiggy.android.listingkit.interfaces.k kVarI2 = c0Var.I();
                in.swiggy.android.commons.utils.contextservice.c cVarY6 = c0Var.Y3();
                in.swiggy.android.mvvm.services.k kVar3 = c0Var.f42192e;
                dagger.a aVar15 = c0Var.v2;
                if (aVar15 == null) {
                    Intrinsics.l("globalEventFloatyTracker");
                    throw null;
                }
                Object obj3 = aVar15.get();
                obj3.getClass();
                in.swiggy.matchhours.utils.c cVar2 = (in.swiggy.matchhours.utils.c) obj3;
                in.swiggy.android.cappingsdk.b bVar5 = c0Var.s2;
                if (bVar5 != null) {
                    return new in.swiggy.matchhours.viewmodel.b(viewModelScope3, str5, aVar12, cVar, aVar14, iFeatureFlagsH4, cVarY6, kVar3, kVarI2, new z(1), new t(c0Var, 9), cVar2, bVar5, new t(c0Var, 10), 8192);
                }
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            case 8:
                in.swiggy.android.clusterwidget.masthead.i iVarR5 = c0Var.r4();
                return Integer.valueOf(iVarR5.w.b ? iVarR5.g() * (-1) : 0);
            case 9:
                return new in.swiggy.android.discovery.helpers.c(c0Var.f42199l, c0Var.h3);
            case 10:
                return new in.swiggy.android.mndutils.theming.f(c0Var.w, null);
            case 11:
                ApiSource apiSource = ApiSource.Others;
                in.swiggy.koordinates.core.e eVar2 = c0Var.d3;
                if (eVar2 != null) {
                    c0Var.O4(eVar2, apiSource);
                }
                return Unit.f87273a;
            case 12:
                return Integer.valueOf(c0Var.f42192e.m(in.swiggy.android.commonsui.ui.g.dimen_48dp));
            case 13:
                c0Var.Q3.f(false);
                MediatorLiveData mediatorLiveData3 = c0Var.w;
                Map map3 = c0Var.U3;
                if ((map3 != null ? (String) map3.get("ctaType") : null) == null || map3.get("orderId") == null) {
                    strK = defpackage.w.k("swiggy://", map3 != null ? (String) map3.get("ctaType") : null);
                } else {
                    strK = "swiggy://" + map3.get("ctaType") + "?ordId=" + map3.get("orderId");
                }
                mediatorLiveData3.setValue(new in.swiggy.android.commons.utils.l(new r0(strK, null, null)));
                return Unit.f87273a;
            case 14:
                c0Var.Q3.f(false);
                return Unit.f87273a;
            case 15:
                c0Var.p3 = true;
                return Unit.f87273a;
            case 16:
                return c0Var.d4();
            case 17:
                c0Var.w.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.u.f57388a));
                return Unit.f87273a;
            case 18:
                c0Var.a5(ApiSource.Others);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                c0Var.e4().a();
                return Unit.f87273a;
            case 20:
                c0Var.S3();
                return Unit.f87273a;
            case 21:
                return Boolean.valueOf(c0Var.D2);
            case 22:
                return Boolean.valueOf(c0Var.E2);
            case 23:
                c0Var.E2 = true;
                in.swiggy.android.overlay.handler.b bVarU4 = c0Var.u4();
                String str6 = in.swiggy.android.overlay.handler.b.f61314k;
                bVarU4.a(in.swiggy.android.overlay.data.f.f61264a, false);
                ObservableBoolean observableBoolean = c0Var.F3;
                ApiSource apiSource2 = ApiSource.PullToRefresh;
                apiSource2.getClass();
                c0Var.a5(apiSource2);
                c0Var.P4();
                if (c0Var.f42199l instanceof in.swiggy.android.discovery.models.b) {
                    c0Var.b3.f(true);
                } else {
                    observableBoolean.f(false);
                    observableBoolean.b();
                }
                return Unit.f87273a;
            case 24:
                in.swiggy.android.repositories.interfaces.b bVar6 = c0Var.c1;
                if (bVar6 != null) {
                    return Boolean.valueOf(com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar6).b("enable_gps_off_two_step_flow", "null"), false));
                }
                Intrinsics.l("xpExperimentContext");
                throw null;
            case 25:
                return Integer.valueOf(com.facebook.appevents.j.S(com.facebook.appevents.j.S(1, "1"), c0Var.h4().getValue("android_hard_refresh_retry_count")));
            case 26:
                return com.airbnb.lottie.compose.a.i("true", c0Var.h4().getValue("vertical_offset_kill_switch"), false);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                c0Var.w.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.h0.f57288a));
                return Unit.f87273a;
            case 28:
                c0Var.w.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.k0.f57310a));
                return Unit.f87273a;
            default:
                c0Var.w.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.t.f57381a));
                return Unit.f87273a;
        }
    }
}
