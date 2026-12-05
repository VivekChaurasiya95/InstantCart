package in.swiggy.android.compose.search.result;

import androidx.camera.camera2.internal.u1;
import androidx.compose.foundation.lazy.layout.r1;
import in.swiggy.android.commonapp.search.compose.result.q0;
import in.swiggy.android.commonapp.search.compose.result.r0;
import in.swiggy.android.compose.screen.host.eh;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.SearchResultDelegate$makeSearchApiCall$mappedResponse$1", f = "SearchResultDelegate.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/compose/search/result/c0;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/compose/search/result/c0;"}, k = 3, mv = {2, 2, 0})
final class SearchResultDelegate$makeSearchApiCall$mappedResponse$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super c0>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f36489a;
    public final /* synthetic */ b0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f36490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.staggeredgrid.t f36491d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultDelegate$makeSearchApiCall$mappedResponse$1(m mVar, b0 b0Var, v vVar, androidx.compose.foundation.lazy.staggeredgrid.t tVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f36489a = mVar;
        this.b = b0Var;
        this.f36490c = vVar;
        this.f36491d = tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchResultDelegate$makeSearchApiCall$mappedResponse$1(this.f36489a, this.b, this.f36490c, this.f36491d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultDelegate$makeSearchApiCall$mappedResponse$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:131:0x031a  */
    /* JADX WARN: Code duplicated, block: B:161:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:165:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:167:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:169:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:170:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:172:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:175:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:178:0x0401  */
    /* JADX WARN: Code duplicated, block: B:202:0x0462  */
    /* JADX WARN: Code duplicated, block: B:205:0x0467  */
    /* JADX WARN: Code duplicated, block: B:207:0x046d  */
    /* JADX WARN: Code duplicated, block: B:209:0x0473  */
    /* JADX WARN: Code duplicated, block: B:225:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:229:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:232:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:234:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:236:0x04da  */
    /* JADX WARN: Code duplicated, block: B:237:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:239:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:241:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:242:0x0501  */
    /* JADX WARN: Code duplicated, block: B:244:0x0505  */
    /* JADX WARN: Code duplicated, block: B:388:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:438:0x08ba  */
    /* JADX WARN: Code duplicated, block: B:441:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:446:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:449:0x08db  */
    /* JADX WARN: Code duplicated, block: B:450:0x08de  */
    /* JADX WARN: Code duplicated, block: B:452:0x08e1  */
    /* JADX WARN: Code duplicated, block: B:503:0x08d2 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [in.swiggy.android.tejas.feature.listing.facets.model.b] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3, types: [in.swiggy.android.compose.search.result.i0] */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3, types: [in.swiggy.android.compose.search.result.filters.i0] */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r26v1, types: [in.swiggy.android.compose.search.result.filters.i0] */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [in.swiggy.android.commonapp.search.compose.result.filters.m] */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r29v0, types: [in.swiggy.android.commonapp.search.compose.result.overlays.p] */
    /* JADX WARN: Type inference failed for: r32v1 */
    /* JADX WARN: Type inference failed for: r32v2, types: [in.swiggy.android.commonapp.search.compose.result.overlays.q] */
    /* JADX WARN: Type inference failed for: r32v3 */
    /* JADX WARN: Type inference failed for: r34v13 */
    /* JADX WARN: Type inference failed for: r34v14 */
    /* JADX WARN: Type inference failed for: r34v2 */
    /* JADX WARN: Type inference failed for: r34v3 */
    /* JADX WARN: Type inference failed for: r34v4 */
    /* JADX WARN: Type inference failed for: r34v6 */
    /* JADX WARN: Type inference failed for: r34v7, types: [in.swiggy.android.smart_filters.g] */
    /* JADX WARN: Type inference failed for: r35v0 */
    /* JADX WARN: Type inference failed for: r35v1, types: [in.swiggy.android.tejas.feature.listing.facets.model.b] */
    /* JADX WARN: Type inference failed for: r35v2 */
    /* JADX WARN: Type inference failed for: r36v0 */
    /* JADX WARN: Type inference failed for: r36v1, types: [in.swiggy.android.tejas.feature.listing.facets.model.b] */
    /* JADX WARN: Type inference failed for: r36v3 */
    /* JADX WARN: Type inference failed for: r39v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [in.swiggy.android.compose.search.result.filters.i0] */
    /* JADX WARN: Type inference failed for: r41v0, types: [in.swiggy.android.smart_filters.g] */
    /* JADX WARN: Type inference failed for: r43v2 */
    /* JADX WARN: Type inference failed for: r43v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r43v4 */
    /* JADX WARN: Type inference failed for: r44v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r47v0 */
    /* JADX WARN: Type inference failed for: r47v1, types: [in.swiggy.android.tejas.feature.listing.facets.model.b] */
    /* JADX WARN: Type inference failed for: r47v2 */
    /* JADX WARN: Type inference failed for: r51v3 */
    /* JADX WARN: Type inference failed for: r51v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r51v5 */
    /* JADX WARN: Type inference failed for: r53v0, types: [in.swiggy.android.smart_filters.g] */
    /* JADX WARN: Type inference failed for: r53v1 */
    /* JADX WARN: Type inference failed for: r53v2, types: [in.swiggy.android.compose.search.result.j0] */
    /* JADX WARN: Type inference failed for: r53v3 */
    /* JADX WARN: Type inference failed for: r5v23, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v43, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r8v44, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v20, types: [in.swiggy.android.tejas.feature.listing.facets.model.b] */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46, types: [in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v77, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v79 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v80 */
    /* JADX WARN: Type inference failed for: r9v9, types: [in.swiggy.android.tejas.feature.home.model.b] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        boolean z;
        ?? r34;
        ?? E;
        FilterUiType filterUiType;
        ?? D;
        ?? r35;
        in.swiggy.android.tejas.feature.listing.l lVar;
        ?? qVar;
        ?? title;
        ?? mVar;
        ?? r22;
        i0 i0Var;
        List listF;
        Object obj2;
        ?? r9;
        Iterator it;
        Object next;
        ?? arrayList;
        ?? r14;
        ?? arrayList2;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB;
        List listE;
        kotlinx.coroutines.flow.e0 e0Var;
        in.swiggy.android.compose.search.result.filters.h0 h0Var;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB2;
        Map mapC;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB3;
        List listE2;
        Object next2;
        Tab data;
        Object next3;
        TabEntity tabEntity;
        Tab data2;
        String id;
        Object next4;
        ?? arrayList3;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB4;
        List listE3;
        r1 r1Var;
        Map<String, String> extraParams;
        List list;
        FilterUiType filterUiType2;
        String str2;
        int i2;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar;
        Boolean boolValueOf;
        boolean z2;
        RequestContextMetadata contextMetadata;
        Map<String, String> metaData;
        AnalyticsData analyticsData;
        AnalyticsData restaurantAnalyticsData;
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar;
        String id2;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB5;
        List listE4;
        Object next5;
        Tab data3;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        List listD;
        boolean z3;
        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar2;
        String strI;
        Object next6;
        HighPriorityMetaData highPriorityMetaData;
        Map<String, String> context;
        i0 i0Var2;
        i0 i0Var3;
        HighPriorityMetaData highPriorityMetaData2;
        Object objPrevious;
        String id3;
        Object next7;
        String id4;
        Object next8;
        Tab data4;
        Tab data5;
        Tab data6;
        ?? j0Var;
        CTA ctaA;
        Collection collectionValues;
        eh ehVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        d0 d0Var = this.f36489a.f36918d;
        r0 r0Var = this.f36490c.f37168a;
        q0 q0Var = (q0) d0Var;
        q0Var.getClass();
        in.swiggy.android.tejas.feature.listing.l lVar2 = r0Var.f31690a;
        if (lVar2 == null) {
            return null;
        }
        List listI = lVar2.i();
        b0 b0Var = this.b;
        String str3 = b0Var.b;
        String str4 = b0Var.f36566i;
        String str5 = b0Var.f36559a;
        Map mapC2 = b0Var.t;
        if (mapC2 == null) {
            mapC2 = p0.c();
        }
        ArrayList arrayListR = kotlin.collections.b0.r(mapC2.values());
        ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(arrayListR, 10));
        Iterator it2 = arrayListR.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((in.swiggy.android.compose.search.result.filters.a0) it2.next()).f36667c);
        }
        String string = arrayList4.toString();
        Map map = b0Var.D;
        if (map == null || (collectionValues = map.values()) == null || (ehVar = (eh) CollectionsKt.firstOrNull(kotlin.collections.b0.r(collectionValues))) == null || (str = ehVar.b) == null || StringsKt.T(str)) {
            str = null;
        }
        FilterUiType filterUiType3 = q0Var.b;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ListBuilder listBuilderB = kotlin.collections.z.b();
        List list2 = listI;
        Iterator it3 = list2.iterator();
        Throwable th = null;
        int i3 = -1;
        ListingCardEntity listingCardEntity = null;
        ListingCardEntity listingCardEntity2 = null;
        ListingCardEntity listingCardEntity3 = null;
        ListingCardEntity listingCardEntity4 = null;
        Object tVar = null;
        a0 a0Var = null;
        in.swiggy.android.commonapp.search.compose.result.overlays.r rVar = null;
        String str6 = str3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (it3.hasNext()) {
            Object next9 = it3.next();
            int i8 = i4 + 1;
            if (i4 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            ListingCardEntity listingCardEntity5 = (ListingCardEntity) next9;
            if (a0Var == null && (listingCardEntity5 instanceof in.swiggy.android.tejas.feature.listing.redirect.model.a) && (ctaA = ((in.swiggy.android.tejas.feature.listing.redirect.model.a) listingCardEntity5).a().a()) != null) {
                a0Var = new a0(ctaA.getType(), ctaA.getLink());
            }
            if (listingCardEntity5 instanceof in.swiggy.android.tejas.feature.listing.navigation.model.d) {
                in.swiggy.android.tejas.feature.listing.navigation.model.d dVar2 = (in.swiggy.android.tejas.feature.listing.navigation.model.d) listingCardEntity5;
                List listE5 = dVar2.b().e();
                filterUiType2 = filterUiType3;
                list = list2;
                ArrayList arrayList5 = new ArrayList(kotlin.collections.b0.q(listE5, 10));
                Iterator it4 = listE5.iterator();
                int i9 = 0;
                while (it4.hasNext()) {
                    Object next10 = it4.next();
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        kotlin.collections.a0.p();
                        throw th;
                    }
                    TabEntity tabEntity2 = (TabEntity) next10;
                    String id5 = tabEntity2.getData().getId();
                    String title2 = tabEntity2.getData().getTitle();
                    Iterator it5 = it4;
                    TextColor textColorB = q0.b(tabEntity2.getData(), true);
                    TextColor textColorB2 = q0.b(tabEntity2.getData(), false);
                    RequestContextMetadata contextMetadata2 = tabEntity2.getContextMetadata();
                    ?? requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : th;
                    String widgetId = tabEntity2.getWidgetId();
                    AnalyticsData analyticsData2 = tabEntity2.getAnalyticsData();
                    if (analyticsData2 != null) {
                        String screenName = analyticsData2.getScreenName();
                        String value = analyticsData2.getValue();
                        String context2 = analyticsData2.getContext();
                        String impressionObjectName = analyticsData2.getImpressionObjectName();
                        String clickObjectName = analyticsData2.getClickObjectName();
                        Map<String, String> extraData = analyticsData2.getExtraData();
                        j0Var = new j0(screenName, value, context2, impressionObjectName, clickObjectName, i10, extraData != null ? p0.o(extraData) : th);
                    } else {
                        j0Var = th;
                    }
                    arrayList5.add(new h0(id5, title2, textColorB, textColorB2, requestId, widgetId, j0Var));
                    it4 = it5;
                    i9 = i10;
                }
                if (arrayList5.size() == 2) {
                    ArrayList arrayList6 = new ArrayList(kotlin.collections.b0.q(arrayList5, 10));
                    Iterator it6 = arrayList5.iterator();
                    while (it6.hasNext()) {
                        arrayList6.add(((h0) it6.next()).f36880a);
                    }
                    if (Intrinsics.e(CollectionsKt.I0(arrayList6), kotlin.collections.x.U(new String[]{in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID, in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID}))) {
                        List listE6 = dVar2.b().e();
                        ListIterator listIterator = listE6.listIterator(listE6.size());
                        do {
                            if (!listIterator.hasPrevious()) {
                                objPrevious = th;
                                break;
                            }
                            objPrevious = listIterator.previous();
                        } while (!((TabEntity) objPrevious).getData().isSelected());
                        TabEntity tabEntity3 = (TabEntity) objPrevious;
                        if (tabEntity3 == null || (data6 = tabEntity3.getData()) == null || (id3 = data6.getId()) == null) {
                            id3 = ((h0) CollectionsKt.U(arrayList5)).f36880a;
                        }
                        String str7 = id3;
                        boolean zB = dVar2.b().b();
                        RequestContextMetadata contextMetadata3 = dVar2.getContextMetadata();
                        String requestId2 = contextMetadata3 == null ? str4 : contextMetadata3.getRequestId();
                        String widgetId2 = dVar2.getWidgetId();
                        Map mapO = p0.o(dVar2.b().c());
                        Iterator it7 = dVar2.b().e().iterator();
                        do {
                            if (!it7.hasNext()) {
                                next7 = th;
                                break;
                            }
                            next7 = it7.next();
                        } while (!((TabEntity) next7).getData().isSelected());
                        TabEntity tabEntity4 = (TabEntity) next7;
                        if (tabEntity4 == null || (data5 = tabEntity4.getData()) == null || (id4 = data5.getId()) == null) {
                            id4 = ((h0) CollectionsKt.U(arrayList5)).f36880a;
                        }
                        String str8 = id4;
                        Iterator it8 = dVar2.b().e().iterator();
                        do {
                            if (!it8.hasNext()) {
                                next8 = th;
                                break;
                            }
                            next8 = it8.next();
                        } while (!((TabEntity) next8).getData().isSelected());
                        TabEntity tabEntity5 = (TabEntity) next8;
                        Object id6 = (tabEntity5 == null || (data4 = tabEntity5.getData()) == null) ? th : data4.getId();
                        if (id6 == null) {
                            id6 = "";
                        }
                        tVar = new androidx.compose.foundation.lazy.staggeredgrid.t(arrayList5, str7, zB, requestId2, widgetId2, mapO, str8, id6);
                    } else {
                        tVar = th;
                    }
                } else {
                    tVar = th;
                }
                if (tVar != null) {
                    RequestContextMetadata contextMetadata4 = dVar2.getContextMetadata();
                    if (contextMetadata4 == null || (highPriorityMetaData2 = contextMetadata4.getHighPriorityMetaData()) == null) {
                        i0Var3 = null;
                    } else {
                        Map mapO2 = p0.o(highPriorityMetaData2.getContext());
                        Map mapO3 = p0.o(highPriorityMetaData2.getExtraParams());
                        i0Var3 = new i0(mapO2, th, mapO3);
                        if (mapO2.isEmpty() && mapO3.isEmpty()) {
                            i0Var3 = null;
                        }
                    }
                    i0Var2 = i0Var3;
                } else {
                    i0Var2 = null;
                }
                ref$ObjectRef.f87429a = i0Var2;
                String id7 = str3;
                for (TabEntity tabEntity6 : dVar2.b().e()) {
                    if (tabEntity6.getData().isSelected()) {
                        id7 = tabEntity6.getData().getId();
                    }
                }
                listingCardEntity4 = listingCardEntity5;
                str2 = id7;
                i5 = 1;
            } else {
                list = list2;
                filterUiType2 = filterUiType3;
                if (listingCardEntity5 instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                    in.swiggy.android.tejas.feature.listing.facets.model.b bVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity5;
                    if (!bVar3.a().p() || bVar3.a().o() == UIType.SWIGGY_AI) {
                        if (bVar3.a().o() != UIType.SWIGGY_AI) {
                            List listL = bVar3.a().l();
                            if (listL != null) {
                                Iterator it9 = listL.iterator();
                                do {
                                    if (!it9.hasNext()) {
                                        next6 = null;
                                        break;
                                    }
                                    next6 = it9.next();
                                } while (!((in.swiggy.android.tejas.feature.listing.facets.model.n) next6).h());
                                in.swiggy.android.tejas.feature.listing.facets.model.n nVar = (in.swiggy.android.tejas.feature.listing.facets.model.n) next6;
                                if (nVar != null) {
                                    strI = nVar.i();
                                } else {
                                    strI = null;
                                }
                            } else {
                                strI = null;
                            }
                            ref$ObjectRef2.f87429a = strI;
                            listingCardEntity = listingCardEntity5;
                        } else {
                            listingCardEntity2 = listingCardEntity5;
                        }
                        listingCardEntity3 = listingCardEntity5;
                        str2 = str6;
                        i6 = 1;
                    } else if (listingCardEntity5 instanceof in.swiggy.android.tejas.feature.listing.presearchquery.model.b) {
                        bVar2 = (in.swiggy.android.tejas.feature.listing.presearchquery.model.b) listingCardEntity5;
                        if (bVar2.a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_PREDICTED_SEARCHES) {
                            str2 = str6;
                            rVar = new in.swiggy.android.commonapp.search.compose.result.overlays.r(bVar2, str2);
                            i7 = 1;
                        } else {
                            str2 = str6;
                            if (Intrinsics.e(str2, in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID) || !listingCardEntity5.getIsMenuVisitable()) {
                                i2 = ((i4 - i5) - i6) - i7;
                            } else {
                                i3++;
                                i2 = i3;
                            }
                            bVar = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity2;
                            if (bVar != null || (aVarA = bVar.a()) == null || (listD = aVarA.d()) == null) {
                                boolValueOf = null;
                            } else {
                                List list3 = listD;
                                if ((list3 instanceof Collection) && list3.isEmpty()) {
                                    z3 = false;
                                    break;
                                }
                                Iterator it10 = list3.iterator();
                                while (true) {
                                    if (!it10.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    List listE7 = ((in.swiggy.android.tejas.feature.listing.facets.model.e) it10.next()).e();
                                    if (!(listE7 instanceof Collection) || !listE7.isEmpty()) {
                                        Iterator it11 = listE7.iterator();
                                        while (it11.hasNext()) {
                                            if (((in.swiggy.android.tejas.feature.listing.facets.model.d) it11.next()).a().getSelected()) {
                                                z3 = true;
                                                break;
                                            }
                                        }
                                    }
                                }
                                boolValueOf = Boolean.valueOf(z3);
                            }
                            if (listingCardEntity5 instanceof in.swiggy.android.tejas.feature.listing.collection.model.f) {
                                if (!Intrinsics.e(str3, in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID)) {
                                    dVar = (in.swiggy.android.tejas.feature.listing.navigation.model.d) listingCardEntity4;
                                    if (dVar != null || (cVarB5 = dVar.b()) == null || (listE4 = cVarB5.e()) == null) {
                                        id2 = null;
                                    } else {
                                        Iterator it12 = listE4.iterator();
                                        do {
                                            if (!it12.hasNext()) {
                                                next5 = null;
                                                break;
                                            }
                                            next5 = it12.next();
                                        } while (!((TabEntity) next5).getData().isSelected());
                                        TabEntity tabEntity7 = (TabEntity) next5;
                                        if (tabEntity7 == null || (data3 = tabEntity7.getData()) == null) {
                                            id2 = null;
                                        } else {
                                            id2 = data3.getId();
                                        }
                                    }
                                    if (Intrinsics.e(id2, in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID)) {
                                        z2 = false;
                                    }
                                }
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            listBuilderB.add(new e0(i2, new u1(listingCardEntity5, z2, boolValueOf)));
                            if (str != null) {
                                if (listingCardEntity5 instanceof RIGEntity) {
                                    restaurantAnalyticsData = ((RIGEntity) listingCardEntity5).getData().getRestaurantAnalyticsData();
                                    if (restaurantAnalyticsData != null) {
                                        restaurantAnalyticsData.addExtraParam(new Pair("guided_search_selected_label", str));
                                    }
                                } else if (listingCardEntity5 instanceof RestaurantEntity) {
                                    analyticsData = ((RestaurantEntity) listingCardEntity5).getAnalyticsData();
                                    if (analyticsData != null) {
                                        analyticsData.addExtraParam(new Pair("guided_search_selected_label", str));
                                    }
                                } else if ((listingCardEntity5 instanceof GridEntity) && (contextMetadata = ((GridEntity) listingCardEntity5).getContextMetadata()) != null && (metaData = contextMetadata.getMetaData()) != null) {
                                    metaData.put("guided_search_selected_label", str);
                                }
                            }
                        }
                    } else {
                        str2 = str6;
                        if (Intrinsics.e(str2, in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID)) {
                            i2 = ((i4 - i5) - i6) - i7;
                        } else {
                            i2 = ((i4 - i5) - i6) - i7;
                        }
                        bVar = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity2;
                        if (bVar != null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = null;
                        }
                        if (listingCardEntity5 instanceof in.swiggy.android.tejas.feature.listing.collection.model.f) {
                            z2 = false;
                        } else {
                            if (!Intrinsics.e(str3, in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID)) {
                                dVar = (in.swiggy.android.tejas.feature.listing.navigation.model.d) listingCardEntity4;
                                if (dVar != null) {
                                    id2 = null;
                                } else {
                                    id2 = null;
                                }
                                if (Intrinsics.e(id2, in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID)) {
                                    z2 = false;
                                }
                            }
                            z2 = true;
                        }
                        listBuilderB.add(new e0(i2, new u1(listingCardEntity5, z2, boolValueOf)));
                        if (str != null) {
                            if (listingCardEntity5 instanceof RIGEntity) {
                                restaurantAnalyticsData = ((RIGEntity) listingCardEntity5).getData().getRestaurantAnalyticsData();
                                if (restaurantAnalyticsData != null) {
                                    restaurantAnalyticsData.addExtraParam(new Pair("guided_search_selected_label", str));
                                }
                            } else if (listingCardEntity5 instanceof RestaurantEntity) {
                                analyticsData = ((RestaurantEntity) listingCardEntity5).getAnalyticsData();
                                if (analyticsData != null) {
                                    analyticsData.addExtraParam(new Pair("guided_search_selected_label", str));
                                }
                            } else if (listingCardEntity5 instanceof GridEntity) {
                                metaData.put("guided_search_selected_label", str);
                            }
                        }
                    }
                } else if (listingCardEntity5 instanceof in.swiggy.android.tejas.feature.listing.presearchquery.model.b) {
                    bVar2 = (in.swiggy.android.tejas.feature.listing.presearchquery.model.b) listingCardEntity5;
                    if (bVar2.a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_PREDICTED_SEARCHES) {
                        str2 = str6;
                        rVar = new in.swiggy.android.commonapp.search.compose.result.overlays.r(bVar2, str2);
                        i7 = 1;
                    } else {
                        str2 = str6;
                        if (Intrinsics.e(str2, in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID)) {
                            i2 = ((i4 - i5) - i6) - i7;
                        } else {
                            i2 = ((i4 - i5) - i6) - i7;
                        }
                        bVar = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity2;
                        if (bVar != null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = null;
                        }
                        if (listingCardEntity5 instanceof in.swiggy.android.tejas.feature.listing.collection.model.f) {
                            z2 = false;
                        } else {
                            if (!Intrinsics.e(str3, in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID)) {
                                dVar = (in.swiggy.android.tejas.feature.listing.navigation.model.d) listingCardEntity4;
                                if (dVar != null) {
                                    id2 = null;
                                } else {
                                    id2 = null;
                                }
                                if (Intrinsics.e(id2, in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID)) {
                                    z2 = false;
                                }
                            }
                            z2 = true;
                        }
                        listBuilderB.add(new e0(i2, new u1(listingCardEntity5, z2, boolValueOf)));
                        if (str != null) {
                            if (listingCardEntity5 instanceof RIGEntity) {
                                restaurantAnalyticsData = ((RIGEntity) listingCardEntity5).getData().getRestaurantAnalyticsData();
                                if (restaurantAnalyticsData != null) {
                                    restaurantAnalyticsData.addExtraParam(new Pair("guided_search_selected_label", str));
                                }
                            } else if (listingCardEntity5 instanceof RestaurantEntity) {
                                analyticsData = ((RestaurantEntity) listingCardEntity5).getAnalyticsData();
                                if (analyticsData != null) {
                                    analyticsData.addExtraParam(new Pair("guided_search_selected_label", str));
                                }
                            } else if (listingCardEntity5 instanceof GridEntity) {
                                metaData.put("guided_search_selected_label", str);
                            }
                        }
                    }
                } else {
                    str2 = str6;
                    if (Intrinsics.e(str2, in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID)) {
                        i2 = ((i4 - i5) - i6) - i7;
                    } else {
                        i2 = ((i4 - i5) - i6) - i7;
                    }
                    bVar = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity2;
                    if (bVar != null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = null;
                    }
                    if (listingCardEntity5 instanceof in.swiggy.android.tejas.feature.listing.collection.model.f) {
                        z2 = false;
                    } else {
                        if (!Intrinsics.e(str3, in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID)) {
                            dVar = (in.swiggy.android.tejas.feature.listing.navigation.model.d) listingCardEntity4;
                            if (dVar != null) {
                                id2 = null;
                            } else {
                                id2 = null;
                            }
                            if (Intrinsics.e(id2, in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID)) {
                                z2 = false;
                            }
                        }
                        z2 = true;
                    }
                    listBuilderB.add(new e0(i2, new u1(listingCardEntity5, z2, boolValueOf)));
                    if (str != null) {
                        if (listingCardEntity5 instanceof RIGEntity) {
                            restaurantAnalyticsData = ((RIGEntity) listingCardEntity5).getData().getRestaurantAnalyticsData();
                            if (restaurantAnalyticsData != null) {
                                restaurantAnalyticsData.addExtraParam(new Pair("guided_search_selected_label", str));
                            }
                        } else if (listingCardEntity5 instanceof RestaurantEntity) {
                            analyticsData = ((RestaurantEntity) listingCardEntity5).getAnalyticsData();
                            if (analyticsData != null) {
                                analyticsData.addExtraParam(new Pair("guided_search_selected_label", str));
                            }
                        } else if (listingCardEntity5 instanceof GridEntity) {
                            metaData.put("guided_search_selected_label", str);
                        }
                    }
                }
            }
            RequestContextMetadata contextMetadata5 = listingCardEntity5.getContextMetadata();
            if (contextMetadata5 != null && (highPriorityMetaData = contextMetadata5.getHighPriorityMetaData()) != null && (context = highPriorityMetaData.getContext()) != null) {
                context.put("query", str5);
                context.put("queryUniqueId", str4);
                context.put("currentTab", str2);
            }
            str6 = str2;
            i4 = i8;
            lVar2 = lVar2;
            filterUiType3 = filterUiType2;
            it3 = it3;
            list2 = list;
            th = null;
        }
        Object pVar = th;
        in.swiggy.android.tejas.feature.listing.l lVar3 = lVar2;
        List list4 = list2;
        FilterUiType filterUiType4 = filterUiType3;
        ListBuilder listBuilderA = kotlin.collections.z.a(listBuilderB);
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar4 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
        ?? A = bVar4 != null ? q0.a(bVar4, string) : pVar;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar5 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity2;
        ?? A2 = bVar5 != null ? q0.a(bVar5, string) : pVar;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar6 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity3;
        if (bVar6 != null) {
            RequestContextMetadata contextMetadata6 = q0.a(bVar6, string).getContextMetadata();
            ?? highPriorityMetaData3 = contextMetadata6 != null ? contextMetadata6.getHighPriorityMetaData() : pVar;
            if (highPriorityMetaData3 != 0 && (extraParams = highPriorityMetaData3.getExtraParams()) != null) {
                extraParams.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.DISCOUNT_TAGS);
                extraParams.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.SLA_VALUES);
                extraParams.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.LM);
            }
            in.swiggy.android.commonapp.search.compose.result.veg.b bVar7 = q0Var.f31686d;
            if (!bVar7.b && (r1Var = bVar7.f31708h.f61590e) != null) {
                r1Var.f4070d = highPriorityMetaData3;
            }
        }
        in.swiggy.android.smart_filters.g gVar = new in.swiggy.android.smart_filters.g();
        str5.getClass();
        gVar.b = str5;
        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
            Iterator it13 = list4.iterator();
            while (true) {
                if (!it13.hasNext()) {
                    z = false;
                    break;
                }
                ListingCardEntity listingCardEntity6 = (ListingCardEntity) it13.next();
                if ((listingCardEntity6 instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) && ((in.swiggy.android.tejas.feature.home.model.primaryfilter.d) listingCardEntity6).a().d()) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        androidx.compose.foundation.lazy.staggeredgrid.t tVar2 = this.f36491d;
        if (A2 != 0) {
            Pair pair = new Pair(ref$ObjectRef2.f87429a, string);
            in.swiggy.android.tejas.feature.listing.navigation.model.d dVar3 = (in.swiggy.android.tejas.feature.listing.navigation.model.d) listingCardEntity4;
            if (dVar3 == null || (cVarB4 = dVar3.b()) == null || (listE3 = cVarB4.e()) == null) {
                if (tVar2 != null) {
                    ArrayList arrayList7 = (ArrayList) tVar2.b;
                    arrayList3 = new ArrayList(kotlin.collections.b0.q(arrayList7, 10));
                    Iterator it14 = arrayList7.iterator();
                    while (it14.hasNext()) {
                        arrayList3.add(((h0) it14.next()).f36880a);
                    }
                } else {
                    arrayList3 = pVar;
                }
                if (arrayList3 == 0) {
                    arrayList3 = EmptyList.f87280a;
                }
            } else {
                List list5 = listE3;
                arrayList3 = new ArrayList(kotlin.collections.b0.q(list5, 10));
                Iterator it15 = list5.iterator();
                while (it15.hasNext()) {
                    arrayList3.add(((TabEntity) it15.next()).getData().getId());
                }
            }
            ?? r36 = gVar;
            E = r36.e(A, A2, "explore", pair, arrayList3, "");
            r34 = r36;
        } else {
            r34 = gVar;
            E = pVar;
        }
        if (A != 0) {
            filterUiType = filterUiType4;
            ?? r41 = r34;
            r35 = r41;
            D = in.swiggy.android.commonapp.search.compose.result.filters.b.d(q0Var.f31684a, A, null, q0Var.f31685c, filterUiType == FilterUiType.New, false, listingCardEntity2 != null, r41, false, 806);
        } else {
            filterUiType = filterUiType4;
            D = pVar;
            r35 = r34;
        }
        ?? D2 = E != 0 ? in.swiggy.android.commonapp.search.compose.result.filters.b.d(q0Var.f31684a, E, null, q0Var.f31685c, filterUiType == FilterUiType.New, listingCardEntity != null, false, r35, false, 836) : pVar;
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar4 = (in.swiggy.android.tejas.feature.listing.navigation.model.d) listingCardEntity4;
        if (dVar4 != null) {
            if (StringsKt.T(str3)) {
                Iterator it16 = dVar4.b().e().iterator();
                do {
                    if (!it16.hasNext()) {
                        next3 = pVar;
                        break;
                    }
                    next3 = it16.next();
                } while (!((TabEntity) next3).getData().isSelected());
                tabEntity = (TabEntity) next3;
            } else {
                Iterator it17 = dVar4.b().e().iterator();
                do {
                    if (!it17.hasNext()) {
                        next4 = pVar;
                        break;
                    }
                    next4 = it17.next();
                } while (!Intrinsics.e(((TabEntity) next4).getData().getId(), str3));
                tabEntity = (TabEntity) next4;
            }
            qVar = new in.swiggy.android.commonapp.search.compose.result.overlays.q(dVar4.b().a(), (tabEntity == null || (data2 = tabEntity.getData()) == null || (id = data2.getId()) == null || !id.equalsIgnoreCase(MarketPlaces.DINEOUT.getMarketplace().getBusinessLineId())) ? false : true);
            lVar = lVar3;
        } else {
            lVar = lVar3;
            qVar = pVar;
        }
        if (dVar4 == null || (cVarB3 = dVar4.b()) == null || (listE2 = cVarB3.e()) == null) {
            title = pVar;
        } else {
            Iterator it18 = listE2.iterator();
            do {
                if (!it18.hasNext()) {
                    next2 = pVar;
                    break;
                }
                next2 = it18.next();
            } while (!((TabEntity) next2).getData().isSelected());
            TabEntity tabEntity8 = (TabEntity) next2;
            if (tabEntity8 == null || (data = tabEntity8.getData()) == null) {
                title = pVar;
            } else {
                title = data.getTitle();
            }
        }
        ?? O = (dVar4 == null || (cVarB2 = dVar4.b()) == null || (mapC = cVarB2.c()) == null) ? pVar : p0.o(mapC);
        if (E != 0) {
            boolean z4 = (D2 == 0 || (e0Var = D2.f36747i) == null || (h0Var = (in.swiggy.android.compose.search.result.filters.h0) e0Var.f87960a.getValue()) == null || !h0Var.f36734j) ? false : true;
            String str9 = (String) ref$ObjectRef2.f87429a;
            if (dVar4 == 0 || (cVarB = dVar4.b()) == null || (listE = cVarB.e()) == null) {
                if (tVar2 != null) {
                    ArrayList arrayList8 = (ArrayList) tVar2.b;
                    arrayList = new ArrayList(kotlin.collections.b0.q(arrayList8, 10));
                    Iterator it19 = arrayList8.iterator();
                    while (it19.hasNext()) {
                        arrayList.add(((h0) it19.next()).f36880a);
                    }
                } else {
                    arrayList = pVar;
                }
                if (arrayList == 0) {
                    arrayList2 = EmptyList.f87280a;
                } else {
                    r14 = arrayList;
                }
                mVar = new in.swiggy.android.commonapp.search.compose.result.filters.m(A, E, z4, str5, str9, r14);
            } else {
                List list6 = listE;
                arrayList2 = new ArrayList(kotlin.collections.b0.q(list6, 10));
                Iterator it20 = list6.iterator();
                while (it20.hasNext()) {
                    arrayList2.add(((TabEntity) it20.next()).getData().getId());
                }
            }
            r14 = arrayList2;
            mVar = new in.swiggy.android.commonapp.search.compose.result.filters.m(A, E, z4, str5, str9, r14);
        } else {
            mVar = pVar;
        }
        i0 i0Var4 = (i0) ref$ObjectRef.f87429a;
        Object obj3 = ref$ObjectRef2.f87429a;
        if (i0Var4 == null) {
            String str10 = (String) obj3;
            if (str10 != null) {
                i0Var = new i0(p0.c(), str10, p0.c());
            } else {
                r22 = pVar;
            }
            listBuilderA.getClass();
            in.swiggy.android.compose.mrocart.a aVar = (in.swiggy.android.compose.mrocart.a) q0Var.f31687e.invoke(lVar.f());
            listF = lVar.f();
            if (listF != null) {
                it = listF.iterator();
                do {
                    if (it.hasNext()) {
                        next = pVar;
                        break;
                    }
                    next = it.next();
                } while (!(((HomeConfig) next) instanceof in.swiggy.android.tejas.feature.home.model.b));
                obj2 = (HomeConfig) next;
            } else {
                obj2 = pVar;
            }
            if (obj2 instanceof in.swiggy.android.tejas.feature.home.model.b) {
                r9 = (in.swiggy.android.tejas.feature.home.model.b) obj2;
            } else {
                r9 = pVar;
            }
            if (r9 != 0) {
                pVar = new in.swiggy.android.commonapp.search.compose.result.overlays.p(r9);
            }
            aVar.getClass();
            return new c0(listBuilderA, tVar, r22, title, O, D, D2, z, mVar, pVar, a0Var, rVar, qVar, aVar);
        }
        Map map2 = i0Var4.f36889a;
        Map map3 = i0Var4.b;
        map2.getClass();
        map3.getClass();
        i0Var = new i0(map2, (String) obj3, map3);
        r22 = i0Var;
        listBuilderA.getClass();
        in.swiggy.android.compose.mrocart.a aVar2 = (in.swiggy.android.compose.mrocart.a) q0Var.f31687e.invoke(lVar.f());
        listF = lVar.f();
        if (listF != null) {
            it = listF.iterator();
            do {
                if (it.hasNext()) {
                    next = pVar;
                    break;
                }
                next = it.next();
            } while (!(((HomeConfig) next) instanceof in.swiggy.android.tejas.feature.home.model.b));
            obj2 = (HomeConfig) next;
        } else {
            obj2 = pVar;
        }
        if (obj2 instanceof in.swiggy.android.tejas.feature.home.model.b) {
            r9 = (in.swiggy.android.tejas.feature.home.model.b) obj2;
        } else {
            r9 = pVar;
        }
        if (r9 != 0) {
            pVar = new in.swiggy.android.commonapp.search.compose.result.overlays.p(r9);
        }
        aVar2.getClass();
        return new c0(listBuilderA, tVar, r22, title, O, D, D2, z, mVar, pVar, a0Var, rVar, qVar, aVar2);
    }
}
