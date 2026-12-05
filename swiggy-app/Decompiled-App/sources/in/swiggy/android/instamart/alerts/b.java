package in.swiggy.android.instamart.alerts;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.utils.l;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.feature.home.model.staggeredgrid.e;
import in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity;
import in.swiggy.android.tejas.im.clustercard.data.c;
import in.swiggy.android.tejas.im.clustercard.data.d;
import in.swiggy.android.tejas.im.clustercard.data.g;
import in.swiggy.android.tejas.im.clustercard.data.h;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f53407a;

    public b(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f53407a = bVar;
    }

    public static String a(AnalyticsData analyticsData) {
        return c(analyticsData, "bannerId", "banner_id");
    }

    public static String b(AnalyticsData analyticsData) {
        return c(analyticsData, "collectionId", "collection_id");
    }

    public static String c(AnalyticsData analyticsData, String... strArr) {
        String strH;
        Map<String, String> extraData;
        int length = strArr.length;
        int i2 = 0;
        while (true) {
            strH = null;
            if (i2 >= length) {
                break;
            }
            String str = strArr[i2];
            if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
                strH = extraData.get(str);
            }
            strH = h(strH);
            if (strH != null) {
                break;
            }
            i2++;
        }
        return strH;
    }

    public static String d(String... strArr) {
        for (String str : strArr) {
            String strH = h(str);
            if (strH != null) {
                return strH;
            }
        }
        return null;
    }

    public static String f(AnalyticsData analyticsData) {
        return c(analyticsData, "layoutId", "layout_id");
    }

    public static String h(String str) {
        if (str == null || StringsKt.T(str) || str.equals("null")) {
            return null;
        }
        return str;
    }

    public static String i(AnalyticsData analyticsData) {
        return c(analyticsData, "widgetId", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
    }

    public final void e(ClusterCardContainerEntity clusterCardContainerEntity, ArrayList arrayList, String str, BusinessLine businessLine) {
        String link;
        AnalyticsData analytics;
        AnalyticsData analytics2;
        AnalyticsData analytics3;
        AnalyticsData analytics4;
        Map<String, String> extraData;
        String str2;
        String link2;
        arrayList.getClass();
        str.getClass();
        businessLine.getClass();
        if (businessLine != BusinessLine.Instamart) {
            return;
        }
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            g gVarA = ((h) obj).a();
            if (gVarA instanceof c) {
                ListingCardEntity listingCardEntityA = ((c) gVarA).a();
                ItemsCollectionCardEntity itemsCollectionCardEntity = listingCardEntityA instanceof ItemsCollectionCardEntity ? (ItemsCollectionCardEntity) listingCardEntityA : null;
                if (itemsCollectionCardEntity == null) {
                    continue;
                } else if (itemsCollectionCardEntity.getData().i().isEmpty()) {
                    CTA ctaE = itemsCollectionCardEntity.getData().e();
                    if (ctaE == null || (link2 = ctaE.getLink()) == null || StringsKt.T(link2)) {
                        g(i2, d(i(ctaE != null ? ctaE.getAnalytics() : null), i(itemsCollectionCardEntity.getData().a()), clusterCardContainerEntity.getWidgetId()), d(b(ctaE != null ? ctaE.getAnalytics() : null), b(itemsCollectionCardEntity.getData().a()), b(clusterCardContainerEntity.getData().a())), d(a(ctaE != null ? ctaE.getAnalytics() : null), a(itemsCollectionCardEntity.getData().a())), str, d(f(ctaE != null ? ctaE.getAnalytics() : null), f(itemsCollectionCardEntity.getData().a()), f(clusterCardContainerEntity.getData().a())), "cluster_item_collection", "item_collection_footer");
                    }
                } else {
                    int i4 = 0;
                    for (Object obj2 : itemsCollectionCardEntity.getData().i()) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            a0.p();
                            throw null;
                        }
                        in.swiggy.android.tejas.im.itemscard.data.b bVar = (in.swiggy.android.tejas.im.itemscard.data.b) obj2;
                        CTA ctaB = bVar.b();
                        if (ctaB != null) {
                            String link3 = ctaB.getLink();
                            if (link3 != null && !StringsKt.T(link3)) {
                                ctaB = null;
                            }
                            if (ctaB != null) {
                                g(i4, d(i(ctaB.getAnalytics()), i(bVar.a()), i(itemsCollectionCardEntity.getData().a()), clusterCardContainerEntity.getWidgetId()), d(b(ctaB.getAnalytics()), b(bVar.a()), b(itemsCollectionCardEntity.getData().a()), b(clusterCardContainerEntity.getData().a())), d(a(ctaB.getAnalytics()), a(bVar.a())), str, d(f(ctaB.getAnalytics()), f(bVar.a()), f(itemsCollectionCardEntity.getData().a()), f(clusterCardContainerEntity.getData().a())), "cluster_item_collection", "item_collection_tab");
                            }
                        }
                        i4 = i5;
                    }
                }
            } else if (gVarA instanceof d) {
                ListingCardEntity listingCardEntityA2 = ((d) gVarA).a();
                in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar = listingCardEntityA2 instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d ? (in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) listingCardEntityA2 : null;
                if (dVar == null) {
                    continue;
                } else {
                    int i6 = 0;
                    for (Object obj3 : dVar.a().e()) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            a0.p();
                            throw null;
                        }
                        Object objC = ((e) obj3).c();
                        GridImageItem gridImageItem = objC instanceof GridImageItem ? (GridImageItem) objC : null;
                        if (gridImageItem != null) {
                            AnalyticsData analytics5 = gridImageItem.getAnalytics();
                            boolean zE = Intrinsics.e((analytics5 == null || (extraData = analytics5.getExtraData()) == null || (str2 = extraData.get("bannerLayout")) == null) ? null : str2.toString(), "top_banner");
                            CTA action = gridImageItem.getAction();
                            String link4 = action != null ? action.getLink() : null;
                            if ((link4 == null || StringsKt.T(link4)) && !zE) {
                                CTA action2 = gridImageItem.getAction();
                                String strI = (action2 == null || (analytics4 = action2.getAnalytics()) == null) ? null : i(analytics4);
                                AnalyticsData analytics6 = gridImageItem.getAnalytics();
                                String strI2 = analytics6 != null ? i(analytics6) : null;
                                AnalyticsData analyticsDataA = dVar.a().a();
                                String strD = d(strI, strI2, analyticsDataA != null ? i(analyticsDataA) : null, dVar.a().d(), clusterCardContainerEntity.getWidgetId());
                                CTA action3 = gridImageItem.getAction();
                                String strB = (action3 == null || (analytics3 = action3.getAnalytics()) == null) ? null : b(analytics3);
                                AnalyticsData analytics7 = gridImageItem.getAnalytics();
                                String strB2 = analytics7 != null ? b(analytics7) : null;
                                AnalyticsData analyticsDataA2 = dVar.a().a();
                                String strD2 = d(strB, strB2, analyticsDataA2 != null ? b(analyticsDataA2) : null, b(clusterCardContainerEntity.getData().a()));
                                CTA action4 = gridImageItem.getAction();
                                String strA = (action4 == null || (analytics2 = action4.getAnalytics()) == null) ? null : a(analytics2);
                                AnalyticsData analytics8 = gridImageItem.getAnalytics();
                                String strD3 = d(strA, analytics8 != null ? a(analytics8) : null, gridImageItem.getId());
                                CTA action5 = gridImageItem.getAction();
                                String strF = (action5 == null || (analytics = action5.getAnalytics()) == null) ? null : f(analytics);
                                AnalyticsData analytics9 = gridImageItem.getAnalytics();
                                String strF2 = analytics9 != null ? f(analytics9) : null;
                                AnalyticsData analyticsDataA3 = dVar.a().a();
                                g(i6, strD, strD2, strD3, str, d(strF, strF2, analyticsDataA3 != null ? f(analyticsDataA3) : null, f(clusterCardContainerEntity.getData().a())), "cluster_staggered_image", "staggered_image");
                            }
                        }
                        i6 = i7;
                    }
                }
            } else if (gVarA instanceof in.swiggy.android.tejas.im.clustercard.data.b) {
                int i8 = 0;
                for (Object obj4 : ((in.swiggy.android.tejas.im.clustercard.data.b) gVarA).a().getInfo()) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        a0.p();
                        throw null;
                    }
                    DynamicCreativeConfig dynamicCreativeConfig = obj4 instanceof DynamicCreativeConfig ? (DynamicCreativeConfig) obj4 : null;
                    if (dynamicCreativeConfig != null && ((link = dynamicCreativeConfig.getCta().getLink()) == null || StringsKt.T(link))) {
                        g(i8, d(i(dynamicCreativeConfig.getCta().getAnalytics()), i(dynamicCreativeConfig.getAnalytics()), clusterCardContainerEntity.getWidgetId()), d(b(dynamicCreativeConfig.getCta().getAnalytics()), b(dynamicCreativeConfig.getAnalytics()), b(clusterCardContainerEntity.getData().a())), d(a(dynamicCreativeConfig.getCta().getAnalytics()), a(dynamicCreativeConfig.getAnalytics()), dynamicCreativeConfig.getCta().getCreativeId()), str, d(f(dynamicCreativeConfig.getCta().getAnalytics()), f(dynamicCreativeConfig.getAnalytics()), f(clusterCardContainerEntity.getData().a())), "cluster_dynamic_creative", "dynamic_creative");
                    }
                    i8 = i9;
                }
            } else {
                continue;
            }
            i2 = i3;
        }
    }

    public final void g(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(new l(str, str2, str4, str5).a());
        String strH = h(str3);
        if (strH == null) {
            strH = "-";
        }
        linkedHashMap.put("banner_id", strH);
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, str6);
        linkedHashMap.put("cta_source", str7);
        linkedHashMap.put("cta_position", Integer.valueOf(i2));
        this.f53407a.h("instamart_widget_cta_missing", linkedHashMap);
    }
}
