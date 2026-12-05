package in.swiggy.android.perfkit.perfprofiling.memory;

import android.app.ActivityManager;
import android.content.Context;
import in.swiggy.android.perfkit.perfprofiling.base.b;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.widget.compact.item.v2.compose.factory.j;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.perfkit.perfprofiling.base.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f61979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f61980g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, j jVar) {
        super(jVar);
        context.getClass();
        this.f61979f = context;
        this.f61980g = LazyKt.lazy(new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 15));
    }

    @Override // in.swiggy.android.perfkit.perfprofiling.base.a
    public final float a() {
        return 30.0f;
    }

    @Override // in.swiggy.android.perfkit.perfprofiling.base.a
    public final int c() {
        return 2;
    }

    @Override // in.swiggy.android.perfkit.perfprofiling.base.a
    public final b d() {
        PerformanceLevel performanceLevel;
        Lazy lazy = this.f61980g;
        ActivityManager activityManager = (ActivityManager) lazy.getF87262a();
        in.swiggy.android.perfkit.perfprofiling.utils.a aVarB = b();
        aVarB.getClass();
        if (activityManager == null) {
            aVarB.b(new Throwable("ACTIVITY MANAGER IS NULL"));
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        boolean z = memoryInfo.lowMemory;
        if (z) {
            b().c("DEVICE HAS LOW MEMORY");
        }
        if (z) {
            performanceLevel = PerformanceLevel.LOW;
        } else {
            ActivityManager activityManager2 = (ActivityManager) lazy.getF87262a();
            in.swiggy.android.perfkit.perfprofiling.utils.a aVarB2 = b();
            aVarB2.getClass();
            if (activityManager2 == null) {
                aVarB2.b(new Throwable("ACTIVITY MANAGER IS NULL"));
            }
            ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
            if (activityManager2 != null) {
                activityManager2.getMemoryInfo(memoryInfo2);
            }
            float f2 = ((memoryInfo2.availMem * 1.0f) / 1048576.0f) / 1024.0f;
            aVarB2.c("AVAILABLE RAM: " + f2 + " GB");
            float fT = h.t(b());
            in.swiggy.android.perfkit.perfprofiling.utils.a aVarB3 = b();
            aVarB3.getClass();
            float fT2 = h.t(aVarB3);
            float fFreeMemory = ((Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) * 1.0f) / 1048576.0f;
            aVarB3.c("APPROXIMATE HEAP USED: " + fFreeMemory + " MB");
            float f3 = fT2 - fFreeMemory;
            aVarB3.c("APPROXIMATE HEAP REMAINING: " + f3 + " MB");
            if (f3 <= 64.0f || fT < 128.0f) {
                performanceLevel = PerformanceLevel.LOW;
            } else if (f3 <= 128.0f || fT < 256.0f || f2 <= 2.0f) {
                performanceLevel = PerformanceLevel.AVERAGE;
            } else {
                performanceLevel = (f3 <= 256.0f || f2 <= 3.0f) ? PerformanceLevel.HIGH : PerformanceLevel.EXCELLENT;
            }
        }
        return new b(performanceLevel);
    }
}
