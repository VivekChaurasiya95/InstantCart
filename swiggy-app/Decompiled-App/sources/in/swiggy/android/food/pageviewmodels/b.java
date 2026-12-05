package in.swiggy.android.food.pageviewmodels;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.pageviewmodels.i0;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50924a;
    public final /* synthetic */ y b;

    public /* synthetic */ b(y yVar, int i2) {
        this.f50924a = i2;
        this.b = yVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strT;
        int i2 = this.f50924a;
        int i3 = 8;
        int i4 = 2;
        int i5 = 5;
        int i6 = 4;
        int i7 = 3;
        int i8 = 6;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        int i9 = 1;
        y yVar = this.b;
        switch (i2) {
            case 0:
                if (!yVar.A4) {
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), null, null, new FoodDiscoveryFragmentViewModel$addAddressBarViewModel$1$1(yVar, null), 3);
                }
                yVar.W6();
                return Unit.f87273a;
            case 1:
                y yVar2 = this.b;
                in.swiggy.android.commonsui.utils.dls.i iVar = yVar2.c5;
                if (iVar == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                in.swiggy.android.commonsui.utils.dls.j jVar = yVar2.b5;
                if (jVar == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                in.swiggy.android.commons.utils.contextservice.c cVarT4 = yVar2.t4();
                BusinessLine businessLine = BusinessLine.Food;
                FoodDiscoveryFragmentViewModel$blPathwaysUseCase$2$1 foodDiscoveryFragmentViewModel$blPathwaysUseCase$2$1 = new FoodDiscoveryFragmentViewModel$blPathwaysUseCase$2$1(0, yVar2, y.class, "onPathwaysTabClick", "onPathwaysTabClick()V", 0);
                ObservableArrayList observableArrayList = yVar2.t3;
                FoodDiscoveryFragmentViewModel$blPathwaysUseCase$2$2 foodDiscoveryFragmentViewModel$blPathwaysUseCase$2$2 = new FoodDiscoveryFragmentViewModel$blPathwaysUseCase$2$2(0, yVar2, y.class, "loadMore", "loadMore()V", 0);
                FoodDiscoveryFragmentViewModel$blPathwaysUseCase$2$3 foodDiscoveryFragmentViewModel$blPathwaysUseCase$2$3 = new FoodDiscoveryFragmentViewModel$blPathwaysUseCase$2$3(4, yVar2, y.class, "onPrimaryFiltersChanged", "onPrimaryFiltersChanged(Ljava/util/HashMap;Lin/swiggy/android/tejas/feature/home/model/primaryfilter/FacetProperties;Lin/swiggy/android/tejas/feature/home/model/primaryfilter/PrimaryFilterItem;Lin/swiggy/android/tejas/feature/restaurant/model/PrimaryFilterMetaDetails;)V", 0);
                IFeatureFlags iFeatureFlags = yVar2.f50971j;
                dagger.b bVar = yVar2.D2;
                if (bVar == null) {
                    Intrinsics.l("paginationDelegateMembersInjector");
                    throw null;
                }
                in.swiggy.android.mvvm.services.k kVar = yVar2.f50966e;
                in.swiggy.android.cappingsdk.b bVar2 = yVar2.m3;
                if (bVar2 != null) {
                    return new in.swiggy.android.blpathways.e(iVar, jVar, businessLine, cVarT4, kVar, foodDiscoveryFragmentViewModel$blPathwaysUseCase$2$1, foodDiscoveryFragmentViewModel$blPathwaysUseCase$2$2, new s(yVar2, objArr == true ? 1 : 0), observableArrayList, iFeatureFlags, bVar, bVar2, foodDiscoveryFragmentViewModel$blPathwaysUseCase$2$3, yVar2.f50965d, yVar2.Y4(), yVar2.o4(), new FoodDiscoveryFragmentViewModel$blPathwaysUseCase$2$4(0, yVar2, y.class, "captureSortFilterSnapshot", "captureSortFilterSnapshot()Lin/swiggy/android/blpathways/cache/SortFilterSnapshot;", 0), new FoodDiscoveryFragmentViewModel$blPathwaysUseCase$2$5(1, yVar2, y.class, "applySortFilterSnapshot", "applySortFilterSnapshot(Lin/swiggy/android/blpathways/cache/SortFilterSnapshot;)V", 0), yVar2.Y, yVar2.p4(), new s(yVar2, i9));
                }
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            case 2:
                y yVar3 = this.b;
                d0 viewModelScope = ViewModelKt.getViewModelScope(yVar3);
                String str = yVar3.E;
                dagger.a aVar = yVar3.o3;
                if (aVar == null) {
                    Intrinsics.l("matchHourStatePollingUsecase");
                    throw null;
                }
                dagger.a aVar2 = yVar3.p3;
                if (aVar2 == null) {
                    Intrinsics.l("matchStateManagerFactory");
                    throw null;
                }
                Object obj = aVar2.get();
                obj.getClass();
                in.swiggy.matchhours.state.c cVar = (in.swiggy.matchhours.state.c) obj;
                dagger.a aVar3 = yVar3.r3;
                if (aVar3 == null) {
                    Intrinsics.l("matchStateEventHandler");
                    throw null;
                }
                IFeatureFlags iFeatureFlags2 = yVar3.f50971j;
                in.swiggy.android.listingkit.interfaces.k kVarI = yVar3.I();
                FoodDiscoveryFragmentViewModel$matchHourViewModel$2$1 foodDiscoveryFragmentViewModel$matchHourViewModel$2$1 = new FoodDiscoveryFragmentViewModel$matchHourViewModel$2$1(1, yVar3, y.class, "isActionable", "isActionable(Lin/swiggy/matchhours_kit/state/MatchState;)Z", 0);
                in.swiggy.android.commons.utils.contextservice.c cVarT5 = yVar3.t4();
                in.swiggy.android.mvvm.services.k kVar2 = yVar3.f50966e;
                dagger.a aVar4 = yVar3.q3;
                if (aVar4 == null) {
                    Intrinsics.l("globalEventFloatyTracker");
                    throw null;
                }
                Object obj2 = aVar4.get();
                obj2.getClass();
                in.swiggy.matchhours.utils.c cVar2 = (in.swiggy.matchhours.utils.c) obj2;
                in.swiggy.android.cappingsdk.b bVar3 = yVar3.m3;
                if (bVar3 != null) {
                    return new in.swiggy.matchhours.viewmodel.b(viewModelScope, str, aVar, cVar, aVar3, iFeatureFlags2, cVarT5, kVar2, kVarI, foodDiscoveryFragmentViewModel$matchHourViewModel$2$1, new d(yVar3, i8), cVar2, bVar3, new b(yVar3, 13), new d(yVar3, i3));
                }
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            case 3:
                y yVar4 = this.b;
                IFeatureFlags iFeatureFlags3 = yVar4.f50971j;
                SharedPreferences sharedPreferences = yVar4.f50965d;
                iFeatureFlags3.getClass();
                boolean zO = com.facebook.appevents.j.O(iFeatureFlags3.getValue("android_dynamic_placeholder_enable"), com.facebook.appevents.j.O("true", true));
                in.swiggy.android.commons.utils.a aVar5 = yVar4.r;
                if (zO) {
                    in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar5;
                    AppType appTypeA = dVar.a();
                    appTypeA.getClass();
                    int[] iArr = in.swiggy.android.utils.p.f68083a;
                    String str2 = iArr[appTypeA.ordinal()] == 1 ? "search_bar_config_toing_v2" : "search_bar_placeholder_food_v2";
                    AppType appTypeA2 = dVar.a();
                    appTypeA2.getClass();
                    String str3 = iArr[appTypeA2.ordinal()] == 1 ? "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Burger'\",\"'Pizza'\",\"'Fries'\"]},\"height\":52,\"searchLink\":\"toing://explore?keyboard=true\"}" : "{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Pizza'\",\"'Biryani'\",\"'Cake'\"],\"staticPlaceholder\":\"Search for 'Pizza'\"}";
                    strT = com.facebook.appevents.j.T(sharedPreferences.getString(str2, str3), str3);
                } else {
                    in.swiggy.android.dependencyconfig.d dVar2 = (in.swiggy.android.dependencyconfig.d) aVar5;
                    AppType appTypeA3 = dVar2.a();
                    appTypeA3.getClass();
                    int[] iArr2 = in.swiggy.android.utils.p.f68083a;
                    String str4 = iArr2[appTypeA3.ordinal()] == 1 ? "search_bar_placeholder_toing" : "search_bar_placeholder_food";
                    AppType appTypeA4 = dVar2.a();
                    appTypeA4.getClass();
                    String str5 = iArr2[appTypeA4.ordinal()] == 1 ? "Search, Order, Repeat" : "Search for dishes & restaurants";
                    strT = com.facebook.appevents.j.T(sharedPreferences.getString(str4, str5), str5);
                }
                MediatorLiveData mediatorLiveData = yVar4.S;
                ObservableField observableField = yVar4.x4;
                FoodDiscoveryFragmentViewModel$discoverySearchViewModel$2$1 foodDiscoveryFragmentViewModel$discoverySearchViewModel$2$1 = new FoodDiscoveryFragmentViewModel$discoverySearchViewModel$2$1(0, yVar4, y.class, "openVoiceSearchHalfCard", "openVoiceSearchHalfCard()V", 0);
                String str6 = yVar4.E;
                in.swiggy.android.commons.utils.contextservice.c cVarT6 = yVar4.t4();
                Map map = (Map) yVar4.R5.getValue();
                FoodDiscoveryFragmentViewModel$discoverySearchViewModel$2$2 foodDiscoveryFragmentViewModel$discoverySearchViewModel$2$2 = new FoodDiscoveryFragmentViewModel$discoverySearchViewModel$2$2(0, yVar4, y.class, "collapseAppBarLayout", "collapseAppBarLayout()V", 0);
                in.swiggy.android.discovery.usecases.e eVar = yVar4.V2;
                if (eVar != null) {
                    boolean z = !yVar4.Y4;
                    return new in.swiggy.android.discovery.viewmodels.n(mediatorLiveData, observableField, strT, foodDiscoveryFragmentViewModel$discoverySearchViewModel$2$1, str6, cVarT6, map, z, null, foodDiscoveryFragmentViewModel$discoverySearchViewModel$2$2, eVar, null, null, null, null, false, z, 63744);
                }
                Intrinsics.l("autoTransitionToSearchUsecase");
                throw null;
            case 4:
                SharedPreferences sharedPreferences2 = yVar.f50965d;
                IFeatureFlags iFeatureFlags4 = yVar.f50971j;
                Lazy lazy = yVar.C0;
                return new in.swiggy.android.food.pmm.l(sharedPreferences2, iFeatureFlags4, new FoodDiscoveryFragmentViewModel$aiSearchPmmUseCase$2$1(3, (in.swiggy.android.food.pmm.b) lazy.getF87262a(), in.swiggy.android.food.pmm.b.class, "trackImpression", "trackImpression(ILjava/lang/String;Ljava/util/List;)V", 0), new FoodDiscoveryFragmentViewModel$aiSearchPmmUseCase$2$2(2, (in.swiggy.android.food.pmm.b) lazy.getF87262a(), in.swiggy.android.food.pmm.b.class, "trackAction", "trackAction(Lin/swiggy/android/food/pmm/AiSearchPmmAction;I)V", 0));
            case 5:
                y yVar5 = this.b;
                in.swiggy.android.commons.utils.contextservice.c cVarT7 = yVar5.t4();
                BusinessLine businessLine2 = BusinessLine.Food;
                dagger.a aVarN4 = yVar5.N4();
                in.swiggy.android.mvvm.services.k kVar3 = yVar5.f50966e;
                ObservableArrayList observableArrayList2 = yVar5.t3;
                FoodDiscoveryFragmentViewModel$mastheadUseCase$2$1 foodDiscoveryFragmentViewModel$mastheadUseCase$2$1 = new FoodDiscoveryFragmentViewModel$mastheadUseCase$2$1(1, yVar5, y.class, "updateAccountIcon", "updateAccountIcon(Ljava/lang/String;)V", 0);
                SharedPreferences sharedPreferences3 = yVar5.f50965d;
                in.swiggy.android.analytics.newrelic.b bVar4 = yVar5.C2;
                if (bVar4 != null) {
                    return new in.swiggy.android.clusterwidget.masthead.i(cVarT7, businessLine2, kVar3, aVarN4, new b(yVar5, 9), observableArrayList2, foodDiscoveryFragmentViewModel$mastheadUseCase$2$1, null, sharedPreferences3, bVar4, new b(yVar5, 10), yVar5.K4(), yVar5.Y4(), new e(yVar5, objArr2 == true ? 1 : 0), new b(yVar5, 11), new e(yVar5, i9), new FoodDiscoveryFragmentViewModel$mastheadUseCase$2$2(0, yVar5, y.class, "isMastheadPreDrawSyncEnabled", "isMastheadPreDrawSyncEnabled()Z", 0), 128);
                }
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            case 6:
                in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) yVar.J.b;
                if (iVar2 != null) {
                    iVar2.a();
                }
                return Unit.f87273a;
            case 7:
                in.swiggy.android.discovery.viewmodels.i iVar3 = (in.swiggy.android.discovery.viewmodels.i) yVar.J.b;
                if (iVar3 != null) {
                    iVar3.a();
                }
                return Unit.f87273a;
            case 8:
                return yVar.E;
            case 9:
                return (in.swiggy.android.clusterwidget.usecase.a) yVar.w4().f43206k.getF87262a();
            case 10:
                return Boolean.valueOf(yVar.f50974m.c());
            case 11:
                Boolean bool = (Boolean) yVar.U5.b;
                return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
            case 12:
                return Boolean.valueOf(yVar.q4().e().w.b);
            case 13:
                yVar.C3 = true;
                return Unit.f87273a;
            case 14:
                return Boolean.valueOf(yVar.x3);
            case 15:
                return Boolean.valueOf(yVar.y3);
            case 16:
                yVar.y3 = true;
                in.swiggy.android.overlay.handler.b bVarW4 = yVar.W4();
                String str7 = in.swiggy.android.overlay.handler.b.f61314k;
                bVarW4.a(in.swiggy.android.overlay.data.f.f61264a, false);
                yVar.H6("manual");
                yVar.i4(ApiSource.PullToRefresh, RequestMode.REQUEST_MODE_MANUAL_REFRESH.INSTANCE);
                yVar.b6();
                return Unit.f87273a;
            case 17:
                return Integer.valueOf((yVar.f50966e.n(in.swiggy.android.commonsui.ui.g.margin_large) * 6) + ((in.swiggy.android.discovery.datamanager.c) yVar.Y4()).e());
            case 18:
                yVar.i6(false);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                yVar.n5().l(yVar.v, true);
                yVar.n5().j();
                return Unit.f87273a;
            case 20:
                return new in.swiggy.android.listingkit.f((List) yVar.t3, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
            case 21:
                return new in.swiggy.android.dish.impl.b(new d(yVar, i4));
            case 22:
                return Boolean.valueOf(Intrinsics.e(yVar.f50971j.getValue("ux4_search_bar_sticky_xp"), "true"));
            case 23:
                return Boolean.valueOf(Intrinsics.e(yVar.f50971j.getValue("ux4_facet_scroll_features_xp"), "true"));
            case 24:
                return com.airbnb.lottie.compose.a.h(yVar.f50971j, "android_smart_filter_bottom_bar_behavior_enabled", true);
            case 25:
                return new in.swiggy.android.food.utils.m(yVar.f50966e, yVar.X4(), ((Boolean) yVar.k5.getF87262a()).booleanValue(), new e(yVar, i8), new s(yVar, i7), new s(yVar, i6), new s(yVar, i5), new s(yVar, i8), new s(yVar, 7), new s(yVar, i3), new d(yVar, 25));
            case 26:
                return new i0(new d(yVar, i7), new d(yVar, i6), yVar.S4(), yVar.l5(), yVar.f50966e, yVar.t4(), new d(yVar, i5), yVar.f50971j, new b(yVar, 12), new e(yVar, i4));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return yVar.f50966e.getString(in.swiggy.android.food.f.food_sticky_container_tag_v2_gourmet);
            case 28:
                return yVar.f50966e.getString(in.swiggy.android.food.f.food_sticky_container_tag_v2);
            default:
                return yVar.f50966e.getString(in.swiggy.android.food.f.food_sticky_container_tag_v3);
        }
    }
}
