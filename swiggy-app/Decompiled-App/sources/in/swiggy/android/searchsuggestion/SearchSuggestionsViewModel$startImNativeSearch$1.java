package in.swiggy.android.searchsuggestion;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.searchsuggestion.utils.IMAutoSuggestionVariant;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.search.suggestions.model.SuggestionsType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchsuggestion.SearchSuggestionsViewModel$startImNativeSearch$1", f = "SearchSuggestionsViewModel.kt", l = {490}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchSuggestionsViewModel$startImNativeSearch$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64144a;
    public final /* synthetic */ g0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f64145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f64146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f64147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f64148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f64149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f64150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f64151i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSuggestionsViewModel$startImNativeSearch$1(g0 g0Var, String str, String str2, in.swiggy.koordinates.core.e eVar, String str3, String str4, String str5, String str6, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = g0Var;
        this.f64145c = str;
        this.f64146d = str2;
        this.f64147e = eVar;
        this.f64148f = str3;
        this.f64149g = str4;
        this.f64150h = str5;
        this.f64151i = str6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchSuggestionsViewModel$startImNativeSearch$1(this.b, this.f64145c, this.f64146d, this.f64147e, this.f64148f, this.f64149g, this.f64150h, this.f64151i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchSuggestionsViewModel$startImNativeSearch$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:102:0x02df  */
    /* JADX WARN: Code duplicated, block: B:204:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x02d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x02e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0299  */
    /* JADX WARN: Code duplicated, block: B:95:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:97:0x02be  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v79 */
    /* JADX WARN: Type inference failed for: r0v80, types: [in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData] */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r0v83, types: [in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData] */
    /* JADX WARN: Type inference failed for: r0v85, types: [in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData] */
    /* JADX WARN: Type inference failed for: r0v91 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2, types: [in.swiggy.android.tejas.feature.listing.facets.model.b, in.swiggy.android.tejas.feature.listing.navigation.model.d] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r15v11, types: [in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity, in.swiggy.android.tejas.feature.search.suggestions.model.f] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2, types: [in.swiggy.android.searchcommons.s, in.swiggy.android.searchsuggestion.g0] */
    /* JADX WARN: Type inference failed for: r4v12, types: [in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity, in.swiggy.android.tejas.feature.search.suggestions.model.f] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v6, types: [in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData] */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objG;
        boolean z;
        ?? r12;
        ?? r3;
        boolean z2;
        boolean z3;
        boolean zQ;
        in.swiggy.android.viewmodelfactoryutils.d dVarR4;
        String strD;
        String str;
        List listA;
        Map<String, String> map;
        Iterator it;
        in.swiggy.android.tejas.h hVar;
        Throwable th;
        int i2;
        ArrayList arrayList;
        int i3;
        BusinessLine businessLine;
        dagger.a aVar;
        g0 g0Var;
        int i4;
        Object objB;
        dagger.a aVar2;
        List listA2;
        Map<String, String> mapC;
        ?? r0;
        String str2;
        Map<String, String> extraData;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = this.f64144a;
        Throwable th2 = null;
        if (i5 == 0) {
            kotlin.l.b(obj);
            SearchSuggestionsViewModel$startImNativeSearch$1$suggestionResponse$1 searchSuggestionsViewModel$startImNativeSearch$1$suggestionResponse$1 = new SearchSuggestionsViewModel$startImNativeSearch$1$suggestionResponse$1(this.b, this.f64147e, this.f64148f, this.f64149g, this.f64150h, this.f64151i, this.f64145c, null);
            this.f64144a = 1;
            objG = kotlinx.coroutines.f0.g(5000L, searchSuggestionsViewModel$startImNativeSearch$1$suggestionResponse$1, this);
            if (objG == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i5 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            objG = obj;
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objG;
        ArrayList arrayList2 = new ArrayList();
        HashMap map2 = new HashMap();
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.cta.model.a.class);
        WidgetVariant widgetVariant = WidgetVariant.VARIANT_INSTAMART_SEARCH;
        map2.put(fVarA, widgetVariant);
        map2.put(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.facets.model.b.class), widgetVariant);
        map2.put(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.search.suggestions.model.f.class), widgetVariant);
        boolean z4 = fVar instanceof in.swiggy.android.tejas.h;
        g0 g0Var2 = this.b;
        if (z4) {
            in.swiggy.android.tejas.h hVar2 = (in.swiggy.android.tejas.h) fVar;
            Iterator it2 = ((in.swiggy.android.tejas.feature.listing.l) hVar2.c()).i().iterator();
            int i6 = 1;
            int i7 = 0;
            while (true) {
                boolean zHasNext = it2.hasNext();
                String str3 = this.f64145c;
                if (!zHasNext) {
                    in.swiggy.android.tejas.h hVar3 = hVar2;
                    Throwable th3 = th2;
                    g0 g0Var3 = g0Var2;
                    z = false;
                    if (((Boolean) g0Var3.g1.getF87262a()).booleanValue()) {
                        List<ListingCardEntity> listI = ((in.swiggy.android.tejas.feature.listing.l) hVar3.c()).i();
                        String str4 = g0Var3.A1;
                        ArrayList arrayList3 = new ArrayList();
                        ?? analyticsData = th3;
                        for (ListingCardEntity listingCardEntity : listI) {
                            analyticsData = analyticsData;
                            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.search.suggestions.model.f) {
                                if (analyticsData == 0) {
                                    analyticsData = ((in.swiggy.android.tejas.feature.search.suggestions.model.f) listingCardEntity).getAnalyticsData();
                                }
                                in.swiggy.android.tejas.feature.search.suggestions.model.f fVar2 = (in.swiggy.android.tejas.feature.search.suggestions.model.f) listingCardEntity;
                                HashMap mapT4 = g0.t4(fVar2, th3);
                                if (mapT4 != null) {
                                    arrayList3.add(mapT4);
                                } else {
                                    mapT4 = null;
                                }
                                if (in.swiggy.android.widgetlist.menufooter.di.a.r(g0Var3.q4(), fVar2.a().U()) != IMAutoSuggestionVariant.STANDARD && (listA = fVar2.a().A()) != null) {
                                    Iterator it3 = listA.iterator();
                                    while (it3.hasNext()) {
                                        HashMap mapT5 = g0.t4((in.swiggy.android.tejas.feature.search.suggestions.model.f) it3.next(), mapT4);
                                        if (mapT5 != null) {
                                            arrayList3.add(mapT5);
                                        }
                                    }
                                }
                            }
                            th3 = null;
                            analyticsData = analyticsData;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("suggestionCount", String.valueOf(arrayList3.size()));
                        linkedHashMap.put("query", str4);
                        dagger.a aVar3 = g0Var3.p0;
                        if (aVar3 == null) {
                            Intrinsics.l("storeIdRepository");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        String strF = ((in.swiggy.android.instamart.repository.k) obj2).f(StoreType.PRIMARY);
                        if (strF == null) {
                            strF = "";
                        }
                        linkedHashMap.put("storeId", strF);
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        ArrayList arrayList4 = g0Var3.v;
                        aVar4.getClass();
                        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList4));
                        try {
                            kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                            rVar.getClass();
                            z1 z1Var = z1.f88597a;
                            strD = rVar.d(new kotlinx.serialization.internal.e(new r0(z1Var, z1Var), 0), arrayList3);
                        } catch (Throwable th4) {
                            in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while encoding : ", th4.getMessage())));
                            strD = null;
                        }
                        if (strD == null) {
                            strD = "";
                        }
                        linkedHashMap.put("suggestions", strD);
                        linkedHashMap.put("bl", "IM");
                        str3.getClass();
                        try {
                            JSONObject jSONObject = new JSONObject("{}");
                            jSONObject.put("assid", str3);
                            String string = JSONObjectInstrumentation.toString(jSONObject);
                            string.getClass();
                            str = string;
                        } catch (JSONException e2) {
                            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
                            str = "{}";
                        }
                        if (analyticsData == 0) {
                            analyticsData = new AnalyticsData("store-menu-search-suggestion-instamart", null, null, null, null, null, null, null, 254, null);
                        }
                        g0Var3.k().a(g0Var3.k().s(analyticsData.getScreenName(), "impression-auto-suggest-item-list", analyticsData.getValue(), 9999, str, linkedHashMap));
                    }
                    if (!arrayList2.isEmpty()) {
                        Iterator it4 = arrayList2.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                z2 = true;
                                z3 = false;
                                break;
                            }
                            in.swiggy.android.mvvm.base.a aVar5 = (in.swiggy.android.mvvm.base.a) it4.next();
                            boolean z5 = aVar5 instanceof o;
                            String str5 = this.f64151i;
                            if (z5) {
                                String strS = ((o) aVar5).f58703a.a().S();
                                if (strS == null) {
                                    strS = "";
                                }
                                z2 = true;
                                zQ = kotlin.text.x.q(str5, strS, true);
                            } else {
                                z2 = true;
                                if (aVar5 instanceof t) {
                                    String strS2 = ((t) aVar5).f58703a.a().S();
                                    if (strS2 == null) {
                                        strS2 = "";
                                    }
                                    zQ = kotlin.text.x.q(str5, strS2, true);
                                } else {
                                    zQ = false;
                                }
                            }
                            if (zQ) {
                                z3 = z2;
                                break;
                            }
                        }
                    } else {
                        z3 = false;
                        z2 = true;
                    }
                    if (z3 != z2) {
                        z2 = false;
                    }
                    dagger.a aVar6 = g0Var3.K;
                    if (aVar6 == null) {
                        Intrinsics.l("instamartSearchDataRepository");
                        throw null;
                    }
                    ((in.swiggy.android.instamart.repository.g) aVar6.get()).a().f54000c = z2;
                    if (arrayList2.isEmpty() && (dVarR4 = g0Var3.r4(new in.swiggy.android.tejas.commons.error.m(), new Integer(-2))) != null) {
                        arrayList2.add(dVarR4);
                    }
                    r12 = 0;
                    r3 = g0Var3;
                    break;
                }
                Object next = it2.next();
                int i8 = i7 + 1;
                if (i7 < 0) {
                    Throwable th5 = th2;
                    kotlin.collections.a0.p();
                    throw th5;
                }
                ListingCardEntity listingCardEntity2 = (ListingCardEntity) next;
                AnalyticsData analyticsData2 = listingCardEntity2.getAnalyticsData();
                if (analyticsData2 == null) {
                    analyticsData2 = new AnalyticsData("store-menu-search-suggestion-instamart", null, null, null, null, null, null, null, 254, null);
                }
                AnalyticsData analyticsData3 = listingCardEntity2.getAnalyticsData();
                if (analyticsData3 == null || (map = analyticsData3.getExtraData()) == null) {
                    map = new HashMap<>();
                }
                if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.search.suggestions.model.f) {
                    ?? r15 = (in.swiggy.android.tejas.feature.search.suggestions.model.f) listingCardEntity2;
                    String strL4 = g0.l4(g0Var2, analyticsData2);
                    th = th2;
                    Function1 function1 = g0Var2.x;
                    i3 = i6 + 1;
                    String strValueOf = String.valueOf(i6);
                    it = it2;
                    String str6 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION;
                    Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, strValueOf);
                    String str7 = (String) function1.invoke(Boolean.TRUE);
                    if (str7 == null) {
                        str7 = "-";
                    }
                    hVar = hVar2;
                    Pair pair2 = new Pair("storeId", str7);
                    in.swiggy.android.tejas.feature.search.suggestions.model.b bVarA = r15.a();
                    bVarA.getClass();
                    SuggestionsType suggestionsTypeT = bVarA.T();
                    int i9 = suggestionsTypeT == null ? -1 : in.swiggy.android.searchutils.b.f64236c[suggestionsTypeT.ordinal()];
                    i2 = i7;
                    arrayList = arrayList2;
                    String str8 = "tag";
                    r15.setAnalyticsData(AnalyticsData.copy$default(analyticsData2, null, null, null, strL4, null, null, null, p0.k(map, p0.g(pair, pair2, new Pair("tag", i9 != 1 ? i9 != 2 ? "suggestion" : "show_all" : "collection"))), 119, null));
                    AnalyticsData analyticsData4 = r15.getAnalyticsData();
                    r15.setAnalyticsData(analyticsData4 != null ? analyticsData4.copyWithModifiedContext(g0.m4(g0Var2, analyticsData4, str3)) : th);
                    if (in.swiggy.android.widgetlist.menufooter.di.a.r(g0Var2.q4(), r15.a().U()) != IMAutoSuggestionVariant.STANDARD && (listA2 = r15.a().A()) != null) {
                        Iterator it5 = listA2.iterator();
                        i6 = i3;
                        while (it5.hasNext()) {
                            ?? r4 = (in.swiggy.android.tejas.feature.search.suggestions.model.f) it5.next();
                            AnalyticsData analyticsDataC = r4.a().c();
                            if (analyticsDataC == null || (mapC = analyticsDataC.getExtraData()) == null) {
                                mapC = p0.c();
                            }
                            AnalyticsData analyticsData5 = r4.getAnalyticsData();
                            if (analyticsData5 != null) {
                                String strL5 = g0.l4(g0Var2, r4.getAnalyticsData());
                                int i10 = i6 + 1;
                                Pair pair3 = new Pair(str6, String.valueOf(i6));
                                String str9 = (String) function1.invoke(Boolean.TRUE);
                                if (str9 == null) {
                                    str9 = "-";
                                }
                                Pair pair4 = new Pair("storeId", str9);
                                in.swiggy.android.tejas.feature.search.suggestions.model.b bVarA2 = r15.a();
                                bVarA2.getClass();
                                SuggestionsType suggestionsTypeT2 = bVarA2.T();
                                int i11 = suggestionsTypeT2 == null ? -1 : in.swiggy.android.searchutils.b.f64236c[suggestionsTypeT2.ordinal()];
                                Pair pair5 = new Pair(str8, i11 != 1 ? i11 != 2 ? "suggestion" : "show_all" : "collection");
                                AnalyticsData analyticsDataC2 = r4.a().c();
                                if (analyticsDataC2 == null || (extraData = analyticsDataC2.getExtraData()) == null || (str2 = extraData.get("personalized")) == null) {
                                    str2 = "F";
                                }
                                AnalyticsData analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData5, null, null, null, strL5, null, null, null, p0.k(p0.k(map, p0.g(pair3, pair4, pair5, new Pair("personalized", str2))), mapC), 119, null);
                                i6 = i10;
                                r0 = analyticsDataCopy$default;
                            } else {
                                r0 = th;
                            }
                            r4.setAnalyticsData(r0);
                            AnalyticsData analyticsData6 = r4.getAnalyticsData();
                            r4.setAnalyticsData(analyticsData6 != null ? analyticsData6.copyWithModifiedContext(g0.m4(g0Var2, analyticsData6, str3)) : th);
                            it5 = it5;
                            str6 = str6;
                            function1 = function1;
                            str8 = str8;
                        }
                    }
                    businessLine = BusinessLine.Instamart;
                    aVar = g0Var2.I;
                    if (aVar != null) {
                        Intrinsics.l("viewModelFactory");
                        throw th;
                    }
                    Object obj3 = aVar.get();
                    obj3.getClass();
                    g0Var = g0Var2;
                    i4 = i2;
                    arrayList2 = arrayList;
                    objB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj3, i4, listingCardEntity2, arrayList2, map2, businessLine, new c0(g0Var2, 10), null, 64);
                    if (objB != null) {
                        aVar2 = g0Var.J;
                        if (aVar2 != null) {
                            Intrinsics.l("widgetRegistry");
                            throw th;
                        }
                        objB = ((in.swiggy.android.listingkit.widgets.c) aVar2.get()).a(i4, businessLine, listingCardEntity2, null, map2, new c0(g0Var, 11));
                    }
                    if (objB != null) {
                        arrayList2.add(objB);
                    }
                    g0Var2 = g0Var;
                    i7 = i8;
                    th2 = th;
                    i6 = i3;
                    it2 = it;
                    hVar2 = hVar;
                } else {
                    it = it2;
                    hVar = hVar2;
                    th = th2;
                    i2 = i7;
                    arrayList = arrayList2;
                }
                i3 = i6;
                businessLine = BusinessLine.Instamart;
                aVar = g0Var2.I;
                if (aVar != null) {
                    Intrinsics.l("viewModelFactory");
                    throw th;
                }
                Object obj4 = aVar.get();
                obj4.getClass();
                g0Var = g0Var2;
                i4 = i2;
                arrayList2 = arrayList;
                objB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj4, i4, listingCardEntity2, arrayList2, map2, businessLine, new c0(g0Var2, 10), null, 64);
                if (objB != null) {
                    aVar2 = g0Var.J;
                    if (aVar2 != null) {
                        Intrinsics.l("widgetRegistry");
                        throw th;
                    }
                    objB = ((in.swiggy.android.listingkit.widgets.c) aVar2.get()).a(i4, businessLine, listingCardEntity2, null, map2, new c0(g0Var, 11));
                }
                if (objB != null) {
                    arrayList2.add(objB);
                }
                g0Var2 = g0Var;
                i7 = i8;
                th2 = th;
                i6 = i3;
                it2 = it;
                hVar2 = hVar;
            }
        } else {
            Object obj5 = null;
            g0 g0Var4 = g0Var2;
            z = false;
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
            in.swiggy.android.viewmodelfactoryutils.d dVarR5 = g0Var4.r4(gVar.a(), gVar.c());
            r3 = g0Var4;
            r12 = obj5;
            if (dVarR5 != null) {
                arrayList2.add(dVarR5);
                r3 = g0Var4;
                r12 = obj5;
            }
        }
        r3.z4(arrayList2, r12);
        in.swiggy.android.searchkit.h hVar4 = new in.swiggy.android.searchkit.h(arrayList2, r12, r12, r12);
        r3.U = z;
        r3.v4(this.f64146d, hVar4);
        r3.S3("search-pl-suggestion", new LinkedHashMap());
        return Unit.f87273a;
    }
}
