package in.swiggy.android.perfkit.jankstats.internal;

import android.view.Window;
import in.juspay.hyper.constants.LogLevel;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f61907a;
    public final AtomicReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.metrics.performance.e f61908c;

    public k(Window window, a aVar) {
        window.getClass();
        aVar.getClass();
        this.f61907a = aVar;
        this.b = new AtomicReference();
        this.f61908c = new androidx.metrics.performance.e(window, new in.swiggy.android.payment.services.eligibility.a(this, 10));
    }

    public final j a(String str) {
        while (true) {
            AtomicReference atomicReference = this.b;
            j jVar = (j) atomicReference.get();
            if (jVar == null) {
                break;
            }
            if (!Intrinsics.e(jVar.f61906a, str)) {
                jVar = null;
            }
            if (jVar == null) {
                break;
            }
            while (!atomicReference.compareAndSet(jVar, null)) {
                if (atomicReference.get() != jVar) {
                }
            }
            return jVar;
        }
        return null;
    }

    public final void b(String str, String str2, in.swiggy.android.perfkit.jankstats.h hVar) {
        io.ktor.client.plugins.api.c cVar;
        j jVarA = a(str);
        if (jVarA == null || (cVar = jVarA.b) == null) {
            return;
        }
        int i2 = ((AtomicInteger) cVar.b).get();
        int i3 = ((AtomicInteger) cVar.f85983c).get();
        int i4 = ((AtomicInteger) cVar.f85984d).get();
        i iVar = this.f61907a.f61877a;
        if (hVar != null) {
            LinkedHashMap linkedHashMapK = p0.k(hVar.b, p0.g(new Pair("jank_slow_frames", Integer.valueOf(i3)), new Pair("jank_frozen_frames", Integer.valueOf(i4)), new Pair("jank_total_frames", Integer.valueOf(i2))));
            String str3 = hVar.f61874a;
            long j2 = hVar.f61875c;
            str3.getClass();
            in.swiggy.android.perfkit.jankstats.h hVar2 = new in.swiggy.android.perfkit.jankstats.h(str3, j2, linkedHashMapK);
            Object failure = null;
            if (iVar.f61896d) {
                Object obj = linkedHashMapK.get("recentMemoryPressure");
                String str4 = obj instanceof String ? (String) obj : null;
                if (Intrinsics.e(str4, "high") || Intrinsics.e(str4, LogLevel.CRITICAL)) {
                    Object obj2 = linkedHashMapK.get("jank_host_activity_name");
                    iVar.v("screen_memory_pressure", str3, obj2 instanceof String ? (String) obj2 : null, linkedHashMapK);
                }
            }
            try {
                kotlin.k kVar = Result.b;
                in.swiggy.android.nux.login.b bVar = iVar.t;
                if (bVar != null) {
                    bVar.invoke(hVar2);
                    failure = Unit.f87273a;
                }
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Throwable thA = Result.a(failure);
            if (thA != null) {
                iVar.q("metrics_callback_failed", PerfkitLogLevel.ERROR, "Jank metrics callback failed safely", hVar2.f61874a, thA);
            }
        }
    }
}
