package in.swiggy.android.perfkit.perfprofiling.storage;

import android.os.Environment;
import in.swiggy.android.perfkit.perfprofiling.base.b;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.perfkit.perfprofiling.base.a {
    @Override // in.swiggy.android.perfkit.perfprofiling.base.a
    public final float a() {
        return 600.0f;
    }

    @Override // in.swiggy.android.perfkit.perfprofiling.base.a
    public final int c() {
        return 3;
    }

    @Override // in.swiggy.android.perfkit.perfprofiling.base.a
    public final b d() {
        float usableSpace;
        PerformanceLevel performanceLevel;
        in.swiggy.android.perfkit.perfprofiling.utils.a aVarB = b();
        aVarB.getClass();
        try {
            usableSpace = ((Environment.getExternalStorageDirectory().getUsableSpace() * 1.0f) / 1048576.0f) / 1024.0f;
        } catch (SecurityException e2) {
            aVarB.b(e2);
            usableSpace = 0.0f;
        }
        aVarB.c("TOTAL STORAGE LEFT: " + usableSpace + " GB");
        if (usableSpace > 16.0f) {
            performanceLevel = PerformanceLevel.EXCELLENT;
        } else if (usableSpace > 8.0f) {
            performanceLevel = PerformanceLevel.HIGH;
        } else if (usableSpace > 4.0f) {
            performanceLevel = PerformanceLevel.AVERAGE;
        } else {
            performanceLevel = usableSpace > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? PerformanceLevel.LOW : PerformanceLevel.UNKNOWN;
        }
        return new b(performanceLevel);
    }
}
