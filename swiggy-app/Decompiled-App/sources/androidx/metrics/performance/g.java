package androidx.metrics.performance;

import android.app.Activity;
import android.content.Context;
import android.view.Choreographer;
import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;
import androidx.camera.camera2.internal.f2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static long f10925k = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f10926a;
    public final Choreographer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f10927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f10928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Window f10929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f10930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10931g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f10932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f10933i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f10934j;

    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.metrics.performance.f] */
    public g(final e eVar, View view, Window window) {
        window.getClass();
        this.f10926a = new WeakReference(view);
        Choreographer choreographer = Choreographer.getInstance();
        choreographer.getClass();
        this.b = choreographer;
        View rootView = view.getRootView();
        Object tag = rootView.getTag(l.metricsStateHolder);
        if (tag == null) {
            tag = new j();
            rootView.setTag(l.metricsStateHolder, tag);
        }
        this.f10927c = (j) tag;
        ArrayList arrayList = new ArrayList();
        this.f10928d = arrayList;
        this.f10929e = window;
        this.f10933i = new c(arrayList);
        this.f10934j = new Window.OnFrameMetricsAvailableListener() { // from class: androidx.metrics.performance.f
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public final void onFrameMetricsAvailable(Window window2, FrameMetrics frameMetrics, int i2) {
                Object next;
                String str;
                in.swiggy.android.perfkit.jankstats.internal.j jVar;
                frameMetrics.getClass();
                g gVar = this.f10924a;
                long jMax = Math.max(gVar.c(frameMetrics), gVar.f10932h);
                if (jMax < gVar.f10931g || jMax == gVar.f10930f) {
                    return;
                }
                float fA = gVar.a(frameMetrics);
                e eVar2 = eVar;
                c cVarB = gVar.b(jMax, (long) (fA * eVar2.f10923d), frameMetrics);
                cVarB.getClass();
                in.swiggy.android.perfkit.jankstats.internal.k kVar = (in.swiggy.android.perfkit.jankstats.internal.k) eVar2.f10921a.b;
                Iterator it = cVarB.f10915a.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.e(((m) next).f10939a, "jank_visit_token"));
                m mVar = (m) next;
                if (mVar != null && (str = mVar.b) != null && (jVar = (in.swiggy.android.perfkit.jankstats.internal.j) kVar.b.get()) != null) {
                    in.swiggy.android.perfkit.jankstats.internal.j jVar2 = Intrinsics.e(jVar.f61906a, str) ? jVar : null;
                    if (jVar2 != null) {
                        io.ktor.client.plugins.api.c cVar = jVar2.b;
                        long j2 = cVarB.f10916c;
                        ((AtomicInteger) cVar.b).incrementAndGet();
                        if (j2 > 700000000) {
                            ((AtomicInteger) cVar.f85984d).incrementAndGet();
                        } else if (j2 > 16000000) {
                            ((AtomicInteger) cVar.f85983c).incrementAndGet();
                        }
                    }
                }
                gVar.f10930f = jMax;
            }
        };
    }

    public long a(FrameMetrics frameMetrics) {
        View view = (View) this.f10926a.get();
        Field field = b.f10914a;
        if (f10925k < 0) {
            Window window = null;
            if ((view != null ? view.getContext() : null) instanceof Activity) {
                Context context = view.getContext();
                context.getClass();
                window = ((Activity) context).getWindow();
            }
            float f2 = 60.0f;
            float refreshRate = window != null ? window.getWindowManager().getDefaultDisplay().getRefreshRate() : 60.0f;
            if (refreshRate >= 30.0f && refreshRate <= 200.0f) {
                f2 = refreshRate;
            }
            f10925k = (long) ((1000.0f / f2) * 1000000.0f);
        }
        return f10925k;
    }

    public c b(long j2, long j3, FrameMetrics frameMetrics) {
        long metric = frameMetrics.getMetric(5) + frameMetrics.getMetric(4) + frameMetrics.getMetric(3) + frameMetrics.getMetric(2) + frameMetrics.getMetric(1) + frameMetrics.getMetric(0);
        long j4 = j2 + metric;
        this.f10932h = j4;
        f2 f2Var = this.f10927c.f10936a;
        if (f2Var != null) {
            f2Var.P(this.f10928d, j2, j4);
        }
        boolean z = metric > j3;
        long metric2 = frameMetrics.getMetric(8);
        c cVar = this.f10933i;
        cVar.b = j2;
        cVar.f10916c = metric;
        cVar.f10917d = z;
        cVar.f10918e = metric2;
        return cVar;
    }

    public long c(FrameMetrics frameMetrics) throws IllegalAccessException {
        Object obj = b.f10914a.get(this.b);
        obj.getClass();
        return ((Long) obj).longValue();
    }
}
