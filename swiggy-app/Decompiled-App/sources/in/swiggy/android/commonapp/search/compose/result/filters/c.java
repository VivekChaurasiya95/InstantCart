package in.swiggy.android.commonapp.search.compose.result.filters;

import com.google.android.gms.measurement.internal.v;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31518a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f31519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HighPriorityMetaData f31520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f31521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f31522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f31523g;

    public c(in.swiggy.android.tejas.feature.listing.facets.model.d dVar, String str, int i2, AnalyticsData analyticsData, HighPriorityMetaData highPriorityMetaData, in.swiggy.android.analytics.interfaces.a aVar, boolean z) {
        AnalyticsData analyticsDataCopy$default;
        HighPriorityMetaData highPriorityMetaData2;
        HighPriorityMetaData highPriorityMetaData3;
        str.getClass();
        aVar.getClass();
        this.f31518a = aVar;
        this.b = z;
        if (analyticsData == null || (analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData, null, null, null, null, null, Integer.valueOf(i2), null, null, 223, null)) == null) {
            AnalyticsData analyticsData2 = dVar.getAnalyticsData();
            if (analyticsData2 != null) {
                Integer numValueOf = Integer.valueOf(i2);
                AnalyticsData analyticsData3 = dVar.getAnalyticsData();
                Map<String, String> extraData = analyticsData3 != null ? analyticsData3.getExtraData() : null;
                analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData2, null, null, null, null, null, numValueOf, null, p0.l(extraData == null ? p0.c() : extraData, new Pair("parent_facet_id", str)), 95, null);
            } else {
                analyticsDataCopy$default = null;
            }
        }
        this.f31519c = analyticsDataCopy$default;
        RequestContextMetadata contextMetadata = dVar.getContextMetadata();
        Map<String, String> context = (contextMetadata == null || (highPriorityMetaData3 = contextMetadata.getHighPriorityMetaData()) == null) ? null : highPriorityMetaData3.getContext();
        LinkedHashMap linkedHashMap = new LinkedHashMap(context == null ? p0.c() : context);
        Map<String, String> context2 = highPriorityMetaData != null ? highPriorityMetaData.getContext() : null;
        linkedHashMap.putAll(context2 == null ? p0.c() : context2);
        RequestContextMetadata contextMetadata2 = dVar.getContextMetadata();
        Map<String, String> extraParams = (contextMetadata2 == null || (highPriorityMetaData2 = contextMetadata2.getHighPriorityMetaData()) == null) ? null : highPriorityMetaData2.getExtraParams();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(extraParams == null ? p0.c() : extraParams);
        Map<String, String> extraParams2 = highPriorityMetaData != null ? highPriorityMetaData.getExtraParams() : null;
        linkedHashMap2.putAll(extraParams2 == null ? p0.c() : extraParams2);
        linkedHashMap2.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.DISCOUNT_TAGS);
        linkedHashMap2.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.SLA_VALUES);
        linkedHashMap2.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.LM);
        this.f31520d = new HighPriorityMetaData(linkedHashMap, linkedHashMap2);
        this.f31521e = new v(28);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        cVar.getClass();
        AnalyticsData analyticsData = this.f31519c;
        cVar.f30022h = analyticsData != null ? analyticsData.getValue() : null;
        if (this.f31523g) {
            cVar.f30021g = "click-facet-deselection";
        }
        return cVar;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final boolean N0() {
        return this.f31522f && this.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c Y1(in.swiggy.android.analytics.gtm.c cVar) {
        cVar.getClass();
        Map map = cVar.o;
        LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
        HighPriorityMetaData highPriorityMetaData = this.f31520d;
        linkedHashMap.putAll(highPriorityMetaData.getExtraParams());
        cVar.o = linkedHashMap;
        this.f31521e.getClass();
        return v.n(cVar, highPriorityMetaData, null);
    }

    public final void a(boolean z) {
        this.f31522f = true;
        this.f31523g = z;
        try {
            super.onClick();
        } finally {
            this.f31522f = false;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f31518a;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f31519c;
    }
}
