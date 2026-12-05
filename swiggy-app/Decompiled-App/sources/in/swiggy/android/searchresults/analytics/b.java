package in.swiggy.android.searchresults.analytics;

import com.facebook.appevents.j;
import com.moengage.core.internal.utils.f;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.listingkit.interfaces.e;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.FeaturedSection;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType;
import in.swiggy.android.tejas.feature.listing.facets.model.d;
import in.swiggy.android.tejas.feature.listing.facets.model.n;
import in.swiggy.android.tejas.feature.listing.removefilter.model.i;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.r;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63947a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f63948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f63949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f63950e;

    public b(String str, String str2, String str3, boolean z, String str4) {
        androidx.compose.ui.unit.a.u(str2, str3, str4);
        this.f63947a = str;
        this.b = str2;
        this.f63948c = str3;
        this.f63949d = str4;
        this.f63950e = z;
    }

    public final void b(in.swiggy.android.tejas.feature.listing.facets.model.b bVar) {
        String string;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA2;
        List<n> listL;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA3;
        List listD;
        String str;
        RequestContextMetadata contextMetadata;
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("grid", (bVar == null || (contextMetadata = bVar.getContextMetadata()) == null) ? null : contextMetadata.getRequestId());
            jSONObject.put("queryUniqueId", this.f63949d);
            JSONObject jSONObjectPut = jSONObject.put("query", this.b);
            string = jSONObjectPut == null ? jSONObjectPut.toString() : JSONObjectInstrumentation.toString(jSONObjectPut);
        } catch (JSONException e2) {
            w.l("SearchRestaurantAnalytics", e2);
            string = "{}";
        }
        String str2 = this.f63947a;
        if (bVar != null && (aVarA3 = bVar.a()) != null && (listD = aVarA3.d()) != null) {
            Iterator it = listD.iterator();
            while (it.hasNext()) {
                for (d dVar : ((in.swiggy.android.tejas.feature.listing.facets.model.e) it.next()).e()) {
                    String id = dVar.a().getId();
                    String title = dVar.a().getTitle();
                    id.getClass();
                    title.getClass();
                    try {
                        JSONObject jSONObject2 = new JSONObject("{}");
                        jSONObject2.put(id, title);
                        String string2 = JSONObjectInstrumentation.toString(jSONObject2);
                        string2.getClass();
                        str = string2;
                    } catch (JSONException e3) {
                        w.l("SearchUtils", e3);
                        str = "{}";
                    }
                    dVar.setAnalyticsData(new AnalyticsData(str2, str, string, "impression-facet", "click-facet", null, null, null, 224, null));
                }
            }
        }
        if (bVar != null && (aVarA2 = bVar.a()) != null && (listL = aVarA2.l()) != null) {
            for (n nVar : listL) {
                nVar.j(new AnalyticsData(str2, nVar.e(), string, "impression-sort-attribute", "click-sort-attribute", null, null, null, 224, null));
            }
        }
        if (bVar == null || (aVarA = bVar.a()) == null) {
            return;
        }
        aVarA.r(new AnalyticsData(str2, null, string, "impression-sort-widget", "click-sort-widget", null, null, null, 226, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.listingkit.interfaces.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final AnalyticsData a(int i2, ListingCardEntity listingCardEntity) {
        String strD;
        String requestId;
        String str;
        String strD2;
        String strD3;
        String str2;
        Map<String, String> map;
        AnalyticsData analyticsData;
        listingCardEntity.getClass();
        boolean z = listingCardEntity instanceof RestaurantEntity;
        String str3 = this.f63947a;
        String str4 = this.f63948c;
        String str5 = "";
        String str6 = this.f63949d;
        String str7 = this.b;
        if (!z) {
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a) {
                in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a aVar = (in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a) listingCardEntity;
                AnalyticsData analyticsData2 = aVar.getAnalyticsData();
                String impressionObjectName = analyticsData2 != null ? analyticsData2.getImpressionObjectName() : null;
                AnalyticsData analyticsData3 = aVar.getAnalyticsData();
                String clickObjectName = analyticsData3 != null ? analyticsData3.getClickObjectName() : null;
                AnalyticsData analyticsData4 = aVar.getAnalyticsData();
                String value = analyticsData4 != null ? analyticsData4.getValue() : null;
                AnalyticsData analyticsData5 = aVar.getAnalyticsData();
                String context = analyticsData5 != null ? analyticsData5.getContext() : null;
                if (impressionObjectName == null) {
                    impressionObjectName = "impression-unserviceable-card";
                }
                String str8 = impressionObjectName;
                if (clickObjectName == null) {
                    clickObjectName = "click-unserviceable-card";
                }
                if (context == null) {
                    r rVar = t.f32023a;
                    RequestContextMetadata contextMetadata = aVar.getContextMetadata();
                    Map mapG = p0.g(new Pair("grid", contextMetadata != null ? contextMetadata.getRequestId() : null), new Pair("queryUniqueId", str6), new Pair("query", str7));
                    try {
                        r rVar2 = t.f32023a;
                        rVar2.getClass();
                        z1 z1Var = z1.f88597a;
                        strD3 = rVar2.d(new r0(z1Var, j.x(z1Var)), mapG);
                    } catch (Throwable th) {
                        w.l(t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while encoding : ", th.getMessage())));
                        strD3 = null;
                    }
                    context = strD3;
                }
                return new AnalyticsData(str3, value, context, str8, clickObjectName, null, null, null, 224, null);
            }
            if (listingCardEntity instanceof i) {
                i iVar = (i) listingCardEntity;
                if (a.f63946a[iVar.a().c().ordinal()] == 1) {
                    AnalyticsData analyticsData6 = iVar.getAnalyticsData();
                    String context2 = analyticsData6 != null ? analyticsData6.getContext() : null;
                    if (context2 == null) {
                        r rVar3 = t.f32023a;
                        RequestContextMetadata contextMetadata2 = iVar.getContextMetadata();
                        Map mapG2 = p0.g(new Pair("grid", contextMetadata2 != null ? contextMetadata2.getRequestId() : null), new Pair("queryUniqueId", str6), new Pair("query", str7));
                        try {
                            r rVar4 = t.f32023a;
                            rVar4.getClass();
                            z1 z1Var2 = z1.f88597a;
                            strD2 = rVar4.d(new r0(z1Var2, j.x(z1Var2)), mapG2);
                        } catch (Throwable th2) {
                            w.l(t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while encoding : ", th2.getMessage())));
                            strD2 = null;
                        }
                        str = strD2;
                    } else {
                        str = context2;
                    }
                    return new AnalyticsData(str3, null, str, "impression-no-results-card", "click-no-results-card", null, null, null, 226, null);
                }
            } else if (listingCardEntity instanceof DinersoneRestaurantEntity) {
                r rVar5 = t.f32023a;
                RequestContextMetadata contextMetadata3 = ((DinersoneRestaurantEntity) listingCardEntity).getContextMetadata();
                if (contextMetadata3 != null && (requestId = contextMetadata3.getRequestId()) != null) {
                    str5 = requestId;
                }
                Map mapG3 = p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str5), new Pair("queryUniqueId", str6), new Pair("query", str7), new Pair("tid", str4), new Pair("fromGlobalSearch", String.valueOf(this.f63950e)));
                try {
                    r rVar6 = t.f32023a;
                    rVar6.getClass();
                    z1 z1Var3 = z1.f88597a;
                    strD = rVar6.d(new r0(z1Var3, z1Var3), mapG3);
                } catch (Throwable th3) {
                    w.l(t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while encoding : ", th3.getMessage())));
                    strD = null;
                }
                return new AnalyticsData("DO-srp", null, strD, null, null, null, null, null, AnalyticsEvent.EVENT_TYPE_LIMIT, null);
            }
            return null;
        }
        RestaurantEntity restaurantEntity = (RestaurantEntity) listingCardEntity;
        Restaurant data = restaurantEntity.getData();
        String str9 = data.adTrackingID;
        str9.getClass();
        if (StringsKt.T(str9) || !data.isSld) {
            String str10 = data.adTrackingID;
            str10.getClass();
            if (StringsKt.T(str10)) {
                str2 = data.isSld ? "-sld" : null;
            } else {
                str2 = "-ad";
            }
        } else {
            str2 = "-sld-ad";
        }
        FeaturedSection featuredSection = restaurantEntity.getData().featuredSectionInfo;
        String sectionTitle = featuredSection != null ? featuredSection.getSectionTitle() : null;
        if (sectionTitle == null || StringsKt.T(sectionTitle) || (analyticsData = restaurantEntity.getAnalyticsData()) == null) {
            map = null;
        } else {
            map = null;
            analyticsData.addExtraParam(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.SUB_SECTION, sectionTitle));
        }
        AnalyticsData analyticsData7 = restaurantEntity.getAnalyticsData();
        Map<String, String> extraData = analyticsData7 != null ? analyticsData7.getExtraData() : map;
        if (!u.K(extraData)) {
            extraData = map;
        }
        if (extraData != null) {
            coil3.svg.internal.a.g(data, extraData);
        }
        AnalyticsData analyticsData8 = restaurantEntity.getAnalyticsData();
        if (analyticsData8 == null) {
            String strConcat = "impression-restaurant";
            if (str2 != null) {
                x.p(str2, "-ad", false);
                strConcat = "impression-restaurant".concat(str2);
            }
            String strConcat2 = "click-restaurant".concat(str2 != null ? str2 : "");
            String str11 = data.mId;
            String str12 = data.adTrackingID;
            str12.getClass();
            boolean zT = StringsKt.T(str12);
            String str13 = str12;
            if (zT) {
                str13 = map;
            }
            str4.getClass();
            str7.getClass();
            f fVar = new f(8);
            in.swiggy.android.feature.logout.a.S(fVar, "tid", str4);
            in.swiggy.android.feature.logout.a.S(fVar, "query", str7);
            if (str13 != 0) {
                in.swiggy.android.feature.logout.a.S(fVar, "adTrackingId", str13);
            }
            if (str6 != null) {
                in.swiggy.android.feature.logout.a.S(fVar, "queryUniqueId", str6);
            }
            String string = fVar.b().toString();
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata4 = restaurantEntity.getContextMetadata();
            String requestId2 = contextMetadata4 != null ? contextMetadata4.getRequestId() : map;
            String widgetId = restaurantEntity.getWidgetId();
            String strL = x0.l("PH", String.valueOf(h0.T(data) || data.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a());
            FeaturedSection featuredSection2 = restaurantEntity.getData().featuredSectionInfo;
            String sectionTitle2 = featuredSection2 != null ? featuredSection2.getSectionTitle() : map;
            aVar2.getClass();
            analyticsData8 = new AnalyticsData(str3, str11, string, strConcat, strConcat2, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.l(requestId2, widgetId, strL, sectionTitle2, data), 96, null);
        }
        Map<String, String> extraData2 = analyticsData8.getExtraData();
        Map<String, String> map2 = u.K(extraData2) ? extraData2 : map;
        if (map2 != null && data.restaurantDisplayType == RestaurantDisplayType.BigCard) {
            map2.put("display_type", "BIG_CARD");
        }
        return analyticsData8;
    }
}
