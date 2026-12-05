package androidx.core.app;

import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Window.OnFrameMetricsAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.exoplayer2.util.r f9624a;

    public i(com.google.android.exoplayer2.util.r rVar) {
        this.f9624a = rVar;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i2) {
        com.google.android.exoplayer2.util.r rVar = this.f9624a;
        int i3 = rVar.f19746a;
        if ((i3 & 1) != 0) {
            com.google.android.exoplayer2.util.r.b(((SparseIntArray[]) rVar.b)[0], frameMetrics.getMetric(8));
        }
        if ((i3 & 2) != 0) {
            com.google.android.exoplayer2.util.r.b(((SparseIntArray[]) rVar.b)[1], frameMetrics.getMetric(1));
        }
        if ((i3 & 4) != 0) {
            com.google.android.exoplayer2.util.r.b(((SparseIntArray[]) rVar.b)[2], frameMetrics.getMetric(3));
        }
        if ((i3 & 8) != 0) {
            com.google.android.exoplayer2.util.r.b(((SparseIntArray[]) rVar.b)[3], frameMetrics.getMetric(4));
        }
        if ((i3 & 16) != 0) {
            com.google.android.exoplayer2.util.r.b(((SparseIntArray[]) rVar.b)[4], frameMetrics.getMetric(5));
        }
        if ((i3 & 64) != 0) {
            com.google.android.exoplayer2.util.r.b(((SparseIntArray[]) rVar.b)[6], frameMetrics.getMetric(7));
        }
        if ((i3 & 32) != 0) {
            com.google.android.exoplayer2.util.r.b(((SparseIntArray[]) rVar.b)[5], frameMetrics.getMetric(6));
        }
        if ((i3 & 128) != 0) {
            com.google.android.exoplayer2.util.r.b(((SparseIntArray[]) rVar.b)[7], frameMetrics.getMetric(0));
        }
        if ((i3 & 256) != 0) {
            com.google.android.exoplayer2.util.r.b(((SparseIntArray[]) rVar.b)[8], frameMetrics.getMetric(2));
        }
    }
}
