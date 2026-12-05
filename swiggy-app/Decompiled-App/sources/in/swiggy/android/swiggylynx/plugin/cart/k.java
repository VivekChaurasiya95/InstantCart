package in.swiggy.android.swiggylynx.plugin.cart;

import android.app.ActivityManager;
import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import org.apache.commons.io.FileUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k {

    @NotNull
    public static final j Companion = new j();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List f65082e = a0.j("prefetchSnapshotDurationMs", "portalCountSnapshotDurationMs", "mroApplyDurationMs", "subscriptionUpdateDurationMs", "removedCartCleanupDurationMs", "parentMetadataDurationMs", "addressSyncDurationMs", "irctcUpdateDurationMs", "nativeCountSnapshotDurationMs");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f65083a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f65084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f65085d;

    public k(long j2) {
        in.swiggy.android.searchresults.aisearchloader.b bVar = new in.swiggy.android.searchresults.aisearchloader.b(23);
        this.f65083a = j2;
        this.b = bVar;
        this.f65084c = new LinkedHashMap();
    }

    public final void a(Context context, in.swiggy.android.analytics.newrelic.b bVar, String str) {
        Object failure;
        Object failure2;
        int memoryClass;
        Object failure3;
        boolean zIsLowRamDevice;
        Object failure4;
        Object failure5;
        Object failure6;
        String str2;
        Map mapG;
        MapBuilder mapBuilder;
        Iterator it;
        context.getClass();
        str.getClass();
        long jLongValue = ((Number) this.b.invoke()).longValue() - this.f65083a;
        if (jLongValue < 0) {
            jLongValue = 0;
        }
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        try {
            kotlin.k kVar = Result.b;
            Object systemService = applicationContext.getSystemService("activity");
            failure = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        ActivityManager activityManager = (ActivityManager) failure;
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            failure2 = memoryInfo;
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                failure2 = memoryInfo;
            }
        } catch (Throwable th2) {
            kotlin.k kVar3 = Result.b;
            failure2 = new Result.Failure(th2);
        }
        ActivityManager.MemoryInfo memoryInfo2 = (ActivityManager.MemoryInfo) (failure2 instanceof Result.Failure ? null : failure2);
        if (activityManager != null) {
            try {
                memoryClass = activityManager.getMemoryClass();
            } catch (Throwable th3) {
                kotlin.k kVar4 = Result.b;
                failure3 = new Result.Failure(th3);
            }
        } else {
            memoryClass = 0;
        }
        failure3 = Integer.valueOf(memoryClass);
        if (failure3 instanceof Result.Failure) {
            failure3 = 0;
        }
        int iIntValue = ((Number) failure3).intValue();
        if (activityManager != null) {
            try {
                zIsLowRamDevice = activityManager.isLowRamDevice();
            } catch (Throwable th4) {
                kotlin.k kVar5 = Result.b;
                failure4 = new Result.Failure(th4);
            }
        } else {
            zIsLowRamDevice = false;
        }
        failure4 = Boolean.valueOf(zIsLowRamDevice);
        Object obj = Boolean.FALSE;
        if (failure4 instanceof Result.Failure) {
            failure4 = obj;
        }
        Boolean bool = (Boolean) failure4;
        boolean zBooleanValue = bool.booleanValue();
        long j2 = (memoryInfo2 != null ? memoryInfo2.totalMem : 0L) / FileUtils.ONE_MB;
        try {
            try {
                in.swiggy.android.perfkit.perfprofiling.a aVar = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
                failure5 = in.swiggy.android.perfkit.perfprofiling.a.b(2).name();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    LinkedHashMap linkedHashMap = this.f65084c;
                    if (!zHasNext) {
                        mapBuilder.putAll(linkedHashMap);
                        mapBuilder.putAll(mapG);
                        bVar.a("mro_update_local_cart_performance", mapBuilder.b());
                        return;
                    } else {
                        String str3 = (String) it.next();
                        Long l2 = (Long) linkedHashMap.get(str3);
                        mapBuilder.put(str3, Long.valueOf(l2 != null ? l2.longValue() : 0L));
                    }
                }
            } catch (Throwable th5) {
                kotlin.k kVar6 = Result.b;
                failure5 = new Result.Failure(th5);
            }
            in.swiggy.android.perfkit.perfprofiling.a aVar2 = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
            failure6 = in.swiggy.android.perfkit.perfprofiling.a.b(1).name();
        } catch (Throwable th6) {
            kotlin.k kVar7 = Result.b;
            failure6 = new Result.Failure(th6);
        }
        if (failure5 instanceof Result.Failure) {
            failure5 = "UNKNOWN";
        }
        String str4 = (String) failure5;
        String str5 = (String) (failure6 instanceof Result.Failure ? "UNKNOWN" : failure6);
        Pair pair = new Pair("totalRamMb", Long.valueOf(j2));
        Pair pair2 = new Pair("memoryClassMb", Integer.valueOf(iIntValue));
        Pair pair3 = new Pair("isLowRamDevice", bool);
        Pair pair4 = new Pair("isSystemLowMemory", Boolean.valueOf(memoryInfo2 != null ? memoryInfo2.lowMemory : false));
        if (iIntValue <= 0) {
            str2 = "unknown";
        } else if (zBooleanValue || iIntValue <= 128) {
            str2 = "low";
        } else {
            str2 = iIntValue <= 256 ? "medium" : "high";
        }
        mapG = p0.g(pair, pair2, pair3, pair4, new Pair("deviceTier", str2), new Pair("memoryPerformanceLevel", str4), new Pair("framePerformanceLevel", str5));
        mapBuilder = new MapBuilder();
        mapBuilder.put("isMro", Boolean.TRUE);
        mapBuilder.put("cartCount", Integer.valueOf(this.f65085d));
        mapBuilder.put("nativeUpdateLocalCartDurationMs", Long.valueOf(jLongValue));
        mapBuilder.put("nativeUpdateLocalCartExceeded10s", Boolean.valueOf(jLongValue > 10000));
        mapBuilder.put("outcome", str);
        it = f65082e.iterator();
    }
}
