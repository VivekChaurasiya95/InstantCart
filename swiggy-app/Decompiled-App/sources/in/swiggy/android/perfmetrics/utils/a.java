package in.swiggy.android.perfmetrics.utils;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f62144a = new LinkedHashMap();
    public static final LinkedHashMap b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Map f62145c = p0.c();

    public static void a(Object obj, String str, String str2) {
        str.getClass();
        str2.getClass();
        obj.getClass();
        LinkedHashMap linkedHashMap = f62144a;
        Object linkedHashMap2 = linkedHashMap.get(str);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put(str, linkedHashMap2);
        }
        ((Map) linkedHashMap2).put(str2, obj);
    }

    public static String b(String str) {
        str.getClass();
        return "discovery-fragment-".concat(str);
    }

    public static boolean c(IFeatureFlags iFeatureFlags) {
        return com.airbnb.lottie.compose.a.C(iFeatureFlags, "android_enable_add_perf_attribution_metrics", true);
    }
}
