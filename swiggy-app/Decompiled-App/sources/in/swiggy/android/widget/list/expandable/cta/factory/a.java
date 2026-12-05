package in.swiggy.android.widget.list.expandable.cta.factory;

import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.search.j0;
import in.swiggy.android.listingkit.widgets.d;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.viewmodelfactoryutils.l;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.item.expandablecta.b;
import in.swiggy.android.widget.item.label.e;
import in.swiggy.android.widget.rxcards.kit.contracts.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.listingkit.widgets.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74595a = 0;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f74596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f74597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f74598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f74599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f74600g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f74601h;

    public a(d0 d0Var, dagger.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.listingkit.interfaces.k kVar, c cVar, k kVar2) {
        d0Var.getClass();
        aVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        cVar.getClass();
        kVar2.getClass();
        this.b = d0Var;
        this.f74601h = aVar;
        this.f74596c = aVar2;
        this.f74597d = kVar;
        this.f74598e = cVar;
        this.f74599f = kVar2;
        this.f74600g = b.layout_expandable_label;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r24v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [in.swiggy.android.widget.rxcards.kit.contracts.g] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
    @Override // in.swiggy.android.listingkit.widgets.a
    public final d a(int i2, String str, ListingCardEntity listingCardEntity, HashMap map, Function0 function0, HashMap map2, BusinessLine businessLine) {
        AnalyticsData analyticsDataL;
        SearchEntryPoint searchEntryPoint;
        ArrayList arrayList;
        Map<String, String> extraData;
        HashMap map3 = map2;
        int i3 = this.f74595a;
        int i4 = 0;
        SearchEntryPoint searchEntryPoint2 = null;
        searchEntryPoint2 = null;
        Object obj = this.f74601h;
        Object obj2 = this.f74597d;
        Object obj3 = this.f74596c;
        Object obj4 = this.b;
        switch (i3) {
            case 0:
                str.getClass();
                if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.collection.model.d)) {
                    return null;
                }
                BusinessLine businessLine2 = businessLine == null ? BusinessLine.Food : businessLine;
                ArrayList arrayList2 = new ArrayList();
                in.swiggy.android.tejas.feature.listing.collection.model.d dVar = (in.swiggy.android.tejas.feature.listing.collection.model.d) listingCardEntity;
                ArrayList arrayListA = dVar.a().a();
                if (arrayListA != null) {
                    for (Object obj5 : arrayListA) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            ?? r19 = searchEntryPoint2;
                            a0.p();
                            throw r19;
                        }
                        ListingCardEntity listingCardEntity2 = (ListingCardEntity) obj5;
                        if (i4 >= dVar.a().c()) {
                            searchEntryPoint = searchEntryPoint2;
                            arrayList = arrayList2;
                            in.swiggy.android.mvvm.base.a aVarC = ((l) ((dagger.a) obj).get()).c(i2 + i4, listingCardEntity2, EmptyList.f87280a, map3, businessLine2, function0, map);
                            if (aVarC != null) {
                                arrayList.add(aVarC);
                            }
                        } else {
                            searchEntryPoint = searchEntryPoint2;
                            arrayList = arrayList2;
                        }
                        map3 = map2;
                        arrayList2 = arrayList;
                        i4 = i5;
                        searchEntryPoint2 = searchEntryPoint;
                    }
                }
                SearchEntryPoint searchEntryPoint3 = searchEntryPoint2;
                ArrayList arrayList3 = arrayList2;
                Object objFirstOrNull = CollectionsKt.firstOrNull(arrayList3);
                ?? r2 = objFirstOrNull instanceof g ? (g) objFirstOrNull : searchEntryPoint3;
                ?? context = (r2 == 0 || (analyticsDataL = r2.l()) == null) ? searchEntryPoint3 : analyticsDataL.getContext();
                ArrayList arrayListA2 = dVar.a().a();
                String strValueOf = String.valueOf(arrayListA2 != null ? Integer.valueOf(arrayListA2.size()) : searchEntryPoint3);
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = dVar.getContextMetadata();
                ?? requestId = contextMetadata != null ? contextMetadata.getRequestId() : searchEntryPoint3;
                String widgetId = dVar.getWidgetId();
                aVar.getClass();
                in.swiggy.android.widget.item.expandable.cta.a aVar2 = new in.swiggy.android.widget.item.expandable.cta.a(dVar, (in.swiggy.android.listingkit.interfaces.k) obj2, this.f74598e, this.f74599f, ((d0) obj4).e(businessLine2, searchEntryPoint3, str), arrayList3, (in.swiggy.android.analytics.interfaces.a) obj3, new AnalyticsData("explore", strValueOf, context, "impression-show-more-restaurant-widget", "click-show-more-restaurant-widget", Integer.valueOf(i2), null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId), 64, null));
                aVar2.init();
                return aVar2;
            case 1:
                str.getClass();
                if (!(listingCardEntity instanceof LabelEntity)) {
                    return null;
                }
                BusinessLine businessLine3 = businessLine == null ? BusinessLine.Food : businessLine;
                LabelEntity labelEntity = (LabelEntity) listingCardEntity;
                if (!com.google.android.play.core.appupdate.b.v0(labelEntity.getData().getText())) {
                    if (!com.google.android.play.core.appupdate.b.v0(labelEntity.getData().getPreString())) {
                        return null;
                    }
                    in.swiggy.android.widget.item.label.g gVar = new in.swiggy.android.widget.item.label.g(labelEntity, map3 != null ? (WidgetVariant) map3.get(q.a(in.swiggy.android.widget.item.label.kit.b.class)) : null, this.f74599f);
                    gVar.init();
                    return gVar;
                }
                ThemeType themeTypeE = ((d0) obj4).e(businessLine3, null, str);
                in.swiggy.android.analytics.attribution.b bVarB = ((in.swiggy.android.feature.landing.analytics.c) obj).b(i2, listingCardEntity);
                AnalyticsData analyticsData = labelEntity.getAnalyticsData();
                in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) obj2;
                in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) obj3;
                RequestContextMetadata contextMetadata2 = labelEntity.getContextMetadata();
                String requestId2 = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                String widgetId2 = labelEntity.getWidgetId();
                Map<String, String> extraData2 = analyticsData != null ? analyticsData.getExtraData() : null;
                if ((extraData2 == null || extraData2.isEmpty()) && analyticsData != null) {
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                    analyticsData.setExtraData(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, widgetId2));
                }
                in.swiggy.android.widget.item.label.d dVar2 = new in.swiggy.android.widget.item.label.d(labelEntity, kVar, this.f74598e, this.f74599f, themeTypeE, aVar3, analyticsData != null ? analyticsData.copyWithExtraParams((analyticsData == null || (extraData = analyticsData.getExtraData()) == null) ? null : new LinkedHashMap(extraData)) : null, bVarB, businessLine3 == BusinessLine.Dineout ? 1 : 0);
                dVar2.init();
                return dVar2;
            case 2:
                str.getClass();
                if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a)) {
                    return null;
                }
                in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a aVar4 = (in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a) listingCardEntity;
                return new in.swiggy.android.widget.item.unserviceable.restaurant.d(aVar4, ((d0) obj4).e(businessLine == null ? BusinessLine.Food : businessLine, null, str), (in.swiggy.android.analytics.interfaces.a) obj3, this.f74599f, this.f74598e, (in.swiggy.android.listingkit.interfaces.k) obj2, (in.swiggy.android.listingkit.handlers.b) obj, aVar4.getAnalyticsData(), i2);
            default:
                str.getClass();
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.restlicense.model.b) {
                    return new in.swiggy.android.widgetitem.menufooter.c(((in.swiggy.android.tejas.feature.menu.restlicense.model.b) listingCardEntity).a(), this.f74599f, this.f74598e, (h1) obj4, (in.swiggy.android.menu.impl.a) obj3, (in.swiggy.android.differentialapps.b) obj2, ((j0) ((dagger.a) obj).get()).b());
                }
                return null;
        }
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final int b() {
        switch (this.f74595a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f74600g;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final Class c() {
        switch (this.f74595a) {
            case 0:
                return in.swiggy.android.widget.item.expandable.cta.a.class;
            case 1:
                return in.swiggy.android.widget.item.label.d.class;
            case 2:
                return in.swiggy.android.widget.item.unserviceable.restaurant.d.class;
            default:
                return in.swiggy.android.widgetitem.menufooter.c.class;
        }
    }

    public a(d0 d0Var, in.swiggy.android.feature.landing.analytics.c cVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.listingkit.interfaces.k kVar, c cVar2, k kVar2) {
        d0Var.getClass();
        aVar.getClass();
        kVar.getClass();
        cVar2.getClass();
        kVar2.getClass();
        this.b = d0Var;
        this.f74601h = cVar;
        this.f74596c = aVar;
        this.f74597d = kVar;
        this.f74598e = cVar2;
        this.f74599f = kVar2;
        this.f74600g = e.layout_item_label_v2;
    }

    public a(d0 d0Var, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.listingkit.interfaces.k kVar, c cVar, k kVar2, in.swiggy.android.listingkit.handlers.b bVar) {
        d0Var.getClass();
        aVar.getClass();
        kVar.getClass();
        cVar.getClass();
        kVar2.getClass();
        this.b = d0Var;
        this.f74596c = aVar;
        this.f74597d = kVar;
        this.f74598e = cVar;
        this.f74599f = kVar2;
        this.f74601h = bVar;
        this.f74600g = in.swiggy.android.widget.item.unserviceable.restaurant.c.item_unserviceable_layout;
    }

    public a(k kVar, c cVar, h1 h1Var, in.swiggy.android.menu.impl.a aVar, in.swiggy.android.differentialapps.b bVar, dagger.a aVar2) {
        kVar.getClass();
        cVar.getClass();
        h1Var.getClass();
        bVar.getClass();
        aVar2.getClass();
        this.f74599f = kVar;
        this.f74598e = cVar;
        this.b = h1Var;
        this.f74596c = aVar;
        this.f74597d = bVar;
        this.f74601h = aVar2;
        this.f74600g = in.swiggy.android.widgetitem.menufooter.e.menu_license_layout_v4;
    }
}
