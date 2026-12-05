package in.swiggy.android.feature.rating;

import android.content.SharedPreferences;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    public static final EdmRatingType a(String str) {
        if ("delivery".equals(str)) {
            return EdmRatingType.delivery;
        }
        return "instamart".equals(str) ? EdmRatingType.instamart : EdmRatingType.restaurant;
    }

    public static String b(SharedPreferences sharedPreferences, String str, EdmRatingType edmRatingType, int i2, boolean z, String str2, String str3, String str4, int i3) {
        if ((i3 & 32) != 0) {
            str3 = null;
        }
        if ((i3 & 64) != 0) {
            str4 = null;
        }
        sharedPreferences.getClass();
        str.getClass();
        edmRatingType.getClass();
        HttpUrl.Companion companion = HttpUrl.INSTANCE;
        String string = sharedPreferences.getString("android_rating_web_page_url", "https://www.swiggy.com/rate/{orderId}");
        HttpUrl.Builder builderAddQueryParameter = companion.get(x.t(string != null ? string : "https://www.swiggy.com/rate/{orderId}", "{orderId}", str, false)).newBuilder().addQueryParameter("type", edmRatingType.name()).addQueryParameter("rating", String.valueOf(i2)).addQueryParameter("rateAll", String.valueOf(z));
        if (str2 != null && !StringsKt.T(str2)) {
            builderAddQueryParameter.addQueryParameter("rating_source", str2);
        }
        if (str3 != null && !StringsKt.T(str3)) {
            builderAddQueryParameter.addQueryParameter(EntityTileTextContainer.TITLE, str3);
        }
        if (str4 != null && !StringsKt.T(str4)) {
            builderAddQueryParameter.addQueryParameter("businessLine", str4);
        }
        return builderAddQueryParameter.build().getUrl();
    }
}
