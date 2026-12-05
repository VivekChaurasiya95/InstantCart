package in.swiggy.android.feature.search;

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.PopupWindow;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commonapp.databinding.c2;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.z2;
import in.swiggy.android.discovery.usecases.u1;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.feature.offers.newsortfilter.FilterBottomSheetDiscoveryFragment;
import in.swiggy.android.feature.search.nextquery.NextQueryPredictionViewModelV2$setData$lambda$0$$inlined$ioScope$1;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.searchcommons.SearchStackBehaviour;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchutils.SRPSourceScreen;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.supertooltips.ToolTip$AnimationType;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.feature.listing.facets.model.n;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import in.swiggy.android.tejas.feature.search.suggestions.model.SuggestionsType;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.dls.componentkit.searchbar.hint.SearchQueryHintLayout;
import in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.BusinessLineType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 implements in.swiggy.android.facets.a, in.swiggy.android.imCart.listeners.b, in.swiggy.android.giftingCartKit.interfaces.a {
    public final in.swiggy.android.searchresults.n A;
    public dagger.b A0;
    public BusinessLineType A1;
    public final ObservableBoolean A2;
    public final in.swiggy.android.commons.utils.a B;
    public final ObservableBoolean B2;
    public final String C;
    public dagger.a C0;
    public in.swiggy.android.fragments.scenesOnboarding.c C1;
    public final ObservableBoolean C2;
    public dagger.b D;
    public final ObservableBoolean D2;
    public dagger.a E;
    public final Lazy E2;
    public in.swiggy.android.mvvm.services.k F;
    public int F2;
    public dagger.a G;
    public int G2;
    public dagger.a H;
    public final a0 H2;
    public dagger.a I;
    public final ObservableFloat I2;
    public dagger.a J;
    public final a0 J2;
    public dagger.a K;
    public final ObservableBoolean K2;
    public dagger.android.b L;
    public final a0 L2;
    public dagger.b M;
    public final in.swiggy.android.accounts.fragmentservices.impl.e M2;
    public dagger.b N;
    public final Lazy N2;
    public dagger.b O;
    public final in.swiggy.android.searchlanding.y O2;
    public dagger.b P;
    public final ObservableBoolean P2;
    public dagger.b Q;
    public final ObservableField Q2;
    public dagger.b R;
    public final k0 R2;
    public dagger.b S;
    public final in.swiggy.android.feature.search.instamart.h S2;
    public dagger.b T;
    public CTA T1;
    public final in.swiggy.android.searchresults.flashanimation.b T2;
    public dagger.b U;
    public c0 U1;
    public in.swiggy.android.feature.search.nextquery.a U2;
    public dagger.b V;
    public dagger.a V1;
    public final Lazy V2;
    public dagger.b W;
    public dagger.a W1;
    public final Lazy W2;
    public dagger.b X;
    public dagger.a X1;
    public final com.bumptech.glide.manager.a X2;
    public dagger.a Y;
    public dagger.a Y1;
    public final in.swiggy.android.searchresults.o Y2;
    public FilterUiType Z;
    public dagger.a Z1;
    public boolean Z2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.searchpagecommons.interfaces.a f50234a;
    public dagger.a a2;
    public Function2 a3;
    public final Function1 b;
    public in.swiggy.android.apputils.c0 b2;
    public final Lazy b3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f50235c;
    public dagger.a c0;
    public dagger.a c1;
    public in.swiggy.android.mxn.renderer.b c2;
    public in.swiggy.koordinates.core.e c3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SearchEntryPoint f50236d;
    public dagger.b d2;
    public in.swiggy.koordinates.core.e d3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f50237e;
    public dagger.a e1;
    public final Lazy e2;
    public String e3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.contextualtriggerkit.interfaces.a f50238f;
    public final Lazy f2;
    public final ObservableInt f3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.imCart.y f50239g;
    public dagger.a g1;
    public final ObservableBoolean g2;
    public final ObservableBoolean g3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f50240h;
    public final ObservableBoolean h2;
    public final com.google.android.gms.dynamic.d h3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f50241i;
    public final boolean i2;
    public final ObservableBoolean i3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f50242j;
    public final boolean j2;
    public final ObservableInt j3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f50243k;
    public final boolean k2;
    public final ObservableInt k3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f50244l;
    public boolean l2;
    public in.swiggy.android.tejas.feature.listing.searchbarhint.model.b l3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f50245m;
    public boolean m2;
    public final Lazy m3;
    public final String n;
    public final Lazy n2;
    public final Lazy n3;
    public final SearchStackBehaviour o;
    public final Lazy o2;
    public in.swiggy.android.fragments.h o3;
    public final in.swiggy.android.listingkit.interfaces.k p;
    public io.reactivex.processors.c p0;
    public final Lazy p1;
    public boolean p2;
    public final x p3;
    public final in.swiggy.android.searchlanding.g q;
    public final r1 q2;
    public final ObservableFloat q3;
    public final HashMap r;
    public final Lazy r2;
    public final Lazy r3;
    public final BusinessLine s;
    public final Lazy s2;
    public final Lazy s3;
    public final ThemeType t;
    public final in.swiggy.android.searchresults.categories.b t2;
    public final ObservableInt t3;
    public final kotlinx.coroutines.d0 u;
    public in.swiggy.android.feature.search.facets.f u2;
    public in.swiggy.android.searchkit.d u3;
    public final ObservableArrayList v;
    public in.swiggy.android.feature.search.facets.h v2;
    public final ObservableInt w;
    public final ObservableField w2;
    public final Function2 x;
    public dagger.a x1;
    public final ObservableField x2;
    public final in.swiggy.android.feature.search.decorations.a y;
    public BusinessLineType y1;
    public final Lazy y2;
    public final in.swiggy.android.searchsuggestion.usecases.a z;
    public final ObservableBoolean z2;

    public e0(in.swiggy.android.searchpagecommons.interfaces.a aVar, Function1 function1, Function1 function2, io.reactivex.disposables.a aVar2, SearchEntryPoint searchEntryPoint, String str, in.swiggy.android.contextualtriggerkit.interfaces.a aVar3, in.swiggy.android.imCart.y yVar, boolean z, ArrayList arrayList, boolean z2, boolean z3, boolean z4, ObservableBoolean observableBoolean, ObservableBoolean observableBoolean2, String str2, SearchStackBehaviour searchStackBehaviour, in.swiggy.android.listingkit.interfaces.k kVar, SharedPreferences sharedPreferences, in.swiggy.android.searchlanding.g gVar, HashMap map, BusinessLine businessLine, ThemeType themeType, kotlinx.coroutines.d0 d0Var, ObservableArrayList observableArrayList, ObservableInt observableInt, b0 b0Var, in.swiggy.android.feature.search.decorations.a aVar4, in.swiggy.android.searchsuggestion.usecases.a aVar5, in.swiggy.android.searchresults.n nVar, in.swiggy.android.commons.utils.a aVar6, String str3) {
        aVar.getClass();
        aVar2.getClass();
        str.getClass();
        aVar3.getClass();
        yVar.getClass();
        observableBoolean.getClass();
        observableBoolean2.getClass();
        str2.getClass();
        searchStackBehaviour.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        gVar.getClass();
        map.getClass();
        businessLine.getClass();
        themeType.getClass();
        d0Var.getClass();
        observableArrayList.getClass();
        observableInt.getClass();
        b0Var.getClass();
        aVar4.getClass();
        aVar5.getClass();
        nVar.getClass();
        aVar6.getClass();
        str3.getClass();
        this.f50234a = aVar;
        this.b = function1;
        this.f50235c = function2;
        this.f50236d = searchEntryPoint;
        this.f50237e = str;
        this.f50238f = aVar3;
        this.f50239g = yVar;
        this.f50240h = z;
        this.f50241i = arrayList;
        this.f50242j = z2;
        this.f50243k = z4;
        this.f50244l = observableBoolean;
        this.f50245m = observableBoolean2;
        this.n = str2;
        this.o = searchStackBehaviour;
        this.p = kVar;
        this.q = gVar;
        this.r = map;
        this.s = businessLine;
        this.t = themeType;
        this.u = d0Var;
        this.v = observableArrayList;
        this.w = observableInt;
        this.x = b0Var;
        this.y = aVar4;
        this.z = aVar5;
        this.A = nVar;
        this.B = aVar6;
        this.C = str3;
        this.p1 = LazyKt.lazy(new y(this, 16));
        this.e2 = LazyKt.lazy(new y(this, 4));
        int i2 = 0;
        this.f2 = LazyKt.lazy(new y(this, i2));
        this.g2 = new ObservableBoolean(true);
        this.h2 = new ObservableBoolean(false);
        boolean z5 = searchEntryPoint == SearchEntryPoint.INSTAMART;
        this.i2 = z5;
        this.j2 = searchEntryPoint == SearchEntryPoint.EVENTS;
        this.k2 = searchEntryPoint == SearchEntryPoint.GIFTING;
        this.l2 = true;
        this.m2 = true;
        this.n2 = LazyKt.lazy(new in.swiggy.android.feature.rating.sampling.ui.c(6));
        this.o2 = LazyKt.lazy(new y(this, 11));
        r1 r1Var = new r1(new SearchItemsActionManager$stackManager$1(0, this, e0.class, "postStackChangeOperations", "postStackChangeOperations()V", 0));
        this.q2 = r1Var;
        this.r2 = LazyKt.lazy(new z(i2, this, aVar2));
        this.s2 = LazyKt.lazy(new y(this, 12));
        this.t2 = new in.swiggy.android.searchresults.categories.b(new SearchItemsActionManager$searchCategoriesViewModel$1(1, this, e0.class, "onNavigationCategoryClick", "onNavigationCategoryClick(Ljava/util/List;)V", 0), themeType, searchEntryPoint, z2, new SearchItemsActionManager$searchCategoriesViewModel$2(1, this, e0.class, "onCategoryUpdate", "onCategoryUpdate(Lin/swiggy/android/tejas/feature/listing/navigation/model/Category;)V", 0));
        this.w2 = new ObservableField();
        this.x2 = new ObservableField();
        this.y2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new y(this, 1));
        this.z2 = new ObservableBoolean(false);
        this.A2 = new ObservableBoolean(false);
        this.B2 = new ObservableBoolean(false);
        this.C2 = new ObservableBoolean(false);
        this.D2 = new ObservableBoolean(false);
        this.E2 = LazyKt.lazy(new y(this, 13));
        this.F2 = -1;
        this.G2 = -1;
        this.H2 = new a0(this, i2);
        this.I2 = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.J2 = new a0(this, 6);
        this.K2 = new ObservableBoolean(false);
        this.L2 = new a0(this, 1);
        this.M2 = new in.swiggy.android.accounts.fragmentservices.impl.e(new SearchItemsActionManager$searchBarActionsManager$1(2, this, e0.class, "onSearchQueryChanged", "onSearchQueryChanged(Ljava/lang/String;Ljava/lang/String;)V", 0), new SearchItemsActionManager$searchBarActionsManager$2(0, this, e0.class, "queryBackAction", "queryBackAction()V", 0), new SearchItemsActionManager$searchBarActionsManager$3(0, this, e0.class, "queryCrossClickAction", "queryCrossClickAction()V", 0), new b0(this, i2));
        int i3 = 1;
        this.N2 = LazyKt.lazy(new z(i3, this, aVar2));
        this.O2 = new in.swiggy.android.searchlanding.y(z2, z3, new SearchItemsActionManager$searchLandingViewModel$1(1, this, e0.class, "onRecyclerDataSetChanged", "onRecyclerDataSetChanged(Lin/swiggy/android/searchcommons/SearchRecyclerData;)V", 0), new SearchItemsActionManager$searchLandingViewModel$2(1, this, e0.class, "recentItemClickAction", "recentItemClickAction(Ljava/lang/String;)V", 0), new SearchItemsActionManager$searchLandingViewModel$3(0, this, e0.class, "isRecyclerViewScrollable", "isRecyclerViewScrollable()Z", 0), new SearchItemsActionManager$searchLandingViewModel$4(0, aVar, in.swiggy.android.searchpagecommons.interfaces.a.class, "isIMEntryAnimationCompleted", "isIMEntryAnimationCompleted()Z", 0), r1Var, new SearchItemsActionManager$searchLandingViewModel$5(1, this, e0.class, "startSearchBarHintAnimation", "startSearchBarHintAnimation(Lin/swiggy/android/tejas/feature/listing/searchbarhint/model/SearchBarHintData;)V", 0), new SearchItemsActionManager$searchLandingViewModel$6(1, this, e0.class, "togglePMMView", "togglePMMView(Z)V", 0), new SearchItemsActionManager$searchLandingViewModel$7(2, this, e0.class, "setRecentsData", "setRecentsData(Lin/swiggy/android/mvvm/base/ViewModel;Ljava/util/List;)V", 0), new SearchItemsActionManager$searchLandingViewModel$8(1, this, e0.class, "getErrorVM", "getErrorVM(Ljava/util/List;)Lin/swiggy/android/mvvm/base/ViewModel;", 0), searchEntryPoint, arrayList, new SearchItemsActionManager$searchLandingViewModel$9(1, this, e0.class, "setImNativeCroutonVisibility", "setImNativeCroutonVisibility(I)V", 0), gVar, new SearchItemsActionManager$searchLandingViewModel$10(1, this, e0.class, "setGiftingNativeCroutonVisibility", "setGiftingNativeCroutonVisibility(I)V", 0), themeType, ((in.swiggy.android.dependencyconfig.d) aVar6).a(), new a0(this, 8), new y(this, 27));
        b0 b0Var2 = new b0(this, i3);
        this.P2 = new ObservableBoolean(false);
        this.Q2 = new ObservableField("");
        this.R2 = new k0(true, "explore", false, b0Var2, new y(this, 2), null, 288);
        this.S2 = new in.swiggy.android.feature.search.instamart.h(null, new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences), z, z5);
        this.T2 = new in.swiggy.android.searchresults.flashanimation.b(new SearchItemsActionManager$searchResultFlashViewModel$1(0, this, e0.class, "onSearchResultAnimationStart", "onSearchResultAnimationStart()V", 0), new SearchItemsActionManager$searchResultFlashViewModel$2(1, this, e0.class, "onSearchResultAnimationEnd", "onSearchResultAnimationEnd(Ljava/lang/String;)V", 0));
        this.V2 = LazyKt.lazy(new y(this, 3));
        this.W2 = LazyKt.lazy(new z(aVar2, this));
        SearchItemsActionManager$cartAnimationManager$1 searchItemsActionManager$cartAnimationManager$1 = new SearchItemsActionManager$cartAnimationManager$1(2, this, e0.class, "showCartView", "showCartView(ZZ)V", 0);
        com.bumptech.glide.manager.a aVar7 = new com.bumptech.glide.manager.a();
        aVar7.f15497c = searchItemsActionManager$cartAnimationManager$1;
        aVar7.f15496a = true;
        this.X2 = aVar7;
        this.Y2 = new in.swiggy.android.searchresults.o(new SearchItemsActionManager$searchResultHandler$1(1, this, e0.class, "setExtraParams", "setExtraParams(Ljava/util/Map;)V", 0));
        this.Z2 = true;
        this.b3 = LazyKt.lazy(new y(this, 5));
        this.f3 = new ObservableInt(in.swiggy.android.commonsui.ui.f.pale_grey_two);
        this.g3 = new ObservableBoolean(false);
        this.h3 = new com.google.android.gms.dynamic.d((byte) 0, 17);
        this.i3 = new ObservableBoolean(false);
        this.j3 = new ObservableInt();
        this.k3 = new ObservableInt();
        this.m3 = LazyKt.lazy(new y(this, 6));
        this.n3 = LazyKt.lazy(new y(this, 7));
        this.p3 = new x(this, aVar2, searchEntryPoint, new SearchItemsActionManager$searchHelper$1(1, this, e0.class, "onSearchStateUpdate", "onSearchStateUpdate(Lin/swiggy/android/searchkit/SearchState;)V", 0), new y(this, 8));
        this.q3 = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.r3 = LazyKt.lazy(new y(this, 9));
        this.s3 = LazyKt.lazy(new y(this, 10));
        this.t3 = new ObservableInt(0);
        this.u3 = in.swiggy.android.searchkit.b.f63579a;
    }

    public static in.swiggy.android.tejas.feature.listing.searchbar.model.b K(String str) {
        try {
            Object objA = in.swiggy.android.tejas.commons.utils.a.a().a(str, in.swiggy.android.tejas.feature.listing.searchbar.model.b.class);
            objA.getClass();
            return (in.swiggy.android.tejas.feature.listing.searchbar.model.b) objA;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("SearchItemsActionManager", e2);
            return new in.swiggy.android.tejas.feature.listing.searchbar.model.b(0);
        }
    }

    public static String a(String str, String str2, String str3) {
        if (StringsKt.K(str, "swiggy://stores/go", false)) {
            return str;
        }
        return com.airbnb.lottie.compose.a.n(str, StringsKt.K(str, "?", false) ? "&" : "?", str2, "=", str3);
    }

    public static void b(e0 e0Var, String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7, String str8, Map map, String str9, String str10, List list, Map map2, String str11, boolean z2, ArrayList arrayList, boolean z3, boolean z4, int i2) {
        v vVar;
        Integer intOrNull;
        String str12 = (i2 & 2) != 0 ? "" : str2;
        String str13 = (i2 & 4) != 0 ? "" : str3;
        String str14 = (i2 & 32) != 0 ? null : str5;
        String str15 = (i2 & 64) != 0 ? null : str6;
        boolean z5 = (i2 & 128) != 0 ? true : z;
        String str16 = (i2 & 256) != 0 ? null : str7;
        String str17 = (i2 & 512) != 0 ? null : str8;
        Map map3 = (i2 & 1024) != 0 ? null : map;
        String str18 = (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str9;
        String str19 = (i2 & 4096) != 0 ? null : str10;
        List marketPlaces = (i2 & 8192) != 0 ? e0Var.f50236d.getMarketPlaces() : list;
        Map map4 = (i2 & 16384) != 0 ? null : map2;
        String str20 = (32768 & i2) != 0 ? null : str11;
        boolean z6 = (65536 & i2) != 0 ? false : z2;
        ArrayList arrayList2 = (i2 & 131072) != 0 ? e0Var.f50241i : arrayList;
        boolean z7 = (262144 & i2) != 0 ? false : z3;
        boolean z8 = (i2 & 524288) != 0 ? false : z4;
        r1 r1Var = e0Var.q2;
        SearchEntryPoint searchEntryPoint = e0Var.f50236d;
        str.getClass();
        str13.getClass();
        str4.getClass();
        marketPlaces.getClass();
        e0Var.y0(str4);
        String str21 = str12;
        boolean z9 = z6;
        e0Var.f50244l.f(false);
        in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) e0Var.f50234a;
        lVar.M();
        String str22 = str14;
        Map map5 = map3;
        String str23 = str15;
        in.swiggy.android.searchresults.categories.b.i(e0Var.t2, null, false, 6);
        e0Var.A0();
        e0Var.c0(true, false);
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.d("event-first-load-explore"));
        if (str16 != null) {
            e0Var.e3 = str16;
        }
        SearchItemsActionManager$createAndPushSRPVM$searchResultVMProvider$1 searchItemsActionManager$createAndPushSRPVM$searchResultVMProvider$1 = new SearchItemsActionManager$createAndPushSRPVM$searchResultVMProvider$1(1, e0Var, e0.class, "onRecyclerDataSetChanged", "onRecyclerDataSetChanged(Lin/swiggy/android/searchcommons/SearchRecyclerData;)V", 0);
        in.swiggy.android.searchcommons.tabs.n nVarM = e0Var.M();
        in.swiggy.android.searchresults.c cVarU = e0Var.u();
        in.swiggy.android.searchresults.categories.b bVar2 = e0Var.t2;
        in.swiggy.android.feature.search.facets.f fVarK = e0Var.k();
        in.swiggy.android.feature.search.facets.f fVarL = e0Var.l();
        r1 r1Var2 = e0Var.q2;
        in.swiggy.android.searchpagecommons.o oVarL = e0Var.L();
        com.bumptech.glide.manager.a aVar = e0Var.X2;
        in.swiggy.android.searchresults.o oVar = e0Var.Y2;
        g0 g0Var = new g0(r1Var);
        in.swiggy.android.contextualtriggerkit.interfaces.a aVar2 = e0Var.f50238f;
        SearchItemsActionManager$createAndPushSRPVM$searchResultVMProvider$2 searchItemsActionManager$createAndPushSRPVM$searchResultVMProvider$2 = new SearchItemsActionManager$createAndPushSRPVM$searchResultVMProvider$2(1, e0Var, e0.class, "handleSearchResultsVmEvents", "handleSearchResultsVmEvents(Lin/swiggy/android/searchresults/SearchResultVMProvider$Event;)V", 0);
        SearchItemsActionManager$createAndPushSRPVM$searchResultVMProvider$3 searchItemsActionManager$createAndPushSRPVM$searchResultVMProvider$3 = new SearchItemsActionManager$createAndPushSRPVM$searchResultVMProvider$3(0, e0Var, e0.class, "isActivityPaused", "isActivityPaused()Z", 0);
        in.swiggy.android.imCart.y yVar = e0Var.f50239g;
        boolean z10 = e0Var.f50240h;
        ObservableBoolean observableBoolean = e0Var.f50245m;
        in.swiggy.android.pageconfigs.d dVarA0 = e0Var.a0();
        in.swiggy.android.clusterwidget.usecase.a aVar3 = (in.swiggy.android.clusterwidget.usecase.a) e0Var.n2.getF87262a();
        HashMap map6 = e0Var.r;
        ThemeType themeType = e0Var.t;
        in.swiggy.android.searchresults.n nVar = e0Var.A;
        k0 k0Var = e0Var.R2;
        in.swiggy.android.smart_filters.j jVar = (in.swiggy.android.smart_filters.j) e0Var.X().get();
        Object obj = e0Var.m().get();
        obj.getClass();
        String value = ((IFeatureFlags) obj).getValue("im_tab_max_cache_value");
        o0 o0Var = new o0(searchItemsActionManager$createAndPushSRPVM$searchResultVMProvider$1, nVarM, bVar2, fVarK, fVarL, r1Var2, oVarL, aVar, oVar, searchEntryPoint, g0Var, aVar2, searchItemsActionManager$createAndPushSRPVM$searchResultVMProvider$2, searchItemsActionManager$createAndPushSRPVM$searchResultVMProvider$3, yVar, z10, arrayList2, observableBoolean, dVarA0, aVar3, cVarU, map6, themeType, new a0(e0Var, 2), nVar, k0Var, jVar, new in.swiggy.android.nux.databinding.a0(searchEntryPoint, (value == null || (intOrNull = StringsKt.toIntOrNull(value)) == null) ? Integer.parseInt(APIConstants.TXN_S2S_FLOW_VALUE) : intOrNull.intValue()), new SearchItemsActionManager$createAndPushSRPVM$searchResultVMProvider$4(3, e0Var, e0.class, "logGiftablesSearchResults", "logGiftablesSearchResults(Ljava/lang/String;IZ)V", 0));
        dagger.android.b bVar3 = e0Var.L;
        if (bVar3 == null) {
            Intrinsics.l("injector");
            throw null;
        }
        bVar3.inject(o0Var);
        HashMap map7 = e0Var.r;
        dagger.a aVar4 = o0Var.p0;
        if (aVar4 == null) {
            Intrinsics.l("widgetRegistry");
            throw null;
        }
        map7.putAll(((in.swiggy.android.listingkit.widgets.c) aVar4.get()).f55492d);
        r1Var.b = ((SharedPreferences) e0Var.N().get()).getBoolean("search_facet_tool_tip_shown", false);
        if (str21.length() == 0) {
            e0Var.M().a();
        }
        e0Var.R2.x2 = str;
        r1Var.s(o0Var);
        o0Var.L3 = Boolean.valueOf(z9);
        o0Var.U = z7;
        o0Var.j3 = new SearchItemsActionManager$createAndPushSRPVM$2(1, e0Var, e0.class, "setNextQueryPrediction", "setNextQueryPrediction(Lin/swiggy/android/tejas/feature/listing/presearchquery/model/PreSearchQueryListEntity;)V", 0);
        o0Var.k3 = new SearchItemsActionManager$createAndPushSRPVM$3(1, e0Var, e0.class, "setFilterCategory", "setFilterCategory(Ljava/lang/String;)V", 0);
        o0Var.l3 = new SearchItemsActionManager$createAndPushSRPVM$4(0, e0Var, e0.class, "getFilterCategory", "getFilterCategory()Ljava/lang/String;", 0);
        o0Var.m3 = e0Var.a3;
        String str24 = e0Var.f50237e;
        str24.getClass();
        o0Var.A3 = str24;
        in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) lVar.f12629a;
        ArrayList arrayList3 = (!(mVar instanceof SearchFragment) || (vVar = (v) ((SearchFragment) mVar).u1()) == null) ? null : vVar.P2;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
        }
        o0Var.f63529j = arrayList3;
        o0Var.n3 = str13;
        o0Var.z3 = str4;
        o0Var.e5();
        o0Var.q5(true);
        o0.j5(o0Var, str, str21, marketPlaces, str22, map5, str23, z5, str17, e0Var.e3, str18, str19, false, map4, str20, false, null, null, Boolean.valueOf(z8), null, false, null, 64978944);
        ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) e0Var.h().get())).M(e0.class, e0Var.H().d(in.swiggy.android.commonapp.m.showing_search_results_for_query, str));
        if (o0Var.W2) {
            in.swiggy.android.analytics.interfaces.a aVarK = o0Var.k();
            String strJ = o0Var.j();
            String str25 = o0Var.F2;
            Object obj2 = o0Var.K4().get();
            obj2.getClass();
            StoreType storeType = StoreType.PRIMARY;
            String strF = ((in.swiggy.android.instamart.repository.k) obj2).f(storeType);
            if (strF == null && (strF = o0Var.y4(storeType)) == null) {
                strF = "";
            }
            Pair pair = new Pair("storeId", strF);
            in.swiggy.android.instamart.repository.k kVar = (in.swiggy.android.instamart.repository.k) o0Var.K4().get();
            StoreType storeType2 = StoreType.SECONDARY;
            String strF2 = kVar.f(storeType2);
            if (strF2 == null && (strF2 = o0Var.y4(storeType2)) == null) {
                strF2 = "";
            }
            Pair pair2 = new Pair("secondaryStoreId", strF2);
            Pair pair3 = new Pair("bl", "IM");
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            o0Var.k().p(aVarK.v(9999, strJ, "screen-view", str25, p0.g(pair, pair2, pair3, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(o0Var.A)))));
        }
    }

    @Override // in.swiggy.android.facets.a
    public final void A(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, View view, HashMap map, String str) {
        view.getClass();
        map.getClass();
        r1 r1Var = this.q2;
        if (!r1Var.b) {
            String strJ = eVar.j();
            strJ.getClass();
            r1Var.f4071e = strJ;
            in.swiggy.android.facets.a.Y(this, map, str, null, false, 24);
            return;
        }
        String strU = eVar.u();
        if (strU == null) {
            strU = "";
        }
        AnalyticsData analyticsData = new AnalyticsData("explore", null, null, null, null, null, null, null, 254, null);
        y yVar = new y(this, 19);
        in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) this.f50234a;
        lVar.getClass();
        in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) lVar.f12629a;
        PopupWindow popupWindow = new PopupWindow(mVar.getActivity());
        in.swiggy.android.searchpagecommons.filterpopup.c cVar = new in.swiggy.android.searchpagecommons.filterpopup.c(strU, analyticsData, new in.swiggy.android.feature.home.b(23, yVar, popupWindow));
        dagger.b bVar = lVar.f51582m;
        if (bVar == null) {
            Intrinsics.l("oneFilterToolTipItemViewModelMembersInjector");
            throw null;
        }
        bVar.injectMembers(cVar);
        androidx.databinding.z zVarD = androidx.databinding.h.d(LayoutInflater.from(mVar.getF30397e()), in.swiggy.android.searchpagecommons.e.filter_tool_tip_popup_ux4, null, false, null);
        zVarD.getClass();
        in.swiggy.android.searchpagecommons.databinding.d dVar = (in.swiggy.android.searchpagecommons.databinding.d) zVarD;
        dVar.Z(cVar);
        DlsTextView dlsTextView = dVar.x;
        Pattern pattern = in.swiggy.android.commonsui.utils.a0.f32549a;
        in.swiggy.android.commonsui.view.fonts.d dVar2 = lVar.f51576g;
        if (dVar2 == null) {
            Intrinsics.l("fontService");
            throw null;
        }
        dlsTextView.setText(in.swiggy.android.commonsui.utils.a0.a(strU, dVar2));
        cVar.init();
        popupWindow.setContentView(dVar.f10142e);
        int i2 = 1;
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(false);
        popupWindow.setWidth((int) (mVar.getF30397e().getResources().getDisplayMetrics().widthPixels * 0.8f));
        popupWindow.setHeight(-2);
        popupWindow.setAnimationStyle(R.style.Animation.Dialog);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        in.swiggy.android.commons.utils.contextservice.c cVar2 = lVar.f51577h;
        if (cVar2 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        in.swiggy.android.nux.fragments.b.f0(popupWindow, view, iArr[0], view.getHeight() + iArr[1] + com.google.android.play.core.appupdate.b.Q(9.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
        this.C1 = new in.swiggy.android.fragments.scenesOnboarding.c(popupWindow, i2);
        k().X = true;
    }

    public final void A0() {
        SearchQueryHintLayout searchQueryHintLayout;
        z2 z2Var = ((in.swiggy.android.fragmentservices.impl.l) this.f50234a).f51575f;
        if (z2Var != null && (searchQueryHintLayout = (SearchQueryHintLayout) z2Var.f40678f) != null) {
            searchQueryHintLayout.o();
        }
        L().x();
    }

    public final ObservableBoolean B() {
        return this.P2;
    }

    public final void B0(in.swiggy.android.tejas.feature.search.suggestions.model.b bVar, String str, HashMap map, SRPSourceScreen sRPSourceScreen) {
        ArrayList arrayList;
        String link;
        String link2;
        bVar.getClass();
        str.getClass();
        sRPSourceScreen.getClass();
        Object obj = N().get();
        obj.getClass();
        SharedPreferences sharedPreferences = (SharedPreferences) obj;
        String strM = bVar.M();
        if (strM == null) {
            strM = "NULL";
        }
        com.facebook.appevents.internal.e.P(sharedPreferences, "SEARCH_TYPE", strM);
        CTA ctaP = bVar.p();
        this.T1 = ctaP != null ? CTA.copy$default(ctaP, null, bVar.S(), null, null, null, null, null, null, null, null, null, null, 4093, null) : null;
        ArrayList arrayList2 = this.f50241i;
        if (arrayList2 != null) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(arrayList2);
            if (map != null) {
                arrayList3.add(map);
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        CTA ctaP2 = bVar.p();
        String link3 = ctaP2 != null ? ctaP2.getLink() : null;
        if ((link3 == null || StringsKt.T(link3)) && f0() && in.swiggy.android.mndutils.litemode.a.b) {
            return;
        }
        CTA ctaP3 = bVar.p();
        if (ctaP3 == null) {
            String strS = bVar.S();
            if (strS == null) {
                strS = "";
            }
            b(this, strS, null, str, sRPSourceScreen.name(), null, null, false, null, null, null, null, null, null, null, null, false, arrayList, false, false, 917490);
            return;
        }
        String link4 = ctaP3.getLink();
        if (link4 == null) {
            link4 = "";
        }
        String link5 = ctaP3.getLink();
        if (link5 == null) {
            link5 = "";
        }
        if (StringsKt.K(link5, "swiggy://stores/instamart?v=1", false)) {
            String link6 = ctaP3.getLink();
            link4 = a(link6 != null ? link6 : "", "entryId", str);
        } else {
            String link7 = ctaP3.getLink();
            if (link7 == null) {
                link7 = "";
            }
            if (StringsKt.K(link7, "swiggydiners://", false)) {
                String link8 = ctaP3.getLink();
                link4 = a(link8 != null ? link8 : "", "randomTrackingId", str);
                dagger.a aVar = this.C0;
                if (aVar == null) {
                    Intrinsics.l("newrelicPerformanceUtils");
                    throw null;
                }
                ((in.swiggy.android.analytics.newrelic.b) aVar.get()).k("do_page_load_rn_srp_load", p0.i(new Pair("source", "native_suggestions")));
            } else {
                String strY = y();
                if ((strY.equals("explore") || strY.equals("presearch")) && (((link = ctaP3.getLink()) != null && StringsKt.K(link, "swiggy://search", false)) || ((link2 = ctaP3.getLink()) != null && StringsKt.K(link2, "swiggy://explore", false)))) {
                    String link9 = ctaP3.getLink();
                    link4 = a(link9 != null ? link9 : "", "randomTrackingId", str);
                    if (bVar.T() == SuggestionsType.SUGGESTION_TYPE_DINEOUT_RESTAURANT || bVar.T() == SuggestionsType.SUGGESTION_TYPE_DINEOUT_OTHER) {
                        link4 = a(link4, "submitAction", "SUGGESTION");
                    } else {
                        SRPSourceScreen sRPSourceScreen2 = SRPSourceScreen.ENTER;
                        if (sRPSourceScreen == sRPSourceScreen2 || sRPSourceScreen == SRPSourceScreen.VOICE_SEARCH) {
                            link4 = a(link4, "submitAction", sRPSourceScreen == sRPSourceScreen2 ? "ENTER" : "VOICE_SEARCH");
                        }
                    }
                }
            }
        }
        String str2 = link4;
        in.swiggy.android.feature.search.instamart.f.g(v(), null, 3);
        in.swiggy.android.listingkit.interfaces.k.q(this.p, ctaP3.getType(), str2, null, arrayList, 4);
    }

    @Override // in.swiggy.android.facets.a
    public final void B2(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, HashMap map, String str, Map map2) {
        eVar.getClass();
        map.getClass();
        AnalyticsData analyticsData = new AnalyticsData(y(), null, null, null, null, null, null, map2, 126, null);
        String strY = y();
        SearchItemsActionManager$onHalfCardFacetSelected$1 searchItemsActionManager$onHalfCardFacetSelected$1 = new SearchItemsActionManager$onHalfCardFacetSelected$1(3, this, e0.class, "onHalfCardApplyClicked", "onHalfCardApplyClicked(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;)V", 0);
        in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) this.f50234a;
        lVar.getClass();
        Object obj = lVar.f51574e;
        Fragment fragment = obj instanceof Fragment ? (Fragment) obj : null;
        if (fragment == null || lVar.J() == null) {
            return;
        }
        int i2 = FilterBottomSheetDiscoveryFragment.y1;
        in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.e.p(eVar, map, str, analyticsData, BusinessLine.Food, strY, searchItemsActionManager$onHalfCardFacetSelected$1, 1024), fragment.getChildFragmentManager(), "sortFilterBottomSheet", false);
    }

    public final a0 C() {
        return this.H2;
    }

    public final void C0(boolean z) {
        View view;
        this.m2 = z;
        in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) this.f50234a;
        lVar.v = z;
        if (z && lVar.K() == SearchEntryPoint.INSTAMART && lVar.v && (view = lVar.w) != null) {
            view.setVisibility(0);
        }
        in.swiggy.android.payment.utility.placeorder.e eVar = this.O2.g1;
        if (eVar != null) {
            eVar.invoke();
        }
    }

    public final a0 D() {
        return this.J2;
    }

    public final void D0(in.swiggy.android.searchkit.l lVar) {
        int i2;
        ThemeType themeType = this.t;
        int i3 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
        if (i3 == 1) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (i3 != 2) {
            i2 = i3 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        int iT = H().t(in.swiggy.android.dls.f.colorBackgroundPrimary, i2);
        in.swiggy.android.searchkit.j jVar = in.swiggy.android.searchkit.j.f63590c;
        boolean zE = Intrinsics.e(lVar, jVar);
        SearchEntryPoint searchEntryPoint = this.f50236d;
        if (zE && searchEntryPoint.getIsPreSearchRemoval()) {
            if (this.y1 == null) {
                iT = 0;
            }
        } else if (Intrinsics.e(lVar, jVar)) {
            SearchEntryPoint searchEntryPoint2 = SearchEntryPoint.EVENTS;
        }
        io.reactivex.processors.c cVar = this.p0;
        if (cVar != null) {
            cVar.t(Integer.valueOf(iT));
        } else {
            Intrinsics.l("searchRecyclerViewBGColor");
            throw null;
        }
    }

    public final ObservableInt E() {
        return this.k3;
    }

    public final void E0(int i2) {
        if (i2 != d().b) {
            d().f(i2);
        }
    }

    public final ObservableBoolean F() {
        return this.g2;
    }

    public final void F0() {
        if (this.q2.p() instanceof o0) {
            return;
        }
        ObservableBoolean observableBoolean = this.f50244l;
        boolean z = this.f50242j;
        observableBoolean.f(z);
        this.f50245m.f(!z);
        this.y1 = this.A1;
    }

    public final ObservableBoolean G() {
        return this.h2;
    }

    public final in.swiggy.android.mvvm.services.k H() {
        in.swiggy.android.mvvm.services.k kVar = this.F;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final ObservableInt I() {
        return this.t3;
    }

    public final in.swiggy.android.searchresults.categories.b J() {
        return this.t2;
    }

    public final in.swiggy.android.searchpagecommons.o L() {
        return (in.swiggy.android.searchpagecommons.o) this.N2.getF87262a();
    }

    public final in.swiggy.android.searchcommons.tabs.n M() {
        return (in.swiggy.android.searchcommons.tabs.n) this.r2.getF87262a();
    }

    public final dagger.a N() {
        dagger.a aVar = this.G;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public final ObservableBoolean O() {
        return this.z2;
    }

    @Override // in.swiggy.android.giftingCartKit.interfaces.a
    public final void O1(in.swiggy.android.giftingCartKit.operations.f fVar) {
        fVar.getClass();
        o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(this.q2);
        if (o0VarY != null) {
            o0VarY.O1(fVar);
        }
    }

    public final ObservableBoolean P() {
        return o().n;
    }

    public final ObservableBoolean Q() {
        return o().f50257l;
    }

    @Override // in.swiggy.android.facets.a
    public final void Q2(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, View view, HashMap map, String str, Function1 function1) {
        view.getClass();
        map.getClass();
        function1.getClass();
        AnalyticsData analyticsData = new AnalyticsData("explore", null, null, null, null, null, null, null, 254, null);
        SearchItemsActionManager$onPopupFacetSelected$1 searchItemsActionManager$onPopupFacetSelected$1 = new SearchItemsActionManager$onPopupFacetSelected$1(3, this, e0.class, "onFacetItemClicked", "onFacetItemClicked(Ljava/lang/String;Ljava/util/HashMap;Z)V", 0);
        in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) this.f50234a;
        in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) lVar.f12629a;
        if (lVar.f51575f != null) {
            PopupWindow popupWindow = new PopupWindow(mVar.getActivity());
            in.swiggy.android.searchpagecommons.filterpopup.e eVar2 = new in.swiggy.android.searchpagecommons.filterpopup.e(null, eVar, map, analyticsData, new in.swiggy.android.feature.landing.service.e(popupWindow, searchItemsActionManager$onPopupFacetSelected$1, str, map, 1), 1);
            dagger.b bVar = lVar.f51581l;
            if (bVar == null) {
                Intrinsics.l("searchFilterPopupMembersInjector");
                throw null;
            }
            bVar.injectMembers(eVar2);
            androidx.databinding.z zVarD = androidx.databinding.h.d(LayoutInflater.from(mVar.getF30397e()), in.swiggy.android.searchpagecommons.e.search_filter_popup, null, false, null);
            zVarD.getClass();
            in.swiggy.android.searchpagecommons.databinding.e eVar3 = (in.swiggy.android.searchpagecommons.databinding.e) zVarD;
            eVar3.Z(eVar2);
            eVar2.init();
            popupWindow.setContentView(eVar3.f10142e);
            popupWindow.setOutsideTouchable(true);
            popupWindow.setFocusable(true);
            popupWindow.setWidth(-2);
            popupWindow.setHeight(-2);
            popupWindow.setAnimationStyle(R.style.Animation.Dialog);
            popupWindow.setBackgroundDrawable(mVar.getActivity().getDrawable(in.swiggy.android.foodcommons.d.sort_tooltip_bg));
            eVar3.Z(eVar2);
            mVar.getF30397e().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_16dp);
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int dimensionPixelSize = iArr[0] < mVar.getF30397e().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_10dp) ? mVar.getF30397e().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_10dp) : iArr[0];
            popupWindow.setElevation(10.0f);
            in.swiggy.android.nux.fragments.b.f0(popupWindow, view, dimensionPixelSize, mVar.getF30397e().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_16dp) + view.getHeight() + iArr[1]);
            popupWindow.setOnDismissListener(new in.swiggy.android.feature.landing.service.f(1, function1));
        }
        Object obj = N().get();
        obj.getClass();
        com.facebook.appevents.internal.e.P((SharedPreferences) obj, "search_facet_tool_tip_shown", Boolean.TRUE);
    }

    @Override // in.swiggy.android.facets.a
    public final void R(HashMap map, String str, Pair pair, boolean z) {
        map.getClass();
        o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(this.q2);
        if (o0VarY != null) {
            o0VarY.r4(map, str, pair, z, false, null, true);
        }
    }

    public final ObservableBoolean S() {
        return o().f50256k;
    }

    public final ObservableBoolean T() {
        return o().f50258m;
    }

    public final ObservableBoolean U() {
        return this.A2;
    }

    public final ObservableBoolean V() {
        return this.g3;
    }

    @Override // in.swiggy.android.facets.a
    public final void V0(HashMap map, String str, Pair pair, boolean z, boolean z2) {
        map.getClass();
        o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(this.q2);
        if (o0VarY != null) {
            o0VarY.r4(map, str, pair, z, z2, null, false);
        }
    }

    public final ObservableField W() {
        return this.x2;
    }

    public final dagger.a X() {
        dagger.a aVar = this.X1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("smartFilterUseCase");
        throw null;
    }

    public final String Z(StoreType storeType) {
        in.swiggy.android.imCart.e0 cart = this.f50239g.getCart();
        if (!(cart instanceof in.swiggy.android.imCart.c0)) {
            return null;
        }
        if (storeType == StoreType.PRIMARY) {
            in.swiggy.android.instamart_base.store.l lVar = (in.swiggy.android.instamart_base.store.l) CollectionsKt.firstOrNull(((in.swiggy.android.imCart.c0) cart).f52017a.f52260a);
            if (lVar != null) {
                return lVar.f54244a;
            }
            return null;
        }
        in.swiggy.android.instamart_base.store.l lVar2 = (in.swiggy.android.instamart_base.store.l) CollectionsKt.W(1, ((in.swiggy.android.imCart.c0) cart).f52017a.f52260a);
        if (lVar2 != null) {
            return lVar2.f54244a;
        }
        return null;
    }

    public final in.swiggy.android.pageconfigs.d a0() {
        return (in.swiggy.android.pageconfigs.d) this.o2.getF87262a();
    }

    public final void b0(Integer num) {
        if (num != null) {
            L().Y.f(num.intValue());
        }
        L().u();
        L().X.b();
    }

    public final void c(boolean z) throws CloneNotSupportedException {
        in.swiggy.android.searchcommons.s sVarQ;
        View view;
        r1 r1Var = this.q2;
        int size = ((Stack) r1Var.f4070d).size();
        in.swiggy.android.searchpagecommons.interfaces.a aVar = this.f50234a;
        if (size == 1) {
            if (in.swiggy.android.widget.list.label.di.a.x(r1Var) == null) {
                in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) aVar;
                lVar.u = true;
                ((in.swiggy.android.mvvm.services.m) lVar.f12629a).getActivity().onBackPressed();
                return;
            }
            String strL = L().l();
            if (strL == null || strL.length() == 0) {
                in.swiggy.android.fragmentservices.impl.l lVar2 = (in.swiggy.android.fragmentservices.impl.l) aVar;
                lVar2.u = true;
                ((in.swiggy.android.mvvm.services.m) lVar2.f12629a).getActivity().onBackPressed();
                return;
            }
            L().L = "";
            L().a(false);
        }
        if (!z && (r1Var.p() instanceof o0) && com.google.android.play.core.appupdate.b.v0(L().l()) && this.o == SearchStackBehaviour.Requery) {
            in.swiggy.android.searchcommons.s sVarP = r1Var.p();
            if (sVarP != null) {
                sVarP.R3();
            }
            String strL2 = L().l();
            m0(strL2 != null ? strL2 : "", L().L);
            return;
        }
        if (r1Var.p() instanceof o0) {
            if (this.i2) {
                ((in.swiggy.android.fragmentservices.impl.l) aVar).G(null, 0);
            }
            if (!z || this.f50236d == SearchEntryPoint.INSTAMART) {
                Function0 function0 = (Function0) r1Var.f4069c;
                Stack stack = (Stack) r1Var.f4070d;
                if (stack.size() > 1) {
                    while (stack.size() > 1) {
                        ((in.swiggy.android.searchcommons.s) stack.pop()).k4();
                    }
                    in.swiggy.android.searchcommons.s sVar = (in.swiggy.android.searchcommons.s) stack.peek();
                    sVar.j4();
                    ((SearchItemsActionManager$stackManager$1) function0).invoke();
                    sVarQ = sVar;
                } else {
                    ((SearchItemsActionManager$stackManager$1) function0).invoke();
                    sVarQ = null;
                }
            } else {
                sVarQ = r1Var.q();
            }
        } else {
            sVarQ = r1Var.q();
        }
        if (sVarQ instanceof in.swiggy.android.searchkit.g) {
            in.swiggy.android.searchpagecommons.o oVarL = L();
            in.swiggy.android.searchkit.g gVar = (in.swiggy.android.searchkit.g) sVarQ;
            String strS1 = gVar.s1();
            oVarL.getClass();
            strS1.getClass();
            oVarL.L = strS1;
            in.swiggy.android.searchpagecommons.o oVarL2 = L();
            String strD1 = gVar.D1();
            oVarL2.s = true;
            oVarL2.V.f(strD1);
        }
        boolean z2 = sVarQ instanceof o0;
        if (z2) {
            x0(true, false);
            in.swiggy.android.searchcommons.tabs.n nVarM = M();
            nVarM.getClass();
            nVarM.S = in.swiggy.android.searchkit.k.b;
            in.swiggy.android.searchcommons.tabs.n nVarM2 = M();
            nVarM2.j(true);
            if (in.swiggy.android.searchcommons.tabs.m.f63563a[nVarM2.f63565c.ordinal()] == 1) {
                nVarM2.M.f(!nVarM2.g());
            }
            M().a();
            Tab tab = M().v;
            if (!Intrinsics.e(tab != null ? tab.getId() : null, OrderInfo.JOB_TYPE_INSTAMART)) {
                if (k().U.size() > 0) {
                    k().x.f(true);
                }
                if (l().U.size() > 0) {
                    l().x.f(true);
                }
                this.C2.f(true);
            }
            in.swiggy.android.feature.search.instamart.f.g(v(), null, 3);
        } else {
            boolean z3 = sVarQ instanceof in.swiggy.android.searchsuggestion.g0;
            ObservableField observableField = this.Q2;
            ObservableBoolean observableBoolean = this.P2;
            if (z3) {
                x0(false, false);
                u0(null);
                M().a();
                observableBoolean.f(false);
                observableField.f("");
                k().K0();
                l().K0();
                ((in.swiggy.android.smart_filters.j) X().get()).i();
                p0();
            } else if (sVarQ instanceof in.swiggy.android.searchlanding.y) {
                x0(false, false);
                u0(null);
                M().a();
                k().K0();
                l().K0();
                ((in.swiggy.android.smart_filters.j) X().get()).i();
                observableBoolean.f(false);
                observableField.f("");
                z0(null);
                in.swiggy.android.searchresults.categories.b.i(this.t2, null, false, 6);
                p0();
            }
        }
        if (sVarQ != null) {
            sVarQ.e4();
        }
        int i2 = sVarQ instanceof in.swiggy.android.searchsuggestion.g0 ? 8 : 0;
        in.swiggy.android.fragmentservices.impl.l lVar3 = (in.swiggy.android.fragmentservices.impl.l) aVar;
        if (lVar3.K() == SearchEntryPoint.INSTAMART && lVar3.v && (view = lVar3.w) != null) {
            view.setVisibility(i2);
        }
        t0(z2 ? 0 : 8);
        c0(true, false);
    }

    public final void c0(boolean z, boolean z2) {
        this.g2.f(z);
        this.h2.f(z2);
    }

    public final ObservableInt d() {
        return (ObservableInt) this.n3.getF87262a();
    }

    public final void d0() {
        this.z2.f(false);
    }

    public final ObservableBoolean e() {
        return this.C2;
    }

    public final boolean e0() {
        return g0() && com.facebook.appevents.j.O(((IFeatureFlags) m().get()).getValue("xp_food_ai_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
    }

    public final ObservableBoolean f() {
        return o().f50255j;
    }

    public final boolean f0() {
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB;
        List listE;
        Object next;
        Tab data;
        MarketPlace marketPlaceD;
        String businessLineId;
        boolean z = this.f50236d == SearchEntryPoint.DINEOUT;
        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar = this.t2.f63981m;
        boolean z2 = (aVar == null || (marketPlaceD = aVar.d()) == null || (businessLineId = marketPlaceD.getBusinessLineId()) == null || !businessLineId.equalsIgnoreCase(MarketPlaces.DINEOUT.getMarketplace().getBusinessLineId())) ? false : true;
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar = M().E;
        String id = null;
        if (dVar != null && (cVarB = dVar.b()) != null && (listE = cVarB.e()) != null) {
            Iterator it = listE.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((TabEntity) next).getData().isSelected());
            TabEntity tabEntity = (TabEntity) next;
            if (tabEntity != null && (data = tabEntity.getData()) != null) {
                id = data.getId();
            }
        }
        return z || z2 || Intrinsics.e(id, MarketPlaces.DINEOUT.getMarketplace().getBusinessLineId()) || this.y1 == BusinessLineType.Dineout;
    }

    public final ObservableBoolean g() {
        return this.D2;
    }

    public final boolean g0() {
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB;
        List listE;
        Object next;
        Tab data;
        SearchEntryPoint searchEntryPoint = SearchEntryPoint.FOOD;
        SearchEntryPoint searchEntryPoint2 = this.f50236d;
        boolean z = searchEntryPoint2 == searchEntryPoint || searchEntryPoint2 == SearchEntryPoint.IRCTC_FOOD_SCREEN;
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar = M().E;
        String id = null;
        if (dVar != null && (cVarB = dVar.b()) != null && (listE = cVarB.e()) != null) {
            Iterator it = listE.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((TabEntity) next).getData().isSelected());
            TabEntity tabEntity = (TabEntity) next;
            if (tabEntity != null && (data = tabEntity.getData()) != null) {
                id = data.getId();
            }
        }
        return z || Intrinsics.e(id, MarketPlaces.FOOD.getMarketplace().getBusinessLineId()) || this.y1 == BusinessLineType.Food;
    }

    public final dagger.a h() {
        dagger.a aVar = this.E;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final boolean h0() {
        if (((Boolean) this.p1.getF87262a()).booleanValue()) {
            return false;
        }
        in.swiggy.android.searchlanding.y yVar = this.O2;
        if (yVar.R == null || yVar.p4().B == null) {
            return false;
        }
        in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) ((in.swiggy.android.fragmentservices.impl.l) this.f50234a).f12629a;
        if (!(mVar instanceof SearchFragment)) {
            return true;
        }
        SearchFragment searchFragment = (SearchFragment) mVar;
        return searchFragment.getView() == null || !((in.swiggy.android.searchlanding.helper.d) searchFragment.s2.getF87262a()).f63696j;
    }

    public final ObservableField i() {
        return this.w2;
    }

    public final boolean i0() {
        in.swiggy.android.smart_filters.j jVar;
        ObservableBoolean observableBoolean;
        return l().x.b || !((jVar = l().o) == null || (observableBoolean = jVar.f64473j) == null || !observableBoolean.b);
    }

    public final dagger.a j() {
        dagger.a aVar = this.H;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final ObservableBoolean j0() {
        return this.B2;
    }

    public final in.swiggy.android.feature.search.facets.f k() {
        in.swiggy.android.feature.search.facets.f fVar = this.u2;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("facetsViewModel");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public final void k0(String str, String str2, SRPSourceScreen sRPSourceScreen) throws CloneNotSupportedException {
        String id;
        r1 r1Var;
        in.swiggy.android.searchsuggestion.g0 g0Var;
        ?? r10;
        String id2;
        in.swiggy.android.searchcommons.s sVarP;
        List<in.swiggy.android.mvvm.base.a> list;
        Stack stack;
        String link;
        in.swiggy.android.tejas.feature.search.suggestions.model.b bVar;
        CTA ctaP;
        MarketPlace marketplace;
        MarketPlaces marketPlacesS;
        boolean z;
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB;
        List listE;
        Object next;
        Tab data;
        str.getClass();
        str2.getClass();
        sRPSourceScreen.getClass();
        ((in.swiggy.android.dependencyconfig.d) this.B).f41467a.getClass();
        if (f0()) {
            return;
        }
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar = M().E;
        HashMap map = null;
        if (dVar == null || (cVarB = dVar.b()) == null || (listE = cVarB.e()) == null) {
            id = null;
        } else {
            Iterator it = listE.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((TabEntity) next).getData().isSelected());
            TabEntity tabEntity = (TabEntity) next;
            if (tabEntity == null || (data = tabEntity.getData()) == null) {
                id = null;
            } else {
                id = data.getId();
            }
        }
        boolean zE = Intrinsics.e(id, MarketPlaces.INSTAMART.getMarketplace().getBusinessLineId());
        in.swiggy.android.listingkit.interfaces.k kVar = this.p;
        if (zE && com.facebook.appevents.j.O(((IFeatureFlags) m().get()).getValue("navigate_to_im_srp_from_gs"), true)) {
            String strL = L().l();
            in.swiggy.android.listingkit.interfaces.k.v(kVar, "deeplink", "swiggy://stores/instamart/search?query=".concat(strL != null ? strL : ""), null, 4);
            return;
        }
        boolean zE0 = e0();
        r1 r1Var2 = this.q2;
        if (zE0 && str.length() >= ((Number) this.b3.getF87262a()).intValue()) {
            in.swiggy.android.searchsuggestion.g0 g0VarU = in.swiggy.android.widget.list.label.di.a.u(r1Var2);
            if (g0VarU == null || !Intrinsics.e(g0VarU.A1, str)) {
                m0(str, str2);
                g0VarU = in.swiggy.android.widget.list.label.di.a.u(r1Var2);
            }
            if (g0VarU != null && g0VarU.U) {
                this.U1 = new c0(str, str2, sRPSourceScreen);
                L().z();
                return;
            }
        }
        Object obj = m().get();
        obj.getClass();
        String value = ((IFeatureFlags) obj).getValue("use_first_suggestion_on_hit_enter");
        String str3 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        if (value == null) {
            value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        boolean zO = com.facebook.appevents.j.O(value, false);
        in.swiggy.android.searchsuggestion.g0 g0VarU2 = in.swiggy.android.widget.list.label.di.a.u(r1Var2);
        if (g0()) {
            boolean z2 = g0VarU2 != null;
            Object obj2 = m().get();
            obj2.getClass();
            boolean zO2 = com.facebook.appevents.j.O(((IFeatureFlags) obj2).getValue("search_autosuggest_remove_hit_enter"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
            if (z2 && zO2 && !zO && !zE0) {
                return;
            }
        }
        this.e3 = null;
        SRPSourceScreen sRPSourceScreen2 = SRPSourceScreen.ENTER;
        SearchEntryPoint searchEntryPoint = this.f50236d;
        if (sRPSourceScreen == sRPSourceScreen2) {
            Object obj3 = N().get();
            obj3.getClass();
            com.facebook.appevents.internal.e.P((SharedPreferences) obj3, "SEARCH_TYPE", "Default");
            if (searchEntryPoint == SearchEntryPoint.INSTAMART) {
                dagger.a aVar = this.e1;
                if (aVar == null) {
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                Object obj4 = aVar.get();
                obj4.getClass();
                StoreType storeType = StoreType.PRIMARY;
                String strF = ((in.swiggy.android.instamart.repository.k) obj4).f(storeType);
                if (strF == null && (strF = Z(storeType)) == null) {
                    strF = "";
                }
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) j().get();
                Pair pair = new Pair("storeId", strF);
                Pair pair2 = new Pair("bl", "IM");
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                r1Var = r1Var2;
                g0Var = g0VarU2;
                z = false;
                cVarF = aVar2.s("store-menu-search-suggestion-instamart", "click-enter-search", str, -1, "-", p0.i(pair, pair2, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(this.f50241i))));
            } else {
                r1Var = r1Var2;
                g0Var = g0VarU2;
                z = false;
                cVarF = ((in.swiggy.android.analytics.interfaces.a) j().get()).f(-1, this.k2 ? "gifting-explore" : "explore", "click-auto-suggest-result", str, str2);
            }
            ((in.swiggy.android.analytics.interfaces.a) j().get()).d(cVarF);
            r10 = z;
        } else {
            r1Var = r1Var2;
            g0Var = g0VarU2;
            str3 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            map = null;
            r10 = 0;
        }
        if (g0Var != null) {
            g0Var.R3();
        }
        ?? r5 = (g0Var == null || !g0Var.Y1) ? r10 : 1;
        if (zE0 && r5 != 0) {
            b(this, str, null, str2, sRPSourceScreen.name(), null, null, false, null, null, null, null, null, kotlin.collections.z.c(MarketPlaces.FOOD.getMarketplace()), null, null, false, null, false, true, 516082);
            return;
        }
        Object obj5 = g0Var != null ? g0Var.W1 : map;
        if (r1Var.p() instanceof in.swiggy.android.searchsuggestion.g0) {
            Object obj6 = m().get();
            obj6.getClass();
            IFeatureFlags iFeatureFlags = (IFeatureFlags) obj6;
            dagger.a aVar3 = this.Y;
            if (aVar3 == null) {
                Intrinsics.l("xpExperimentContext");
                throw null;
            }
            Object obj7 = aVar3.get();
            obj7.getClass();
            boolean zO3 = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_as_revamp_search"), com.facebook.appevents.j.O(str3, r10));
            boolean zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) ((in.swiggy.android.repositories.interfaces.b) obj7)).b("search_as_revamp", str3).equals("true");
            if (zO3 && zEquals) {
                List listJ = kotlin.collections.a0.j("food", "instamart");
                Tab tab = M().v;
                if (tab == null || (id2 = tab.getId()) == null) {
                    id2 = "";
                }
                String lowerCase = id2.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                boolean zContains = listJ.contains(lowerCase);
                ?? r6 = obj5 != null ? 1 : r10;
                ?? r4 = searchEntryPoint == SearchEntryPoint.FOOD ? 1 : r10;
                if (this.f50242j) {
                    String strName = sRPSourceScreen.name();
                    BusinessLineType businessLineType = this.y1;
                    if (businessLineType == null || (marketPlacesS = com.google.android.play.core.splitinstall.o.S(businessLineType)) == null || (marketplace = marketPlacesS.getMarketplace()) == null) {
                        marketplace = MarketPlaces.FOOD.getMarketplace();
                    }
                    b(this, str, null, str2, strName, null, null, false, null, null, null, null, null, kotlin.collections.z.c(marketplace), null, null, false, null, false, false, 1040370);
                    return;
                }
                if ((zContains || r4 != 0) && r6 != 0 && zO) {
                    if (obj5 instanceof in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i) {
                        B0(((in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i) obj5).s, str2, map, sRPSourceScreen);
                        return;
                    } else {
                        if (obj5 instanceof in.swiggy.android.searchsuggestion.y) {
                            ((in.swiggy.android.searchsuggestion.y) obj5).onClick();
                            return;
                        }
                        return;
                    }
                }
                Tab tab2 = M().v;
                if (kotlin.text.x.q(tab2 != null ? tab2.getId() : null, "dineout", true)) {
                    in.swiggy.android.searchsuggestion.g0 g0VarU3 = in.swiggy.android.widget.list.label.di.a.u(r1Var);
                    in.swiggy.android.listingkit.interfaces.k.v(kVar, "deeplink", (g0VarU3 == null || (bVar = g0VarU3.X1) == null || (ctaP = bVar.p()) == null) ? null : ctaP.getLink(), null, 4);
                    return;
                }
                Tab tab3 = M().v;
                boolean zQ = kotlin.text.x.q(tab3 != null ? tab3.getId() : null, "instamart", true);
                boolean z3 = this.i2;
                if (!zQ && !z3) {
                    in.swiggy.android.widget.list.label.di.a.u(r1Var);
                    b(this, str, null, str2, sRPSourceScreen.name(), null, null, false, null, null, null, null, null, searchEntryPoint == SearchEntryPoint.GIFTING ? kotlin.collections.z.c(MarketPlaces.GIFTING.getMarketplace()) : kotlin.collections.z.c(MarketPlaces.FOOD.getMarketplace()), null, null, false, null, false, false, 1040370);
                    return;
                }
                if (z3 && (sVarP = r1Var.p()) != null && (sVarP instanceof in.swiggy.android.searchsuggestion.g0)) {
                    in.swiggy.android.searchsuggestion.g0 g0Var2 = (in.swiggy.android.searchsuggestion.g0) sVarP;
                    HashMap map2 = g0Var2.C1;
                    if (g0Var2.c2) {
                        Set setKeySet = map2.keySet();
                        setKeySet.getClass();
                        Iterator it2 = setKeySet.iterator();
                        while (it2.hasNext()) {
                            in.swiggy.android.searchcommons.r rVar = (in.swiggy.android.searchcommons.r) map2.get((String) it2.next());
                            if (rVar != null && (list = rVar.f63511a) != null) {
                                for (in.swiggy.android.mvvm.base.a aVar4 : list) {
                                    if (aVar4 instanceof in.swiggy.android.searchsuggestion.o) {
                                        in.swiggy.android.tejas.feature.search.suggestions.model.f fVar = ((in.swiggy.android.searchsuggestion.o) aVar4).f58703a;
                                        if (str.equalsIgnoreCase(fVar.a().S())) {
                                            in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar = g0Var2.f64183m;
                                            String strS = fVar.a().S();
                                            String str4 = strS == null ? str : strS;
                                            CTA ctaP2 = fVar.a().p();
                                            String str5 = (ctaP2 == null || (link = ctaP2.getLink()) == null) ? "" : link;
                                            BusinessLine businessLineO4 = g0Var2.o4(fVar);
                                            String strK = fVar.a().k();
                                            r1 r1Var3 = (r1) gVar.b;
                                            in.swiggy.android.searchcommons.s sVar = (r1Var3 == null || (stack = (Stack) r1Var3.f4070d) == null) ? null : (in.swiggy.android.searchcommons.s) CollectionsKt.W(r10, stack);
                                            in.swiggy.android.searchlanding.y yVar = sVar instanceof in.swiggy.android.searchlanding.y ? (in.swiggy.android.searchlanding.y) sVar : null;
                                            if (yVar != null) {
                                                if (businessLineO4 != null) {
                                                    in.swiggy.android.searchlanding.recents.e.f(yVar.o4(), str4, "", str5, businessLineO4, strK, null, 32);
                                                } else {
                                                    yVar.o4().e(str4, "", str5);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                b(this, str, null, str2, sRPSourceScreen.name(), null, null, false, null, null, null, null, null, kotlin.collections.z.c(MarketPlaces.INSTAMART.getMarketplace()), null, null, false, null, false, false, 1040370);
                return;
            }
        }
        BusinessLineType businessLineType2 = this.y1;
        b(this, str, null, str2, sRPSourceScreen.name(), null, null, false, null, null, null, null, null, businessLineType2 == null ? searchEntryPoint.getMarketPlaces() : kotlin.collections.z.c(com.google.android.play.core.splitinstall.o.S(businessLineType2).getMarketplace()), null, null, false, null, false, false, 1040370);
    }

    public final in.swiggy.android.feature.search.facets.f l() {
        in.swiggy.android.feature.search.facets.h hVar = this.v2;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.l("facetsViewModelSecondary");
        throw null;
    }

    public final void l0(in.swiggy.android.searchcommons.o oVar) throws CloneNotSupportedException {
        Object next;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar2;
        in.swiggy.android.searchcommons.o oVar2;
        oVar.getClass();
        List list = oVar.f63500a;
        if (this.f50236d == SearchEntryPoint.INSTAMART) {
            ArrayList<in.swiggy.android.mvvm.base.a> arrayList = new ArrayList();
            for (Object obj : list) {
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
                if (!(aVar instanceof in.swiggy.android.pagination.viewmodels.f) && !(aVar instanceof in.swiggy.android.searchcommons.q) && !(aVar instanceof in.swiggy.android.widget.item.label.kit.a) && !(aVar instanceof in.swiggy.android.discovery.viewmodels.e) && !(aVar instanceof in.swiggy.android.pagination.viewmodels.a) && !(aVar instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (((in.swiggy.android.mvvm.base.a) obj2) instanceof in.swiggy.android.instamart_widgets.inlinebanner.d) {
                    arrayList2.add(obj2);
                }
            }
            for (in.swiggy.android.mvvm.base.a aVar2 : arrayList) {
                if (aVar2 instanceof in.swiggy.android.searchresultskit.interfaces.b) {
                    aVar2.getClass();
                    ((in.swiggy.android.searchresultskit.interfaces.b) aVar2).n0(Integer.valueOf(arrayList.indexOf(aVar2) + 1));
                    in.swiggy.android.searchresultskit.interfaces.b bVar = (in.swiggy.android.searchresultskit.interfaces.b) aVar2;
                    bVar.M(Integer.valueOf(arrayList2.indexOf(aVar2) + 1));
                    bVar.U();
                }
            }
        }
        f fVarO = o();
        fVarO.getClass();
        list.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (obj3 instanceof in.swiggy.android.widget.primaryfilters.b) {
                arrayList3.add(obj3);
            }
        }
        Object objFirstOrNull = CollectionsKt.firstOrNull(arrayList3);
        if (!((Boolean) fVarO.f50249d.invoke()).booleanValue()) {
            objFirstOrNull = null;
        }
        in.swiggy.android.widget.primaryfilters.b bVar2 = (in.swiggy.android.widget.primaryfilters.b) objFirstOrNull;
        if (bVar2 == null) {
            fVarO.b();
            bVar2 = null;
        } else {
            fVarO.f50254i.f(bVar2);
            bVar2.f76411e = fVarO.y;
            bVar2.F0(bVar2.F);
            bVar2.F0(bVar2.G);
            ((SearchItemsActionManager$guidedSearchUiCoordinator$2$5) fVarO.f50251f).invoke();
            fVarO.f50255j.f(true);
            fVarO.f50256k.f(false);
            HashMap map = fVarO.s.f25130a;
            List list2 = bVar2.F;
            ArrayList<in.swiggy.android.widget.primaryfilters.internal.e> arrayList4 = new ArrayList();
            for (Object obj4 : list2) {
                if (obj4 instanceof in.swiggy.android.widget.primaryfilters.internal.e) {
                    arrayList4.add(obj4);
                }
            }
            for (in.swiggy.android.widget.primaryfilters.internal.e eVar3 : arrayList4) {
                in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar4 = eVar3.f76427a;
                String strG = eVar4.g();
                Boolean bool = (Boolean) map.get(strG);
                if (bool == null) {
                    map.put(strG, Boolean.valueOf(eVar4.p()));
                } else if (!bool.equals(Boolean.valueOf(eVar4.p()))) {
                    eVar4.q(bool.booleanValue());
                    if (bool.booleanValue()) {
                        eVar3.a();
                    } else {
                        eVar3.r(eVar3.e());
                    }
                }
            }
            List list3 = bVar2.F;
            ArrayList arrayList5 = new ArrayList();
            for (Object obj5 : list3) {
                if (obj5 instanceof in.swiggy.android.widget.primaryfilters.internal.e) {
                    arrayList5.add(obj5);
                }
            }
            Iterator it = arrayList5.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((in.swiggy.android.widget.primaryfilters.internal.e) next).f76427a.p());
            in.swiggy.android.widget.primaryfilters.internal.e eVar5 = (in.swiggy.android.widget.primaryfilters.internal.e) next;
            u1 u1Var = (u1) fVarO.x.getF87262a();
            Map mapB = (eVar5 == null || (eVar2 = eVar5.f76427a) == null) ? null : kotlin.collections.o0.b(new Pair(eVar2.g(), kotlin.collections.z.c(new in.swiggy.android.tejas.feature.restaurant.model.g(eVar2.j()))));
            if (mapB == null) {
                mapB = p0.c();
            }
            List listK = kotlin.collections.a0.k((eVar5 == null || (eVar = eVar5.f76427a) == null) ? null : eVar.n());
            ArrayList arrayList6 = u1Var.f42981d;
            listK.getClass();
            HashMap map2 = u1Var.f42980c;
            map2.clear();
            LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.o0.a(mapB.size()));
            for (Map.Entry entry : mapB.entrySet()) {
                linkedHashMap.put(entry.getKey(), CollectionsKt.E0((List) entry.getValue()));
            }
            map2.putAll(linkedHashMap);
            arrayList6.clear();
            arrayList6.addAll(listK);
        }
        if (bVar2 == null) {
            this.I2.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        if (bVar2 != null) {
            ArrayList arrayList7 = new ArrayList();
            for (Object obj6 : list) {
                if (((in.swiggy.android.mvvm.base.a) obj6) != bVar2) {
                    arrayList7.add(obj6);
                }
            }
            oVar2 = new in.swiggy.android.searchcommons.o(arrayList7, oVar.b, oVar.f63501c, oVar.f63502d, oVar.f63503e, oVar.f63504f, oVar.f63505g);
        } else {
            oVar2 = oVar;
        }
        if (bVar2 != null && oVar.f63504f) {
            List list4 = oVar2.f63500a;
            in.swiggy.android.feature.search.facets.f fVar = (in.swiggy.android.feature.search.facets.f) this.w2.b;
            this.F2 = fVar != null ? list4.indexOf(fVar) : -1;
            in.swiggy.android.feature.search.facets.f fVar2 = (in.swiggy.android.feature.search.facets.f) this.x2.b;
            this.G2 = fVar2 != null ? list4.indexOf(fVar2) : -1;
        }
        ((SearchFragmentViewModel$init$4) this.b).invoke(oVar2);
        c0 c0Var = this.U1;
        r1 r1Var = this.q2;
        if (c0Var != null) {
            String str = c0Var.f50183a;
            in.swiggy.android.searchsuggestion.g0 g0VarU = in.swiggy.android.widget.list.label.di.a.u(r1Var);
            if (g0VarU == null || !g0VarU.U) {
                this.U1 = null;
                L().A();
                String str2 = (String) L().V.b;
                if (str2 == null) {
                    str2 = "";
                }
                String strI = L().i(StringsKt.u0(str2).toString());
                if (Intrinsics.e(str, str2) || Intrinsics.e(str, strI)) {
                    k0(str, c0Var.b, c0Var.f50184c);
                }
            }
        }
        v0();
        q0();
        r0(0);
        if ((r1Var.p() instanceof in.swiggy.android.searchlanding.y) && h0()) {
            in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) ((in.swiggy.android.fragmentservices.impl.l) this.f50234a).f12629a;
            if (mVar instanceof SearchFragment) {
                SearchFragment searchFragment = (SearchFragment) mVar;
                if (searchFragment.getView() != null) {
                    DLSLottieAnimationView dLSLottieAnimationView = ((c2) searchFragment.t1()).A1;
                    dLSLottieAnimationView.getClass();
                    dLSLottieAnimationView.setVisibility(4);
                }
            }
        }
    }

    public final dagger.a m() {
        dagger.a aVar = this.c1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final void m0(String str, String str2) throws CloneNotSupportedException {
        String str3;
        in.swiggy.android.tejas.feature.listing.searchbarhint.model.b bVar;
        e0 e0Var;
        String str4;
        Object next;
        str.getClass();
        str2.getClass();
        c0 c0Var = this.U1;
        if (c0Var == null) {
            str3 = str;
        } else {
            str3 = str;
            if (!Intrinsics.e(c0Var.f50183a, str3)) {
                this.U1 = null;
                L().A();
            }
        }
        this.e3 = null;
        int length = str3.length();
        int iIntValue = ((Number) this.b3.getF87262a()).intValue();
        r1 r1Var = this.q2;
        if (length >= iIntValue) {
            o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(r1Var);
            if (o0VarY != null) {
                in.swiggy.android.searchcommons.r rVarY4 = o0VarY.Y4(o0VarY.C4());
                if (rVarY4 != null) {
                    rVarY4.f63521l = o0VarY.f3;
                }
                in.swiggy.android.searchcommons.r rVarY5 = o0VarY.Y4(o0VarY.C4());
                if (rVarY5 != null) {
                    rVarY5.n = rVarY5.n;
                    Integer num = rVarY5.o;
                    if (num != null) {
                        rVarY5.o = Integer.valueOf(num.intValue());
                    }
                    rVarY5.f63522m = o0VarY.g3;
                }
            }
            x0(false, false);
            k().q1();
            l().q1();
            ((in.swiggy.android.smart_filters.j) X().get()).i();
            dagger.a aVar = this.Y1;
            if (aVar == null) {
                Intrinsics.l("searchFilterStateManager");
                throw null;
            }
            ((in.swiggy.android.smart_filters.f) aVar.get()).f64444e = true;
            d0();
            this.A2.f(false);
            this.A.d();
            in.swiggy.android.searchsuggestion.g0 g0VarU = in.swiggy.android.widget.list.label.di.a.u(r1Var);
            String str5 = this.f50237e;
            in.swiggy.android.logging.error.a aVar2 = new in.swiggy.android.logging.error.a("explore", str5);
            Object obj = m().get();
            obj.getClass();
            in.swiggy.android.searchpagecommons.searchbar.f fVarP = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.p((IFeatureFlags) obj);
            BusinessLineType businessLineType = this.y1;
            fVarP.getClass();
            int i2 = businessLineType == null ? -1 : in.swiggy.android.feature.search.equitablesearch.utils.a.f50246a[businessLineType.ordinal()];
            int i3 = 3;
            if (i2 == 1) {
                str4 = fVarP.f63875c.b;
            } else if (i2 != 2) {
                str4 = i2 != 3 ? "" : fVarP.f63877e.b;
            } else {
                str4 = fVarP.f63876d.b;
            }
            String str6 = str4;
            if (g0VarU == null) {
                M().a();
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar = new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(r1Var, 7);
                dagger.b bVar2 = this.O;
                if (bVar2 == null) {
                    Intrinsics.l("searchSuggestionChildVMHelperMembersInjector");
                    throw null;
                }
                bVar2.injectMembers(gVar);
                bVar = null;
                in.swiggy.android.searchsuggestion.g0 g0Var = new in.swiggy.android.searchsuggestion.g0(new SearchItemsActionManager$onSearchQueryChanged$searchSuggestionsViewModel$1(1, this, e0.class, "onRecyclerDataSetChanged", "onRecyclerDataSetChanged(Lin/swiggy/android/searchcommons/SearchRecyclerData;)V", 0), this.q2, new SearchItemsActionManager$onSearchQueryChanged$searchSuggestionsViewModel$2(4, this, e0.class, "suggestionItemClickAction", "suggestionItemClickAction(Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/SearchSuggestion;Ljava/lang/String;ZLjava/lang/String;)V", 0), new SearchItemsActionManager$onSearchQueryChanged$searchSuggestionsViewModel$3(4, this, e0.class, "suggestionItemClickActionNew", "suggestionItemClickActionNew(Lin/swiggy/android/tejas/feature/search/suggestions/model/GlobalSearchSuggestion;Ljava/lang/String;Ljava/util/HashMap;Lin/swiggy/android/searchutils/SRPSourceScreen;)V", 0), gVar, this.f50236d, M(), this.Q2, this.P2, this.n, new SearchItemsActionManager$onSearchQueryChanged$searchSuggestionsViewModel$6(2, this, e0.class, "handleRelevance", "handleRelevance(Lin/swiggy/android/mvvm/base/ViewModel;Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;)V", 0), new SearchItemsActionManager$onSearchQueryChanged$searchSuggestionsViewModel$7(2, this, e0.class, "initRelevance", "initRelevance(Lin/swiggy/android/viewmodelfactoryutils/ViewModelFactory;Ldagger/MembersInjector;)V", 0), new SearchItemsActionManager$onSearchQueryChanged$searchSuggestionsViewModel$4(1, this, e0.class, "setImNativeCroutonVisibility", "setImNativeCroutonVisibility(I)V", 0), new SearchItemsActionManager$onSearchQueryChanged$searchSuggestionsViewModel$5(1, this, e0.class, "setGiftingNativeCroutonVisibility", "setGiftingNativeCroutonVisibility(I)V", 0), null, this.f50241i, this.t, this.z, null, new a0(this, i3), new SearchItemsActionManager$onSearchQueryChanged$searchSuggestionsViewModel$8(2, this, e0.class, "sendScenesSearchMoEngageEventIfNeeded", "sendScenesSearchMoEngageEventIfNeeded(Ljava/lang/String;Ljava/lang/String;)V", 0), 557056);
                if (this.o == SearchStackBehaviour.Requery) {
                    Stack stack = (Stack) r1Var.f4070d;
                    Iterator it = stack.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!(((in.swiggy.android.searchcommons.s) next) instanceof o0));
                    in.swiggy.android.searchcommons.s sVar = (in.swiggy.android.searchcommons.s) next;
                    if (sVar != null) {
                        sVar.R3();
                    }
                    stack.remove(sVar);
                    Object objClone = stack.clone();
                    objClone.getClass();
                    for (Object obj2 : (Stack) objClone) {
                        if ((obj2 instanceof in.swiggy.android.searchsuggestion.g0) && obj2 != g0Var) {
                            ((in.swiggy.android.searchsuggestion.g0) obj2).R3();
                            stack.remove(obj2);
                        }
                    }
                }
                g0Var.z = str5;
                String str7 = this.C;
                str7.getClass();
                g0Var.O = str7;
                dagger.android.b bVar3 = this.L;
                if (bVar3 == null) {
                    Intrinsics.l("injector");
                    throw null;
                }
                bVar3.inject(g0Var);
                g0Var.init();
                in.swiggy.android.searchsuggestion.g0.n4(g0Var, str3, str2, aVar2, str6, 16);
                e0Var = this;
            } else {
                bVar = null;
                e0Var = this;
                e0Var.c0(true, false);
                in.swiggy.android.searchsuggestion.g0.n4(g0VarU, str, str2, aVar2, str6, 16);
            }
        } else {
            bVar = null;
            e0Var = this;
            if (str.length() == 0 && (r1Var.p() instanceof in.swiggy.android.searchsuggestion.g0)) {
                e0Var.n0();
            }
        }
        if (com.google.android.play.core.appupdate.b.v0(str)) {
            e0Var.A0();
        }
        if (str.length() == 0 && (r1Var.p() instanceof in.swiggy.android.searchlanding.y)) {
            e0Var.z0(bVar);
        }
    }

    public final ObservableFloat n() {
        return this.I2;
    }

    public final void n0() {
        in.swiggy.android.searchcommons.s sVarP = this.q2.p();
        if (sVarP instanceof in.swiggy.android.searchsuggestion.g0) {
            ((in.swiggy.android.searchsuggestion.g0) sVarP).R3();
            c(false);
            L().b();
            F0();
            return;
        }
        if ((sVarP instanceof o0) && this.i2) {
            c(false);
            L().b();
        }
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        List<in.swiggy.android.mvvm.base.a> list;
        iVar.getClass();
        if (this.f50240h) {
            r1 r1Var = this.q2;
            o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(r1Var);
            if (o0VarY != null) {
                o0VarY.n1(iVar);
            }
            in.swiggy.android.searchsuggestion.g0 g0VarU = in.swiggy.android.widget.list.label.di.a.u(r1Var);
            if (g0VarU != null) {
                HashMap map = g0VarU.C1;
                if (g0VarU.c2) {
                    Set setKeySet = map.keySet();
                    setKeySet.getClass();
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        in.swiggy.android.searchcommons.r rVar = (in.swiggy.android.searchcommons.r) map.get((String) it.next());
                        if (rVar != null && (list = rVar.f63511a) != null) {
                            for (in.swiggy.android.mvvm.base.a aVar : list) {
                                if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                                    ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
                                }
                            }
                        }
                    }
                }
            }
            in.swiggy.android.searchlanding.y yVarX = in.swiggy.android.widget.list.label.di.a.x(r1Var);
            if (yVarX != null) {
                yVarX.n1(iVar);
            }
            this.S2.n1(iVar);
        }
    }

    public final f o() {
        return (f) this.y2.getF87262a();
    }

    public final void o0() {
        MarketPlace marketplace;
        MarketPlaces marketPlacesS;
        BusinessLineType businessLineType = this.y1;
        if (businessLineType == null || (marketPlacesS = com.google.android.play.core.splitinstall.o.S(businessLineType)) == null || (marketplace = marketPlacesS.getMarketplace()) == null) {
            marketplace = MarketPlaces.FOOD.getMarketplace();
        }
        List listC = kotlin.collections.z.c(marketplace);
        o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(this.q2);
        if (o0VarY != null) {
            o0VarY.p5(listC, false, true);
        }
    }

    public final ObservableField p() {
        return o().f50254i;
    }

    public final void p0() {
        o().b();
        this.C2.f(false);
        this.D2.f(false);
        this.z2.f(false);
        this.A2.f(false);
        this.F2 = -1;
        this.G2 = -1;
    }

    public final Drawable q() {
        return (Drawable) this.E2.getF87262a();
    }

    public final void q0() {
        boolean z = this.q2.p() instanceof in.swiggy.android.searchsuggestion.g0;
        ObservableInt observableInt = this.j3;
        if (z) {
            Object obj = m().get();
            obj.getClass();
            IFeatureFlags iFeatureFlags = (IFeatureFlags) obj;
            dagger.a aVar = this.Y;
            if (aVar == null) {
                Intrinsics.l("xpExperimentContext");
                throw null;
            }
            Object obj2 = aVar.get();
            obj2.getClass();
            boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_as_revamp_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
            boolean zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) ((in.swiggy.android.repositories.interfaces.b) obj2)).b("search_as_revamp", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true");
            if (zO && zEquals && M().H.b) {
                observableInt.f(H().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                return;
            }
        }
        observableInt.f(H().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
    }

    @Override // in.swiggy.android.facets.a
    public final void r(List list, View view, final HashMap map, final boolean z) {
        list.getClass();
        view.getClass();
        map.getClass();
        final SearchItemsActionManager$onSortFilterClicked$1 searchItemsActionManager$onSortFilterClicked$1 = new SearchItemsActionManager$onSortFilterClicked$1(3, this, e0.class, "onSortItemClicked", "onSortItemClicked(Lin/swiggy/android/tejas/feature/listing/facets/model/SortItem;Ljava/util/HashMap;Z)V", 0);
        final in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) this.f50234a;
        in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) lVar.f12629a;
        if (lVar.f51575f != null) {
            in.swiggy.android.searchpagecommons.filterpopup.e eVar = new in.swiggy.android.searchpagecommons.filterpopup.e(list, null, map, null, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.fragmentservices.impl.i
                @Override // kotlin.jvm.functions.d
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    n nVar = (n) obj;
                    boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                    ((Boolean) obj4).getClass();
                    if (!zBooleanValue && nVar != null) {
                        searchItemsActionManager$onSortFilterClicked$1.invoke(nVar, map, Boolean.valueOf(z));
                    }
                    lVar.getClass();
                    return Unit.f87273a;
                }
            }, 10);
            dagger.b bVar = lVar.f51581l;
            if (bVar == null) {
                Intrinsics.l("searchFilterPopupMembersInjector");
                throw null;
            }
            bVar.injectMembers(eVar);
            androidx.databinding.z zVarD = androidx.databinding.h.d(LayoutInflater.from(mVar.getF30397e()), in.swiggy.android.searchpagecommons.e.search_filter_popup, null, false, null);
            zVarD.getClass();
            in.swiggy.android.searchpagecommons.databinding.e eVar2 = (in.swiggy.android.searchpagecommons.databinding.e) zVarD;
            eVar2.Z(eVar);
            ConstraintLayout constraintLayout = eVar2.x;
            constraintLayout.getClass();
            constraintLayout.setMaxWidth(mVar.getF30397e().getResources().getDimensionPixelSize(in.swiggy.android.payment.e.dimen_220dp));
            eVar.init();
            ToolTip$AnimationType toolTip$AnimationType = ToolTip$AnimationType.FROM_MASTER_VIEW;
            mVar.getF30397e().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_9dp);
            ToolTip$AnimationType toolTip$AnimationType2 = ToolTip$AnimationType.FROM_MASTER_VIEW;
            Context context = mVar.getF30397e();
            if (context != null) {
                context.getColor(in.swiggy.android.commonsui.ui.f.transparent);
            }
        }
    }

    public final void r0(int i2) {
        in.swiggy.android.searchcommons.s sVarP = this.q2.p();
        boolean z = sVarP instanceof in.swiggy.android.searchsuggestion.g0;
        ObservableBoolean observableBoolean = this.i3;
        if (!z) {
            if (sVarP instanceof in.swiggy.android.searchlanding.y) {
                observableBoolean.f(i2 > 0);
                return;
            } else {
                if (sVarP instanceof o0) {
                    observableBoolean.f(false);
                    return;
                }
                return;
            }
        }
        Object obj = m().get();
        obj.getClass();
        IFeatureFlags iFeatureFlags = (IFeatureFlags) obj;
        dagger.a aVar = this.Y;
        if (aVar == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        Object obj2 = aVar.get();
        obj2.getClass();
        boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_as_revamp_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        boolean zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) ((in.swiggy.android.repositories.interfaces.b) obj2)).b("search_as_revamp", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true");
        if (zO && zEquals && M().H.b) {
            observableBoolean.f(true);
        } else {
            observableBoolean.f(i2 > 0);
        }
    }

    public final ObservableFloat s() {
        return this.q3;
    }

    public final void s0(boolean z) {
        in.swiggy.android.feature.search.facets.f fVar;
        in.swiggy.android.feature.search.facets.f fVar2;
        ObservableField observableField = this.w2;
        if (observableField != null && (fVar2 = (in.swiggy.android.feature.search.facets.f) observableField.b) != null) {
            fVar2.A1(z);
        }
        if (observableField == null || (fVar = (in.swiggy.android.feature.search.facets.f) observableField.b) == null) {
            return;
        }
        fVar.J1();
    }

    public final dagger.a t() {
        dagger.a aVar = this.K;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("injectService");
        throw null;
    }

    public final void t0(int i2) {
        z2 z2Var;
        ViewStub viewStub;
        in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) this.f50234a;
        if (lVar.K() != SearchEntryPoint.GIFTING || (z2Var = lVar.f51575f) == null || (viewStub = (ViewStub) z2Var.f40684l) == null) {
            return;
        }
        viewStub.setVisibility(i2);
    }

    public final in.swiggy.android.searchresults.c u() {
        return (in.swiggy.android.searchresults.c) this.s2.getF87262a();
    }

    public final void u0(in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar) {
        String screenName;
        String context;
        String string;
        in.swiggy.android.feature.search.nextquery.a aVar = this.U2;
        if (bVar == null) {
            if (aVar != null) {
                aVar.n.clear();
                return;
            }
            return;
        }
        if (aVar != null) {
            aVar.f50469m = bVar;
            aVar.o.f(bVar.a().k());
            aVar.p.f(bVar.a().j());
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (Object obj : bVar.a().e()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                PreSearchQueryItem preSearchQueryItem = (PreSearchQueryItem) obj;
                AnalyticsData analytics = preSearchQueryItem.getAnalytics();
                if (analytics == null || (screenName = analytics.getScreenName()) == null) {
                    screenName = "explore";
                }
                String str = screenName;
                AnalyticsData analytics2 = preSearchQueryItem.getAnalytics();
                String value = analytics2 != null ? analytics2.getValue() : null;
                AnalyticsData analytics3 = preSearchQueryItem.getAnalytics();
                String context2 = analytics3 != null ? analytics3.getContext() : null;
                AnalyticsData analytics4 = preSearchQueryItem.getAnalytics();
                String clickObjectName = analytics4 != null ? analytics4.getClickObjectName() : null;
                AnalyticsData analytics5 = preSearchQueryItem.getAnalytics();
                String impressionObjectName = analytics5 != null ? analytics5.getImpressionObjectName() : null;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = bVar.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = bVar.getWidgetId();
                aVar2.getClass();
                AnalyticsData analyticsData = new AnalyticsData(str, value, context2, impressionObjectName, clickObjectName, Integer.valueOf(i3), null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId), 64, null);
                AnalyticsData analytics6 = preSearchQueryItem.getAnalytics();
                if (analytics6 == null || (context = analytics6.getContext()) == null) {
                    context = "";
                }
                try {
                    JSONObject jSONObject = new JSONObject(context);
                    string = jSONObject.has("trackingId") ? jSONObject.getString("trackingId") : null;
                } catch (JSONException e2) {
                    in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
                }
                if (string == null) {
                    string = androidx.compose.ui.unit.a.g();
                }
                in.swiggy.android.feature.search.presearchquery.h hVar = new in.swiggy.android.feature.search.presearchquery.h(preSearchQueryItem, aVar.f50461e, PreSearchQueryWidgetType.WIDGET_TYPE_PREDICTED_SEARCHES, i3, string, analyticsData, aVar.f50462f, true, aVar.f50463g, aVar.f50464h);
                in.swiggy.android.mvvm.e eVar = aVar.f50466j;
                if (eVar == null) {
                    Intrinsics.l("injectService");
                    throw null;
                }
                eVar.a(hVar);
                hVar.init();
                arrayList.add(hVar);
                i2 = i3;
            }
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(aVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new NextQueryPredictionViewModelV2$setData$lambda$0$$inlined$ioScope$1(null, aVar, arrayList), 2);
        }
    }

    public final in.swiggy.android.feature.search.instamart.f v() {
        return (in.swiggy.android.feature.search.instamart.f) this.W2.getF87262a();
    }

    public final void v0() {
        int iN;
        r1 r1Var = this.q2;
        in.swiggy.android.searchcommons.s sVarP = r1Var.p();
        boolean z = sVarP instanceof in.swiggy.android.searchsuggestion.g0;
        Integer num = null;
        ObservableInt observableInt = this.k3;
        if (!z) {
            if (!(sVarP instanceof o0)) {
                if (!(sVarP instanceof in.swiggy.android.searchlanding.y)) {
                    observableInt.f(H().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    return;
                } else if (h0()) {
                    observableInt.f(H().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    return;
                } else {
                    observableInt.f(H().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    return;
                }
            }
            if (k().x.b && i0()) {
                iN = H().n(in.swiggy.android.commonsui.ui.g.dimen_92dp);
            } else {
                iN = (k().x.b || i0()) ? H().n(in.swiggy.android.commonsui.ui.g.dimen_52dp) : H().n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
            }
            int i2 = o().p;
            Integer numValueOf = Integer.valueOf(i2);
            if (o().f50255j.b && i2 > 0) {
                num = numValueOf;
            }
            if (num != null) {
                iN = num.intValue();
            }
            observableInt.f(iN);
            return;
        }
        in.swiggy.android.searchcommons.s sVarP2 = r1Var.p();
        sVarP2.getClass();
        if (((in.swiggy.android.searchsuggestion.g0) sVarP2).f2 && !this.f50243k) {
            Object obj = m().get();
            obj.getClass();
            IFeatureFlags iFeatureFlags = (IFeatureFlags) obj;
            dagger.a aVar = this.Y;
            if (aVar == null) {
                Intrinsics.l("xpExperimentContext");
                throw null;
            }
            Object obj2 = aVar.get();
            obj2.getClass();
            boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_as_revamp_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
            boolean zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) ((in.swiggy.android.repositories.interfaces.b) obj2)).b("search_as_revamp", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true");
            if (zO && zEquals) {
                in.swiggy.android.searchsuggestion.g0 g0VarU = in.swiggy.android.widget.list.label.di.a.u(r1Var);
                if (g0VarU == null || !g0VarU.Y1) {
                    observableInt.f(H().n(in.swiggy.android.commonsui.ui.g.dimen_12dp));
                    return;
                } else {
                    observableInt.f(H().n(in.swiggy.android.commonsui.ui.g.dimen_7dp));
                    return;
                }
            }
        }
        observableInt.f(H().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
    }

    public final in.swiggy.android.feature.search.instamart.h w() {
        return this.S2;
    }

    public final void w0(in.swiggy.android.searchcommons.s sVar) {
        boolean z = sVar instanceof in.swiggy.android.searchlanding.y;
        in.swiggy.android.searchresults.categories.b bVar = this.t2;
        if (z || (sVar instanceof in.swiggy.android.searchsuggestion.g0)) {
            bVar.j(null);
        } else if (in.swiggy.android.widget.list.label.di.a.y(this.q2) != null) {
            bVar.j(bVar.n);
        } else {
            bVar.j(null);
        }
    }

    public final k0 x() {
        return this.R2;
    }

    public final void x0(boolean z, boolean z2) {
        String strG;
        int i2 = 0;
        boolean z3 = v().d() ? false : z;
        if (this.i2) {
            return;
        }
        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar = this.t2.f63981m;
        k0 k0Var = this.R2;
        in.swiggy.android.feature.search.instamart.h hVar = this.S2;
        if (aVar != null && (strG = aVar.g()) != null && strG.equalsIgnoreCase(OrderInfo.JOB_TYPE_INSTAMART)) {
            this.u3 = in.swiggy.android.searchkit.c.f63580a;
            hVar.f50418k = z3;
            hVar.d(z2);
            k0Var.b0(false, z2);
            d().f(z3 ? H().n(in.swiggy.android.commonsui.ui.g.dimen_84dp) : H().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            return;
        }
        if (f0()) {
            this.u3 = in.swiggy.android.searchkit.a.f63578a;
            hVar.f50418k = false;
            hVar.d(z2);
            k0Var.b0(false, z2);
            d().f(H().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            return;
        }
        this.u3 = in.swiggy.android.searchkit.b.f63579a;
        k0Var.b0(z, z2);
        hVar.f50418k = false;
        hVar.d(z2);
        d().f(z ? H().n(in.swiggy.android.commonsui.ui.g.dimen_84dp) : H().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
        Object obj = m().get();
        obj.getClass();
        IFeatureFlags iFeatureFlags = (IFeatureFlags) obj;
        boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_search_collapsing_toolbar"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        boolean zE = Intrinsics.e(iFeatureFlags.getValue("search_hiding_scroll"), "all_hide");
        if (zO && zE && z) {
            i2 = 21;
        }
        ObservableInt observableInt = this.t3;
        if (observableInt.b != i2) {
            observableInt.f(i2);
        }
    }

    public final String y() {
        r1 r1Var = this.q2;
        return ((r1Var.p() instanceof in.swiggy.android.searchlanding.y) || (r1Var.p() instanceof in.swiggy.android.searchsuggestion.g0)) ? "presearch" : "explore";
    }

    public final void y0(String str) {
        if (this.i2) {
            AtomicReference atomicReference = in.swiggy.android.searchutils.perf.b.f64239a;
            str.getClass();
            if (StringsKt.T(str) || str.equalsIgnoreCase("NONE")) {
                return;
            }
            in.swiggy.android.searchutils.perf.b.f64239a.set(new in.swiggy.android.searchutils.perf.a(str));
            dagger.a aVar = this.C0;
            if (aVar != null) {
                ((in.swiggy.android.analytics.newrelic.b) aVar.get()).k("im_auto_suggest_or_enter_to_srp_rendered", p0.i(new Pair("submitAction", str)));
            } else {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
        }
    }

    public final ObservableField z() {
        return this.Q2;
    }

    public final void z0(in.swiggy.android.tejas.feature.listing.searchbarhint.model.b bVar) {
        in.swiggy.android.tejas.feature.listing.searchbarhint.model.b bVar2;
        boolean z;
        in.swiggy.android.tejas.feature.listing.searchbar.model.b bVar3;
        List tokens;
        ArrayList arrayList;
        in.swiggy.android.tejas.feature.listing.searchbar.model.b bVar4;
        List list;
        in.swiggy.android.searchpagecommons.gifting.h hVar;
        if (bVar != null) {
            this.l3 = bVar;
        }
        SearchEntryPoint searchEntryPoint = this.f50236d;
        if (searchEntryPoint.getIsPreSearchRemoval()) {
            int i2 = d0.f50228a[searchEntryPoint.ordinal()];
            if (i2 != 4) {
                if (i2 != 5) {
                    list = EmptyList.f87280a;
                } else {
                    String value = ((IFeatureFlags) m().get()).getValue("android_gifting_pre_search_config");
                    if (value == null) {
                        value = "{\"expandedSearchBarSuggestions\":{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Birthday gifts'\",\"'House warming gifts'\",\"'Wedding gifts'\",\"'Anniversary gifts'\",\"'Bouquet'\",\"'Farewell gifts'\"]},\"height\":56,\"searchLink\":\"swiggy://explore?screenSource=gifting\"},\"searchBarPlaceholder\":\"Find the Perfect Gift, Every Time!\"}";
                    }
                    in.swiggy.android.searchpagecommons.gifting.i iVarR = androidx.transition.o.r(value);
                    if (iVarR == null || (hVar = iVarR.f63848a) == null) {
                        list = EmptyList.f87280a;
                    } else {
                        List list2 = hVar.f63846a.b;
                        arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new in.swiggy.android.tejas.feature.listing.searchbarhint.model.a(kotlin.text.x.t((String) it.next(), "'", "", false)));
                        }
                    }
                }
                this.l3 = new in.swiggy.android.tejas.feature.listing.searchbarhint.model.b(null, list);
            } else {
                in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) this.B;
                AppType appTypeA = dVar.a();
                appTypeA.getClass();
                int[] iArr = in.swiggy.android.utils.p.f68083a;
                String str = iArr[appTypeA.ordinal()] == 1 ? "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Burger'\",\"'Pizza'\",\"'Fries'\"]},\"height\":52,\"searchLink\":\"toing://explore?keyboard=true\"}" : "{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Pizza'\",\"'Biryani'\",\"'Cake'\"],\"staticPlaceholder\":\"Search for 'Pizza'\"}";
                IFeatureFlags iFeatureFlags = (IFeatureFlags) m().get();
                AppType appTypeA2 = dVar.a();
                appTypeA2.getClass();
                String value2 = iFeatureFlags.getValue(iArr[appTypeA2.ordinal()] == 1 ? "search_bar_config_toing_v2" : "search_bar_placeholder_food_v2");
                if (value2 != null) {
                    str = value2;
                }
                if (((Boolean) this.p1.getF87262a()).booleanValue()) {
                    try {
                        bVar3 = ((in.swiggy.android.tejas.feature.listing.searchbar.model.a) in.swiggy.android.tejas.commons.utils.a.a().a(str, in.swiggy.android.tejas.feature.listing.searchbar.model.a.class)).getPlaceholderData();
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("SearchItemsActionManager", e2);
                        bVar3 = new in.swiggy.android.tejas.feature.listing.searchbar.model.b(0);
                    }
                    tokens = bVar3.getTokens();
                } else if (e0()) {
                    try {
                        bVar4 = (in.swiggy.android.tejas.feature.listing.searchbar.model.b) in.swiggy.android.tejas.commons.utils.a.a().a(((IFeatureFlags) m().get()).getValue("android_food_ai_search_pre_search_placeholder"), in.swiggy.android.tejas.feature.listing.searchbar.model.b.class);
                        if (bVar4 == null || bVar4.getTokens().isEmpty()) {
                            bVar4 = null;
                        }
                    } catch (Exception e3) {
                        in.swiggy.android.commons.utils.w.l("SearchItemsActionManager", e3);
                    }
                    if (bVar4 == null || (tokens = bVar4.getTokens()) == null) {
                        tokens = K(str).getTokens();
                    }
                } else {
                    tokens = K(str).getTokens();
                }
                List list3 = tokens;
                arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new in.swiggy.android.tejas.feature.listing.searchbarhint.model.a(kotlin.text.x.t((String) it2.next(), "'", "", false)));
                }
            }
            list = arrayList;
            this.l3 = new in.swiggy.android.tejas.feature.listing.searchbarhint.model.b(null, list);
        }
        if (this.f50242j) {
            return;
        }
        CharSequence charSequence = (CharSequence) L().V.b;
        if ((charSequence == null || charSequence.length() == 0) && (bVar2 = this.l3) != null) {
            dagger.a aVar = this.g1;
            if (aVar == null) {
                Intrinsics.l("differentialAppExperienceProvider");
                throw null;
            }
            ((in.swiggy.android.differentialapps.c) ((in.swiggy.android.differentialapps.b) aVar.get())).getClass();
            List listA = bVar2.a();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(listA, 10));
            Iterator it3 = listA.iterator();
            while (true) {
                boolean zHasNext = it3.hasNext();
                z = this.i2;
                if (!zHasNext) {
                    break;
                }
                in.swiggy.android.tejas.feature.listing.searchbarhint.model.a aVar2 = (in.swiggy.android.tejas.feature.listing.searchbarhint.model.a) it3.next();
                arrayList2.add(z ? defpackage.w.D("'", aVar2.a(), "'") : H().d(in.swiggy.android.w.try_string, aVar2.a()));
            }
            String strB = z ? bVar2.b() : null;
            boolean z2 = this.m2;
            in.swiggy.android.searchpagecommons.interfaces.a aVar3 = this.f50234a;
            if (z2) {
                ((in.swiggy.android.fragmentservices.impl.l) aVar3).N(strB, arrayList2);
            } else {
                ((in.swiggy.android.fragmentservices.impl.l) aVar3).O(strB, arrayList2);
            }
        }
    }
}
