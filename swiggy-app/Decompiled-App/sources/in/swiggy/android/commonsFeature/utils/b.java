package in.swiggy.android.commonsFeature.utils;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.commons.utils.imageutil.g;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static void a(int i2, String str, String str2, String str3, String str4) {
        str3.getClass();
        str4.getClass();
        String strP = l.p(l.p(l.p("video_error_nr_error_code : " + i2 + " ", "video_error_nr_error_code_name : ", str, " "), "video_error_nr_error_message : ", str2, " "), "video_error_nr_video_id : ", str3, " ");
        if (!StringsKt.T(str4)) {
            strP = l.p(strP, "video_error_nr_video_url : ", str4, " ");
        }
        LogInstrumentation.v("video_error_nr : ", strP + "video_error_video_param_xp : " + g.f31992d + " ");
    }

    public static void b(int i2, String str, String str2, String str3, in.swiggy.android.analytics.newrelic.b bVar, String str4) {
        str3.getClass();
        bVar.getClass();
        str4.getClass();
        LinkedHashMap linkedHashMapI = p0.i(new Pair("video_error_nr_error_code", String.valueOf(i2)), new Pair("video_error_nr_error_code_name", str), new Pair("video_error_nr_error_message", str2), new Pair("video_error_nr_video_id", str3), new Pair("video_error_video_param_xp", g.f31992d));
        if (!StringsKt.T(str4)) {
            linkedHashMapI.put("video_error_nr_video_url", str4);
        }
        bVar.a("video_error_nr", linkedHashMapI);
    }

    public static void c(Map map, Uri uri, long j2, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.analytics.newrelic.b bVar2, Integer num) {
        String strValueOf;
        String str;
        map.getClass();
        uri.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        bVar2.getClass();
        if (num == null || (strValueOf = String.valueOf(num.intValue())) == null) {
            strValueOf = "Unknown";
        }
        if (Boolean.parseBoolean(sharedPreferences.getString("migration_to_imagekit_flag", "true"))) {
            List list = (List) map.get(Constants.Network.CONTENT_TYPE_HEADER);
            String lowerCase = null;
            String str2 = list != null ? (String) list.get(0) : null;
            List list2 = (List) map.get("content-length");
            String str3 = list2 != null ? (String) list2.get(0) : null;
            String host = uri.getHost();
            if (map.isEmpty() || !x.q(host, "media-assets.swiggy.com", false)) {
                return;
            }
            List list3 = (List) map.get(String.valueOf(sharedPreferences.getString("media_platform_hit_miss_header", "X-Cache")));
            if (list3 != null && (str = (String) list3.get(0)) != null) {
                lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            }
            bVar2.a("mp_details_videos", p0.e(new Pair("mp_variant", "imagekit"), new Pair("mp_cdn_status", String.valueOf(lowerCase)), new Pair("mp_content_type", String.valueOf(str2)), new Pair("mp_content_length", String.valueOf(str3)), new Pair("mp_url", uri.toString()), new Pair("mp_response_time", Long.valueOf(j2)), new Pair("mp_response_code", strValueOf)));
        }
    }
}
