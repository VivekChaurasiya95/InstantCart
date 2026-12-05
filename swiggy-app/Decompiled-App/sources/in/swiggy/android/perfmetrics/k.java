package in.swiggy.android.perfmetrics;

import android.os.Build;
import android.os.Process;
import in.swiggy.android.perfkit.startup.StartupPerfContentProvider;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f62131a = new ConcurrentLinkedQueue();
    public static final LinkedHashMap b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f62132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static long f62133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy f62134e;

    static {
        new LinkedHashMap();
        f62132c = new ArrayList();
        f62134e = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(15));
    }

    public static long a() {
        if (Build.VERSION.SDK_INT < 28) {
            return Process.getStartUptimeMillis();
        }
        long startUptimeMillis = Process.getStartUptimeMillis();
        long j2 = f62133d - startUptimeMillis;
        return (j2 > 60000 || j2 <= 0) ? StartupPerfContentProvider.f62039a : startUptimeMillis;
    }

    public static in.swiggy.android.perfmetrics.model.a b(in.swiggy.android.perfmetrics.model.a aVar) {
        if (aVar.f62140f) {
            String str = aVar.b;
            String str2 = aVar.f62136a;
            str.getClass();
            str2.getClass();
            String strConcat = str.concat(str2);
            LinkedHashMap linkedHashMap = b;
            in.swiggy.android.perfmetrics.model.a aVar2 = (in.swiggy.android.perfmetrics.model.a) linkedHashMap.get(strConcat);
            if (aVar2 != null) {
                return aVar2;
            }
            linkedHashMap.put(aVar.f62141g, aVar);
        }
        if (aVar.f62139e == -1) {
            return aVar;
        }
        if (f62131a.isEmpty()) {
            f62132c.add(aVar);
            return aVar;
        }
        c(aVar);
        return aVar;
    }

    public static void c(in.swiggy.android.perfmetrics.model.a aVar) {
        for (in.swiggy.android.perfmetrics.sinks.a aVar2 : f62131a) {
            aVar2.getClass();
            aVar.getClass();
            aVar2.f62143a.e(aVar.f62142h, aVar.f62139e - aVar.f62138d, aVar.f62137c);
        }
    }
}
