package in.swiggy.android.compose.screen.host;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ce implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34757a;
    public final /* synthetic */ pb b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ id f34758c;

    public /* synthetic */ ce(pb pbVar, id idVar, int i2) {
        this.f34757a = i2;
        this.b = pbVar;
        this.f34758c = idVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        String str2;
        int i2 = this.f34757a;
        String str3 = "-";
        id idVar = this.f34758c;
        pb pbVar = this.b;
        switch (i2) {
            case 0:
                String str4 = (String) obj;
                int iIntValue = ((Integer) obj2).intValue();
                str4.getClass();
                fd fdVar = (fd) idVar;
                Restaurant restaurant = fdVar.f34927a;
                Map map = fdVar.b;
                restaurant.getClass();
                map.getClass();
                in.swiggy.android.analytics.interfaces.a aVar = pbVar.p;
                String str5 = restaurant.mId;
                JSONObject jSONObject = new JSONObject();
                RestaurantSla restaurantSla = restaurant.sla;
                if (restaurantSla != null && (str = restaurantSla.serviceability) != null) {
                    str3 = str;
                }
                jSONObject.put("restaurant_serviceability", str3);
                jSONObject.put("restaurant_availability", String.valueOf(restaurant.q()));
                aVar.d(aVar.i("menu", "click-outlet-dropdown", str5, "", JSONObjectInstrumentation.toString(jSONObject), map));
                String str6 = restaurant.mId;
                String str7 = str6 == null ? "" : str6;
                in.swiggy.android.analytics.interfaces.a aVar2 = pbVar.p;
                Integer intOrNull = StringsKt.toIntOrNull(str7);
                if (intOrNull != null) {
                    iIntValue = intOrNull.intValue();
                }
                Integer numValueOf = Integer.valueOf(iIntValue);
                String str8 = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
                String str9 = str8 == null ? "null" : str8;
                String str10 = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                aVar2.k(new in.swiggy.android.analytics.attribution.b("outlet_selector", "outlet", str7, (String) null, new in.swiggy.android.analytics.attribution.a(null, null, numValueOf, null, null, null, null, null, null, str9, str10 == null ? "null" : str10, null, null, null, 14843), 40));
                pbVar.z4(str4, "store-selector");
                break;
            default:
                String str11 = (String) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                str11.getClass();
                zc zcVar = (zc) idVar;
                Restaurant restaurant2 = zcVar.f36005a;
                Map map2 = zcVar.f36006c;
                restaurant2.getClass();
                map2.getClass();
                in.swiggy.android.analytics.interfaces.a aVar3 = pbVar.p;
                String str12 = restaurant2.mId;
                JSONObject jSONObject2 = new JSONObject();
                RestaurantSla restaurantSla2 = restaurant2.sla;
                if (restaurantSla2 != null && (str2 = restaurantSla2.serviceability) != null) {
                    str3 = str2;
                }
                jSONObject2.put("restaurant_serviceability", str3);
                jSONObject2.put("restaurant_availability", String.valueOf(restaurant2.q()));
                aVar3.d(aVar3.i("menu", "click-outlet-dropdown", str12, "", JSONObjectInstrumentation.toString(jSONObject2), map2));
                String str13 = restaurant2.mId;
                String str14 = str13 == null ? "" : str13;
                in.swiggy.android.analytics.interfaces.a aVar4 = pbVar.p;
                Integer intOrNull2 = StringsKt.toIntOrNull(str14);
                if (intOrNull2 != null) {
                    iIntValue2 = intOrNull2.intValue();
                }
                Integer numValueOf2 = Integer.valueOf(iIntValue2);
                String str15 = (String) map2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
                String str16 = str15 == null ? "null" : str15;
                String str17 = (String) map2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                aVar4.k(new in.swiggy.android.analytics.attribution.b("outlet_selector", "outlet", str14, (String) null, new in.swiggy.android.analytics.attribution.a(null, null, numValueOf2, null, null, null, null, null, null, str16, str17 == null ? "null" : str17, null, null, null, 14843), 40));
                pbVar.z4(str11, null);
                break;
        }
        return Unit.f87273a;
    }
}
