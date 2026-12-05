package androidx.metrics.performance;

import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;
import androidx.camera.camera2.internal.f2;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f10935l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(e eVar, View view, Window window) {
        super(eVar, view, window);
        window.getClass();
        ArrayList arrayList = this.f10928d;
        arrayList.getClass();
        d dVar = new d(arrayList);
        dVar.f10919f = 0L;
        dVar.f10920g = 0L;
        this.f10935l = dVar;
    }

    @Override // androidx.metrics.performance.g
    public final long a(FrameMetrics frameMetrics) {
        return frameMetrics.getMetric(13);
    }

    @Override // androidx.metrics.performance.g
    public final c b(long j2, long j3, FrameMetrics frameMetrics) {
        long metric = frameMetrics.getMetric(5) + frameMetrics.getMetric(4) + frameMetrics.getMetric(3) + frameMetrics.getMetric(2) + frameMetrics.getMetric(1) + frameMetrics.getMetric(0);
        long j4 = j2 + metric;
        this.f10932h = j4;
        f2 f2Var = this.f10927c.f10936a;
        if (f2Var != null) {
            f2Var.P(this.f10928d, j2, j4);
        }
        boolean z = metric > j3;
        long metric2 = frameMetrics.getMetric(8);
        long metric3 = frameMetrics.getMetric(7) + (metric2 - frameMetrics.getMetric(12));
        long metric4 = metric2 - frameMetrics.getMetric(13);
        d dVar = this.f10935l;
        dVar.b = j2;
        dVar.f10916c = metric;
        dVar.f10917d = z;
        dVar.f10918e = metric3;
        dVar.f10919f = metric2;
        dVar.f10920g = metric4;
        return dVar;
    }
}
