package in.swiggy.android.feature.landing.viewmodel;

import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.presentation.food.v2.PageType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.usecases.v1;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49430a;
    public final /* synthetic */ u b;

    public /* synthetic */ q(u uVar, int i2) {
        this.f49430a = i2;
        this.b = uVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        int i2 = this.f49430a;
        u uVar = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(com.facebook.appevents.j.O(uVar.m4().getValue("android_enable_super_plan_widget_comparison_check"), false));
            case 1:
                HashMap map = ((in.swiggy.android.listingkit.widgets.c) uVar.o5().get()).f55492d;
                dagger.a aVar = uVar.J2;
                if (aVar != null) {
                    map.putAll((HashMap) ((in.swiggy.android.feature.search.j0) aVar.get()).f50435d.getF87262a());
                    return map;
                }
                Intrinsics.l("searchViewProvider");
                throw null;
            case 2:
                MroCartScope mroCartScopeFromScopeValue = MroCartScope.INSTANCE.fromScopeValue(uVar.M5());
                MroCartScope mroCartScope = MroCartScope.AIP;
                boolean z = mroCartScopeFromScopeValue == mroCartScope;
                if (z) {
                    String value = uVar.m4().getValue("search_bar_placeholder_aip");
                    if (value == null) {
                        value = "Search for dishes or restaurants";
                    }
                    Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("swiggy").authority("contextualSearch").appendQueryParameter("entryPoint", SearchEntryPoint.AIP_SEARCH.getEntryPointName()).appendQueryParameter("cartScope", mroCartScope.getScopeValue()).appendQueryParameter("extra_mro_cart_scope", mroCartScope.getScopeValue());
                    builderAppendQueryParameter.appendQueryParameter(ComposeSessionReplayConstants.CSS.PLACEHOLDER, value);
                    String string = builderAppendQueryParameter.build().toString();
                    string.getClass();
                    in.swiggy.android.listingkit.interfaces.k.v(uVar.I(), "deeplink", string, null, 4);
                } else {
                    String str2 = uVar.V4;
                    String strI = in.swiggy.android.searchutils.c.i(str2 != null ? str2 : "", uVar.X4);
                    boolean zL = in.swiggy.android.searchutils.c.l(uVar.m4());
                    if (zL) {
                        strI = in.swiggy.android.searchutils.c.h(strI, "is_pre_search_xp_enabled=" + zL);
                    }
                    in.swiggy.android.listingkit.interfaces.k.v(uVar.I(), "deeplink", strI, null, 4);
                }
                if (uVar.Y4 || z) {
                    if (z) {
                        str = "AIP";
                    } else {
                        str = uVar.W4;
                        if (str == null) {
                            str = "gourmet_searchBanner";
                        }
                    }
                    String str3 = str;
                    in.swiggy.android.analytics.interfaces.a aVarB4 = uVar.b4();
                    String str4 = uVar.Y1;
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    String str5 = uVar.D4;
                    String str6 = uVar.t3;
                    aVar2.getClass();
                    uVar.b4().d(aVarB4.s(str4, "click-image-card-item", "-", 1, str3, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str5, str6)));
                }
                return Unit.f87273a;
            case 3:
                Bundle bundle = uVar.f57508a;
                FlowContext flowContext = bundle != null ? (FlowContext) bundle.getParcelable("flowContext") : null;
                if (flowContext != null) {
                    return flowContext;
                }
                return null;
            case 4:
                return new in.swiggy.android.mndutils.theming.f(uVar.c4, null);
            case 5:
                in.swiggy.android.commons.utils.contextservice.c cVarV3 = uVar.V3();
                BusinessLine businessLine = BusinessLine.Food;
                dagger.a aVar3 = uVar.l4;
                if (aVar3 == null) {
                    Intrinsics.l("lazyAppBarLayoutConfig");
                    throw null;
                }
                in.swiggy.android.mvvm.services.k kVarF4 = uVar.f4();
                ObservableArrayList observableArrayList = uVar.Z;
                SharedPreferences sharedPreferences = uVar.f2;
                in.swiggy.android.analytics.newrelic.b bVarE4 = uVar.e4();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = uVar.C;
                if (bVar != null) {
                    return new in.swiggy.android.clusterwidget.masthead.i(cVarV3, businessLine, kVarF4, aVar3, new q(uVar, 16), observableArrayList, new in.swiggy.android.dosplitbill.presentation.ui.b(27), null, sharedPreferences, bVarE4, new in.swiggy.android.cappingsdk.periodic.module.b(15), (in.swiggy.android.mndutils.theming.f) uVar.m4.getF87262a(), bVar, null, null, null, null, 123008);
                }
                Intrinsics.l("pageSkeletonDataManager");
                throw null;
            case 6:
                in.swiggy.android.discovery.contextualtrigger.triggers.d dVar = new in.swiggy.android.discovery.contextualtrigger.triggers.d(uVar.f4());
                dVar.f41717a.f85302a = dVar.b.s(in.swiggy.android.commonapp.f.dimen_45dp);
                return dVar;
            case 7:
                return new in.swiggy.android.listingkit.f((List) uVar.Z, uVar.g4(), uVar.m4(), Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) uVar.V3()).b.d()), Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) uVar.V3()).b.c()), (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 448);
            case 8:
                in.swiggy.android.discovery.contextualtrigger.triggers.d dVar2 = new in.swiggy.android.discovery.contextualtrigger.triggers.d(uVar.f4());
                dVar2.f41717a.f85302a = dVar2.b.s(in.swiggy.android.commonapp.f.dimen_45dp);
                return dVar2;
            case 9:
                kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(uVar);
                String str7 = uVar.Y1;
                dagger.a aVar4 = uVar.y4;
                if (aVar4 == null) {
                    Intrinsics.l("matchHourStatePollingUsecase");
                    throw null;
                }
                dagger.a aVar5 = uVar.A4;
                if (aVar5 == null) {
                    Intrinsics.l("matchStateManagerFactory");
                    throw null;
                }
                Object obj = aVar5.get();
                obj.getClass();
                in.swiggy.matchhours.state.c cVar = (in.swiggy.matchhours.state.c) obj;
                dagger.a aVar6 = uVar.v4;
                if (aVar6 == null) {
                    Intrinsics.l("matchStateEventHandler");
                    throw null;
                }
                IFeatureFlags iFeatureFlagsM4 = uVar.m4();
                in.swiggy.android.listingkit.interfaces.k kVarI = uVar.I();
                in.swiggy.android.commons.utils.contextservice.c cVarV4 = uVar.V3();
                in.swiggy.android.mvvm.services.k kVarF5 = uVar.f4();
                dagger.a aVar7 = uVar.z4;
                if (aVar7 == null) {
                    Intrinsics.l("globalEventFloatyTracker");
                    throw null;
                }
                Object obj2 = aVar7.get();
                obj2.getClass();
                in.swiggy.matchhours.utils.c cVar2 = (in.swiggy.matchhours.utils.c) obj2;
                in.swiggy.android.cappingsdk.b bVar2 = uVar.K2;
                if (bVar2 != null) {
                    return new in.swiggy.matchhours.viewmodel.b(viewModelScope, str7, aVar4, cVar, aVar6, iFeatureFlagsM4, cVarV4, kVarF5, kVarI, new in.swiggy.android.dosplitbill.presentation.ui.b(25), new s(uVar, 6), cVar2, bVar2, (Function1) null, 24576);
                }
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            case 10:
                return new in.swiggy.matchhours.domain.d(uVar.e5());
            case 11:
                z zVar = uVar.O3;
                if (zVar != null) {
                    zVar.b();
                }
                return Unit.f87273a;
            case 12:
                f.A4(uVar, null, 3);
                return Unit.f87273a;
            case 13:
                if (((Boolean) uVar.K4.getF87262a()).booleanValue()) {
                    return ((in.swiggy.android.listingkit.f) uVar.H4.getF87262a()).f();
                }
                return null;
            case 14:
                uVar.h4(in.swiggy.android.feature.landing.navigation.p.f49287a);
                in.swiggy.android.analytics.interfaces.a aVarB5 = uVar.b4();
                String str8 = uVar.Y1;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar8 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str9 = uVar.D4;
                String str10 = uVar.t3;
                aVar8.getClass();
                uVar.b4().d(aVarB5.v(9999, str8, "click-back-button", "-", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str9, str10)));
                return Unit.f87273a;
            case 15:
                return Boolean.valueOf(in.swiggy.android.widget.list.unserviceable.restaurant.di.b.A(uVar.m4(), uVar.Y1));
            case 16:
                return uVar.Q4();
            case 17:
                in.swiggy.android.mvvm.services.k kVarF6 = uVar.f4();
                in.swiggy.koordinates.compass.core.b bVarX3 = uVar.X3();
                SharedPreferences sharedPreferences2 = uVar.f2;
                in.swiggy.android.repositories.interfaces.a aVarD4 = uVar.d4();
                in.swiggy.android.swiggylocation.reverseGeocode.a aVar9 = uVar.h2;
                io.reactivex.disposables.a aVar10 = uVar.a2;
                ObservableBoolean observableBoolean = uVar.N2;
                in.swiggy.android.commonsui.utils.dls.i iVarU4 = uVar.U4();
                in.swiggy.android.commonsui.utils.dls.j jVarV4 = uVar.V4();
                in.swiggy.android.feature.address.dormantNudges.a aVar11 = uVar.i2;
                in.swiggy.android.nudgeFramework.d dVar3 = uVar.j2;
                in.swiggy.android.compass.defaulting.d dVar4 = uVar.f30500h;
                if (dVar4 == null) {
                    Intrinsics.l("appDefaultingContext");
                    throw null;
                }
                kotlinx.coroutines.d0 viewModelScope2 = ViewModelKt.getViewModelScope(uVar);
                in.swiggy.android.swiggylocation.base.a aVar12 = uVar.B4;
                if (aVar12 == null) {
                    Intrinsics.l("addressPresentation");
                    throw null;
                }
                in.swiggy.android.commons.utils.a aVar13 = uVar.w;
                if (aVar13 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar13).a();
                in.swiggy.android.splashcommon.b bVar3 = uVar.q4;
                if (bVar3 != null) {
                    return new in.swiggy.android.discovery.viewmodels.i(kVarF6, bVarX3, sharedPreferences2, aVarD4, aVar9, aVar10, observableBoolean, null, iVarU4, jVarV4, aVar11, dVar3, dVar4, null, viewModelScope2, false, 0, null, aVar12, appTypeA, bVar3, 950656);
                }
                Intrinsics.l("splashRevampUseCase");
                throw null;
            case 18:
                in.swiggy.android.mxn.renderer.b bVar4 = uVar.A2;
                if (bVar4 == null) {
                    Intrinsics.l("landingRenderer");
                    throw null;
                }
                dagger.b bVar5 = uVar.u2;
                if (bVar5 != null) {
                    return new v1(bVar4, bVar5, ViewModelKt.getViewModelScope(uVar), PageType.PAGE_TYPE_LANDING.INSTANCE, null);
                }
                Intrinsics.l("orchestratorProviderMembersInjector");
                throw null;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                u uVar2 = this.b;
                SharedPreferences sharedPreferences3 = uVar2.f2;
                in.swiggy.android.widget.restaurant.commons.services.i iVar = uVar2.E2;
                if (iVar == null) {
                    Intrinsics.l("saveRestaurantService");
                    throw null;
                }
                ObservableArrayList observableArrayList2 = uVar2.Z;
                in.swiggy.android.listingkit.interfaces.k kVarI2 = uVar2.I();
                String str11 = uVar2.Y1;
                in.swiggy.android.mvvm.services.k kVarF7 = uVar2.f4();
                in.swiggy.android.commons.utils.contextservice.c cVarV5 = uVar2.V3();
                in.swiggy.android.analytics.interfaces.a aVarB6 = uVar2.b4();
                kotlinx.coroutines.d0 viewModelScope3 = ViewModelKt.getViewModelScope(uVar2);
                String str12 = uVar2.t3;
                return new in.swiggy.android.feature.explicitSignals.helpers.d(sharedPreferences3, iVar, observableArrayList2, kVarI2, str11, kVarF7, cVarV5, aVarB6, viewModelScope3, uVar2, in.swiggy.android.feature.egregiouscart.d.i(new Pair("collection_id", str12 != null ? str12 : "")), uVar2.d4());
            default:
                uVar.L5();
                return Unit.f87273a;
        }
    }
}
