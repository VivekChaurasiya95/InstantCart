package in.swiggy.android.perfkit.perfprofiling;

import android.content.Context;
import in.swiggy.android.accounts.fragmentservices.impl.e;
import in.swiggy.android.foodcartcommons.services.c;
import in.swiggy.android.perfkit.jankstats.i;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.widget.compact.item.v2.compose.factory.j;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static e b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f61960a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f61961c = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(12));

    public static boolean a() {
        boolean z = b != null;
        if (!z) {
            ((in.swiggy.android.perfkit.perfprofiling.utils.a) f61961c.getF87262a()).b(new IllegalStateException("SwiggyPerfProfiling is not initialized"));
        }
        return !z;
    }

    public static PerformanceLevel b(int... iArr) {
        if (a()) {
            return PerformanceLevel.UNKNOWN;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i2 : iArr) {
            arrayList.add(new Pair(Integer.valueOf(i2), Float.valueOf(1.0f)));
        }
        Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        return c((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }

    public static PerformanceLevel c(Pair... pairArr) {
        if (a()) {
            return PerformanceLevel.UNKNOWN;
        }
        ArrayList arrayList = new ArrayList(pairArr.length);
        for (Pair pair : pairArr) {
            e eVar = b;
            if (eVar == null) {
                Intrinsics.l("performanceManagerFactory");
                throw null;
            }
            arrayList.add(new Pair(eVar.w(((Number) pair.f87263a).intValue()), pair.b));
        }
        PerformanceLevel performanceLevelW = c.w(arrayList);
        in.swiggy.android.perfkit.perfprofiling.utils.a aVar = (in.swiggy.android.perfkit.perfprofiling.utils.a) f61961c.getF87262a();
        Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
        aVar.getClass();
        performanceLevelW.getClass();
        if (!aVar.b) {
            return performanceLevelW;
        }
        aVar.c("PERFORMANCE CLASSES: " + x.F(pairArr2, new i(8), 30) + " | PERFORMANCE LEVEL: " + performanceLevelW);
        return performanceLevelW;
    }

    public final void d(Context context, String str, j jVar) {
        context.getClass();
        str.getClass();
        synchronized (this) {
            try {
                if (b != null) {
                    ((in.swiggy.android.perfkit.perfprofiling.utils.a) f61961c.getF87262a()).b(new IllegalStateException("SwiggyPerfProfiling is already initialized"));
                    return;
                }
                try {
                    b = new e(context, str, jVar);
                } catch (Exception e2) {
                    ((in.swiggy.android.perfkit.perfprofiling.utils.a) f61961c.getF87262a()).b(e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
