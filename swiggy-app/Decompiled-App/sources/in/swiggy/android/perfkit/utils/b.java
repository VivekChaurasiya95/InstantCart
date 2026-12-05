package in.swiggy.android.perfkit.utils;

import in.swiggy.android.menucommons.prefetch.c;
import in.swiggy.android.mvvm.viewmodels.address.e;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ILogger$Level f62104a;
    public volatile in.swiggy.android.analytics.gtm.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f62105c;

    public b() {
        ILogger$Level iLogger$Level = ILogger$Level.NONE;
        iLogger$Level.getClass();
        this.f62104a = ILogger$Level.BASIC;
        this.f62105c = new ConcurrentHashMap();
        this.f62104a = iLogger$Level;
    }

    public final void a(in.swiggy.android.perfkit.logging.a aVar) {
        boolean z;
        try {
            in.swiggy.android.perfkit.logging.a aVarA = in.swiggy.android.perfkit.logging.b.a(aVar);
            ConcurrentHashMap concurrentHashMap = this.f62105c;
            if (aVarA.d() == PerfkitLogLevel.WARN || aVarA.d() == PerfkitLogLevel.ERROR) {
                if (concurrentHashMap.size() >= 100) {
                    concurrentHashMap.clear();
                }
                String strC = aVarA.c();
                String strB = aVarA.b();
                Object obj = aVarA.a().get("owner");
                Throwable thF = aVarA.f();
                String strB0 = CollectionsKt.b0(a0.j(strC, strB, obj, thF != null ? thF.getClass().getName() : null), ":", null, null, null, 62);
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                concurrentHashMap.compute(strB0, new c(2, new e(ref$BooleanRef, 7)));
                z = ref$BooleanRef.f87424a;
            } else {
                z = true;
            }
            if (z) {
                try {
                    if (this.b != null) {
                        in.swiggy.android.analytics.gtm.b.b(aVarA);
                    }
                } catch (Throwable th) {
                    if ((th instanceof VirtualMachineError) || (th instanceof ThreadDeath) || (th instanceof LinkageError)) {
                        throw th;
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void b(PerfkitLogLevel perfkitLogLevel, String str) {
        if (this.f62104a == ILogger$Level.NONE) {
            return;
        }
        a(new in.swiggy.android.perfkit.logging.a("perfkit", "legacy_log", perfkitLogLevel, str, null, null, 48));
    }
}
