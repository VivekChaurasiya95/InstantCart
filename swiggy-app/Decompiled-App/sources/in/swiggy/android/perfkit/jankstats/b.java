package in.swiggy.android.perfkit.jankstats;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile in.swiggy.android.perfkit.jankstats.internal.i f61866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile in.swiggy.android.perfkit.utils.b f61867e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f61864a = new b();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f61865c = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new in.swiggy.android.nux.feature.fraudDetection.a(8));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.moengage.core.internal.cache.b f61868f = new com.moengage.core.internal.cache.b(1);

    public static String a(Activity activity) {
        activity.getClass();
        return c(activity);
    }

    public static void b(Activity activity, d dVar) {
        boolean zRemove;
        in.swiggy.android.perfkit.jankstats.internal.i iVar;
        activity.getClass();
        String strC = c(activity);
        int i2 = 0;
        if (dVar == null) {
            zRemove = b.remove(strC) != null;
        } else {
            zRemove = b.remove(strC, dVar);
        }
        if (!zRemove || (iVar = f61866d) == null) {
            return;
        }
        e(new a(strC, activity, iVar, i2));
    }

    public static String c(Activity activity) {
        return androidx.compose.ui.unit.a.i(System.identityHashCode(activity), activity.getClass().getName(), "_");
    }

    public static void d(String str, PerfkitLogLevel perfkitLogLevel, String str2, Throwable th) {
        in.swiggy.android.perfkit.utils.b bVar = f61867e;
        if (bVar != null) {
            bVar.a(new in.swiggy.android.perfkit.logging.a("jankstats", str, perfkitLogLevel, str2, null, th, 16));
        }
    }

    public static void e(Function0 function0) {
        in.swiggy.android.composer.feature.voiceSearch.ui.f fVar = new in.swiggy.android.composer.feature.voiceSearch.ui.f(24, function0);
        if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
            fVar.invoke();
        } else {
            if (((Handler) f61865c.getF87262a()).post(new in.swiggy.android.imOverlay.ui.b(fVar, 20))) {
                return;
            }
            d("main_dispatch_rejected", PerfkitLogLevel.WARN, "Unable to enqueue JankMonitor lifecycle work", null);
        }
    }

    public static void f(Activity activity, d dVar) {
        Object failure;
        in.swiggy.android.perfkit.jankstats.internal.i iVar;
        activity.getClass();
        dVar.getClass();
        String strC = c(activity);
        try {
            k kVar = Result.b;
            failure = d.a(dVar, p0.o(dVar.b()));
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            d("invalid_screen_metadata", PerfkitLogLevel.WARN, "Ignoring invalid screen metadata", thA);
            return;
        }
        d dVar2 = (d) failure;
        if (dVar2.c((d) b.put(strC, dVar2)) || (iVar = f61866d) == null) {
            return;
        }
        e(new g1(strC, dVar2, activity, iVar, 5));
    }
}
