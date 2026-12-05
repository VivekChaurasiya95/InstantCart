package in.swiggy.android.perfkit.perfkit;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.perfkit.jankstats.h;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.b0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Regex f61942e = new Regex("[A-Za-z0-9_]{1,80}");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List f61943f = a0.j("total_recyclerviews", "total_inflations", "total_bindings", "avg_inflation_time_ms", "avg_binding_time_ms", "viewholder_creation_avoidance_rate", "precache_hit_rate");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f61944a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f61945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.nux.feature.fraudDetection.a f61946d;

    public b(dagger.a aVar, boolean z, LinkedHashMap linkedHashMap, in.swiggy.android.nux.feature.fraudDetection.a aVar2) {
        aVar.getClass();
        this.f61944a = aVar;
        this.b = z;
        this.f61945c = linkedHashMap;
        this.f61946d = aVar2;
    }

    public static int a(String str, Map map) {
        Object obj = map.get(str);
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            return number.intValue();
        }
        return 0;
    }

    public static void c(Object obj, String str, LinkedHashMap linkedHashMap) {
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 != null) {
            String str3 = StringsKt.T(str2) ? null : str2;
            if (str3 != null) {
                linkedHashMap.put(str, str3);
            }
        }
    }

    public static void d(LinkedHashMap linkedHashMap, Map map, boolean z, String str, String str2, double d2) {
        Object obj = map.get(str2);
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            double dDoubleValue = number.doubleValue();
            Double dValueOf = Double.valueOf(dDoubleValue);
            if (Math.abs(dDoubleValue) > Double.MAX_VALUE || dDoubleValue < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                dValueOf = null;
            }
            if (dValueOf != null) {
                double dDoubleValue2 = dValueOf.doubleValue();
                if (z || dDoubleValue2 >= d2) {
                    Object obj2 = map.get(str);
                    String str3 = obj2 instanceof String ? (String) obj2 : null;
                    if (str3 != null) {
                        String str4 = f61942e.f(str3) ? str3 : null;
                        if (str4 != null) {
                            linkedHashMap.put(str, b0.I(80, str4));
                            linkedHashMap.put(str2, dValueOf);
                        }
                    }
                }
            }
        }
    }

    public final void b(h hVar) {
        hVar.getClass();
        d0 d0VarA = in.swiggy.android.commons.utils.f.a();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        n.w(d0VarA, kotlinx.coroutines.scheduling.d.f88225a, null, new JankStatsMetricsHandler$onJankMetricsReported$1(this, hVar, null), 2);
    }
}
