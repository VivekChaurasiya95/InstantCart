package in.swiggy.android.menupage.widgetviewmodel;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.instamart_tooltip_kit.e0;
import in.swiggy.android.instamart_tooltip_kit.l0;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.menu.filter.model.MenuFilterType;
import in.swiggy.android.tejas.feature.menu.filter.model.MenuFilterVegClassifier;
import in.swiggy.android.tejas.feature.relevance.model.MenuToggleIdentifier;
import in.swiggy.android.view.filtergroup.u;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends in.swiggy.android.mvvm.aarch.a {
    public static final int x1 = in.swiggy.android.dls.h.spacing_medium;
    public final ObservableBoolean A;
    public boolean A0;
    public final ObservableBoolean B;
    public final r C;
    public boolean C0;
    public final ObservableBoolean D;
    public final ObservableBoolean E;
    public final ObservableBoolean F;
    public final ObservableBoolean G;
    public MenuFilterAction H;
    public boolean I;
    public boolean J;
    public int K;
    public boolean L;
    public final ArrayList M;
    public final ArrayList N;
    public final LinkedHashSet O;
    public ArrayList P;
    public LinkedHashSet Q;
    public boolean R;
    public final LinkedHashMap S;
    public boolean T;
    public WeakReference U;
    public final ArrayList V;
    public final Lazy W;
    public final Lazy X;
    public final Lazy Y;
    public final Lazy Z;
    public final Lazy c0;
    public boolean c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f57030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.filter.model.b f57031e;
    public final LinkedHashSet e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Restaurant f57032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final FilterUiType f57033g;
    public boolean g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f57034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f57035i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f57036j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f57037k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f57038l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f57039m;
    public in.swiggy.android.repositories.interfaces.b n;
    public IFeatureFlags o;
    public SharedPreferences p;
    public final Lazy p0;
    public boolean p1;
    public in.swiggy.android.listingkit.handlers.a q;
    public in.swiggy.android.listingkit.handlers.c r;
    public in.swiggy.android.repositories.saveablecontexts.d s;
    public in.swiggy.android.menu.impl.a t;
    public dagger.a u;
    public final Lazy v;
    public final Lazy w;
    public final int x;
    public final ObservableInt y;
    public final ObservableBoolean z;

    public k(AnalyticsData analyticsData, in.swiggy.android.tejas.feature.menu.filter.model.b bVar, Restaurant restaurant, FilterUiType filterUiType) {
        bVar.getClass();
        filterUiType.getClass();
        this.f57030d = analyticsData;
        this.f57031e = bVar;
        this.f57032f = restaurant;
        this.f57033g = filterUiType;
        final int i2 = 2;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.i
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                Object failure;
                String screenName;
                String screenName2;
                Map<String, String> extraData;
                Integer enableFilterTriggerCount;
                Integer disableFilterTriggerCount;
                int i3 = i2;
                String str = "menu";
                boolean zBooleanValue = false;
                int iIntValue = 2;
                k kVar = this.b;
                switch (i3) {
                    case 0:
                        k kVar2 = this.b;
                        AnalyticsData analyticsData2 = kVar2.f57030d;
                        if (analyticsData2 != null && (screenName = analyticsData2.getScreenName()) != null) {
                            str = screenName;
                        }
                        in.swiggy.android.mvvm.services.k kVarB4 = kVar2.b4();
                        IFeatureFlags iFeatureFlagsZ3 = kVar2.Z3();
                        SharedPreferences sharedPreferencesE4 = kVar2.e4();
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(kVar2.X3(), false, null, null, false, false, 511);
                        MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 menuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 = new MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1(1, kVar2, k.class, "onMenuSearchTooltipEvent", "onMenuSearchTooltipEvent(Lin/swiggy/android/instamart_tooltip_kit/MenuSearchTooltipDelegateViewModel$Companion$MenuSearchTooltipEvent;)V", 0);
                        dagger.a aVar = kVar2.u;
                        if (aVar != null) {
                            return new l0(str, kVarB4, iFeatureFlagsZ3, sharedPreferencesE4, aVarB, menuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1, ((c0) aVar.get()).g(), kVar2.V);
                        }
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    case 1:
                        k kVar3 = this.b;
                        AnalyticsData analyticsData3 = kVar3.f57030d;
                        if (analyticsData3 != null && (screenName2 = analyticsData3.getScreenName()) != null) {
                            str = screenName2;
                        }
                        in.swiggy.android.mvvm.services.k kVarB5 = kVar3.b4();
                        IFeatureFlags iFeatureFlagsZ4 = kVar3.Z3();
                        SharedPreferences sharedPreferencesE5 = kVar3.e4();
                        in.swiggy.android.commonsui.utils.dls.a aVarB2 = in.swiggy.android.commonsui.utils.dls.j.b(kVar3.X3(), false, null, null, false, false, 511);
                        MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 menuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 = new MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1(1, kVar3, k.class, "onTooltipDelegateEvent", "onTooltipDelegateEvent(Lin/swiggy/android/instamart_tooltip_kit/MenuFilterTooltipDelegateViewModel$Companion$FilterTooltipSupportedWidgetEvent;)V", 0);
                        dagger.a aVar2 = kVar3.u;
                        if (aVar2 != null) {
                            return new e0(str, kVarB5, iFeatureFlagsZ4, sharedPreferencesE5, aVarB2, menuFilterBadgeViewModelV5$filterDelegateViewModel$2$1, ((c0) aVar2.get()).g(), kVar3.V);
                        }
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    case 2:
                        AnalyticsData analyticsData4 = kVar.f57030d;
                        in.swiggy.android.tejas.feature.menu.filter.model.b bVar2 = kVar.f57031e;
                        if (analyticsData4 != null && (extraData = analyticsData4.getExtraData()) != null) {
                            return extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = bVar2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = bVar2.getWidgetId();
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 3:
                        in.swiggy.android.analytics.interfaces.a aVar4 = kVar.f57039m;
                        if (aVar4 != null) {
                            return new in.swiggy.android.menupage.analytics.b(aVar4, kVar.b4());
                        }
                        Intrinsics.l("eventHandler");
                        throw null;
                    case 4:
                        try {
                            String string = kVar.e4().getString("progressive_banner_config", "{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}");
                            if (string != null && !StringsKt.T(string)) {
                                try {
                                    kotlin.k kVar4 = Result.b;
                                    failure = Boolean.valueOf(new JSONObject(string).length() > 0);
                                } catch (Throwable th) {
                                    kotlin.k kVar5 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (Result.a(failure) != null) {
                                    failure = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
                                cVarT.getClass();
                                objB = cVarT.b(string, new MenuFilterBadgeViewModelV5$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT2 = kotlin.jvm.internal.m.t();
                                cVarT2.getClass();
                                objB = cVarT2.b("{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}", new MenuFilterBadgeViewModelV5$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) objB;
                        } catch (Exception e2) {
                            w.g("Error in parsing ProgressiveBannerConfig : " + e2);
                            return null;
                        }
                    case 5:
                        in.swiggy.android.repositories.interfaces.b bVar3 = kVar.n;
                        if (bVar3 != null) {
                            return Boolean.valueOf(com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar3).b("pp_auto_veg_enable", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                        }
                        Intrinsics.l("xExperimentContext");
                        throw null;
                    case 6:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) kVar.Y.getF87262a();
                        if (dVar != null && (enableFilterTriggerCount = dVar.getEnableFilterTriggerCount()) != null) {
                            iIntValue = enableFilterTriggerCount.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                    default:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar2 = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) kVar.Y.getF87262a();
                        if (dVar2 != null && (disableFilterTriggerCount = dVar2.getDisableFilterTriggerCount()) != null) {
                            iIntValue = disableFilterTriggerCount.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        final int i3 = 3;
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.i
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                Object failure;
                String screenName;
                String screenName2;
                Map<String, String> extraData;
                Integer enableFilterTriggerCount;
                Integer disableFilterTriggerCount;
                int i4 = i3;
                String str = "menu";
                boolean zBooleanValue = false;
                int iIntValue = 2;
                k kVar = this.b;
                switch (i4) {
                    case 0:
                        k kVar2 = this.b;
                        AnalyticsData analyticsData2 = kVar2.f57030d;
                        if (analyticsData2 != null && (screenName = analyticsData2.getScreenName()) != null) {
                            str = screenName;
                        }
                        in.swiggy.android.mvvm.services.k kVarB4 = kVar2.b4();
                        IFeatureFlags iFeatureFlagsZ3 = kVar2.Z3();
                        SharedPreferences sharedPreferencesE4 = kVar2.e4();
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(kVar2.X3(), false, null, null, false, false, 511);
                        MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 menuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 = new MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1(1, kVar2, k.class, "onMenuSearchTooltipEvent", "onMenuSearchTooltipEvent(Lin/swiggy/android/instamart_tooltip_kit/MenuSearchTooltipDelegateViewModel$Companion$MenuSearchTooltipEvent;)V", 0);
                        dagger.a aVar = kVar2.u;
                        if (aVar != null) {
                            return new l0(str, kVarB4, iFeatureFlagsZ3, sharedPreferencesE4, aVarB, menuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1, ((c0) aVar.get()).g(), kVar2.V);
                        }
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    case 1:
                        k kVar3 = this.b;
                        AnalyticsData analyticsData3 = kVar3.f57030d;
                        if (analyticsData3 != null && (screenName2 = analyticsData3.getScreenName()) != null) {
                            str = screenName2;
                        }
                        in.swiggy.android.mvvm.services.k kVarB5 = kVar3.b4();
                        IFeatureFlags iFeatureFlagsZ4 = kVar3.Z3();
                        SharedPreferences sharedPreferencesE5 = kVar3.e4();
                        in.swiggy.android.commonsui.utils.dls.a aVarB2 = in.swiggy.android.commonsui.utils.dls.j.b(kVar3.X3(), false, null, null, false, false, 511);
                        MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 menuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 = new MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1(1, kVar3, k.class, "onTooltipDelegateEvent", "onTooltipDelegateEvent(Lin/swiggy/android/instamart_tooltip_kit/MenuFilterTooltipDelegateViewModel$Companion$FilterTooltipSupportedWidgetEvent;)V", 0);
                        dagger.a aVar2 = kVar3.u;
                        if (aVar2 != null) {
                            return new e0(str, kVarB5, iFeatureFlagsZ4, sharedPreferencesE5, aVarB2, menuFilterBadgeViewModelV5$filterDelegateViewModel$2$1, ((c0) aVar2.get()).g(), kVar3.V);
                        }
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    case 2:
                        AnalyticsData analyticsData4 = kVar.f57030d;
                        in.swiggy.android.tejas.feature.menu.filter.model.b bVar2 = kVar.f57031e;
                        if (analyticsData4 != null && (extraData = analyticsData4.getExtraData()) != null) {
                            return extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = bVar2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = bVar2.getWidgetId();
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 3:
                        in.swiggy.android.analytics.interfaces.a aVar4 = kVar.f57039m;
                        if (aVar4 != null) {
                            return new in.swiggy.android.menupage.analytics.b(aVar4, kVar.b4());
                        }
                        Intrinsics.l("eventHandler");
                        throw null;
                    case 4:
                        try {
                            String string = kVar.e4().getString("progressive_banner_config", "{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}");
                            if (string != null && !StringsKt.T(string)) {
                                try {
                                    kotlin.k kVar4 = Result.b;
                                    failure = Boolean.valueOf(new JSONObject(string).length() > 0);
                                } catch (Throwable th) {
                                    kotlin.k kVar5 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (Result.a(failure) != null) {
                                    failure = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
                                cVarT.getClass();
                                objB = cVarT.b(string, new MenuFilterBadgeViewModelV5$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT2 = kotlin.jvm.internal.m.t();
                                cVarT2.getClass();
                                objB = cVarT2.b("{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}", new MenuFilterBadgeViewModelV5$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) objB;
                        } catch (Exception e2) {
                            w.g("Error in parsing ProgressiveBannerConfig : " + e2);
                            return null;
                        }
                    case 5:
                        in.swiggy.android.repositories.interfaces.b bVar3 = kVar.n;
                        if (bVar3 != null) {
                            return Boolean.valueOf(com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar3).b("pp_auto_veg_enable", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                        }
                        Intrinsics.l("xExperimentContext");
                        throw null;
                    case 6:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) kVar.Y.getF87262a();
                        if (dVar != null && (enableFilterTriggerCount = dVar.getEnableFilterTriggerCount()) != null) {
                            iIntValue = enableFilterTriggerCount.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                    default:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar2 = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) kVar.Y.getF87262a();
                        if (dVar2 != null && (disableFilterTriggerCount = dVar2.getDisableFilterTriggerCount()) != null) {
                            iIntValue = disableFilterTriggerCount.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        this.x = in.swiggy.android.dls.f.cornerRadiusS;
        this.y = new ObservableInt();
        final int i4 = 0;
        this.z = new ObservableBoolean(false);
        this.A = new ObservableBoolean(false);
        this.B = new ObservableBoolean(false);
        this.C = new r();
        this.D = new ObservableBoolean(false);
        this.E = new ObservableBoolean(false);
        this.F = new ObservableBoolean(false);
        final int i5 = 1;
        this.G = new ObservableBoolean(true);
        this.K = -1;
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new LinkedHashSet();
        this.P = new ArrayList();
        this.Q = new LinkedHashSet();
        this.R = true;
        this.S = new LinkedHashMap();
        this.V = new ArrayList();
        this.W = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.i
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                Object failure;
                String screenName;
                String screenName2;
                Map<String, String> extraData;
                Integer enableFilterTriggerCount;
                Integer disableFilterTriggerCount;
                int i6 = i4;
                String str = "menu";
                boolean zBooleanValue = false;
                int iIntValue = 2;
                k kVar = this.b;
                switch (i6) {
                    case 0:
                        k kVar2 = this.b;
                        AnalyticsData analyticsData2 = kVar2.f57030d;
                        if (analyticsData2 != null && (screenName = analyticsData2.getScreenName()) != null) {
                            str = screenName;
                        }
                        in.swiggy.android.mvvm.services.k kVarB4 = kVar2.b4();
                        IFeatureFlags iFeatureFlagsZ3 = kVar2.Z3();
                        SharedPreferences sharedPreferencesE4 = kVar2.e4();
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(kVar2.X3(), false, null, null, false, false, 511);
                        MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 menuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 = new MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1(1, kVar2, k.class, "onMenuSearchTooltipEvent", "onMenuSearchTooltipEvent(Lin/swiggy/android/instamart_tooltip_kit/MenuSearchTooltipDelegateViewModel$Companion$MenuSearchTooltipEvent;)V", 0);
                        dagger.a aVar = kVar2.u;
                        if (aVar != null) {
                            return new l0(str, kVarB4, iFeatureFlagsZ3, sharedPreferencesE4, aVarB, menuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1, ((c0) aVar.get()).g(), kVar2.V);
                        }
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    case 1:
                        k kVar3 = this.b;
                        AnalyticsData analyticsData3 = kVar3.f57030d;
                        if (analyticsData3 != null && (screenName2 = analyticsData3.getScreenName()) != null) {
                            str = screenName2;
                        }
                        in.swiggy.android.mvvm.services.k kVarB5 = kVar3.b4();
                        IFeatureFlags iFeatureFlagsZ4 = kVar3.Z3();
                        SharedPreferences sharedPreferencesE5 = kVar3.e4();
                        in.swiggy.android.commonsui.utils.dls.a aVarB2 = in.swiggy.android.commonsui.utils.dls.j.b(kVar3.X3(), false, null, null, false, false, 511);
                        MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 menuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 = new MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1(1, kVar3, k.class, "onTooltipDelegateEvent", "onTooltipDelegateEvent(Lin/swiggy/android/instamart_tooltip_kit/MenuFilterTooltipDelegateViewModel$Companion$FilterTooltipSupportedWidgetEvent;)V", 0);
                        dagger.a aVar2 = kVar3.u;
                        if (aVar2 != null) {
                            return new e0(str, kVarB5, iFeatureFlagsZ4, sharedPreferencesE5, aVarB2, menuFilterBadgeViewModelV5$filterDelegateViewModel$2$1, ((c0) aVar2.get()).g(), kVar3.V);
                        }
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    case 2:
                        AnalyticsData analyticsData4 = kVar.f57030d;
                        in.swiggy.android.tejas.feature.menu.filter.model.b bVar2 = kVar.f57031e;
                        if (analyticsData4 != null && (extraData = analyticsData4.getExtraData()) != null) {
                            return extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = bVar2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = bVar2.getWidgetId();
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 3:
                        in.swiggy.android.analytics.interfaces.a aVar4 = kVar.f57039m;
                        if (aVar4 != null) {
                            return new in.swiggy.android.menupage.analytics.b(aVar4, kVar.b4());
                        }
                        Intrinsics.l("eventHandler");
                        throw null;
                    case 4:
                        try {
                            String string = kVar.e4().getString("progressive_banner_config", "{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}");
                            if (string != null && !StringsKt.T(string)) {
                                try {
                                    kotlin.k kVar4 = Result.b;
                                    failure = Boolean.valueOf(new JSONObject(string).length() > 0);
                                } catch (Throwable th) {
                                    kotlin.k kVar5 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (Result.a(failure) != null) {
                                    failure = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
                                cVarT.getClass();
                                objB = cVarT.b(string, new MenuFilterBadgeViewModelV5$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT2 = kotlin.jvm.internal.m.t();
                                cVarT2.getClass();
                                objB = cVarT2.b("{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}", new MenuFilterBadgeViewModelV5$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) objB;
                        } catch (Exception e2) {
                            w.g("Error in parsing ProgressiveBannerConfig : " + e2);
                            return null;
                        }
                    case 5:
                        in.swiggy.android.repositories.interfaces.b bVar3 = kVar.n;
                        if (bVar3 != null) {
                            return Boolean.valueOf(com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar3).b("pp_auto_veg_enable", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                        }
                        Intrinsics.l("xExperimentContext");
                        throw null;
                    case 6:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) kVar.Y.getF87262a();
                        if (dVar != null && (enableFilterTriggerCount = dVar.getEnableFilterTriggerCount()) != null) {
                            iIntValue = enableFilterTriggerCount.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                    default:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar2 = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) kVar.Y.getF87262a();
                        if (dVar2 != null && (disableFilterTriggerCount = dVar2.getDisableFilterTriggerCount()) != null) {
                            iIntValue = disableFilterTriggerCount.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        this.X = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.i
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                Object failure;
                String screenName;
                String screenName2;
                Map<String, String> extraData;
                Integer enableFilterTriggerCount;
                Integer disableFilterTriggerCount;
                int i6 = i5;
                String str = "menu";
                boolean zBooleanValue = false;
                int iIntValue = 2;
                k kVar = this.b;
                switch (i6) {
                    case 0:
                        k kVar2 = this.b;
                        AnalyticsData analyticsData2 = kVar2.f57030d;
                        if (analyticsData2 != null && (screenName = analyticsData2.getScreenName()) != null) {
                            str = screenName;
                        }
                        in.swiggy.android.mvvm.services.k kVarB4 = kVar2.b4();
                        IFeatureFlags iFeatureFlagsZ3 = kVar2.Z3();
                        SharedPreferences sharedPreferencesE4 = kVar2.e4();
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(kVar2.X3(), false, null, null, false, false, 511);
                        MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 menuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 = new MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1(1, kVar2, k.class, "onMenuSearchTooltipEvent", "onMenuSearchTooltipEvent(Lin/swiggy/android/instamart_tooltip_kit/MenuSearchTooltipDelegateViewModel$Companion$MenuSearchTooltipEvent;)V", 0);
                        dagger.a aVar = kVar2.u;
                        if (aVar != null) {
                            return new l0(str, kVarB4, iFeatureFlagsZ3, sharedPreferencesE4, aVarB, menuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1, ((c0) aVar.get()).g(), kVar2.V);
                        }
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    case 1:
                        k kVar3 = this.b;
                        AnalyticsData analyticsData3 = kVar3.f57030d;
                        if (analyticsData3 != null && (screenName2 = analyticsData3.getScreenName()) != null) {
                            str = screenName2;
                        }
                        in.swiggy.android.mvvm.services.k kVarB5 = kVar3.b4();
                        IFeatureFlags iFeatureFlagsZ4 = kVar3.Z3();
                        SharedPreferences sharedPreferencesE5 = kVar3.e4();
                        in.swiggy.android.commonsui.utils.dls.a aVarB2 = in.swiggy.android.commonsui.utils.dls.j.b(kVar3.X3(), false, null, null, false, false, 511);
                        MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 menuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 = new MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1(1, kVar3, k.class, "onTooltipDelegateEvent", "onTooltipDelegateEvent(Lin/swiggy/android/instamart_tooltip_kit/MenuFilterTooltipDelegateViewModel$Companion$FilterTooltipSupportedWidgetEvent;)V", 0);
                        dagger.a aVar2 = kVar3.u;
                        if (aVar2 != null) {
                            return new e0(str, kVarB5, iFeatureFlagsZ4, sharedPreferencesE5, aVarB2, menuFilterBadgeViewModelV5$filterDelegateViewModel$2$1, ((c0) aVar2.get()).g(), kVar3.V);
                        }
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    case 2:
                        AnalyticsData analyticsData4 = kVar.f57030d;
                        in.swiggy.android.tejas.feature.menu.filter.model.b bVar2 = kVar.f57031e;
                        if (analyticsData4 != null && (extraData = analyticsData4.getExtraData()) != null) {
                            return extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = bVar2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = bVar2.getWidgetId();
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 3:
                        in.swiggy.android.analytics.interfaces.a aVar4 = kVar.f57039m;
                        if (aVar4 != null) {
                            return new in.swiggy.android.menupage.analytics.b(aVar4, kVar.b4());
                        }
                        Intrinsics.l("eventHandler");
                        throw null;
                    case 4:
                        try {
                            String string = kVar.e4().getString("progressive_banner_config", "{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}");
                            if (string != null && !StringsKt.T(string)) {
                                try {
                                    kotlin.k kVar4 = Result.b;
                                    failure = Boolean.valueOf(new JSONObject(string).length() > 0);
                                } catch (Throwable th) {
                                    kotlin.k kVar5 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (Result.a(failure) != null) {
                                    failure = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
                                cVarT.getClass();
                                objB = cVarT.b(string, new MenuFilterBadgeViewModelV5$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT2 = kotlin.jvm.internal.m.t();
                                cVarT2.getClass();
                                objB = cVarT2.b("{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}", new MenuFilterBadgeViewModelV5$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) objB;
                        } catch (Exception e2) {
                            w.g("Error in parsing ProgressiveBannerConfig : " + e2);
                            return null;
                        }
                    case 5:
                        in.swiggy.android.repositories.interfaces.b bVar3 = kVar.n;
                        if (bVar3 != null) {
                            return Boolean.valueOf(com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar3).b("pp_auto_veg_enable", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                        }
                        Intrinsics.l("xExperimentContext");
                        throw null;
                    case 6:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) kVar.Y.getF87262a();
                        if (dVar != null && (enableFilterTriggerCount = dVar.getEnableFilterTriggerCount()) != null) {
                            iIntValue = enableFilterTriggerCount.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                    default:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar2 = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) kVar.Y.getF87262a();
                        if (dVar2 != null && (disableFilterTriggerCount = dVar2.getDisableFilterTriggerCount()) != null) {
                            iIntValue = disableFilterTriggerCount.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        final int i6 = 4;
        this.Y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.i
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                Object failure;
                String screenName;
                String screenName2;
                Map<String, String> extraData;
                Integer enableFilterTriggerCount;
                Integer disableFilterTriggerCount;
                int i7 = i6;
                String str = "menu";
                boolean zBooleanValue = false;
                int iIntValue = 2;
                k kVar = this.b;
                switch (i7) {
                    case 0:
                        k kVar2 = this.b;
                        AnalyticsData analyticsData2 = kVar2.f57030d;
                        if (analyticsData2 != null && (screenName = analyticsData2.getScreenName()) != null) {
                            str = screenName;
                        }
                        in.swiggy.android.mvvm.services.k kVarB4 = kVar2.b4();
                        IFeatureFlags iFeatureFlagsZ3 = kVar2.Z3();
                        SharedPreferences sharedPreferencesE4 = kVar2.e4();
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(kVar2.X3(), false, null, null, false, false, 511);
                        MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 menuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 = new MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1(1, kVar2, k.class, "onMenuSearchTooltipEvent", "onMenuSearchTooltipEvent(Lin/swiggy/android/instamart_tooltip_kit/MenuSearchTooltipDelegateViewModel$Companion$MenuSearchTooltipEvent;)V", 0);
                        dagger.a aVar = kVar2.u;
                        if (aVar != null) {
                            return new l0(str, kVarB4, iFeatureFlagsZ3, sharedPreferencesE4, aVarB, menuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1, ((c0) aVar.get()).g(), kVar2.V);
                        }
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    case 1:
                        k kVar3 = this.b;
                        AnalyticsData analyticsData3 = kVar3.f57030d;
                        if (analyticsData3 != null && (screenName2 = analyticsData3.getScreenName()) != null) {
                            str = screenName2;
                        }
                        in.swiggy.android.mvvm.services.k kVarB5 = kVar3.b4();
                        IFeatureFlags iFeatureFlagsZ4 = kVar3.Z3();
                        SharedPreferences sharedPreferencesE5 = kVar3.e4();
                        in.swiggy.android.commonsui.utils.dls.a aVarB2 = in.swiggy.android.commonsui.utils.dls.j.b(kVar3.X3(), false, null, null, false, false, 511);
                        MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 menuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 = new MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1(1, kVar3, k.class, "onTooltipDelegateEvent", "onTooltipDelegateEvent(Lin/swiggy/android/instamart_tooltip_kit/MenuFilterTooltipDelegateViewModel$Companion$FilterTooltipSupportedWidgetEvent;)V", 0);
                        dagger.a aVar2 = kVar3.u;
                        if (aVar2 != null) {
                            return new e0(str, kVarB5, iFeatureFlagsZ4, sharedPreferencesE5, aVarB2, menuFilterBadgeViewModelV5$filterDelegateViewModel$2$1, ((c0) aVar2.get()).g(), kVar3.V);
                        }
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    case 2:
                        AnalyticsData analyticsData4 = kVar.f57030d;
                        in.swiggy.android.tejas.feature.menu.filter.model.b bVar2 = kVar.f57031e;
                        if (analyticsData4 != null && (extraData = analyticsData4.getExtraData()) != null) {
                            return extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = bVar2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = bVar2.getWidgetId();
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 3:
                        in.swiggy.android.analytics.interfaces.a aVar4 = kVar.f57039m;
                        if (aVar4 != null) {
                            return new in.swiggy.android.menupage.analytics.b(aVar4, kVar.b4());
                        }
                        Intrinsics.l("eventHandler");
                        throw null;
                    case 4:
                        try {
                            String string = kVar.e4().getString("progressive_banner_config", "{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}");
                            if (string != null && !StringsKt.T(string)) {
                                try {
                                    kotlin.k kVar4 = Result.b;
                                    failure = Boolean.valueOf(new JSONObject(string).length() > 0);
                                } catch (Throwable th) {
                                    kotlin.k kVar5 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (Result.a(failure) != null) {
                                    failure = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
                                cVarT.getClass();
                                objB = cVarT.b(string, new MenuFilterBadgeViewModelV5$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT2 = kotlin.jvm.internal.m.t();
                                cVarT2.getClass();
                                objB = cVarT2.b("{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}", new MenuFilterBadgeViewModelV5$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) objB;
                        } catch (Exception e2) {
                            w.g("Error in parsing ProgressiveBannerConfig : " + e2);
                            return null;
                        }
                    case 5:
                        in.swiggy.android.repositories.interfaces.b bVar3 = kVar.n;
                        if (bVar3 != null) {
                            return Boolean.valueOf(com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar3).b("pp_auto_veg_enable", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                        }
                        Intrinsics.l("xExperimentContext");
                        throw null;
                    case 6:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) kVar.Y.getF87262a();
                        if (dVar != null && (enableFilterTriggerCount = dVar.getEnableFilterTriggerCount()) != null) {
                            iIntValue = enableFilterTriggerCount.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                    default:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar2 = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) kVar.Y.getF87262a();
                        if (dVar2 != null && (disableFilterTriggerCount = dVar2.getDisableFilterTriggerCount()) != null) {
                            iIntValue = disableFilterTriggerCount.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        final int i7 = 5;
        this.Z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.i
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                Object failure;
                String screenName;
                String screenName2;
                Map<String, String> extraData;
                Integer enableFilterTriggerCount;
                Integer disableFilterTriggerCount;
                int i8 = i7;
                String str = "menu";
                boolean zBooleanValue = false;
                int iIntValue = 2;
                k kVar = this.b;
                switch (i8) {
                    case 0:
                        k kVar2 = this.b;
                        AnalyticsData analyticsData2 = kVar2.f57030d;
                        if (analyticsData2 != null && (screenName = analyticsData2.getScreenName()) != null) {
                            str = screenName;
                        }
                        in.swiggy.android.mvvm.services.k kVarB4 = kVar2.b4();
                        IFeatureFlags iFeatureFlagsZ3 = kVar2.Z3();
                        SharedPreferences sharedPreferencesE4 = kVar2.e4();
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(kVar2.X3(), false, null, null, false, false, 511);
                        MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 menuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 = new MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1(1, kVar2, k.class, "onMenuSearchTooltipEvent", "onMenuSearchTooltipEvent(Lin/swiggy/android/instamart_tooltip_kit/MenuSearchTooltipDelegateViewModel$Companion$MenuSearchTooltipEvent;)V", 0);
                        dagger.a aVar = kVar2.u;
                        if (aVar != null) {
                            return new l0(str, kVarB4, iFeatureFlagsZ3, sharedPreferencesE4, aVarB, menuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1, ((c0) aVar.get()).g(), kVar2.V);
                        }
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    case 1:
                        k kVar3 = this.b;
                        AnalyticsData analyticsData3 = kVar3.f57030d;
                        if (analyticsData3 != null && (screenName2 = analyticsData3.getScreenName()) != null) {
                            str = screenName2;
                        }
                        in.swiggy.android.mvvm.services.k kVarB5 = kVar3.b4();
                        IFeatureFlags iFeatureFlagsZ4 = kVar3.Z3();
                        SharedPreferences sharedPreferencesE5 = kVar3.e4();
                        in.swiggy.android.commonsui.utils.dls.a aVarB2 = in.swiggy.android.commonsui.utils.dls.j.b(kVar3.X3(), false, null, null, false, false, 511);
                        MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 menuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 = new MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1(1, kVar3, k.class, "onTooltipDelegateEvent", "onTooltipDelegateEvent(Lin/swiggy/android/instamart_tooltip_kit/MenuFilterTooltipDelegateViewModel$Companion$FilterTooltipSupportedWidgetEvent;)V", 0);
                        dagger.a aVar2 = kVar3.u;
                        if (aVar2 != null) {
                            return new e0(str, kVarB5, iFeatureFlagsZ4, sharedPreferencesE5, aVarB2, menuFilterBadgeViewModelV5$filterDelegateViewModel$2$1, ((c0) aVar2.get()).g(), kVar3.V);
                        }
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    case 2:
                        AnalyticsData analyticsData4 = kVar.f57030d;
                        in.swiggy.android.tejas.feature.menu.filter.model.b bVar2 = kVar.f57031e;
                        if (analyticsData4 != null && (extraData = analyticsData4.getExtraData()) != null) {
                            return extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = bVar2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = bVar2.getWidgetId();
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 3:
                        in.swiggy.android.analytics.interfaces.a aVar4 = kVar.f57039m;
                        if (aVar4 != null) {
                            return new in.swiggy.android.menupage.analytics.b(aVar4, kVar.b4());
                        }
                        Intrinsics.l("eventHandler");
                        throw null;
                    case 4:
                        try {
                            String string = kVar.e4().getString("progressive_banner_config", "{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}");
                            if (string != null && !StringsKt.T(string)) {
                                try {
                                    kotlin.k kVar4 = Result.b;
                                    failure = Boolean.valueOf(new JSONObject(string).length() > 0);
                                } catch (Throwable th) {
                                    kotlin.k kVar5 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (Result.a(failure) != null) {
                                    failure = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
                                cVarT.getClass();
                                objB = cVarT.b(string, new MenuFilterBadgeViewModelV5$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT2 = kotlin.jvm.internal.m.t();
                                cVarT2.getClass();
                                objB = cVarT2.b("{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}", new MenuFilterBadgeViewModelV5$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) objB;
                        } catch (Exception e2) {
                            w.g("Error in parsing ProgressiveBannerConfig : " + e2);
                            return null;
                        }
                    case 5:
                        in.swiggy.android.repositories.interfaces.b bVar3 = kVar.n;
                        if (bVar3 != null) {
                            return Boolean.valueOf(com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar3).b("pp_auto_veg_enable", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                        }
                        Intrinsics.l("xExperimentContext");
                        throw null;
                    case 6:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) kVar.Y.getF87262a();
                        if (dVar != null && (enableFilterTriggerCount = dVar.getEnableFilterTriggerCount()) != null) {
                            iIntValue = enableFilterTriggerCount.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                    default:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar2 = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) kVar.Y.getF87262a();
                        if (dVar2 != null && (disableFilterTriggerCount = dVar2.getDisableFilterTriggerCount()) != null) {
                            iIntValue = disableFilterTriggerCount.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        final int i8 = 6;
        this.c0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.i
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                Object failure;
                String screenName;
                String screenName2;
                Map<String, String> extraData;
                Integer enableFilterTriggerCount;
                Integer disableFilterTriggerCount;
                int i9 = i8;
                String str = "menu";
                boolean zBooleanValue = false;
                int iIntValue = 2;
                k kVar = this.b;
                switch (i9) {
                    case 0:
                        k kVar2 = this.b;
                        AnalyticsData analyticsData2 = kVar2.f57030d;
                        if (analyticsData2 != null && (screenName = analyticsData2.getScreenName()) != null) {
                            str = screenName;
                        }
                        in.swiggy.android.mvvm.services.k kVarB4 = kVar2.b4();
                        IFeatureFlags iFeatureFlagsZ3 = kVar2.Z3();
                        SharedPreferences sharedPreferencesE4 = kVar2.e4();
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(kVar2.X3(), false, null, null, false, false, 511);
                        MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 menuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 = new MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1(1, kVar2, k.class, "onMenuSearchTooltipEvent", "onMenuSearchTooltipEvent(Lin/swiggy/android/instamart_tooltip_kit/MenuSearchTooltipDelegateViewModel$Companion$MenuSearchTooltipEvent;)V", 0);
                        dagger.a aVar = kVar2.u;
                        if (aVar != null) {
                            return new l0(str, kVarB4, iFeatureFlagsZ3, sharedPreferencesE4, aVarB, menuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1, ((c0) aVar.get()).g(), kVar2.V);
                        }
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    case 1:
                        k kVar3 = this.b;
                        AnalyticsData analyticsData3 = kVar3.f57030d;
                        if (analyticsData3 != null && (screenName2 = analyticsData3.getScreenName()) != null) {
                            str = screenName2;
                        }
                        in.swiggy.android.mvvm.services.k kVarB5 = kVar3.b4();
                        IFeatureFlags iFeatureFlagsZ4 = kVar3.Z3();
                        SharedPreferences sharedPreferencesE5 = kVar3.e4();
                        in.swiggy.android.commonsui.utils.dls.a aVarB2 = in.swiggy.android.commonsui.utils.dls.j.b(kVar3.X3(), false, null, null, false, false, 511);
                        MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 menuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 = new MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1(1, kVar3, k.class, "onTooltipDelegateEvent", "onTooltipDelegateEvent(Lin/swiggy/android/instamart_tooltip_kit/MenuFilterTooltipDelegateViewModel$Companion$FilterTooltipSupportedWidgetEvent;)V", 0);
                        dagger.a aVar2 = kVar3.u;
                        if (aVar2 != null) {
                            return new e0(str, kVarB5, iFeatureFlagsZ4, sharedPreferencesE5, aVarB2, menuFilterBadgeViewModelV5$filterDelegateViewModel$2$1, ((c0) aVar2.get()).g(), kVar3.V);
                        }
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    case 2:
                        AnalyticsData analyticsData4 = kVar.f57030d;
                        in.swiggy.android.tejas.feature.menu.filter.model.b bVar2 = kVar.f57031e;
                        if (analyticsData4 != null && (extraData = analyticsData4.getExtraData()) != null) {
                            return extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = bVar2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = bVar2.getWidgetId();
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 3:
                        in.swiggy.android.analytics.interfaces.a aVar4 = kVar.f57039m;
                        if (aVar4 != null) {
                            return new in.swiggy.android.menupage.analytics.b(aVar4, kVar.b4());
                        }
                        Intrinsics.l("eventHandler");
                        throw null;
                    case 4:
                        try {
                            String string = kVar.e4().getString("progressive_banner_config", "{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}");
                            if (string != null && !StringsKt.T(string)) {
                                try {
                                    kotlin.k kVar4 = Result.b;
                                    failure = Boolean.valueOf(new JSONObject(string).length() > 0);
                                } catch (Throwable th) {
                                    kotlin.k kVar5 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (Result.a(failure) != null) {
                                    failure = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
                                cVarT.getClass();
                                objB = cVarT.b(string, new MenuFilterBadgeViewModelV5$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT2 = kotlin.jvm.internal.m.t();
                                cVarT2.getClass();
                                objB = cVarT2.b("{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}", new MenuFilterBadgeViewModelV5$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) objB;
                        } catch (Exception e2) {
                            w.g("Error in parsing ProgressiveBannerConfig : " + e2);
                            return null;
                        }
                    case 5:
                        in.swiggy.android.repositories.interfaces.b bVar3 = kVar.n;
                        if (bVar3 != null) {
                            return Boolean.valueOf(com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar3).b("pp_auto_veg_enable", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                        }
                        Intrinsics.l("xExperimentContext");
                        throw null;
                    case 6:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) kVar.Y.getF87262a();
                        if (dVar != null && (enableFilterTriggerCount = dVar.getEnableFilterTriggerCount()) != null) {
                            iIntValue = enableFilterTriggerCount.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                    default:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar2 = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) kVar.Y.getF87262a();
                        if (dVar2 != null && (disableFilterTriggerCount = dVar2.getDisableFilterTriggerCount()) != null) {
                            iIntValue = disableFilterTriggerCount.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        final int i9 = 7;
        this.p0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.i
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                Object failure;
                String screenName;
                String screenName2;
                Map<String, String> extraData;
                Integer enableFilterTriggerCount;
                Integer disableFilterTriggerCount;
                int i10 = i9;
                String str = "menu";
                boolean zBooleanValue = false;
                int iIntValue = 2;
                k kVar = this.b;
                switch (i10) {
                    case 0:
                        k kVar2 = this.b;
                        AnalyticsData analyticsData2 = kVar2.f57030d;
                        if (analyticsData2 != null && (screenName = analyticsData2.getScreenName()) != null) {
                            str = screenName;
                        }
                        in.swiggy.android.mvvm.services.k kVarB4 = kVar2.b4();
                        IFeatureFlags iFeatureFlagsZ3 = kVar2.Z3();
                        SharedPreferences sharedPreferencesE4 = kVar2.e4();
                        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(kVar2.X3(), false, null, null, false, false, 511);
                        MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 menuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 = new MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1(1, kVar2, k.class, "onMenuSearchTooltipEvent", "onMenuSearchTooltipEvent(Lin/swiggy/android/instamart_tooltip_kit/MenuSearchTooltipDelegateViewModel$Companion$MenuSearchTooltipEvent;)V", 0);
                        dagger.a aVar = kVar2.u;
                        if (aVar != null) {
                            return new l0(str, kVarB4, iFeatureFlagsZ3, sharedPreferencesE4, aVarB, menuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1, ((c0) aVar.get()).g(), kVar2.V);
                        }
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    case 1:
                        k kVar3 = this.b;
                        AnalyticsData analyticsData3 = kVar3.f57030d;
                        if (analyticsData3 != null && (screenName2 = analyticsData3.getScreenName()) != null) {
                            str = screenName2;
                        }
                        in.swiggy.android.mvvm.services.k kVarB5 = kVar3.b4();
                        IFeatureFlags iFeatureFlagsZ4 = kVar3.Z3();
                        SharedPreferences sharedPreferencesE5 = kVar3.e4();
                        in.swiggy.android.commonsui.utils.dls.a aVarB2 = in.swiggy.android.commonsui.utils.dls.j.b(kVar3.X3(), false, null, null, false, false, 511);
                        MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 menuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 = new MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1(1, kVar3, k.class, "onTooltipDelegateEvent", "onTooltipDelegateEvent(Lin/swiggy/android/instamart_tooltip_kit/MenuFilterTooltipDelegateViewModel$Companion$FilterTooltipSupportedWidgetEvent;)V", 0);
                        dagger.a aVar2 = kVar3.u;
                        if (aVar2 != null) {
                            return new e0(str, kVarB5, iFeatureFlagsZ4, sharedPreferencesE5, aVarB2, menuFilterBadgeViewModelV5$filterDelegateViewModel$2$1, ((c0) aVar2.get()).g(), kVar3.V);
                        }
                        Intrinsics.l("swiggyDataSourceHandler");
                        throw null;
                    case 2:
                        AnalyticsData analyticsData4 = kVar.f57030d;
                        in.swiggy.android.tejas.feature.menu.filter.model.b bVar2 = kVar.f57031e;
                        if (analyticsData4 != null && (extraData = analyticsData4.getExtraData()) != null) {
                            return extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = bVar2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = bVar2.getWidgetId();
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 3:
                        in.swiggy.android.analytics.interfaces.a aVar4 = kVar.f57039m;
                        if (aVar4 != null) {
                            return new in.swiggy.android.menupage.analytics.b(aVar4, kVar.b4());
                        }
                        Intrinsics.l("eventHandler");
                        throw null;
                    case 4:
                        try {
                            String string = kVar.e4().getString("progressive_banner_config", "{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}");
                            if (string != null && !StringsKt.T(string)) {
                                try {
                                    kotlin.k kVar4 = Result.b;
                                    failure = Boolean.valueOf(new JSONObject(string).length() > 0);
                                } catch (Throwable th) {
                                    kotlin.k kVar5 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (Result.a(failure) != null) {
                                    failure = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
                                cVarT.getClass();
                                objB = cVarT.b(string, new MenuFilterBadgeViewModelV5$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT2 = kotlin.jvm.internal.m.t();
                                cVarT2.getClass();
                                objB = cVarT2.b("{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}", new MenuFilterBadgeViewModelV5$pbConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) objB;
                        } catch (Exception e2) {
                            w.g("Error in parsing ProgressiveBannerConfig : " + e2);
                            return null;
                        }
                    case 5:
                        in.swiggy.android.repositories.interfaces.b bVar3 = kVar.n;
                        if (bVar3 != null) {
                            return Boolean.valueOf(com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar3).b("pp_auto_veg_enable", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                        }
                        Intrinsics.l("xExperimentContext");
                        throw null;
                    case 6:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) kVar.Y.getF87262a();
                        if (dVar != null && (enableFilterTriggerCount = dVar.getEnableFilterTriggerCount()) != null) {
                            iIntValue = enableFilterTriggerCount.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                    default:
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar2 = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) kVar.Y.getF87262a();
                        if (dVar2 != null && (disableFilterTriggerCount = dVar2.getDisableFilterTriggerCount()) != null) {
                            iIntValue = disableFilterTriggerCount.intValue();
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        this.e1 = new LinkedHashSet();
    }

    public static final void R3(k kVar, String str) {
        int iF4 = kVar.f4(str) + 1;
        kVar.S.put(str, Integer.valueOf(iF4));
        SharedPreferences.Editor editorEdit = kVar.e4().edit();
        editorEdit.putInt("menu_filter_tooltip_frequency_" + str, iF4);
        editorEdit.apply();
    }

    public static final boolean S3(k kVar, String str, in.swiggy.android.tejas.feature.menu.vegfilter.model.d dVar) {
        if (str == null || dVar == null || !dVar.getEnabled()) {
            return false;
        }
        String tooltipFrequency = dVar.getTooltipFrequency();
        Integer intOrNull = tooltipFrequency != null ? StringsKt.toIntOrNull(tooltipFrequency) : null;
        return intOrNull == null || intOrNull.intValue() <= 0 || kVar.f4(str) < intOrNull.intValue();
    }

    public final LinkedHashSet T3() {
        boolean z = this.c1;
        LinkedHashSet linkedHashSet = this.e1;
        if (!z) {
            this.c1 = true;
            for (Pair pair : j4()) {
                in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) pair.f87263a;
                boolean zBooleanValue = ((Boolean) pair.b).booleanValue();
                if (zBooleanValue && cVar.getFilterType().isVegToggle()) {
                    this.g1 = true;
                }
                String strE = cVar.getFilterId();
                if (zBooleanValue && strE != null && !StringsKt.T(strE) && !cVar.getFilterType().isImageViewEnlarged()) {
                    if (strE.equals(MenuItem.EGG)) {
                        linkedHashSet.add(MenuItem.VEG);
                    }
                    linkedHashSet.add(strE);
                }
            }
        }
        return linkedHashSet;
    }

    public final u U3(in.swiggy.android.tejas.feature.menu.filter.model.a aVar) {
        if (aVar.e().isPureVegDisplay()) {
            String strD = aVar.d();
            String strG = aVar.g();
            if (strG == null) {
                strG = "";
            }
            in.swiggy.android.mvvm.services.k kVarB4 = b4();
            in.swiggy.android.commons.utils.contextservice.c cVar = this.f57038l;
            if (cVar != null) {
                return new e(strD, strG, kVarB4, cVar, this.f57033g);
            }
            Intrinsics.l("contextService");
            throw null;
        }
        if (aVar.e().isVegToggle()) {
            if (aVar.j()) {
                return new q(Intrinsics.e(aVar.d(), MenuItem.VEG) ? MenuFilterVegClassifier.VEG : MenuFilterVegClassifier.EGG, new MenuFilterBadgeViewModelV5$createVegToggleViewModel$1(2, this, k.class, "onToggleDlsChip", "onToggleDlsChip(ILin/swiggy/android/tejas/feature/menu/filter/model/MenuFilterChipV2;)V", 0), aVar, new MenuFilterBadgeViewModelV5$createVegToggleViewModel$2(1, this, k.class, "applyCustomFilter", "applyCustomFilter(Lin/swiggy/android/tejas/feature/menu/filter/model/MenuFilterVegClassifier;)V", 0), b4(), new MenuFilterBadgeViewModelV5$createVegToggleViewModel$3(1, this, k.class, "onVegAnchorFound", "onVegAnchorFound(F)V", 0));
            }
            String strG2 = aVar.g();
            if (strG2 == null) {
                strG2 = aVar.d();
            }
            return new n(strG2, new ObservableField(0), new MenuFilterBadgeViewModelV5$createVegToggleViewModel$4(3, this, k.class, "onToggleCustomChip", "onToggleCustomChip(IILin/swiggy/android/tejas/feature/menu/filter/model/MenuFilterChipV2;)V", 0), new ObservableBoolean(false), 0, aVar, this.f57033g, b4());
        }
        if (aVar.e().isNonVegToggle()) {
            return new n(aVar.d(), new ObservableField(Integer.valueOf(aVar.j() ? 1 : 0)), new MenuFilterBadgeViewModelV5$createNonVegToggleViewModel$1(3, this, k.class, "onToggleCustomChip", "onToggleCustomChip(IILin/swiggy/android/tejas/feature/menu/filter/model/MenuFilterChipV2;)V", 0), new ObservableBoolean(false), 1, aVar, this.f57033g, b4());
        }
        if (!aVar.e().isInlineFilter()) {
            return null;
        }
        MenuFilterBadgeViewModelV5$createInlineViewModel$1 menuFilterBadgeViewModelV5$createInlineViewModel$1 = new MenuFilterBadgeViewModelV5$createInlineViewModel$1(1, this, k.class, "filterClickHandler", "filterClickHandler(Lin/swiggy/android/tejas/feature/menu/filter/model/MenuFilterChipV2;)V", 0);
        in.swiggy.android.commonsui.utils.dls.j jVarX3 = X3();
        in.swiggy.android.commonsui.utils.dls.i iVar = this.f57036j;
        if (iVar != null) {
            return new m(menuFilterBadgeViewModelV5$createInlineViewModel$1, aVar, jVarX3, iVar);
        }
        Intrinsics.l("dlsImageLoader");
        throw null;
    }

    public final void V3(in.swiggy.android.tejas.feature.menu.filter.model.a aVar) {
        aVar.getClass();
        ArrayList arrayList = this.M;
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (Intrinsics.e(((in.swiggy.android.tejas.feature.menu.filter.model.a) it.next()).d(), aVar.d())) {
                break;
            } else {
                i2++;
            }
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            in.swiggy.android.tejas.feature.menu.filter.model.a aVarA = in.swiggy.android.tejas.feature.menu.filter.model.a.a((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(iIntValue), aVar.j(), null, 507);
            l4(iIntValue, aVarA);
            if (aVar.e().isImageViewEnlarged()) {
                if (aVarA.j()) {
                    c4().f62839h = 0;
                } else {
                    c4().f62839h++;
                }
            }
            m4(true);
            in.swiggy.android.menupage.analytics.b bVarA4 = a4();
            Restaurant restaurant = this.f57032f;
            String str = restaurant != null ? restaurant.mId : null;
            if (str == null) {
                str = "";
            }
            bVarA4.c(iIntValue + 1, str, arrayList, (Map) this.v.getF87262a());
        }
    }

    public final int W3(MenuFilterType menuFilterType) {
        Iterator it = this.M.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((in.swiggy.android.tejas.feature.menu.filter.model.a) it.next()).e() == menuFilterType) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public final in.swiggy.android.commonsui.utils.dls.j X3() {
        in.swiggy.android.commonsui.utils.dls.j jVar = this.f57035i;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.l("dlsImageUrlBuilder");
        throw null;
    }

    public final String Y3() {
        int i2 = 0;
        String string = null;
        for (in.swiggy.android.tejas.feature.menu.filter.model.a aVar : this.M) {
            if (aVar.j() && !aVar.e().isImageViewEnlarged()) {
                if (aVar.e().isVegOrNonVegToggle()) {
                    if (aVar.j()) {
                        if (aVar.e().isNonVegToggle()) {
                            string = b4().getString(in.swiggy.android.menupage.k.non_veg_text);
                        } else if (aVar.e().isVegToggle()) {
                            string = Intrinsics.e(aVar.d(), MenuItem.VEG) ? b4().getString(in.swiggy.android.menupage.k.veg_text) : b4().getString(in.swiggy.android.menupage.k.menu_toggle_include_eggs);
                        } else {
                            string = "";
                        }
                        i2++;
                    }
                } else if (aVar.e().isNormal() || !aVar.e().isPureVegDisplay()) {
                    i2++;
                    string = "single_inline_filter";
                }
            }
        }
        if (i2 > 1) {
            return "multi_filter";
        }
        if (string != null) {
            return o6.o(string);
        }
        return null;
    }

    public final IFeatureFlags Z3() {
        IFeatureFlags iFeatureFlags = this.o;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final in.swiggy.android.menupage.analytics.b a4() {
        return (in.swiggy.android.menupage.analytics.b) this.w.getF87262a();
    }

    public final in.swiggy.android.mvvm.services.k b4() {
        in.swiggy.android.mvvm.services.k kVar = this.f57037k;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final in.swiggy.android.repositories.saveablecontexts.d c4() {
        in.swiggy.android.repositories.saveablecontexts.d dVar = this.s;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("restaurantContext");
        throw null;
    }

    public final LinkedHashSet d4() {
        boolean zG4 = g4();
        LinkedHashSet linkedHashSet = this.O;
        if (!zG4) {
            return linkedHashSet;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSet) {
            String str = (String) obj;
            ArrayList arrayList2 = this.M;
            if (arrayList2 == null || !arrayList2.isEmpty()) {
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        in.swiggy.android.tejas.feature.menu.filter.model.a aVar = (in.swiggy.android.tejas.feature.menu.filter.model.a) it.next();
                        if (Intrinsics.e(aVar.d(), str) && aVar.e().isImageViewEnlarged()) {
                            break;
                        }
                    }
                }
            }
            arrayList.add(obj);
        }
        return CollectionsKt.H0(arrayList);
    }

    public final SharedPreferences e4() {
        SharedPreferences sharedPreferences = this.p;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public final int f4(String str) {
        LinkedHashMap linkedHashMap = this.S;
        if (!linkedHashMap.containsKey(str)) {
            linkedHashMap.put(str, Integer.valueOf(e4().getInt(defpackage.w.k("menu_filter_tooltip_frequency_", str), 0)));
        }
        Integer num = (Integer) linkedHashMap.get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final boolean g4() {
        ArrayList<in.swiggy.android.tejas.feature.menu.filter.model.a> arrayList = this.M;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (in.swiggy.android.tejas.feature.menu.filter.model.a aVar : arrayList) {
            if (aVar.j() && aVar.e().isImageViewEnlarged()) {
                return true;
            }
        }
        return false;
    }

    public final void h4(int i2, in.swiggy.android.tejas.feature.menu.filter.model.a aVar) {
        int i3;
        Object next;
        in.swiggy.android.listingkit.handlers.c cVar;
        aVar.getClass();
        boolean zIsVegToggle = aVar.e().isVegToggle();
        boolean z = i2 == 1;
        if (z) {
            i3 = zIsVegToggle ? 0 : 1;
        } else {
            i3 = -1;
        }
        this.K = i3;
        String strD = MenuItem.VEG;
        ArrayList arrayList = this.M;
        if (z) {
            int iW3 = W3(zIsVegToggle ? MenuFilterType.FILTER_TYPE_NON_VEG_TOGGLE : MenuFilterType.FILTER_TYPE_VEG_TOGGLE);
            Integer numValueOf = Integer.valueOf(iW3);
            if (iW3 < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                l4(iIntValue, in.swiggy.android.tejas.feature.menu.filter.model.a.a((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(iIntValue), false, !zIsVegToggle ? MenuItem.VEG : ((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(iIntValue)).d(), 443));
            }
        }
        MenuFilterType menuFilterType = zIsVegToggle ? MenuFilterType.FILTER_TYPE_VEG_TOGGLE : MenuFilterType.FILTER_TYPE_NON_VEG_TOGGLE;
        int iW4 = W3(menuFilterType);
        Integer numValueOf2 = Integer.valueOf(iW4);
        if (iW4 < 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            int iIntValue2 = numValueOf2.intValue();
            in.swiggy.android.tejas.feature.menu.filter.model.a aVar2 = (in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(iIntValue2);
            if (!zIsVegToggle) {
                strD = ((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(iIntValue2)).d();
            }
            l4(iIntValue2, in.swiggy.android.tejas.feature.menu.filter.model.a.a(aVar2, !((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(iIntValue2)).j(), strD, 443));
        }
        if (((Boolean) this.Z.getF87262a()).booleanValue()) {
            int i4 = c4().i(this.K);
            in.swiggy.android.tejas.feature.menu.filter.model.b bVar = this.f57031e;
            Iterator it = bVar.a().b().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((in.swiggy.android.tejas.feature.menu.vegfilter.model.c) next).getFilterType().isVegToggle());
            in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar2 = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) next;
            boolean zJ = cVar2 != null ? cVar2.getIsSelected() : false;
            in.swiggy.android.listingkit.handlers.c cVar3 = this.r;
            if (cVar3 != null) {
                cVar3.I2(in.swiggy.android.listingkit.rvactions.b.f55456a, this);
            }
            MenuToggleIdentifier menuToggleIdentifier = MenuToggleIdentifier.VEG_SET;
            MenuToggleIdentifier menuToggleIdentifier2 = MenuToggleIdentifier.VEG_UNSET;
            if (zJ && this.K != 0 && i4 > ((Number) this.p0.getF87262a()).intValue()) {
                in.swiggy.android.listingkit.handlers.c cVar4 = this.r;
                if (cVar4 != null) {
                    cVar4.I2(new in.swiggy.android.listingkit.rvactions.a(menuToggleIdentifier2, bVar.getRelevance()), this);
                }
            } else if (com.facebook.appevents.j.C(Boolean.valueOf(zJ)) && this.K == 0 && i4 >= ((Number) this.c0.getF87262a()).intValue() && (cVar = this.r) != null) {
                cVar.I2(new in.swiggy.android.listingkit.rvactions.a(menuToggleIdentifier, bVar.getRelevance()), this);
            }
        } else {
            c4().i(this.K);
        }
        int iW5 = W3(menuFilterType);
        Integer numValueOf3 = Integer.valueOf(iW5);
        if (iW5 < 0) {
            numValueOf3 = null;
        }
        if (numValueOf3 != null) {
            int iIntValue3 = numValueOf3.intValue();
            in.swiggy.android.menupage.analytics.b bVarA4 = a4();
            Restaurant restaurant = this.f57032f;
            String str = restaurant != null ? restaurant.mId : null;
            if (str == null) {
                str = "";
            }
            bVarA4.c(iIntValue3 + 1, str, arrayList, (Map) this.v.getF87262a());
        }
        m4(true);
    }

    public final void i4(long j2) {
        dagger.a aVar = this.u;
        if (aVar == null) {
            Intrinsics.l("swiggyDataSourceHandler");
            throw null;
        }
        if (((Boolean) ((c0) aVar.get()).f30301e.getF87262a()).booleanValue()) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuFilterBadgeViewModelV5$performAutoScroll$$inlined$uiScope$1(null, j2, this), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:270:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0187  */
    /* JADX WARN: Code duplicated, block: B:73:0x0191  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a9 A[EDGE_INSN: B:78:0x01a9->B:79:0x01aa BREAK  A[LOOP:7: B:71:0x018b->B:273:0x018b]] */
    /* JADX WARN: Code duplicated, block: B:90:0x01db  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        int i2;
        Iterator it;
        in.swiggy.android.tejas.feature.menu.filter.model.a aVar;
        boolean z;
        int iT;
        String tooltipFrequency;
        Integer intOrNull;
        in.swiggy.android.tejas.feature.menu.vegfilter.model.d dVarH;
        Boolean bool;
        u uVarU3;
        if (this.R) {
            this.R = false;
            in.swiggy.android.instamart_tooltip_kit.u.f54446f = false;
            ArrayList arrayList = this.N;
            arrayList.clear();
            ArrayList<in.swiggy.android.tejas.feature.menu.filter.model.a> arrayList2 = this.M;
            arrayList2.clear();
            Iterator it2 = j4().iterator();
            while (true) {
                boolean z2 = true;
                aVar = null;
                in.swiggy.android.tejas.feature.menu.filter.model.a aVar2 = null;
                if (!it2.hasNext()) {
                    break;
                }
                Pair pair = (Pair) it2.next();
                in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) pair.f87263a;
                boolean zBooleanValue = ((Boolean) pair.b).booleanValue();
                if (!this.L && !zBooleanValue) {
                    z2 = false;
                }
                this.L = z2;
                in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVarA = in.swiggy.android.tejas.feature.menu.vegfilter.model.c.a(cVar, zBooleanValue, null, 495);
                String strE = cVarA.getFilterId();
                if (strE != null && !StringsKt.T(strE)) {
                    String strG = cVarA.getTitle();
                    String strB = cVarA.getDescription();
                    boolean zJ = cVarA.getIsSelected();
                    String strD = cVarA.getDisplayImage();
                    String strI = cVarA.getUnselectedDisplayImage();
                    in.swiggy.android.tejas.feature.menu.vegfilter.model.d dVarH2 = cVarA.getTooltip();
                    String strE2 = cVarA.getFilterId();
                    aVar2 = new in.swiggy.android.tejas.feature.menu.filter.model.a(cVarA.getFilterType(), dVarH2, strG, strB, strD, strI, strE2 == null ? "" : strE2, zJ, cVarA.getDisableCrossSellOnSelection());
                }
                if (aVar2 != null && (uVarU3 = U3(aVar2)) != null) {
                    arrayList2.add(aVar2);
                    arrayList.add(uVarU3);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                in.swiggy.android.tejas.feature.menu.vegfilter.model.d dVarH3 = ((in.swiggy.android.tejas.feature.menu.filter.model.a) it3.next()).h();
                String imageId = dVarH3 != null ? dVarH3.getImageId() : null;
                if (imageId != null) {
                    arrayList3.add(imageId);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : arrayList3) {
                if (!StringsKt.T((String) obj)) {
                    arrayList4.add(obj);
                }
            }
            ArrayList arrayList5 = new ArrayList(b0.q(arrayList4, 10));
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                arrayList5.add(in.swiggy.android.commonsui.utils.dls.j.b(X3(), false, null, null, false, false, 511).b(0, 0, (String) it4.next()));
            }
            Set<String> setI0 = CollectionsKt.I0(arrayList5);
            SharedPreferences.Editor editorEdit = e4().edit();
            editorEdit.putStringSet("menu_filter_tooltip_asset_ids", setI0);
            editorEdit.apply();
            if (!arrayList2.isEmpty()) {
                for (in.swiggy.android.tejas.feature.menu.filter.model.a aVar3 : arrayList2) {
                    if (aVar3.e().isNormal() && aVar3.j()) {
                        this.T = true;
                        break;
                    }
                }
            }
            this.D.f(!arrayList.isEmpty());
            if (arrayList2.isEmpty()) {
                if (arrayList2.isEmpty()) {
                    i2 = -1;
                    break;
                }
                it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    aVar = (in.swiggy.android.tejas.feature.menu.filter.model.a) it.next();
                    if (!aVar.e().isNonVegToggle() && aVar.j()) {
                        i2 = 1;
                        break;
                    }
                }
            } else {
                Iterator it5 = arrayList2.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        in.swiggy.android.tejas.feature.menu.filter.model.a aVar4 = (in.swiggy.android.tejas.feature.menu.filter.model.a) it5.next();
                        if (aVar4.e().isVegToggle() && aVar4.j()) {
                            i2 = 0;
                        }
                    } else {
                        if (arrayList2.isEmpty()) {
                            i2 = -1;
                            break;
                        }
                        it = arrayList2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                i2 = -1;
                                break;
                            } else {
                                aVar = (in.swiggy.android.tejas.feature.menu.filter.model.a) it.next();
                                if (!aVar.e().isNonVegToggle()) {
                                }
                            }
                        }
                    }
                }
            }
            this.K = i2;
            m4(false);
            in.swiggy.android.repositories.interfaces.b bVar = this.n;
            if (bVar == null) {
                Intrinsics.l("xExperimentContext");
                throw null;
            }
            if (((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("browsability_xp", "old_ui").equals("new_ui")) {
                in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f57038l;
                if (cVar2 == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                if (((in.swiggy.android.commons.utils.contextservice.b) cVar2).H()) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            r rVar = this.C;
            rVar.b.f(z);
            ArrayList arrayList6 = new ArrayList(arrayList);
            FilterUiType filterUiType = this.f57033g;
            filterUiType.getClass();
            rVar.f57074c.f(true);
            rVar.f57075d.f(null);
            ObservableArrayList observableArrayList = rVar.f57073a;
            observableArrayList.clear();
            observableArrayList.addAll(arrayList6);
            rVar.f57078g.f(filterUiType);
            Restaurant restaurant = this.f57032f;
            if (restaurant != null && (bool = restaurant.disableSearch) != null) {
                this.I = bool.booleanValue();
            }
            ObservableBoolean observableBoolean = this.E;
            if (restaurant == null || !restaurant.p()) {
                observableBoolean.f(com.facebook.appevents.j.O(Z3().getValue("android_enable_irctc_menu_search"), com.facebook.appevents.j.O("true", false)) && !this.I);
            }
            this.B.f((restaurant != null ? restaurant.menuType : null) == MenuType.HOMESTYLE_FOOD);
            in.swiggy.android.repositories.interfaces.b bVar2 = this.n;
            if (bVar2 == null) {
                Intrinsics.l("xExperimentContext");
                throw null;
            }
            this.F.f(((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("enable_menu_voice_search", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true"));
            in.swiggy.android.repositories.interfaces.b bVar3 = this.n;
            if (bVar3 == null) {
                Intrinsics.l("xExperimentContext");
                throw null;
            }
            if (((in.swiggy.android.repositories.saveablecontexts.h) bVar3).b("enable_menu_voice_search", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true")) {
                in.swiggy.android.menupage.analytics.b bVarA4 = a4();
                bVarA4.f56188a.a(bVarA4.f56188a.q("menu", "impression-voice-search-mic", "", "", ""));
            }
            boolean zO = com.facebook.appevents.j.O(Z3().getValue("remove_menu_title_enabled"), true);
            String value = Z3().getValue("remove_menu_title");
            if (value == null) {
                value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            }
            boolean zO2 = com.facebook.appevents.j.O(value, false);
            in.swiggy.android.commons.utils.a aVar5 = this.f57034h;
            if (aVar5 == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            boolean zH0 = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar5).a());
            ObservableBoolean observableBoolean2 = this.z;
            if (zH0) {
                observableBoolean2.f(false);
            } else if (zO) {
                observableBoolean2.f(!zO2);
            } else {
                observableBoolean2.f(true);
            }
            in.swiggy.android.commons.utils.a aVar6 = this.f57034h;
            if (aVar6 == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar6).a())) {
                in.swiggy.android.mvvm.services.k kVarB4 = b4();
                int i3 = in.swiggy.android.dls.f.colorBackgroundTertiary;
                in.swiggy.android.commons.utils.a aVar7 = this.f57034h;
                if (aVar7 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar7).a();
                appTypeA.getClass();
                iT = kVarB4.t(i3, com.bumptech.glide.d.c0(appTypeA) ? in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light : appTypeA == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light);
            } else {
                in.swiggy.android.mvvm.services.k kVarB5 = b4();
                int i4 = in.swiggy.android.dls.f.colorBorderTertiary;
                in.swiggy.android.commons.utils.a aVar8 = this.f57034h;
                if (aVar8 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                AppType appTypeA2 = ((in.swiggy.android.dependencyconfig.d) aVar8).a();
                appTypeA2.getClass();
                iT = kVarB5.t(i4, com.bumptech.glide.d.c0(appTypeA2) ? in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light : appTypeA2 == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light);
            }
            this.y.f(iT);
            if (!this.T) {
                Iterator it6 = arrayList2.iterator();
                int i5 = 0;
                while (true) {
                    if (!it6.hasNext()) {
                        i5 = -1;
                        break;
                    }
                    in.swiggy.android.tejas.feature.menu.filter.model.a aVar9 = (in.swiggy.android.tejas.feature.menu.filter.model.a) it6.next();
                    if (aVar9.h() != null && (dVarH = aVar9.h()) != null && dVarH.getEnabled()) {
                        in.swiggy.android.tejas.feature.menu.vegfilter.model.d dVarH4 = aVar9.h();
                        if (com.google.android.play.core.appupdate.b.v0(dVarH4 != null ? dVarH4.getTitle() : null)) {
                            break;
                        }
                        in.swiggy.android.tejas.feature.menu.vegfilter.model.d dVarH5 = aVar9.h();
                        if (com.google.android.play.core.appupdate.b.v0(dVarH5 != null ? dVarH5.getImageId() : null)) {
                            break;
                        }
                    }
                    i5++;
                }
                if (i5 != -1) {
                    in.swiggy.android.tejas.feature.menu.vegfilter.model.d dVarH6 = ((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList2.get(i5)).h();
                    String strK = defpackage.w.k("menu_filter_tooltip_frequency_threshold_", ((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList2.get(i5)).d());
                    SharedPreferences.Editor editorEdit2 = e4().edit();
                    editorEdit2.putInt(strK, (dVarH6 == null || (tooltipFrequency = dVarH6.getTooltipFrequency()) == null || (intOrNull = StringsKt.toIntOrNull(tooltipFrequency)) == null) ? 0 : intOrNull.intValue());
                    editorEdit2.apply();
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuFilterBadgeViewModelV5$checkForTooltip$$inlined$uiScope$1(null, dVarH6, this, i5), 2);
                }
            }
            in.swiggy.android.repositories.interfaces.b bVar4 = this.n;
            if (bVar4 == null) {
                Intrinsics.l("xExperimentContext");
                throw null;
            }
            if (com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar4).b("menu_search_tooltip_enabled", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false) && !this.T && observableBoolean.b) {
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuFilterBadgeViewModelV5$checkForMenuSearchTooltip$$inlined$uiScope$1(null, this), 2);
            }
            in.swiggy.android.menupage.analytics.b bVarA5 = a4();
            String str = restaurant != null ? restaurant.mId : null;
            String str2 = str == null ? "" : str;
            Map map = (Map) this.v.getF87262a();
            bVarA5.getClass();
            in.swiggy.android.analytics.interfaces.a aVar10 = bVarA5.f56188a;
            arrayList2.getClass();
            map.getClass();
            aVar10.a(aVar10.s("menu", "impression-filter-load", str2, 9999, bVarA5.a(arrayList2), map));
            if (this.L) {
                i4(300L);
            } else {
                i4(0L);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x014f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00c8 A[SYNTHETIC] */
    public final ArrayList j4() {
        String strE;
        String strE2;
        boolean z = this.A0;
        in.swiggy.android.tejas.feature.menu.filter.model.b bVar = this.f57031e;
        if (!z) {
            this.A0 = true;
            if (!((Boolean) this.Z.getF87262a()).booleanValue()) {
                int iH = c4().h();
                Object obj = null;
                if (iH == 0) {
                    for (Object obj2 : bVar.a().b()) {
                        if (((in.swiggy.android.tejas.feature.menu.vegfilter.model.c) obj2).getFilterType().isVegToggle()) {
                            obj = obj2;
                            break;
                        }
                    }
                    in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) obj;
                    if (cVar != null && (strE = cVar.getFilterId()) != null && (!StringsKt.T(strE))) {
                        ArrayList arrayList = this.P;
                        String strE3 = cVar.getFilterId();
                        arrayList.add(strE3 != null ? strE3 : "");
                    }
                } else if (iH == 1) {
                    for (Object obj3 : bVar.a().b()) {
                        if (((in.swiggy.android.tejas.feature.menu.vegfilter.model.c) obj3).getFilterType().isNonVegToggle()) {
                            obj = obj3;
                            break;
                        }
                    }
                    in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar2 = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) obj;
                    if (cVar2 != null && (strE2 = cVar2.getFilterId()) != null && (!StringsKt.T(strE2))) {
                        ArrayList arrayList2 = this.P;
                        String strE4 = cVar2.getFilterId();
                        arrayList2.add(strE4 != null ? strE4 : "");
                    }
                }
            }
        }
        List listB = bVar.a().b();
        ArrayList<in.swiggy.android.tejas.feature.menu.vegfilter.model.c> arrayList3 = new ArrayList();
        for (Object obj4 : listB) {
            in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar3 = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) obj4;
            LinkedHashSet linkedHashSet = this.Q;
            String strE5 = cVar3.getFilterId();
            linkedHashSet.getClass();
            if (strE5 != null && !linkedHashSet.isEmpty()) {
                Iterator it = linkedHashSet.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (x.q((String) it.next(), strE5, true)) {
                        }
                    } else if (cVar3.getFilterType().isAlwaysEligible()) {
                    }
                    arrayList3.add(obj4);
                }
            } else if (cVar3.getFilterType().isAlwaysEligible()) {
                arrayList3.add(obj4);
            }
        }
        ArrayList arrayList4 = new ArrayList(b0.q(arrayList3, 10));
        for (in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar4 : arrayList3) {
            boolean z2 = false;
            if (cVar4.getFilterType().isImageViewEnlarged()) {
                if (c4().f62839h < 2 && (CollectionsKt.N(this.P, cVar4.getFilterId()) || cVar4.getIsSelected())) {
                    z2 = true;
                }
            } else if (CollectionsKt.N(this.P, cVar4.getFilterId()) || cVar4.getIsSelected()) {
                z2 = true;
            }
            arrayList4.add(new Pair(cVar4, Boolean.valueOf(z2)));
        }
        return arrayList4;
    }

    public final boolean k4() {
        ArrayList<in.swiggy.android.tejas.feature.menu.filter.model.a> arrayList = this.M;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (in.swiggy.android.tejas.feature.menu.filter.model.a aVar : arrayList) {
            if (aVar.j() && aVar.c()) {
                return true;
            }
        }
        return false;
    }

    public final void l4(int i2, in.swiggy.android.tejas.feature.menu.filter.model.a aVar) {
        Integer num;
        if (i2 >= 0) {
            ArrayList arrayList = this.M;
            if (i2 < arrayList.size()) {
                arrayList.set(i2, aVar);
                Integer numValueOf = Integer.valueOf(i2);
                r rVar = this.C;
                ArrayList arrayList2 = this.N;
                if (i2 < 0 || i2 >= arrayList2.size() || i2 < 0 || i2 >= rVar.f57073a.size()) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    if (aVar.e().isInlineFilter()) {
                        u uVar = (u) CollectionsKt.W(iIntValue, arrayList2);
                        if (uVar != null) {
                            if (uVar instanceof m) {
                                m mVar = (m) uVar;
                                mVar.b = aVar;
                                mVar.f57056f = Boolean.valueOf(aVar.j()).equals(Boolean.TRUE);
                                arrayList2.set(iIntValue, uVar);
                                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuFilterBadgeViewModelV5$updateFilterAtIndex$lambda$0$0$$inlined$uiScope$1(null, this, iIntValue, uVar), 2);
                                return;
                            }
                            u uVarU3 = U3(aVar);
                            if (uVarU3 != null) {
                                arrayList2.set(iIntValue, uVarU3);
                                rVar.a(iIntValue, uVarU3);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (aVar.e().isVegOrNonVegToggle()) {
                        u uVar2 = (u) CollectionsKt.W(iIntValue, arrayList2);
                        u uVarU4 = U3(aVar);
                        if (uVarU4 != null) {
                            if (!aVar.j() && (((uVar2 instanceof q) || ((uVar2 instanceof n) && (num = (Integer) ((n) uVar2).b.b) != null && num.intValue() == 1)) && (uVarU4 instanceof n))) {
                                n nVar = (n) uVarU4;
                                uVarU4 = new n(nVar.f57057a, new ObservableField(1), nVar.f57058c, new ObservableBoolean(true), nVar.f57060e, nVar.f57061f, nVar.f57062g, nVar.f57063h);
                            }
                            arrayList2.set(iIntValue, uVarU4);
                            rVar.a(iIntValue, uVarU4);
                        }
                    }
                }
            }
        }
    }

    public final void m4(boolean z) {
        LinkedHashSet linkedHashSet = this.O;
        linkedHashSet.clear();
        ArrayList<in.swiggy.android.tejas.feature.menu.filter.model.a> arrayList = new ArrayList();
        for (Object obj : this.M) {
            if (((in.swiggy.android.tejas.feature.menu.filter.model.a) obj).j()) {
                arrayList.add(obj);
            }
        }
        for (in.swiggy.android.tejas.feature.menu.filter.model.a aVar : arrayList) {
            if (Intrinsics.e(aVar.d(), MenuItem.EGG)) {
                linkedHashSet.add(MenuItem.VEG);
            }
            linkedHashSet.add(aVar.d());
        }
        if (z | (!linkedHashSet.isEmpty())) {
            this.H = MenuFilterAction.FILTER;
        }
        boolean z2 = this.C0;
        this.C0 = true;
        if (z2 || !this.p1) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuFilterBadgeViewModelV5$triggerFilterAction$$inlined$uiScope$1(null, this), 2);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.q = null;
        this.r = null;
        this.t = null;
        super.onCleared();
    }
}
