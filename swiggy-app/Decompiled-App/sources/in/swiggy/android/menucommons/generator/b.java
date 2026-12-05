package in.swiggy.android.menucommons.generator;

import com.facebook.appevents.j;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import java.util.Map;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public static String a(a aVar, String str) {
        StringBuilder sb = new StringBuilder();
        RestaurantEntity restaurantEntity = aVar.f56127a;
        Map map = aVar.b;
        RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        RequestContextMetadata contextMetadata2 = restaurantEntity.getContextMetadata();
        String requestSource = contextMetadata2 != null ? contextMetadata2.getRequestSource() : null;
        String str2 = restaurantEntity.getData().mId;
        boolean z = restaurantEntity.getData().isSld;
        boolean z2 = restaurantEntity.getData().isPromoted;
        String str3 = map != null ? (String) map.get("query") : null;
        String str4 = map != null ? (String) map.get("submitAction") : null;
        String str5 = map != null ? (String) map.get("suggestType") : null;
        String str6 = map != null ? (String) map.get(APIConstants.PAYMENT_API_META_DATA) : null;
        String str7 = map != null ? (String) map.get("menu_item_id") : null;
        String str8 = map != null ? (String) map.get("launch_source") : null;
        String str9 = str6;
        String str10 = map != null ? (String) map.get("menu_scroll_identifier_id") : null;
        sb.append((str == null || StringsKt.T(str)) ? w.k("swiggy://menu?restaurant_id=", str2) : str);
        if (str == null || !StringsKt.K(str, "isSld", false)) {
            j.i(sb, Boolean.valueOf(z), "isSld");
        }
        if (str == null || !StringsKt.K(str, "launch_source", false)) {
            j.i(sb, str8, "launch_source");
        }
        if (str == null || !StringsKt.K(str, "source", false)) {
            j.i(sb, requestSource, "source");
        }
        if (str == null || !StringsKt.K(str, "sourceRequestId", false)) {
            j.i(sb, requestId, "sourceRequestId");
        }
        if (str == null || !StringsKt.K(str, CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, false)) {
            j.i(sb, Boolean.valueOf(z2), CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED);
        }
        if (str == null || !StringsKt.K(str, "query", false)) {
            j.i(sb, str3, "query");
        }
        if (str == null || !StringsKt.K(str, "submitAction", false)) {
            j.i(sb, str4, "submitAction");
        }
        if (str == null || !StringsKt.K(str, "suggestType", false)) {
            j.i(sb, str5, "suggestType");
        }
        if (str == null || !StringsKt.K(str, APIConstants.PAYMENT_API_META_DATA, false)) {
            j.i(sb, str9, APIConstants.PAYMENT_API_META_DATA);
        }
        if (str == null || !StringsKt.K(str, "menu_item_id", false)) {
            j.i(sb, str7, "menu_item_id");
        }
        if (str == null || !StringsKt.K(str, "menu_scroll_identifier_id", false)) {
            j.i(sb, str10, "menu_scroll_identifier_id");
        }
        return sb.toString();
    }
}
