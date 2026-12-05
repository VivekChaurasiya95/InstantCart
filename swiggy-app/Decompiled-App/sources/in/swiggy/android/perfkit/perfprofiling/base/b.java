package in.swiggy.android.perfkit.perfprofiling.base;

import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PerformanceLevel f61966a;
    public final Map b;

    public b(PerformanceLevel performanceLevel, Map map) {
        performanceLevel.getClass();
        this.f61966a = performanceLevel;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f61966a == bVar.f61966a && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f61966a.hashCode() * 31);
    }

    public final String toString() {
        return "PerformanceMeasurement(level=" + this.f61966a + ", attributes=" + this.b + ")";
    }

    public /* synthetic */ b(PerformanceLevel performanceLevel) {
        this(performanceLevel, p0.c());
    }
}
