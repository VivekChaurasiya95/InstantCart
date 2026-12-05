package in.swiggy.android.widget.instamart.item.kit.analytics;

import defpackage.w;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.VariantSla;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f74363a;

    public a(k kVar) {
        kVar.getClass();
        this.f74363a = kVar;
    }

    public static String b(InstamartProduct instamartProduct) {
        VariantSla sla;
        instamartProduct.getClass();
        Variation variation = (Variation) CollectionsKt.firstOrNull(instamartProduct.getVariations());
        if (variation == null || (sla = variation.getSla()) == null || StringsKt.T(sla.getValue()) || StringsKt.T(sla.getUnit())) {
            return null;
        }
        return w.m(sla.getValue(), " ", sla.getUnit());
    }

    public final AnalyticsData a(IMProductWithAnalytics iMProductWithAnalytics, ArrayList arrayList) {
        Map<String, String> extraData;
        iMProductWithAnalytics.getClass();
        AnalyticsData analyticsData = iMProductWithAnalytics.getAnalyticsData();
        Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics.getItem().getVariations());
        String strG = this.f74363a.g(variation != null ? variation.getStoreId() : null);
        String strB = b(iMProductWithAnalytics.getItem());
        LinkedHashMap linkedHashMap = (analyticsData == null || (extraData = analyticsData.getExtraData()) == null) ? new LinkedHashMap() : new LinkedHashMap(extraData);
        if (strG != null) {
            linkedHashMap.put("storeIDflag", strG);
        }
        if (strB != null) {
            linkedHashMap.put("sla", strB);
        }
        if (arrayList != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList));
        }
        linkedHashMap.put("oos-flag", String.valueOf((iMProductWithAnalytics.getItem().isAvailable() && iMProductWithAnalytics.getItem().getInStock()) ? false : true));
        AnalyticsData analyticsData2 = iMProductWithAnalytics.getAnalyticsData();
        if (analyticsData2 != null) {
            return analyticsData2.copyWithExtraParams(linkedHashMap);
        }
        return null;
    }
}
