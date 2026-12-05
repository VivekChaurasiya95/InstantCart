package in.swiggy.android.dodineoutwidgets.analytics;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import in.swiggy.android.commons.utils.gson.c;
import in.swiggy.android.commons.utils.gson.d;
import in.swiggy.android.listingkit.interfaces.e;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.NavSection;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.PageSectionNavigatorEntity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityInfoWithMastheadEntity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityShortInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextInfoWidgetEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g;
import in.swiggy.android.tejas.feature.listing.facets.model.b;
import in.swiggy.android.tejas.feature.restaurant.model.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46527a = 1;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f46529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f46530e;

    public a(String str, String str2, String str3, Map map) {
        str.getClass();
        map.getClass();
        str2.getClass();
        str3.getClass();
        this.b = str;
        this.f46530e = map;
        this.f46528c = str2;
        this.f46529d = str3;
    }

    @Override // in.swiggy.android.listingkit.interfaces.e
    public final Object a(int i2, ListingCardEntity listingCardEntity) {
        String str;
        String requestId;
        String impressionObjectName;
        String clickObjectName;
        String value;
        AnalyticsData analyticsData;
        Integer position;
        String screenName;
        String requestId2;
        HashMap mapC;
        AnalyticsData analyticsData2;
        String requestId3;
        int i3 = this.f46527a;
        String str2 = this.f46529d;
        Object obj = this.f46530e;
        switch (i3) {
            case 0:
                listingCardEntity.getClass();
                if (listingCardEntity instanceof PageSectionNavigatorEntity) {
                    PageSectionNavigatorEntity pageSectionNavigatorEntity = (PageSectionNavigatorEntity) listingCardEntity;
                    AnalyticsData analyticsData3 = pageSectionNavigatorEntity.getAnalyticsData();
                    if (analyticsData3 != null) {
                        analyticsData3.setPosition(Integer.valueOf(i2));
                        Map<String, String> extraData = analyticsData3.getExtraData();
                        if (extraData == null) {
                            extraData = p0.c();
                        }
                        analyticsData3.setExtraData(p0.k(extraData, (Map) obj));
                        return analyticsData3;
                    }
                    ArrayList<NavSection> navSectionArrayList = pageSectionNavigatorEntity.getData().getNavSectionArrayList();
                    ArrayList arrayList = new ArrayList(b0.q(navSectionArrayList, 10));
                    Iterator<T> it = navSectionArrayList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((NavSection) it.next()).getTabEntity().getData().getTitle());
                    }
                    return new AnalyticsData(this.b, this.f46528c, in.swiggy.android.tejas.commons.utils.a.a().c(p0.g(new Pair("nav_bar_list", CollectionsKt.b0(arrayList, null, null, null, null, 63)), new Pair("Source", str2))), "nav_bar", "nav_bar", Integer.valueOf(i2), null, (Map) obj, 64, null);
                }
                if (!(listingCardEntity instanceof EntityInfoWithMastheadEntity)) {
                    if (!(listingCardEntity instanceof TextInfoWidgetEntity)) {
                        return null;
                    }
                    AnalyticsData analyticsInfo = ((TextInfoWidgetEntity) listingCardEntity).getData().getAnalyticsInfo();
                    if (analyticsInfo == null) {
                        return new AnalyticsData(this.b, this.f46528c, null, FirebaseAnalytics.Param.LOCATION, FirebaseAnalytics.Param.LOCATION, Integer.valueOf(i2), null, (Map) obj, 68, null);
                    }
                    analyticsInfo.setPosition(Integer.valueOf(i2));
                    return analyticsInfo;
                }
                EntityInfoWithMastheadEntity entityInfoWithMastheadEntity = (EntityInfoWithMastheadEntity) listingCardEntity;
                AnalyticsData analyticsInfo2 = entityInfoWithMastheadEntity.getData().getAnalyticsInfo();
                if (analyticsInfo2 != null) {
                    analyticsInfo2.setPosition(Integer.valueOf(i2));
                    return analyticsInfo2;
                }
                String entityId = entityInfoWithMastheadEntity.getData().getEntityId();
                d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                EntityShortInfoData info = entityInfoWithMastheadEntity.getData().getInfo();
                return new AnalyticsData(this.b, entityId, dVarA.c(p0.g(new Pair("restaurantid", info != null ? info.getEntityName() : null), new Pair("Source", str2))), "entity_image", "entity_image", Integer.valueOf(i2), null, (Map) obj, 64, null);
            default:
                listingCardEntity.getClass();
                Function0 function0 = (Function0) obj;
                String str3 = this.f46528c;
                String str4 = "";
                if (function0 == null || (str = (String) function0.invoke()) == null) {
                    str = str3 == null ? "" : str3;
                }
                if (listingCardEntity instanceof DinersoneRestaurantEntity) {
                    c cVarT = m.t();
                    RequestContextMetadata contextMetadata = ((DinersoneRestaurantEntity) listingCardEntity).getContextMetadata();
                    if (contextMetadata != null && (requestId3 = contextMetadata.getRequestId()) != null) {
                        str4 = requestId3;
                    }
                    HashMap mapE = p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str4));
                    if (str3 != null) {
                        mapE.put("collection_id", str);
                    }
                    analyticsData2 = new AnalyticsData(this.b, null, cVarT.c(mapE), null, null, null, null, null, AnalyticsEvent.EVENT_TYPE_LIMIT, null);
                } else if (listingCardEntity instanceof q) {
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    q qVar = (q) listingCardEntity;
                    RequestContextMetadata contextMetadata2 = qVar.getContextMetadata();
                    requestId2 = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                    String widgetId = qVar.getWidgetId();
                    aVar.getClass();
                    analyticsData2 = new AnalyticsData(this.b, null, null, "impression-savings-banner", null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, widgetId), 118, null);
                } else {
                    if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.fliptext.model.a)) {
                        boolean z = listingCardEntity instanceof b;
                        String str5 = this.b;
                        if (z) {
                            c cVarT2 = m.t();
                            if (str2 == null) {
                                str2 = "";
                            }
                            Pair pair = new Pair("collection_tag", str2);
                            if (str3 == null) {
                                str3 = "";
                            }
                            String strC = cVarT2.c(p0.e(pair, new Pair("collection_id", str3)));
                            if (Intrinsics.e(str5, g.REORDER_XP_KEY)) {
                                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                b bVar = (b) listingCardEntity;
                                RequestContextMetadata contextMetadata3 = bVar.getContextMetadata();
                                requestId2 = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                                String widgetId2 = bVar.getWidgetId();
                                String currentPageTab = bVar.getCurrentPageTab();
                                aVar2.getClass();
                                mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.i(requestId2, widgetId2, currentPageTab);
                            } else {
                                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                b bVar2 = (b) listingCardEntity;
                                RequestContextMetadata contextMetadata4 = bVar2.getContextMetadata();
                                requestId2 = contextMetadata4 != null ? contextMetadata4.getRequestId() : null;
                                String widgetId3 = bVar2.getWidgetId();
                                aVar3.getClass();
                                mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, widgetId3);
                            }
                            analyticsData = new AnalyticsData(this.b, null, strC, "impression-image-card-item", "click-image-card-item", null, null, mapC, 98, null);
                        } else {
                            if (!(listingCardEntity instanceof TextInfoWidgetEntity)) {
                                AnalyticsData analyticsData4 = listingCardEntity.getAnalyticsData();
                                if (analyticsData4 == null) {
                                    return null;
                                }
                                RequestContextMetadata contextMetadata5 = listingCardEntity.getContextMetadata();
                                if (contextMetadata5 == null || (requestId = contextMetadata5.getRequestId()) == null) {
                                    requestId = "null";
                                }
                                return analyticsData4.copyWithExtraParams(requestId, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
                            }
                            TextInfoWidgetEntity textInfoWidgetEntity = (TextInfoWidgetEntity) listingCardEntity;
                            AnalyticsData analyticsInfo3 = textInfoWidgetEntity.getData().getAnalyticsInfo();
                            String str6 = (analyticsInfo3 == null || (screenName = analyticsInfo3.getScreenName()) == null) ? str5 : screenName;
                            AnalyticsData analyticsInfo4 = textInfoWidgetEntity.getData().getAnalyticsInfo();
                            if (analyticsInfo4 == null || (impressionObjectName = analyticsInfo4.getImpressionObjectName()) == null) {
                                impressionObjectName = "description-widget-impression";
                            }
                            String str7 = impressionObjectName;
                            AnalyticsData analyticsInfo5 = textInfoWidgetEntity.getData().getAnalyticsInfo();
                            if (analyticsInfo5 == null || (clickObjectName = analyticsInfo5.getClickObjectName()) == null) {
                                clickObjectName = "description-widget-click";
                            }
                            String str8 = clickObjectName;
                            AnalyticsData analyticsInfo6 = textInfoWidgetEntity.getData().getAnalyticsInfo();
                            int iIntValue = (analyticsInfo6 == null || (position = analyticsInfo6.getPosition()) == null) ? i2 : position.intValue();
                            AnalyticsData analyticsInfo7 = textInfoWidgetEntity.getData().getAnalyticsInfo();
                            if (analyticsInfo7 == null || (value = analyticsInfo7.getValue()) == null) {
                                value = "description-widget-object-value";
                            }
                            analyticsData = new AnalyticsData(str6, value, null, str7, str8, Integer.valueOf(iIntValue), null, null, 196, null);
                        }
                        return analyticsData;
                    }
                    Integer numValueOf = Integer.valueOf(i2);
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    in.swiggy.android.tejas.feature.listing.fliptext.model.a aVar5 = (in.swiggy.android.tejas.feature.listing.fliptext.model.a) listingCardEntity;
                    RequestContextMetadata contextMetadata6 = aVar5.getContextMetadata();
                    requestId2 = contextMetadata6 != null ? contextMetadata6.getRequestId() : null;
                    String widgetId4 = aVar5.getWidgetId();
                    aVar4.getClass();
                    analyticsData2 = new AnalyticsData(this.b, null, null, "impression-flip-text-comm", "click-flip-text-comm", numValueOf, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, widgetId4), 70, null);
                }
                return analyticsData2;
        }
    }

    public a(String str, String str2, String str3, in.swiggy.android.dataencryption.c cVar) {
        str.getClass();
        this.b = str;
        this.f46528c = str2;
        this.f46529d = str3;
        this.f46530e = cVar;
    }
}
