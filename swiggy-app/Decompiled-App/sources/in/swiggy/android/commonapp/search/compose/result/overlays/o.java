package in.swiggy.android.commonapp.search.compose.result.overlays;

import android.content.SharedPreferences;
import in.swiggy.android.commonapp.search.compose.result.t;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.search.result.overlays.r0;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.e f31654a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f31655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f31658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.listing.presearchquery.model.b f31659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f31660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function0 f31661i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q0 f31662j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e0 f31663k;

    public o(in.swiggy.android.mvvm.e eVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar, t tVar, SharedPreferences sharedPreferences) {
        eVar.getClass();
        cVar.getClass();
        aVar.getClass();
        tVar.getClass();
        sharedPreferences.getClass();
        this.f31654a = eVar;
        this.b = aVar;
        this.f31655c = tVar;
        this.f31656d = v.t(sharedPreferences, "next_query_view_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        this.f31657e = (int) ((bVar.v().a().b / bVar.t()) - 32.0f);
        this.f31660h = EmptyList.f87280a;
        this.f31661i = new in.swiggy.android.cappingsdk.periodic.module.b(15);
        q0 q0VarA = kotlinx.coroutines.flow.i.a(null);
        this.f31662j = q0VarA;
        this.f31663k = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(r rVar, Function0 function0, ContinuationImpl continuationImpl) throws Throwable {
        SearchNextQueryPredictionBridge$accept$1 searchNextQueryPredictionBridge$accept$1;
        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar;
        Function0 function1;
        String screenName;
        String string;
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVarB;
        if (continuationImpl instanceof SearchNextQueryPredictionBridge$accept$1) {
            searchNextQueryPredictionBridge$accept$1 = (SearchNextQueryPredictionBridge$accept$1) continuationImpl;
            int i2 = searchNextQueryPredictionBridge$accept$1.f31607e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                searchNextQueryPredictionBridge$accept$1.f31607e = i2 - Integer.MIN_VALUE;
            } else {
                searchNextQueryPredictionBridge$accept$1 = new SearchNextQueryPredictionBridge$accept$1(this, continuationImpl);
            }
        } else {
            searchNextQueryPredictionBridge$accept$1 = new SearchNextQueryPredictionBridge$accept$1(this, continuationImpl);
        }
        Object obj = searchNextQueryPredictionBridge$accept$1.f31605c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = searchNextQueryPredictionBridge$accept$1.f31607e;
        if (i3 == 0) {
            kotlin.l.b(obj);
            if (this.f31658f || !((Boolean) function0.invoke()).booleanValue()) {
                return Boolean.FALSE;
            }
            if (!this.f31656d || rVar == null) {
                e();
                return Boolean.TRUE;
            }
            in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar2 = rVar.f31666a;
            if (bVar2.a().l() != PreSearchQueryWidgetType.WIDGET_TYPE_PREDICTED_SEARCHES) {
                return Boolean.FALSE;
            }
            List listE = bVar2.a().e();
            ArrayList arrayList = new ArrayList(b0.q(listE, 10));
            int i4 = 0;
            for (Object obj2 : listE) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    a0.p();
                    throw null;
                }
                PreSearchQueryItem preSearchQueryItem = (PreSearchQueryItem) obj2;
                AnalyticsData analytics = preSearchQueryItem.getAnalytics();
                if (analytics == null || (screenName = analytics.getScreenName()) == null) {
                    screenName = "explore";
                }
                String str = screenName;
                AnalyticsData analytics2 = preSearchQueryItem.getAnalytics();
                String value = analytics2 != null ? analytics2.getValue() : null;
                AnalyticsData analytics3 = preSearchQueryItem.getAnalytics();
                String context = analytics3 != null ? analytics3.getContext() : null;
                AnalyticsData analytics4 = preSearchQueryItem.getAnalytics();
                String clickObjectName = analytics4 != null ? analytics4.getClickObjectName() : null;
                AnalyticsData analytics5 = preSearchQueryItem.getAnalytics();
                String impressionObjectName = analytics5 != null ? analytics5.getImpressionObjectName() : null;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = bVar2.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = bVar2.getWidgetId();
                aVar.getClass();
                AnalyticsData analyticsData = new AnalyticsData(str, value, context, impressionObjectName, clickObjectName, new Integer(i5), null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId), 64, null);
                PreSearchQueryWidgetType preSearchQueryWidgetType = PreSearchQueryWidgetType.WIDGET_TYPE_PREDICTED_SEARCHES;
                AnalyticsData analytics6 = preSearchQueryItem.getAnalytics();
                String context2 = analytics6 != null ? analytics6.getContext() : null;
                if (context2 == null) {
                    context2 = "";
                }
                try {
                    JSONObject jSONObject = new JSONObject(context2);
                    string = jSONObject.has("trackingId") ? jSONObject.getString("trackingId") : null;
                } catch (JSONException e2) {
                    w.l("SearchUtils", e2);
                }
                if (string == null) {
                    string = androidx.compose.ui.unit.a.g();
                }
                in.swiggy.android.feature.search.presearchquery.h hVar = new in.swiggy.android.feature.search.presearchquery.h(preSearchQueryItem, this.f31655c, preSearchQueryWidgetType, i5, string, analyticsData, null, true, "explore", BusinessLine.Food);
                this.f31654a.a(hVar);
                hVar.init();
                arrayList.add(hVar);
                i4 = i5;
            }
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            SearchNextQueryPredictionBridge$accept$orderedRows$1 searchNextQueryPredictionBridge$accept$orderedRows$1 = new SearchNextQueryPredictionBridge$accept$orderedRows$1(this, arrayList, null);
            searchNextQueryPredictionBridge$accept$1.f31604a = function0;
            searchNextQueryPredictionBridge$accept$1.b = bVar2;
            searchNextQueryPredictionBridge$accept$1.f31607e = 1;
            Object objD = kotlinx.coroutines.n.D(eVar, searchNextQueryPredictionBridge$accept$orderedRows$1, searchNextQueryPredictionBridge$accept$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objD;
            bVar = bVar2;
            function1 = function0;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bVar = searchNextQueryPredictionBridge$accept$1.b;
            function1 = searchNextQueryPredictionBridge$accept$1.f31604a;
            kotlin.l.b(obj);
        }
        List list = (List) obj;
        if (this.f31658f || !((Boolean) function1.invoke()).booleanValue()) {
            return Boolean.FALSE;
        }
        this.f31659g = bVar;
        this.f31660h = list;
        this.f31661i = function1;
        String strK = bVar.a().k();
        if (strK == null) {
            strK = "";
        }
        String strJ = bVar.a().j();
        if (strJ == null) {
            strJ = "";
        }
        List list2 = list;
        ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
        int i6 = 0;
        for (Object obj3 : list2) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.feature.search.presearchquery.h hVar2 = (in.swiggy.android.feature.search.presearchquery.h) obj3;
            String strValueOf = String.valueOf(i6);
            String str2 = hVar2.z;
            String str3 = hVar2.F;
            String string2 = hVar2.c().getString(in.swiggy.android.searchlanding.p.action_search_again_content_description);
            String str4 = (String) hVar2.B.b;
            if (str4 == null) {
                str4 = "";
            }
            arrayList2.add(new in.swiggy.android.compose.search.result.overlays.q0(strValueOf, str2, str3, string2, hVar2.C.b ? str4 : null));
            i6 = i7;
        }
        in.swiggy.android.feature.search.presearchquery.h hVar3 = (in.swiggy.android.feature.search.presearchquery.h) CollectionsKt.firstOrNull(list);
        if (hVar3 != null) {
            in.swiggy.android.commonsui.utils.dls.i iVar = hVar3.p;
            if (iVar == null) {
                Intrinsics.l("dlsImageLoader");
                throw null;
            }
            aVarB = in.swiggy.android.commonsui.utils.dls.i.b(iVar, null, null, 3);
        } else {
            aVarB = null;
        }
        r0 r0Var = new r0(strK, strJ, arrayList2, aVarB);
        q0 q0Var = this.f31662j;
        q0Var.getClass();
        q0Var.l(null, r0Var);
        return Boolean.TRUE;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f31658f) {
            return;
        }
        this.f31658f = true;
        e();
    }

    public final boolean d(r0 r0Var) {
        return !this.f31658f && this.f31662j.getValue() == r0Var && ((Boolean) this.f31661i.invoke()).booleanValue();
    }

    public final void e() {
        this.f31659g = null;
        this.f31660h = EmptyList.f87280a;
        this.f31661i = new in.swiggy.android.cappingsdk.periodic.module.b(15);
        this.f31662j.k(null);
    }
}
