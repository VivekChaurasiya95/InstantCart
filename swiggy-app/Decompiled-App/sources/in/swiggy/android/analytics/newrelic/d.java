package in.swiggy.android.analytics.newrelic;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.random.Random;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f30087a = new Regex("Failed with (\\d{3})(?:\\s|$)");

    public static final void a(b bVar, String str, String str2, String str3, String str4, String str5) {
        bVar.getClass();
        Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, str);
        if (str2 == null) {
            str2 = "";
        }
        Pair pair2 = new Pair("lottie_url", str2);
        if (str3 == null) {
            str3 = "";
        }
        LinkedHashMap linkedHashMapI = p0.i(pair, pair2, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str3), new Pair("business_line", "Instamart"));
        if (str4 != null) {
            linkedHashMapI.put("screen_name", str4);
        }
        if (str5 != null) {
            linkedHashMapI.put("banner_id", str5);
        }
        bVar.a("instamart_widget_lottie_not_found", linkedHashMapI);
    }

    public static final void b(b bVar, String str, String str2, String str3, String str4, String str5, String str6) {
        in.swiggy.android.feature.featureFlags.model.c cVarE;
        int i2;
        bVar.getClass();
        a aVar = com.bumptech.glide.e.f15018a;
        if (aVar == null || (cVarE = ((in.swiggy.android.utils.metadata.a) aVar).e()) == null || !cVarE.f48713a || (i2 = cVarE.b) <= 0) {
            return;
        }
        if (i2 < 100) {
            Random.f87473a.getClass();
            if (Random.b.d(0, 100) >= i2) {
                return;
            }
        }
        Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, str);
        if (str2 == null) {
            str2 = "";
        }
        Pair pair2 = new Pair("lottie_url", str2);
        if (str3 == null) {
            str3 = "";
        }
        LinkedHashMap linkedHashMapI = p0.i(pair, pair2, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str3));
        if (str4 != null) {
            linkedHashMapI.put("screen_name", str4);
        }
        if (str5 != null) {
            linkedHashMapI.put("business_line", str5);
        }
        if (str6 != null) {
            linkedHashMapI.put("banner_id", str6);
        }
        bVar.a("lottie_no_fallback_metric", linkedHashMapI);
    }

    public static final void c(b bVar, String str, String str2, String str3, String str4, String str5, String str6) {
        in.swiggy.android.feature.featureFlags.model.c cVarE;
        int i2;
        bVar.getClass();
        a aVar = com.bumptech.glide.e.f15018a;
        if (aVar == null || (cVarE = ((in.swiggy.android.utils.metadata.a) aVar).e()) == null || !cVarE.f48713a || (i2 = cVarE.f48714c) <= 0) {
            return;
        }
        if (i2 < 100) {
            Random.f87473a.getClass();
            if (Random.b.d(0, 100) >= i2) {
                return;
            }
        }
        Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, str);
        if (str2 == null) {
            str2 = "";
        }
        Pair pair2 = new Pair("video_id", str2);
        if (str3 == null) {
            str3 = "";
        }
        LinkedHashMap linkedHashMapI = p0.i(pair, pair2, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str3));
        if (str4 != null) {
            linkedHashMapI.put("screen_name", str4);
        }
        if (str5 != null) {
            linkedHashMapI.put("business_line", str5);
        }
        if (str6 != null) {
            linkedHashMapI.put("banner_id", str6);
        }
        bVar.a("video_no_thumbnail_metric", linkedHashMapI);
    }
}
