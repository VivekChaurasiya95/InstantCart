package in.swiggy.android.commonapp.search.compose.result;

import androidx.camera.camera2.internal.u1;
import com.google.common.collect.ImmutableSet;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.compose.screen.host.r1;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisabledInfo;
import in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.factory.a f31481a;
    public final in.swiggy.android.widget.rig.compose.factory.m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.restaurant.collection.header.compose.factory.b f31482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f31483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f31484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f31485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b2 f31486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f31487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Set f31488i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.filters.b f31489j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final FilterUiType f31490k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a f31491l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.smart_filters.f f31492m;
    public final io.reactivex.internal.disposables.a n;
    public final in.swiggy.android.analytics.interfaces.a o;
    public in.swiggy.android.tejas.feature.home.model.primaryfilter.d p;
    public final LinkedHashMap q;
    public final LinkedHashMap r;

    public d0(Set set, in.swiggy.android.widget.compose.factory.a aVar, in.swiggy.android.widget.rig.compose.factory.m mVar, in.swiggy.android.widget.restaurant.collection.header.compose.factory.b bVar, p pVar, in.swiggy.android.analytics.newrelic.b bVar2, t tVar, Set set2, b2 b2Var, boolean z, ImmutableSet immutableSet, in.swiggy.android.commonapp.search.compose.result.filters.b bVar3, FilterUiType filterUiType, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar2, in.swiggy.android.smart_filters.f fVar, io.reactivex.internal.disposables.a aVar3, in.swiggy.android.analytics.interfaces.a aVar4) {
        aVar.getClass();
        pVar.getClass();
        bVar2.getClass();
        tVar.getClass();
        set2.getClass();
        b2Var.getClass();
        immutableSet.getClass();
        bVar3.getClass();
        fVar.getClass();
        aVar3.getClass();
        aVar4.getClass();
        this.f31481a = aVar;
        this.b = mVar;
        this.f31482c = bVar;
        this.f31483d = pVar;
        this.f31484e = bVar2;
        this.f31485f = tVar;
        this.f31486g = b2Var;
        this.f31487h = z;
        this.f31488i = immutableSet;
        this.f31489j = bVar3;
        this.f31490k = filterUiType;
        this.f31491l = aVar2;
        this.f31492m = fVar;
        this.n = aVar3;
        this.o = aVar4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : set) {
            kotlin.jvm.internal.f fVar2 = ((f0) obj).b;
            Object arrayList = linkedHashMap.get(fVar2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(fVar2, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.q = linkedHashMap;
        ArrayList<Pair> arrayList2 = new ArrayList();
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            in.swiggy.android.widget.compose.kit.f fVar3 = (in.swiggy.android.widget.compose.kit.f) it.next();
            Set setA = fVar3.a();
            ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(setA, 10));
            Iterator it2 = setA.iterator();
            while (it2.hasNext()) {
                arrayList3.add(new Pair((kotlin.reflect.c) it2.next(), fVar3));
            }
            kotlin.collections.f0.u(arrayList3, arrayList2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Pair pair : arrayList2) {
            kotlin.reflect.c cVar = (kotlin.reflect.c) pair.f87263a;
            Object arrayList4 = linkedHashMap2.get(cVar);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap2.put(cVar, arrayList4);
            }
            ((List) arrayList4).add((in.swiggy.android.widget.compose.kit.f) pair.b);
        }
        this.r = linkedHashMap2;
    }

    public static in.swiggy.android.compose.search.result.x d(d0 d0Var, List list, in.swiggy.android.compose.search.result.b0 b0Var, String str, Map map, List list2, List list3, List list4, Function1 function1, in.swiggy.android.commonapp.navigator.a aVar, Function2 function2, Function2 function3, Function0 function0, kotlinx.coroutines.d0 d0Var2, Function0 function4, int i2) {
        Boolean bool = Boolean.FALSE;
        u0 u0Var = (i2 & 256) != 0 ? in.swiggy.android.widget.compose.kit.r.b : aVar;
        Function2 yfVar = (i2 & 512) != 0 ? new yf(3) : function2;
        Function2 yfVar2 = (i2 & 1024) != 0 ? new yf(4) : function3;
        Function0 r1Var = (i2 & Barcode.FORMAT_PDF417) != 0 ? new r1(28) : function0;
        if ((i2 & 8192) != 0) {
            bool = null;
        }
        return d0Var.c(list, b0Var, str, map, list2, list3, list4, function1, u0Var, yfVar, yfVar2, r1Var, d0Var2, bool, function4);
    }

    public static boolean e(ListingCardEntity listingCardEntity) {
        if (listingCardEntity instanceof RestaurantEntity) {
            return true;
        }
        if (!(listingCardEntity instanceof RIGEntity)) {
            return false;
        }
        RIGEntity rIGEntity = (RIGEntity) listingCardEntity;
        return rIGEntity.getIsPartOfRdgCollection() || rIGEntity.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_BIG_CARD;
    }

    public static boolean f(ListingCardEntity listingCardEntity) {
        RestaurantDisabledInfo restaurantDisabledInfo;
        if (listingCardEntity != null && e(listingCardEntity)) {
            if (listingCardEntity instanceof RestaurantEntity) {
                RestaurantDisabledInfo restaurantDisabledInfo2 = ((RestaurantEntity) listingCardEntity).getData().disabledInfo;
                if (restaurantDisabledInfo2 == null || !restaurantDisabledInfo2.getIsDisabled()) {
                    return false;
                }
            } else {
                if (!(listingCardEntity instanceof RIGEntity)) {
                    return false;
                }
                RIGEntity rIGEntity = (RIGEntity) listingCardEntity;
                if (rIGEntity.getData().getDishGroupViewType() != DishGroupViewType.DISH_GROUP_VIEW_TYPE_BIG_CARD || (restaurantDisabledInfo = rIGEntity.getData().getRestaurant().disabledInfo) == null || !restaurantDisabledInfo.getIsDisabled()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void g(in.swiggy.android.widget.compose.kit.h0 h0Var) {
        try {
            h0Var.v.invoke();
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public final in.swiggy.android.widget.compose.kit.h0 a(in.swiggy.android.tejas.feature.listing.collection.model.d dVar, int i2, String str, ListingCardEntity listingCardEntity, ListingCardEntity listingCardEntity2, in.swiggy.android.accounts.components.ui.header.m mVar) {
        d0 d0Var;
        String borderColorString;
        androidx.compose.ui.graphics.a0 a0VarP;
        AnalyticsData analyticsData;
        ArrayList arrayListA = dVar.a().a();
        if (arrayListA != null) {
            List listP = CollectionsKt.P(arrayListA, dVar.a().c());
            if (!listP.isEmpty()) {
                SearchLabel data = dVar.a().b().getData();
                ArrayList arrayList = new ArrayList();
                for (Object obj : arrayListA) {
                    if (obj instanceof RestaurantEntity) {
                        arrayList.add(obj);
                    }
                }
                RestaurantEntity restaurantEntity = (RestaurantEntity) CollectionsKt.firstOrNull(arrayList);
                String context = (restaurantEntity == null || (analyticsData = restaurantEntity.getAnalyticsData()) == null) ? null : analyticsData.getContext();
                String strValueOf = String.valueOf(arrayListA.size());
                Integer numValueOf = Integer.valueOf(i2);
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = dVar.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = dVar.getWidgetId();
                aVar.getClass();
                AnalyticsData analyticsData2 = new AnalyticsData("explore", strValueOf, context, "impression-show-more-restaurant-widget", "click-show-more-restaurant-widget", numValueOf, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId), 64, null);
                String impressionObjectName = analyticsData2.getImpressionObjectName();
                if (impressionObjectName != null) {
                    String screenName = analyticsData2.getScreenName();
                    String value = analyticsData2.getValue();
                    Integer position = analyticsData2.getPosition();
                    int iIntValue = position != null ? position.intValue() : 9999;
                    String context2 = analyticsData2.getContext();
                    Map<String, String> extraData = analyticsData2.getExtraData();
                    d0Var = this;
                    in.swiggy.android.analytics.interfaces.a aVar2 = d0Var.o;
                    aVar2.a(aVar2.s(screenName, impressionObjectName, value, iIntValue, context2, extraData));
                } else {
                    d0Var = this;
                }
                String text = data.getText();
                TextStyleV2 textStyleV2I0 = com.facebook.appevents.c.I0(in.swiggy.android.widget.clustercard.di.a.L(in.swiggy.android.instamart_widgets.di.b.Z(data.getFontName(), null)));
                TextColor textColorG = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(data.getTextColorString(), "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                boolean z = data.getAlignment() == LabelAlignment.CenterAlignment;
                String containerBackgroundColorString = data.getContainerBackgroundColorString();
                CardThemeColor cardThemeColor = CardThemeColor.COLOR_BACKGROUND_PRIMARY;
                CardThemeColor cardThemeColorE = in.swiggy.android.dlsutils.e.e(containerBackgroundColorString, cardThemeColor);
                CardThemeColor cardThemeColorE2 = in.swiggy.android.dlsutils.e.e(data.getBackgroundColorString(), cardThemeColor);
                long j2 = (in.swiggy.android.dlsutils.e.h(data.getBorderColorString()) || (borderColorString = data.getBorderColorString()) == null || (a0VarP = in.swiggy.android.listingkit.e.P(borderColorString)) == null) ? androidx.compose.ui.graphics.a0.f7014j : a0VarP.f7017a;
                long j3 = j2;
                boolean zH = in.swiggy.android.dlsutils.e.h(data.getBorderColorString());
                float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float borderWidth = zH ? 0.0f : data.getBorderWidth();
                float f3 = f(listingCardEntity) ? 24.0f : 0.0f;
                float f4 = (listingCardEntity2 != null && (e(listingCardEntity2) || (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.listing.collection.model.d))) ? 0.0f : 24.0f;
                if (f(listingCardEntity)) {
                    f2 = 8.0f;
                }
                return new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.a(new in.swiggy.android.compose.search.result.a(str, text, textStyleV2I0, textColorG, cardThemeColorE, cardThemeColorE2, j3, borderWidth, f3, f4, data.getBorderRadius(), data.getMargin().getLeft(), data.getMargin().getTop(), f2, data.getMargin().getRight(), data.getMargin().getBottom(), data.getPadding().getLeft(), data.getPadding().getRight(), data.getPadding().getTop(), data.getPadding().getBottom(), data.getMaxLines(), z, mVar, new androidx.compose.animation.core.j0(analyticsData2, d0Var, str, listP, 7))), null, null, null, null, str, false, null, null, null, null, null, null, null, null, null, 65502);
            }
        }
        return null;
    }

    public final in.swiggy.android.compose.search.result.x b(List list, in.swiggy.android.compose.search.result.b0 b0Var, String str, Map map, androidx.navigation.p0 p0Var, kotlinx.coroutines.d0 d0Var, in.swiggy.android.compose.search.result.g gVar) {
        list.getClass();
        b0Var.getClass();
        map.getClass();
        d0Var.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        int i2 = 0;
        for (Object obj : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            arrayList.add(new in.swiggy.android.compose.search.result.e0(i2, new u1((ListingCardEntity) obj)));
            i2 = i3;
        }
        EmptyList emptyList = EmptyList.f87280a;
        return d(this, arrayList, b0Var, str, map, emptyList, emptyList, emptyList, p0Var, null, null, null, null, d0Var, gVar, 3840);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 38091. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final in.swiggy.android.compose.search.result.x c(java.util.List r101, in.swiggy.android.compose.search.result.b0 r102, java.lang.String r103, java.util.Map r104, java.util.List r105, java.util.List r106, java.util.List r107, kotlin.jvm.functions.Function1 r108, in.swiggy.android.widget.compose.kit.u0 r109, kotlin.jvm.functions.Function2 r110, kotlin.jvm.functions.Function2 r111, kotlin.jvm.functions.Function0 r112, kotlinx.coroutines.d0 r113, java.lang.Boolean r114, kotlin.jvm.functions.Function0 r115) {
        /*
            Method dump skipped, instruction units count: 3809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.commonapp.search.compose.result.d0.c(java.util.List, in.swiggy.android.compose.search.result.b0, java.lang.String, java.util.Map, java.util.List, java.util.List, java.util.List, kotlin.jvm.functions.Function1, in.swiggy.android.widget.compose.kit.u0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlinx.coroutines.d0, java.lang.Boolean, kotlin.jvm.functions.Function0):in.swiggy.android.compose.search.result.x");
    }

    public final void h(ListingCardEntity listingCardEntity, int i2, String str) {
        try {
            this.f31484e.a("compose_screen_unsupported_entity", kotlin.collections.p0.g(new Pair("screen_name", "explore"), new Pair("entity_type", listingCardEntity.getClass().getName()), new Pair("legacy_adapter_position", Integer.valueOf(i2)), new Pair("unsupported_reason", str)));
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public final c0 i(in.swiggy.android.widget.compose.kit.h hVar, in.swiggy.android.accounts.components.ui.header.m mVar) {
        List list = (List) this.r.get(kotlin.jvm.internal.q.a(RestaurantEntity.class));
        in.swiggy.android.widget.compose.kit.f fVar = list != null ? (in.swiggy.android.widget.compose.kit.f) CollectionsKt.p0(list) : null;
        in.swiggy.android.widget.restaurant.card.compose.factory.m mVar2 = fVar instanceof in.swiggy.android.widget.restaurant.card.compose.factory.m ? (in.swiggy.android.widget.restaurant.card.compose.factory.m) fVar : null;
        if (mVar2 != null) {
            return new c0(mVar2, this, mVar, hVar);
        }
        defpackage.e.f("RIG BigCard requires the registered Restaurant explicit-signal operation");
        return null;
    }
}
