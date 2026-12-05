package in.swiggy.android.searchsuggestion;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.lottieloader.ScreenName;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.feature.listing.navigation.model.NavigationViewType;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.u1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class g0 extends in.swiggy.android.searchcommons.s implements in.swiggy.android.searchkit.g, in.swiggy.android.listingkit.handlers.a {
    public in.swiggy.android.tejas.feature.search.c A;
    public dagger.a A0;
    public String A1;
    public in.swiggy.android.instamart.repository.h B;
    public in.swiggy.android.commons.utils.a C;
    public dagger.a C0;
    public final HashMap C1;
    public in.swiggy.android.commons.utils.contextservice.c D;
    public in.swiggy.koordinates.compass.core.b E;
    public dagger.a F;
    public SharedPreferences G;
    public in.swiggy.android.analytics.interfaces.a H;
    public dagger.a I;
    public dagger.a J;
    public dagger.a K;
    public dagger.b L;
    public String M;
    public String N;
    public String O;
    public String P;
    public String Q;
    public final ArrayList R;
    public ConsumerSingleObserver S;
    public u1 T;
    public int T1;
    public boolean U;
    public int U1;
    public ConsumerSingleObserver V;
    public int V1;
    public final ArrayList W;
    public in.swiggy.android.mvvm.base.a W1;
    public in.swiggy.android.lottieloader.k X;
    public in.swiggy.android.tejas.feature.search.suggestions.model.b X1;
    public IFeatureFlags Y;
    public boolean Y1;
    public final Lazy Z;
    public final boolean Z1;
    public final boolean a2;
    public final boolean b2;
    public dagger.b c0;
    public dagger.a c1;
    public final boolean c2;
    public final boolean d2;
    public in.swiggy.android.analytics.impl.a e1;
    public final boolean e2;
    public boolean f2;
    public final Lazy g1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final kotlin.jvm.functions.d f64182l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dineout.entityTile.ui.g f64183m;
    public final SearchEntryPoint n;
    public final in.swiggy.android.searchcommons.tabs.n o;
    public final ObservableBoolean p;
    public dagger.a p0;
    public final Lazy p1;
    public final Function2 q;
    public final Function2 r;
    public final Function1 s;
    public final Function1 t;
    public final Function1 u;
    public final ArrayList v;
    public final in.swiggy.android.searchsuggestion.usecases.a w;
    public final Function1 x;
    public final Lazy x1;
    public final Function2 y;
    public in.swiggy.android.tejas.feature.listing.navigation.model.d y1;
    public String z;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public g0(Function1 function1, r1 r1Var, kotlin.jvm.functions.d dVar, kotlin.jvm.functions.d dVar2, in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar, SearchEntryPoint searchEntryPoint, in.swiggy.android.searchcommons.tabs.n nVar, ObservableField observableField, ObservableBoolean observableBoolean, String str, Function2 function2, Function2 function3, Function1 function4, Function1 function5, Function1 function6, ArrayList arrayList, ThemeType themeType, in.swiggy.android.searchsuggestion.usecases.a aVar, SearchEntryPoint searchEntryPoint2, Function1 function7, Function2 function8, int i2) {
        Function2 function9 = (i2 & Barcode.FORMAT_PDF417) != 0 ? null : function2;
        Function2 function10 = (i2 & 4096) != 0 ? null : function3;
        Function1 function11 = (i2 & 8192) != 0 ? null : function4;
        Function1 function12 = (i2 & 16384) != 0 ? null : function5;
        Function1 function13 = (32768 & i2) != 0 ? null : function6;
        ThemeType themeType2 = (131072 & i2) != 0 ? ThemeType.LIGHT : themeType;
        SearchEntryPoint searchEntryPoint3 = (524288 & i2) != 0 ? null : searchEntryPoint2;
        Function2 function14 = (i2 & 2097152) == 0 ? function8 : null;
        searchEntryPoint.getClass();
        nVar.getClass();
        observableField.getClass();
        observableBoolean.getClass();
        str.getClass();
        themeType2.getClass();
        aVar.getClass();
        super(function1, themeType2);
        this.f64182l = dVar2;
        this.f64183m = gVar;
        this.n = searchEntryPoint;
        this.o = nVar;
        this.p = observableBoolean;
        this.q = function9;
        this.r = function10;
        this.s = function11;
        this.t = function12;
        this.u = function13;
        this.v = arrayList;
        this.w = aVar;
        this.x = function7;
        this.y = function14;
        if (r1Var != null) {
            r1Var.s(this);
        }
        this.M = "";
        this.N = "";
        this.O = "";
        this.P = "";
        this.Q = "";
        this.R = new ArrayList();
        this.W = new ArrayList();
        new ArrayList();
        this.Z = LazyKt.lazy(new c0(this, 1));
        this.g1 = LazyKt.lazy(new c0(this, 2));
        this.p1 = LazyKt.lazy(new c0(this, 3));
        this.x1 = LazyKt.lazy(new c0(this, 0 == true ? 1 : 0));
        this.A1 = "";
        this.C1 = new HashMap();
        this.Z1 = searchEntryPoint == SearchEntryPoint.DINEOUT;
        this.a2 = searchEntryPoint == SearchEntryPoint.EVENTS;
        this.b2 = searchEntryPoint == SearchEntryPoint.IRCTC_FOOD_SCREEN;
        this.c2 = searchEntryPoint == SearchEntryPoint.INSTAMART;
        this.d2 = searchEntryPoint == SearchEntryPoint.GIFTING;
        this.e2 = searchEntryPoint3 == SearchEntryPoint.AIP_SEARCH;
        this.f2 = true;
    }

    public static final String l4(g0 g0Var, AnalyticsData analyticsData) {
        String string;
        g0Var.getClass();
        if (analyticsData == null) {
            return null;
        }
        String context = analyticsData.getContext();
        if (context == null) {
            context = "";
        }
        try {
            JSONObject jSONObject = new JSONObject(context);
            string = jSONObject.has("adTrackingId") ? jSONObject.getString("adTrackingId") : null;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
        }
        if (((Boolean) g0Var.g1.getF87262a()).booleanValue() && (string == null || StringsKt.T(string))) {
            return null;
        }
        return analyticsData.getImpressionObjectName();
    }

    public static final String m4(g0 g0Var, AnalyticsData analyticsData, String str) {
        g0Var.getClass();
        String context = analyticsData.getContext();
        if (context == null) {
            context = "{}";
        }
        str.getClass();
        try {
            JSONObject jSONObject = new JSONObject(context);
            jSONObject.put("assid", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            return string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            return context;
        }
    }

    public static void n4(final g0 g0Var, String str, String str2, in.swiggy.android.logging.error.a aVar, String str3, int i2) {
        String strName;
        String str4;
        String str5;
        List listC;
        Object failure;
        Uri uri;
        Tab tab;
        in.swiggy.android.logging.error.a aVar2 = (i2 & 4) != 0 ? null : aVar;
        String id = (i2 & 8) != 0 ? "" : str3;
        io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        g0Var.getClass();
        str.getClass();
        str2.getClass();
        id.getClass();
        g0Var.X1 = null;
        g0Var.W1 = null;
        int i3 = 0;
        g0Var.Y1 = false;
        if (!str.equals(g0Var.A1)) {
            g0Var.C1.clear();
            g0Var.T1 = 0;
            g0Var.U1 = 0;
            g0Var.V1 = 0;
        }
        g0Var.o.getClass();
        if (id.length() == 0 && ((tab = g0Var.o.v) == null || (id = tab.getId()) == null)) {
            id = "";
        }
        g0Var.N = str;
        in.swiggy.android.commons.utils.contextservice.c cVar = g0Var.D;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        if (!((in.swiggy.android.commons.utils.contextservice.b) cVar).J()) {
            in.swiggy.android.logging.error.a aVar3 = aVar2;
            g0Var.U = false;
            ArrayList arrayList = new ArrayList();
            if (f0.f64180a[g0Var.n.ordinal()] == 3) {
                in.swiggy.android.viewmodelfactoryutils.d dVarR4 = g0Var.r4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30), null);
                if (dVarR4 != null) {
                    arrayList.add(dVarR4);
                }
            } else {
                arrayList.add(g0Var.u4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30), aVar3));
            }
            g0Var.W3().t(Integer.valueOf(g0Var.U3()));
            g0Var.f63523d.invoke(new in.swiggy.android.searchcommons.o(arrayList, 0, 0, null, false, false, false, 124));
            return;
        }
        in.swiggy.android.analytics.newrelic.b bVar = g0Var.f63525f;
        if (bVar == null) {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
        bVar.f(g0Var.V3().d(in.swiggy.android.analytics.b.firebase_page_load_trace, "search-pl-suggestion"));
        g0Var.M = str2;
        g0Var.W3().t(Integer.valueOf(g0Var.U3()));
        g0Var.h4(false);
        g0Var.R3();
        boolean z = g0Var.e2;
        int i4 = 1;
        if (!z) {
            g0Var.U = true;
        }
        int i5 = 2;
        if (g0Var.c2) {
            Function1 function1 = g0Var.x;
            g0Var.A1 = str;
            dagger.a aVar4 = g0Var.K;
            if (aVar4 == null) {
                Intrinsics.l("instamartSearchDataRepository");
                throw null;
            }
            ((in.swiggy.android.instamart.repository.g) aVar4.get()).a().f53999a = str;
            Function1 function2 = g0Var.s;
            if (function2 != null) {
                function2.invoke(8);
            }
            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) g0Var.s4()).f85010f.getValue()).f84864a;
            in.swiggy.android.nux.onboarding.viewmodel.d dVar = new in.swiggy.android.nux.onboarding.viewmodel.d(g0Var);
            String str6 = (String) function1.invoke(Boolean.TRUE);
            if (str6 == null) {
                str6 = "";
            }
            String str7 = (String) function1.invoke(Boolean.FALSE);
            if (str7 == null) {
                str7 = "";
            }
            dagger.a aVar5 = g0Var.p0;
            if (aVar5 == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            String strC = ((in.swiggy.android.instamart.repository.k) aVar5.get()).c();
            g0Var.T = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(g0Var), dVar, null, new SearchSuggestionsViewModel$startImNativeSearch$1(g0Var, str2, id, eVar, str6, str7, strC != null ? strC : "", str, null), 2);
            return;
        }
        String str8 = id;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (z) {
            in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) g0Var.s4()).f85010f.getValue()).f84864a;
            g0Var.p.f(false);
            in.swiggy.android.tejas.feature.search.c cVar2 = g0Var.A;
            if (cVar2 == null) {
                Intrinsics.l("searchManager");
                throw null;
            }
            io.reactivex.internal.operators.single.d dVarE = new io.reactivex.internal.operators.single.b(cVar2.i(eVar2.f85061a, eVar2.b, str), new z(i5, new a0(g0Var, aVar2, i4)), i5).e(sVar);
            io.reactivex.internal.functions.d.b(timeUnit, "unit is null");
            io.reactivex.internal.operators.single.d dVar2 = new io.reactivex.internal.operators.single.d(new io.reactivex.internal.operators.single.d(dVarE, sVar, 2), io.reactivex.android.schedulers.b.a(), 0);
            ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new z(3, new b0(g0Var, str8, i3)), new z(4, new in.swiggy.android.referral.c(18)));
            dVar2.c(consumerSingleObserver);
            g0Var.S = consumerSingleObserver;
            return;
        }
        Function1 function3 = g0Var.t;
        if (function3 != null) {
            function3.invoke(8);
        }
        g0Var.A1 = str;
        in.swiggy.koordinates.core.e eVar3 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) g0Var.s4()).f85010f.getValue()).f84864a;
        if (g0Var.Z1) {
            strName = VoucherItemKt.DINEOUT;
        } else {
            strName = g0Var.b2 ? "FOOD" : g0Var.n.name();
        }
        String str9 = null;
        if (g0Var.Z1) {
            str4 = VoucherItemKt.DINEOUT;
        } else if (g0Var.a2) {
            str4 = "EVENTS";
        } else {
            str4 = g0Var.d2 ? "GIFTING" : str8;
        }
        final boolean zEquals = str4.equals(VoucherItemKt.DINEOUT);
        boolean zEquals2 = str4.equals("EVENTS");
        String str10 = zEquals ? "nativeFlow" : null;
        if (zEquals && !StringsKt.T(str)) {
            in.swiggy.android.analytics.impl.a aVar6 = g0Var.e1;
            if (aVar6 == null) {
                Intrinsics.l("mSwiggyEventLogger");
                throw null;
            }
            String string = StringsKt.u0(str).toString();
            try {
                if (aVar6.a().f29959f.b()) {
                    in.swiggy.android.analytics.appsflyer.b bVarA = aVar6.a();
                    bVarA.getClass();
                    if (string != null && !string.trim().isEmpty()) {
                        HashMap map = new HashMap();
                        map.put("search_query", string.trim());
                        bVarA.a("do_search", map);
                    }
                }
            } catch (Throwable th) {
                in.swiggy.android.analytics.impl.a.i(th);
            }
        }
        int i6 = f0.f64180a[g0Var.n.ordinal()];
        if (i6 == 1) {
            str5 = Intrinsics.e(Uri.parse(g0Var.z).getQueryParameter("PREVIOUS_SCREEN"), "DO-CollectionDetails") ? "COLLECTION_NATIVE_SEARCH" : "DINEOUT_NATIVE_SEARCH";
        } else if (i6 != 2) {
            str5 = null;
        } else {
            try {
                kotlin.k kVar = Result.b;
                String str11 = g0Var.z;
                failure = (str11 == null || (uri = Uri.parse(str11)) == null) ? null : uri.getQueryParameter("PREVIOUS_SCREEN");
            } catch (Throwable th2) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th2);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            str5 = Intrinsics.e((String) failure, "DO-Event-CollectionDetails") ? "DO-Event-CollectionDetails" : "EVENTS_PRE_SEARCH";
        }
        in.swiggy.android.tejas.feature.common.a aVar7 = zEquals ? new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b) : null;
        in.swiggy.android.tejas.feature.search.c cVar3 = g0Var.A;
        if (cVar3 == null) {
            Intrinsics.l("searchManager");
            throw null;
        }
        String str12 = str4;
        double d2 = eVar3.f85061a;
        double d3 = eVar3.b;
        ArrayList arrayListL = kotlin.collections.a0.l(MarketPlaces.FOOD.getMarketplace());
        String str13 = str5;
        SearchEntryPoint searchEntryPoint = g0Var.n;
        if (searchEntryPoint == SearchEntryPoint.DINEOUT || searchEntryPoint == SearchEntryPoint.EVENTS) {
            listC = kotlin.collections.z.c(MarketPlaces.DINEOUT.getMarketplace());
        } else {
            listC = searchEntryPoint == SearchEntryPoint.GIFTING ? kotlin.collections.z.c(MarketPlaces.GIFTING.getMarketplace()) : CollectionsKt.E0(arrayListL);
        }
        String str14 = g0Var.O;
        if (str14.length() != 0) {
            str9 = str14;
        }
        in.swiggy.android.logging.error.a aVar8 = aVar2;
        io.reactivex.internal.operators.single.d dVarE2 = new io.reactivex.internal.operators.single.b(cVar3.k(str12, d2, d3, new in.swiggy.android.tejas.feature.search.request.suggestions.a(str, str2, strName, str10, str13, str9, listC), aVar7), new z(7, new in.swiggy.address.formV2.ui.common.c(zEquals, zEquals2, g0Var, str, aVar8)), 2).e(io.reactivex.schedulers.f.f86927c);
        io.reactivex.internal.functions.d.b(timeUnit, "unit is null");
        int i7 = 0;
        io.reactivex.internal.operators.single.a aVar9 = new io.reactivex.internal.operators.single.a(new io.reactivex.internal.operators.single.d(new io.reactivex.internal.operators.single.d(dVarE2, sVar, 2), io.reactivex.android.schedulers.b.a(), 0), new io.reactivex.functions.a() { // from class: in.swiggy.android.searchsuggestion.e0
            @Override // io.reactivex.functions.a
            public final void run() {
                g0 g0Var2 = this.f64179a;
                g0Var2.S3("search-pl-suggestion", p0.i(new Pair("isDineoutEntryPoint", Boolean.valueOf(g0Var2.Z1)), new Pair("isDineoutTabSelected", Boolean.valueOf(zEquals))));
            }
        }, i7);
        int i8 = 1;
        ConsumerSingleObserver consumerSingleObserver2 = new ConsumerSingleObserver(new z(i7, new b0(g0Var, str8, i8)), new z(i8, new a0(g0Var, aVar8, i7)));
        aVar9.c(consumerSingleObserver2);
        g0Var.S = consumerSingleObserver2;
    }

    public static HashMap t4(in.swiggy.android.tejas.feature.search.suggestions.model.f fVar, HashMap map) {
        Map<String, String> extraData;
        String context;
        String str;
        AnalyticsData analyticsData = fVar.getAnalyticsData();
        String string = null;
        if (analyticsData == null || (extraData = analyticsData.getExtraData()) == null) {
            return null;
        }
        AnalyticsData analyticsData2 = fVar.getAnalyticsData();
        if (analyticsData2 == null || (context = analyticsData2.getContext()) == null) {
            context = "";
        }
        try {
            JSONObject jSONObject = new JSONObject(context);
            if (jSONObject.has("adTrackingId")) {
                string = jSONObject.getString("adTrackingId");
            }
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
        }
        boolean z = string != null;
        HashMap mapR = a1.r(extraData);
        mapR.put("ad_flag", z ? "T" : "F");
        if (map != null && (str = (String) map.get("suggestionText")) != null) {
            mapR.put("parentSuggestion", str);
        }
        return mapR;
    }

    @Override // in.swiggy.android.searchkit.g
    public final String D1() {
        return this.A1;
    }

    @Override // in.swiggy.android.listingkit.handlers.a
    public final void Q0(ListingCardEntity listingCardEntity) {
        in.swiggy.android.searchlanding.y yVar;
        Stack stack;
        String link;
        Stack stack2;
        listingCardEntity.getClass();
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.search.suggestions.model.f) {
            BusinessLine businessLineO4 = o4(listingCardEntity);
            BusinessLine businessLine = BusinessLine.Instamart;
            in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar = this.f64183m;
            if (businessLineO4 == businessLine) {
                in.swiggy.android.tejas.feature.search.suggestions.model.f fVar = (in.swiggy.android.tejas.feature.search.suggestions.model.f) listingCardEntity;
                String strS = fVar.a().S();
                if (strS == null) {
                    strS = "";
                }
                CTA ctaP = fVar.a().p();
                if (ctaP == null || (link = ctaP.getLink()) == null) {
                    link = "";
                }
                String strK = fVar.a().k();
                r1 r1Var = (r1) gVar.b;
                in.swiggy.android.searchcommons.s sVar = (r1Var == null || (stack2 = (Stack) r1Var.f4070d) == null) ? null : (in.swiggy.android.searchcommons.s) CollectionsKt.W(0, stack2);
                yVar = sVar instanceof in.swiggy.android.searchlanding.y ? (in.swiggy.android.searchlanding.y) sVar : null;
                if (yVar != null) {
                    if (businessLineO4 != null) {
                        in.swiggy.android.searchlanding.recents.e.f(yVar.o4(), strS, "", link, businessLineO4, strK, null, 32);
                        return;
                    } else {
                        yVar.o4().e(strS, "", link);
                        return;
                    }
                }
                return;
            }
            if (businessLineO4 == BusinessLine.Events || businessLineO4 == BusinessLine.Dineout) {
                in.swiggy.android.tejas.feature.search.suggestions.model.f fVar2 = (in.swiggy.android.tejas.feature.search.suggestions.model.f) listingCardEntity;
                String strS2 = fVar2.a().S();
                if (strS2 == null) {
                    strS2 = "";
                }
                CTA ctaP2 = fVar2.a().p();
                String link2 = ctaP2 != null ? ctaP2.getLink() : null;
                String str = link2 == null ? "" : link2;
                gVar.getClass();
                r1 r1Var2 = (r1) gVar.b;
                in.swiggy.android.searchcommons.s sVar2 = (r1Var2 == null || (stack = (Stack) r1Var2.f4070d) == null) ? null : (in.swiggy.android.searchcommons.s) CollectionsKt.W(0, stack);
                yVar = sVar2 instanceof in.swiggy.android.searchlanding.y ? (in.swiggy.android.searchlanding.y) sVar2 : null;
                if (yVar != null) {
                    if (businessLineO4 != null) {
                        in.swiggy.android.searchlanding.recents.e.f(yVar.o4(), strS2, "", str, businessLineO4, null, null, 32);
                    } else {
                        yVar.o4().e(strS2, "", str);
                    }
                }
            }
        }
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void R3() {
        ConsumerSingleObserver consumerSingleObserver = this.S;
        if (consumerSingleObserver != null) {
            DisposableHelper.dispose(consumerSingleObserver);
        }
        u1 u1Var = this.T;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.U = false;
    }

    @Override // in.swiggy.android.searchcommons.s
    public final List X3(HashMap map) {
        return this.W;
    }

    @Override // in.swiggy.android.searchcommons.s
    public final List Y3(boolean z) {
        return EmptyList.f87280a;
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void b4(int i2) {
        this.V1 = i2;
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void c4(in.swiggy.koordinates.core.e eVar) {
        eVar.getClass();
        n4(this, this.N, this.M, null, null, 28);
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void d4(int i2) {
        this.U1 = i2;
    }

    @Override // in.swiggy.android.searchcommons.s
    public final void f4(int i2) {
        this.T1 = i2;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        boolean z = this.c2;
        if (z) {
            in.swiggy.android.analytics.interfaces.a aVarK = k();
            in.swiggy.android.analytics.interfaces.a aVarK2 = k();
            dagger.a aVar = this.p0;
            if (aVar == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            String strF = ((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY);
            if (strF == null) {
                strF = "";
            }
            Pair pair = new Pair("storeId", strF);
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            aVarK.p(aVarK2.v(9999, "store-menu-search-suggestion-instamart", "screen-view", "-", p0.g(pair, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(this.v)), new Pair("bl", "IM"))));
        }
        dagger.b bVar = this.L;
        if (bVar == null) {
            Intrinsics.l("errorViewModelFactoryMembersInjector");
            throw null;
        }
        bVar.injectMembers((in.swiggy.android.viewmodelfactoryutils.error.e) this.x1.getF87262a());
        SharedPreferences sharedPreferences = this.G;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        String string = sharedPreferences.getString("search_supported_types", "SWIGGY_FOOD, HEALTH_HUB, GENIE, INSTAMART, SCOOTSY");
        if (string == null) {
            string = APIConstants.AUTHENTICATION_INFO_VALUE;
        }
        Iterator it = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null).iterator();
        while (it.hasNext()) {
            this.R.add(StringsKt.u0((String) it.next()).toString());
        }
        boolean zA = in.swiggy.android.perfmetrics.utils.b.f62146a.a(q4());
        ArrayList arrayList = this.W;
        if (zA) {
            arrayList.add(new in.swiggy.android.searchcommons.t());
            return;
        }
        int iN = V3().n(in.swiggy.android.commonsui.ui.g.dimen_70dp);
        in.swiggy.android.commons.utils.contextservice.c cVar = this.D;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        int iC = (((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c() - (V3().n(in.swiggy.android.commonsui.ui.g.dimen_75dp) + V3().n(in.swiggy.android.commonsui.ui.g.bottom_bar_height))) / iN;
        in.swiggy.android.commons.utils.a aVar2 = this.C;
        if (aVar2 == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        ScreenName screenName = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar2).a()) ? ScreenName.SEARCH_LANDING_TOING : ScreenName.SEARCH_AUTO_SUGGEST;
        in.swiggy.android.lottieloader.k kVar = this.X;
        if (kVar == null) {
            Intrinsics.l("lottieLoaderFactory");
            throw null;
        }
        in.swiggy.android.mvvm.base.a aVarA = kVar.a(screenName, -1, new c0(this, 9));
        if (aVarA instanceof in.swiggy.android.lottieloader.l) {
            arrayList.add(aVarA);
            return;
        }
        boolean z2 = aVarA instanceof w;
        Lazy lazy = this.Z;
        int i2 = 1;
        if (z2) {
            if (1 > iC) {
                return;
            }
            while (true) {
                arrayList.add(z ? new d(((Boolean) lazy.getF87262a()).booleanValue()) : new w());
                if (i2 == iC) {
                    return;
                } else {
                    i2++;
                }
            }
        } else {
            if (1 > iC) {
                return;
            }
            while (true) {
                arrayList.add(z ? new d(((Boolean) lazy.getF87262a()).booleanValue()) : new w());
                if (i2 == iC) {
                    return;
                } else {
                    i2++;
                }
            }
        }
    }

    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.H;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final BusinessLine o4(ListingCardEntity listingCardEntity) {
        boolean z = listingCardEntity instanceof in.swiggy.android.tejas.feature.search.suggestions.model.f;
        if (z && this.c2) {
            return BusinessLine.Instamart;
        }
        if (z && this.a2) {
            return BusinessLine.Events;
        }
        if (z && this.Z1) {
            return BusinessLine.Dineout;
        }
        return null;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ConsumerSingleObserver consumerSingleObserver = this.V;
        if (consumerSingleObserver != null) {
            DisposableHelper.dispose(consumerSingleObserver);
        }
        ((in.swiggy.android.viewmodelfactoryutils.error.j) this.p1.getF87262a()).a();
    }

    public final String p4() {
        String id;
        String strK;
        Tab tab = this.o.v;
        return (tab == null || (id = tab.getId()) == null || (strK = x0.k(id)) == null) ? "" : strK;
    }

    public final IFeatureFlags q4() {
        IFeatureFlags iFeatureFlags = this.Y;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final in.swiggy.android.viewmodelfactoryutils.d r4(in.swiggy.android.tejas.commons.error.s sVar, Integer num) {
        return ((in.swiggy.android.viewmodelfactoryutils.error.j) this.p1.getF87262a()).d(sVar, new in.swiggy.android.logging.error.a("store-menu-search-suggestion-instamart", "mReferrer", null), num);
    }

    @Override // in.swiggy.android.searchkit.g
    public final String s1() {
        if (this.M.length() == 0) {
            this.M = androidx.compose.ui.unit.a.g();
        }
        return this.M;
    }

    public final in.swiggy.koordinates.compass.core.b s4() {
        in.swiggy.koordinates.compass.core.b bVar = this.E;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("locationContext");
        throw null;
    }

    public final in.swiggy.android.mvvm.aarch.a u4(in.swiggy.android.tejas.commons.error.q qVar, in.swiggy.android.logging.error.a aVar) {
        if (this.Z1) {
            in.swiggy.android.commons.utils.contextservice.c cVar = this.D;
            if (cVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            if (!((in.swiggy.android.commons.utils.contextservice.b) cVar).J()) {
                in.swiggy.android.doutils.viewmodels.b bVar = new in.swiggy.android.doutils.viewmodels.b();
                bVar.T3(in.swiggy.android.foodcartcommons.services.c.E(this.f63524e), new SearchSuggestionsViewModel$getSearchErrorViewModel$1$1(0, this, g0.class, "retryHandler", "retryHandler()V", 0));
                return bVar;
            }
        }
        in.swiggy.android.viewmodelfactoryutils.f fVarF = in.swiggy.android.viewmodelfactoryutils.error.e.f((in.swiggy.android.viewmodelfactoryutils.error.e) this.x1.getF87262a(), qVar, aVar, null, false, 12);
        fVarF.getClass();
        return (in.swiggy.android.searchcommons.error.c) fVarF;
    }

    public final void v4(String str, in.swiggy.android.searchkit.h hVar) throws JSONException {
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB;
        List<TabEntity> listE;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB2;
        Map mapC;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB3;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB4;
        String strP4 = p4();
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar2 = hVar.f63586d;
        HashMap map = this.C1;
        in.swiggy.android.searchcommons.tabs.n nVar = this.o;
        if (dVar2 == null) {
            in.swiggy.android.searchcommons.r rVar = (in.swiggy.android.searchcommons.r) map.get(strP4);
            if (rVar == null || (dVar = rVar.f63520k) == null) {
                dVar = this.y1;
            }
            if (dVar == null) {
                nVar.getClass();
                dVar = null;
            }
        } else {
            dVar = dVar2;
        }
        if (!StringsKt.T(str) && dVar != null) {
            ArrayList arrayList = new ArrayList();
            for (TabEntity tabEntity : dVar.b().e()) {
                tabEntity.getData().setSelected(Intrinsics.e(tabEntity.getData().getId(), str));
                arrayList.add(tabEntity);
            }
            ArrayList arrayList2 = new ArrayList();
            boolean zB = (dVar2 == null || (cVarB4 = dVar2.b()) == null) ? false : cVarB4.b();
            if (dVar2 == null || (cVarB3 = dVar2.b()) == null || (mapC = cVarB3.c()) == null) {
                mapC = p0.c();
            }
            dVar = new in.swiggy.android.tejas.feature.listing.navigation.model.d(new in.swiggy.android.tejas.feature.listing.navigation.model.c(arrayList, arrayList2, zB, mapC, NavigationViewType.NAVIGATION_VIEW_TYPE_VERTICAL_TABS));
        }
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar3 = dVar;
        this.y1 = dVar3 != null ? dVar3.a() : null;
        if (nVar.f63566d.j(in.swiggy.android.searchkit.i.b)) {
            if ((dVar3 != null ? dVar3.b() : null) != null && !dVar3.b().e().isEmpty() && dVar3.b().e().size() > 1) {
                nVar.f63566d.e(false, false);
            }
        }
        String str2 = this.A1;
        boolean z = !hVar.f63584a.isEmpty();
        EmptyList emptyList = EmptyList.f87280a;
        nVar.h(str2, z, emptyList, emptyList, emptyList, dVar3, dVar2 != null, this.M, !((dVar2 == null || (cVarB2 = dVar2.b()) == null) ? false : cVarB2.b()), "");
        String id = "";
        if (dVar3 != null && (cVarB = dVar3.b()) != null && (listE = cVarB.e()) != null) {
            for (TabEntity tabEntity2 : listE) {
                if (tabEntity2.getData().isSelected()) {
                    id = tabEntity2.getData().getId();
                }
            }
        }
        if (str.length() != 0) {
            id = str;
        }
        map.put(id, new in.swiggy.android.searchcommons.r(hVar.f63584a, hVar.b, dVar3, null, hVar.f63585c, null, null, 216));
        String str3 = this.N;
        ArrayList arrayListG0 = CollectionsKt.G0(hVar.f63584a);
        str3.getClass();
        W3().t(Integer.valueOf(U3()));
        this.f63523d.invoke(new in.swiggy.android.searchcommons.o(arrayListG0, 0, 0, null, false, false, false, 124));
    }

    public final void w4(String str, String str2) throws JSONException {
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB;
        str.getClass();
        str2.getClass();
        R3();
        HashMap map = this.C1;
        in.swiggy.android.searchcommons.r rVar = (in.swiggy.android.searchcommons.r) map.get(str2);
        if (rVar != null) {
            rVar.f63521l = this.T1;
        }
        in.swiggy.android.searchcommons.r rVar2 = (in.swiggy.android.searchcommons.r) map.get(str2);
        if (rVar2 != null) {
            rVar2.n = this.U1;
        }
        in.swiggy.android.searchcommons.r rVar3 = (in.swiggy.android.searchcommons.r) map.get(str2);
        if (rVar3 != null) {
            rVar3.o = Integer.valueOf(this.V1);
        }
        in.swiggy.android.searchcommons.r rVar4 = (in.swiggy.android.searchcommons.r) map.get(str);
        if (rVar4 == null) {
            n4(this, this.A1, s1(), new in.swiggy.android.logging.error.a("explore", "explore", null), str, 16);
            return;
        }
        ArrayList arrayList = rVar4.f63519j;
        String str3 = this.A1;
        boolean z = !arrayList.isEmpty();
        EmptyList emptyList = EmptyList.f87280a;
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar = rVar4.f63520k;
        this.o.h(str3, z, emptyList, emptyList, emptyList, dVar, false, this.M, !((dVar == null || (cVarB = dVar.b()) == null) ? false : cVarB.b()), "");
        in.swiggy.android.searchcommons.s.Z3(this, arrayList, rVar4.f63521l, rVar4.n, rVar4.o, 48);
        y4(rVar4.f63511a);
    }

    public final void x4() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.D;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        if (((in.swiggy.android.commons.utils.contextservice.b) cVar).J()) {
            n4(this, this.N, this.M, new in.swiggy.android.logging.error.a("explore", "explore", null), null, 24);
        }
    }

    public final void y4(List list) {
        CTA ctaA;
        Object next;
        String lowerCase;
        in.swiggy.android.tejas.feature.search.suggestionnudge.model.b bVar;
        in.swiggy.android.tejas.feature.search.suggestionnudge.model.a aVarA;
        String strA;
        in.swiggy.android.tejas.feature.search.suggestions.model.b bVar2;
        in.swiggy.android.tejas.feature.search.suggestionstooltip.model.a aVar;
        in.swiggy.android.mvvm.base.a aVar2;
        list.getClass();
        List<in.swiggy.android.mvvm.base.a> list2 = list;
        boolean z = list2 instanceof Collection;
        boolean z2 = false;
        if (!z || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.feature.search.aisuggestions.b) {
                    z2 = true;
                    break;
                }
            }
        }
        this.Y1 = z2;
        Iterator it2 = list2.iterator();
        do {
            ctaA = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            aVar2 = (in.swiggy.android.mvvm.base.a) next;
            if (aVar2 instanceof in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i) {
                break;
            }
        } while (!(aVar2 instanceof y));
        this.W1 = (in.swiggy.android.mvvm.base.a) next;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (obj instanceof in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i) {
                arrayList.add(obj);
            }
        }
        in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i iVar = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i) CollectionsKt.firstOrNull(arrayList);
        if (!z || !list2.isEmpty()) {
            for (in.swiggy.android.mvvm.base.a aVar3 : list2) {
                y yVar = aVar3 instanceof y ? (y) aVar3 : null;
                if (yVar == null || (bVar = yVar.f64218a) == null || (aVarA = bVar.a()) == null || (strA = aVarA.a()) == null) {
                    lowerCase = null;
                } else {
                    lowerCase = strA.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                }
                if (Intrinsics.e(lowerCase, "instamart")) {
                    break;
                }
            }
        }
        if (iVar != null) {
            in.swiggy.android.tejas.feature.search.suggestions.model.f fVar = iVar.f58703a;
        }
        if (iVar != null) {
            bVar2 = iVar.f58703a.a();
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof m0) {
                    arrayList2.add(obj2);
                }
            }
            m0 m0Var = (m0) CollectionsKt.firstOrNull(arrayList2);
            if (m0Var != null && (aVar = m0Var.f64207k) != null) {
                ctaA = aVar.a();
            }
            bVar2 = new in.swiggy.android.tejas.feature.search.suggestions.model.b(null, null, null, null, null, null, null, this.N, null, null, null, null, null, null, null, null, null, null, null, ctaA, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -524417, 262143);
        }
        this.X1 = bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    public final void z4(ArrayList arrayList, in.swiggy.android.tejas.feature.listing.navigation.model.d dVar) {
        String id;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB;
        List listE;
        Object next;
        Tab data;
        y4(arrayList);
        SearchEntryPoint searchEntryPoint = SearchEntryPoint.FOOD;
        int i2 = 0;
        SearchEntryPoint searchEntryPoint2 = this.n;
        this.f2 = !(searchEntryPoint2 == searchEntryPoint && (((in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(arrayList)) instanceof in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i));
        String strP4 = p4();
        if (strP4.length() == 0) {
            if (dVar == null || (cVarB = dVar.b()) == null || (listE = cVarB.e()) == null) {
                id = "";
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
                if (tabEntity == null || (data = tabEntity.getData()) == null || (id = data.getId()) == null) {
                    id = "";
                }
            }
            strP4 = id;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it2.next();
            this.f64183m.getClass();
            aVar.getClass();
            kotlin.jvm.functions.d dVar2 = this.f64182l;
            dVar2.getClass();
            boolean z = aVar instanceof in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i;
            if (z) {
                ((in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i) aVar).l2 = dVar2;
            }
            if (aVar instanceof in.swiggy.android.feature.search.aisuggestions.b) {
                d0 d0Var = new d0(this, i2);
                Iterator it3 = ((in.swiggy.android.feature.search.aisuggestions.b) aVar).f50171e.iterator();
                while (it3.hasNext()) {
                    ((in.swiggy.android.feature.search.aisuggestions.a) it3.next()).f50166g = d0Var;
                }
            }
            boolean z2 = aVar instanceof j0;
            if (z2) {
                ((j0) aVar).n = this.u;
            }
            String str = this.N;
            String str2 = this.M;
            Integer num = this.o.w;
            int iIntValue = num != null ? num.intValue() : 0;
            String str3 = this.P;
            str.getClass();
            str2.getClass();
            searchEntryPoint2.getClass();
            str3.getClass();
            if (z) {
                in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i iVar = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i) aVar;
                iVar.m2 = str;
                iVar.n2 = str2;
                iVar.o2 = searchEntryPoint2;
                iVar.p2.f(strP4);
            } else if (aVar instanceof m0) {
                m0 m0Var = (m0) aVar;
                m0Var.f64201e = str;
                m0Var.f64202f = str2;
                m0Var.f64203g = searchEntryPoint2;
                m0Var.f64204h.f(strP4);
                m0Var.f64205i.f(iIntValue);
            } else if (z2) {
                j0 j0Var = (j0) aVar;
                j0Var.f64191h = searchEntryPoint2;
                j0Var.f64192i.f(strP4);
                j0Var.f64196m = str3;
            } else if (aVar instanceof y) {
                y yVar = (y) aVar;
                yVar.x = str;
                yVar.y = str2;
                yVar.z = searchEntryPoint2;
                yVar.A.f(strP4);
            }
            String str4 = this.Q;
            str4.getClass();
            if (aVar instanceof in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f) {
                ((in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f) aVar).X2 = str4;
            }
            if (z) {
                String str5 = this.P;
                str5.getClass();
                ((in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i) aVar).q2 = str5;
            }
        }
    }
}
