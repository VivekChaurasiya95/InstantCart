package in.swiggy.address.formV2.ui.common;

import android.net.Uri;
import android.text.TextUtils;
import androidx.compose.runtime.h1;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.searchsuggestion.c0;
import in.swiggy.android.searchsuggestion.d0;
import in.swiggy.android.searchsuggestion.g0;
import in.swiggy.android.searchsuggestion.z;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.l;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.koordinates.compass.core.dataModels.j;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28212a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f28213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f28215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f28216f;

    public /* synthetic */ c(in.swiggy.address.formV2.statemanagers.common.a aVar, boolean z, Function1 function1, boolean z2, h1 h1Var) {
        this.f28214d = aVar;
        this.b = z;
        this.f28215e = function1;
        this.f28213c = z2;
        this.f28216f = h1Var;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x021b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0282  */
    /* JADX WARN: Code duplicated, block: B:139:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:142:0x02fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x0300  */
    /* JADX WARN: Code duplicated, block: B:144:0x0307  */
    /* JADX WARN: Code duplicated, block: B:147:0x0330  */
    /* JADX WARN: Code duplicated, block: B:149:0x033d  */
    /* JADX WARN: Code duplicated, block: B:153:0x037e  */
    /* JADX WARN: Code duplicated, block: B:200:0x0470  */
    /* JADX WARN: Code duplicated, block: B:201:0x0474  */
    /* JADX WARN: Code duplicated, block: B:203:0x047b  */
    /* JADX WARN: Code duplicated, block: B:219:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:221:0x04c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:237:0x0378 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x049b A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [in.swiggy.android.tejas.feature.search.c] */
    /* JADX WARN: Type inference failed for: r0v43, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v52, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [in.swiggy.android.tejas.feature.restaurant.model.d] */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r54v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v9 */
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
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        int i2;
        int i3;
        int length;
        int i4;
        int i5;
        boolean z;
        int i6;
        Character.UnicodeBlock unicodeBlockOf;
        ?? r7;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar;
        ArrayList arrayList;
        ListingCardEntity listingCardEntity;
        String requestId;
        BusinessLine businessLine;
        HashMap map;
        in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW;
        Object failure;
        Throwable th;
        Pair pair;
        ConsumerSingleObserver consumerSingleObserver;
        ?? r0;
        ?? r24;
        ?? r29;
        Object failure2;
        Throwable thA;
        Object obj2;
        String queryParameter;
        ?? arrayList2;
        List listSplit$default;
        String strDecode;
        String strD;
        String strD2;
        AnalyticsData analyticsDataCopyWithExtraParams;
        String requestId2;
        AnalyticsData analyticsDataCopyWithExtraParams2;
        String requestId3;
        int i7 = this.f28212a;
        Object obj3 = this.f28216f;
        Object obj4 = this.f28215e;
        Object obj5 = this.f28214d;
        boolean z2 = this.f28213c;
        boolean z3 = this.b;
        boolean z4 = true;
        switch (i7) {
            case 0:
                in.swiggy.address.formV2.statemanagers.common.a aVar = (in.swiggy.address.formV2.statemanagers.common.a) obj5;
                Function1 function1 = (Function1) obj4;
                h1 h1Var = (h1) obj3;
                String str = (String) obj;
                str.getClass();
                boolean z5 = str.length() < aVar.f27961a.length();
                if (TextUtils.isDigitsOnly(str)) {
                    i2 = 0;
                    if ((str.length() == 0 || str.charAt(0) != '0') && str.length() <= aVar.f27965f) {
                        i3 = 1;
                    }
                    if (z5) {
                        i6 = 1;
                        z = true;
                    } else {
                        length = str.length();
                        i4 = i2;
                        while (true) {
                            if (i4 < length) {
                                unicodeBlockOf = Character.UnicodeBlock.of(str.charAt(i4));
                                if (!Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.EMOTICONS) || Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.HIGH_SURROGATES)) {
                                    i5 = 1;
                                } else {
                                    i4++;
                                }
                            } else {
                                i5 = i2;
                            }
                        }
                        z = true;
                        i6 = i5 ^ 1;
                    }
                    if (((Boolean) h1Var.getValue()).booleanValue() || !z3 || i3 == 0) {
                        if (((Boolean) h1Var.getValue()).booleanValue() || !z2 || i6 == 0) {
                            r7 = i2;
                        } else {
                            function1.invoke(str);
                        }
                        return Boolean.valueOf((boolean) r7);
                    }
                    function1.invoke(str);
                    r7 = z;
                    return Boolean.valueOf((boolean) r7);
                }
                i2 = 0;
                i3 = i2;
                if (z5) {
                    i6 = 1;
                    z = true;
                } else {
                    length = str.length();
                    i4 = i2;
                    while (true) {
                        if (i4 < length) {
                            unicodeBlockOf = Character.UnicodeBlock.of(str.charAt(i4));
                            if (Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.EMOTICONS)) {
                            }
                            i5 = 1;
                        } else {
                            i5 = i2;
                        }
                        i4++;
                    }
                    z = true;
                    i6 = i5 ^ 1;
                }
                if (((Boolean) h1Var.getValue()).booleanValue()) {
                    if (((Boolean) h1Var.getValue()).booleanValue()) {
                    }
                    r7 = i2;
                } else {
                    if (((Boolean) h1Var.getValue()).booleanValue()) {
                    }
                    r7 = i2;
                }
                return Boolean.valueOf((boolean) r7);
            default:
                g0 g0Var = (g0) obj5;
                String str2 = (String) obj4;
                in.swiggy.android.logging.error.a aVar2 = (in.swiggy.android.logging.error.a) obj3;
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                fVar.getClass();
                ArrayList arrayList3 = new ArrayList();
                HashMap map2 = new HashMap();
                map2.put(q.a(in.swiggy.android.tejas.feature.listing.cta.model.a.class), WidgetVariant.VARIANT_SEARCH);
                if (z3) {
                    map2.put(q.a(in.swiggy.android.tejas.feature.search.suggestions.model.f.class), WidgetVariant.VARIANT_DINEOUT_SEARCH);
                    map2.put(q.a(in.swiggy.android.tejas.feature.container.model.a.class), WidgetVariant.VARIANT_CONTAINER_SRP);
                } else if (z2) {
                    map2.put(q.a(in.swiggy.android.tejas.feature.search.suggestions.model.f.class), WidgetVariant.VARIANT_EVENTS_SEARCH);
                }
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
                    int i8 = 0;
                    boolean z6 = false;
                    ListingCardEntity listingCardEntity2 = null;
                    for (Object obj6 : ((l) hVar.c()).i()) {
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            a0.p();
                            throw null;
                        }
                        ListingCardEntity listingCardEntity3 = (ListingCardEntity) obj6;
                        String str3 = "null";
                        if (listingCardEntity3 instanceof in.swiggy.android.tejas.feature.listing.navigation.model.d) {
                            in.swiggy.android.tejas.feature.listing.navigation.model.d dVar = (in.swiggy.android.tejas.feature.listing.navigation.model.d) listingCardEntity3;
                            AnalyticsData analyticsData = dVar.getAnalyticsData();
                            if (analyticsData != null) {
                                RequestContextMetadata contextMetadata = dVar.getContextMetadata();
                                if (contextMetadata != null && (requestId3 = contextMetadata.getRequestId()) != null) {
                                    str3 = requestId3;
                                }
                                analyticsDataCopyWithExtraParams2 = analyticsData.copyWithExtraParams(str3, dVar.getWidgetId());
                            } else {
                                analyticsDataCopyWithExtraParams2 = null;
                            }
                            dVar.setAnalyticsData(analyticsDataCopyWithExtraParams2);
                            z6 = z4;
                            listingCardEntity2 = listingCardEntity3;
                            map = map2;
                        } else {
                            int i10 = z6 ? i8 - 1 : i8;
                            if (listingCardEntity3 instanceof RestaurantEntity) {
                                RestaurantEntity restaurantEntity = (RestaurantEntity) listingCardEntity3;
                                AnalyticsData analyticsData2 = restaurantEntity.getAnalyticsData();
                                if (analyticsData2 != null) {
                                    RequestContextMetadata contextMetadata2 = restaurantEntity.getContextMetadata();
                                    if (contextMetadata2 != null && (requestId2 = contextMetadata2.getRequestId()) != null) {
                                        str3 = requestId2;
                                    }
                                    analyticsDataCopyWithExtraParams = analyticsData2.copyWithExtraParams(str3, restaurantEntity.getWidgetId());
                                } else {
                                    analyticsDataCopyWithExtraParams = null;
                                }
                                restaurantEntity.setAnalyticsData(analyticsDataCopyWithExtraParams);
                            }
                            RequestContextMetadata contextMetadata3 = listingCardEntity3.getContextMetadata();
                            String str4 = "";
                            if (contextMetadata3 == null || (requestId = contextMetadata3.getRequestId()) == null) {
                                requestId = "";
                            }
                            g0Var.Q = requestId;
                            if (z3) {
                                businessLine = BusinessLine.Dineout;
                            } else if (z2) {
                                businessLine = BusinessLine.Events;
                            } else {
                                businessLine = g0Var.d2 ? BusinessLine.Gifting : BusinessLine.Food;
                            }
                            BusinessLine businessLine2 = businessLine;
                            dagger.a aVar3 = g0Var.I;
                            if (aVar3 == null) {
                                Intrinsics.l("viewModelFactory");
                                throw null;
                            }
                            Object obj7 = aVar3.get();
                            obj7.getClass();
                            in.swiggy.android.viewmodelfactoryutils.e eVar = (in.swiggy.android.viewmodelfactoryutils.e) obj7;
                            Throwable th2 = null;
                            Object objB = in.swiggy.android.viewmodelfactoryutils.e.b(eVar, i10, listingCardEntity3, arrayList3, map2, businessLine2, null, null, 96);
                            map = map2;
                            if (objB == null) {
                                dagger.a aVar4 = g0Var.J;
                                if (aVar4 == null) {
                                    Intrinsics.l("widgetRegistry");
                                    throw null;
                                }
                                objB = ((in.swiggy.android.listingkit.widgets.c) aVar4.get()).a(i8, businessLine2, listingCardEntity3, null, map, new c0(g0Var, 7));
                            }
                            if (objB != null) {
                                arrayList3.add(objB);
                            }
                            if (objB instanceof in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f) {
                                in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f fVar2 = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f) objB;
                                in.swiggy.android.tejas.feature.search.suggestions.model.f fVar3 = fVar2.f58703a;
                                in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW2 = fVar3.a().w();
                                if (eVarW2 != null && eVarW2.e() == z4 && ((eVarW = fVar3.a().w()) == null || (strD2 = eVarW.d()) == null || StringsKt.T(strD2) != z4)) {
                                    in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW3 = fVar3.a().w();
                                    if (eVarW3 != null && (strD = eVarW3.d()) != null) {
                                        str4 = strD;
                                    }
                                    g0Var.w.getClass();
                                    try {
                                        k kVar = Result.b;
                                        failure = Uri.parse(str4);
                                    } catch (Throwable th3) {
                                        k kVar2 = Result.b;
                                        failure = new Result.Failure(th3);
                                    }
                                    if (Result.a(failure) == null) {
                                        Uri uri = (Uri) failure;
                                        List<String> pathSegments = uri.getPathSegments();
                                        try {
                                            String queryParameter2 = uri.getQueryParameter("metaMap");
                                            if (queryParameter2 == null || (strDecode = URLDecoder.decode(queryParameter2, "UTF-8")) == null) {
                                                th = null;
                                                failure2 = null;
                                            } else {
                                                JSONObject jSONObject = new JSONObject(strDecode);
                                                Iterator<String> itKeys = jSONObject.keys();
                                                itKeys.getClass();
                                                kotlin.sequences.a aVarB = kotlin.sequences.q.b(itKeys);
                                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                for (Object obj8 : aVarB) {
                                                    th = th2;
                                                    try {
                                                        linkedHashMap.put(obj8, jSONObject.getString((String) obj8));
                                                        th2 = th;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        k kVar3 = Result.b;
                                                        failure2 = new Result.Failure(th);
                                                        thA = Result.a(failure2);
                                                        obj2 = failure2;
                                                        if (thA != null) {
                                                            obj2 = th;
                                                        }
                                                        Map map3 = (Map) obj2;
                                                        queryParameter = uri.getQueryParameter("excludeEntityIds");
                                                        if (queryParameter != null) {
                                                            arrayList2 = EmptyList.f87280a;
                                                        } else {
                                                            arrayList2 = EmptyList.f87280a;
                                                        }
                                                        in.swiggy.android.tejas.feature.restaurant.model.d dVar2 = new in.swiggy.android.tejas.feature.restaurant.model.d(null, null, null, null, null, null, null, false, null, uri.getQueryParameter("tags"), uri.getQueryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID), null, null, null, null, null, null, "BUSINESS_LINE_DINEOUT", map3, null, uri.getQueryParameter("trackingId"), null, null, null, null, null, false, null, false, null, arrayList2, null, null, null, null, null, -1075185153, 15);
                                                        pathSegments.getClass();
                                                        pair = new Pair(dVar2, CollectionsKt.W(0, pathSegments));
                                                        consumerSingleObserver = g0Var.V;
                                                        if (consumerSingleObserver != null) {
                                                            DisposableHelper.dispose(consumerSingleObserver);
                                                        }
                                                        r0 = g0Var.A;
                                                        if (r0 != 0) {
                                                            Intrinsics.l("searchManager");
                                                            throw th;
                                                        }
                                                        if (pair != null) {
                                                            r24 = (String) pair.b;
                                                        } else {
                                                            r24 = th;
                                                        }
                                                        double d2 = ((j) ((in.swiggy.koordinates.compass.impl.c) g0Var.s4()).f85010f.getValue()).f84864a.f85061a;
                                                        double d3 = ((j) ((in.swiggy.koordinates.compass.impl.c) g0Var.s4()).f85010f.getValue()).f84864a.b;
                                                        if (pair != null) {
                                                            r29 = (in.swiggy.android.tejas.feature.restaurant.model.d) pair.f87263a;
                                                        } else {
                                                            r29 = th;
                                                        }
                                                        io.reactivex.internal.operators.single.d dVar3 = new io.reactivex.internal.operators.single.d(r0.j(r24, d2, d3, r29).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0);
                                                        ConsumerSingleObserver consumerSingleObserver2 = new ConsumerSingleObserver(new z(5, new in.swiggy.android.orderdetails.viewmodel.account.c(14, g0Var, fVar2)), new z(6, new d0(fVar2, 1)));
                                                        dVar3.c(consumerSingleObserver2);
                                                        g0Var.V = consumerSingleObserver2;
                                                        arrayList3 = arrayList3;
                                                        map2 = map;
                                                        i8 = i9;
                                                        z4 = true;
                                                    }
                                                    break;
                                                }
                                                th = th2;
                                                failure2 = linkedHashMap;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            th = th2;
                                        }
                                        thA = Result.a(failure2);
                                        obj2 = failure2;
                                        if (thA != null) {
                                            obj2 = th;
                                        }
                                        Map map4 = (Map) obj2;
                                        queryParameter = uri.getQueryParameter("excludeEntityIds");
                                        if (queryParameter != null || (listSplit$default = StringsKt__StringsKt.split$default(queryParameter, new String[]{","}, false, 0, 6, null)) == null) {
                                            arrayList2 = EmptyList.f87280a;
                                        } else {
                                            List list = listSplit$default;
                                            ArrayList arrayList4 = new ArrayList(b0.q(list, 10));
                                            Iterator it = list.iterator();
                                            while (it.hasNext()) {
                                                arrayList4.add(StringsKt.u0((String) it.next()).toString());
                                            }
                                            arrayList2 = new ArrayList();
                                            for (Object obj9 : arrayList4) {
                                                if (((String) obj9).length() > 0) {
                                                    arrayList2.add(obj9);
                                                }
                                            }
                                        }
                                        in.swiggy.android.tejas.feature.restaurant.model.d dVar4 = new in.swiggy.android.tejas.feature.restaurant.model.d(null, null, null, null, null, null, null, false, null, uri.getQueryParameter("tags"), uri.getQueryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID), null, null, null, null, null, null, "BUSINESS_LINE_DINEOUT", map4, null, uri.getQueryParameter("trackingId"), null, null, null, null, null, false, null, false, null, arrayList2, null, null, null, null, null, -1075185153, 15);
                                        pathSegments.getClass();
                                        pair = new Pair(dVar4, CollectionsKt.W(0, pathSegments));
                                    } else {
                                        th = null;
                                        pair = null;
                                    }
                                    consumerSingleObserver = g0Var.V;
                                    if (consumerSingleObserver != null) {
                                        DisposableHelper.dispose(consumerSingleObserver);
                                    }
                                    r0 = g0Var.A;
                                    if (r0 != 0) {
                                        Intrinsics.l("searchManager");
                                        throw th;
                                    }
                                    if (pair != null) {
                                        r24 = (String) pair.b;
                                    } else {
                                        r24 = th;
                                    }
                                    double d4 = ((j) ((in.swiggy.koordinates.compass.impl.c) g0Var.s4()).f85010f.getValue()).f84864a.f85061a;
                                    double d5 = ((j) ((in.swiggy.koordinates.compass.impl.c) g0Var.s4()).f85010f.getValue()).f84864a.b;
                                    if (pair != null) {
                                        r29 = (in.swiggy.android.tejas.feature.restaurant.model.d) pair.f87263a;
                                    } else {
                                        r29 = th;
                                    }
                                    io.reactivex.internal.operators.single.d dVar5 = new io.reactivex.internal.operators.single.d(r0.j(r24, d4, d5, r29).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0);
                                    ConsumerSingleObserver consumerSingleObserver3 = new ConsumerSingleObserver(new z(5, new in.swiggy.android.orderdetails.viewmodel.account.c(14, g0Var, fVar2)), new z(6, new d0(fVar2, 1)));
                                    dVar5.c(consumerSingleObserver3);
                                    g0Var.V = consumerSingleObserver3;
                                    break;
                                }
                            }
                        }
                        arrayList3 = arrayList3;
                        map2 = map;
                        i8 = i9;
                        z4 = true;
                    }
                    ArrayList arrayList5 = arrayList3;
                    bVar = null;
                    if (z2) {
                        List listI = ((l) hVar.c()).i();
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj10 : listI) {
                            if (obj10 instanceof in.swiggy.android.tejas.feature.search.suggestions.model.f) {
                                arrayList6.add(obj10);
                            }
                        }
                        ArrayList arrayList7 = new ArrayList();
                        Iterator it2 = arrayList6.iterator();
                        while (it2.hasNext()) {
                            String strS = ((in.swiggy.android.tejas.feature.search.suggestions.model.f) it2.next()).a().s();
                            if (strS != null) {
                                arrayList7.add(strS);
                            }
                        }
                        String strB0 = CollectionsKt.b0(arrayList7, ",", null, null, null, 62);
                        Function2 function2 = g0Var.y;
                        if (function2 != null) {
                            function2.invoke(str2, strB0);
                        }
                    }
                    arrayList = arrayList5;
                    listingCardEntity = listingCardEntity2;
                } else {
                    bVar = null;
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        p.j();
                        return null;
                    }
                    arrayList = arrayList3;
                    arrayList.add(g0Var.u4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30), aVar2));
                    listingCardEntity = null;
                }
                in.swiggy.android.tejas.feature.listing.navigation.model.d dVar6 = (in.swiggy.android.tejas.feature.listing.navigation.model.d) listingCardEntity;
                g0Var.z4(arrayList, dVar6);
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = bVar;
                return new in.swiggy.android.searchkit.h(arrayList, bVar2, bVar2, dVar6);
        }
    }

    public /* synthetic */ c(boolean z, boolean z2, g0 g0Var, String str, in.swiggy.android.logging.error.a aVar) {
        this.b = z;
        this.f28213c = z2;
        this.f28214d = g0Var;
        this.f28215e = str;
        this.f28216f = aVar;
    }
}
