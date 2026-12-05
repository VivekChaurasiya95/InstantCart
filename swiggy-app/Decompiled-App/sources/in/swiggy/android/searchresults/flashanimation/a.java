package in.swiggy.android.searchresults.flashanimation;

import android.content.SharedPreferences;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import java.util.HashMap;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f64013a;
    public final HashMap b;

    public a(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f64013a = sharedPreferences;
        this.b = new HashMap();
    }

    public final boolean a(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (!StringsKt.T(str2) && !str.equals(str2) && (str.equals(OrderInfo.JOB_TYPE_INSTAMART) || str2.equals(OrderInfo.JOB_TYPE_INSTAMART))) {
            HashMap map = this.b;
            if (!map.isEmpty() || this.f64013a.getInt("instamart_search_on_boarding_animation_count_v2", 0) < 5) {
                Boolean bool = (Boolean) map.get(str2);
                if (!(bool != null ? bool.booleanValue() : false)) {
                    return true;
                }
            }
        }
        return false;
    }
}
