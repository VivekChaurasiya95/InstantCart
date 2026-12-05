package androidx.metrics.performance;

import android.os.Handler;
import android.view.FrameMetrics;
import android.view.Window;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Window.OnFrameMetricsAvailableListener {
    public static Handler b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10913a;

    public a(ArrayList arrayList) {
        this.f10913a = arrayList;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i2) {
        synchronized (this) {
            Iterator it = this.f10913a.iterator();
            while (it.hasNext()) {
                ((Window.OnFrameMetricsAvailableListener) it.next()).onFrameMetricsAvailable(window, frameMetrics, i2);
            }
        }
    }
}
