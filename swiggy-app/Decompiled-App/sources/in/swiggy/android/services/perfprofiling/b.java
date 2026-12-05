package in.swiggy.android.services.perfprofiling;

import defpackage.e;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.services.f;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import retrofit2.Response;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f64404a;
    public final Lazy b;

    public b(Retrofit retrofit, f fVar) {
        retrofit.getClass();
        this.f64404a = fVar;
        this.b = LazyKt.lazy(new in.swiggy.android.searchresults.shimmer.a(retrofit, 3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(Map map, ContinuationImpl continuationImpl) {
        PerfProfilingPerformanceLogApi$fire$1 perfProfilingPerformanceLogApi$fire$1;
        if (continuationImpl instanceof PerfProfilingPerformanceLogApi$fire$1) {
            perfProfilingPerformanceLogApi$fire$1 = (PerfProfilingPerformanceLogApi$fire$1) continuationImpl;
            int i2 = perfProfilingPerformanceLogApi$fire$1.f64403c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                perfProfilingPerformanceLogApi$fire$1.f64403c = i2 - Integer.MIN_VALUE;
            } else {
                perfProfilingPerformanceLogApi$fire$1 = new PerfProfilingPerformanceLogApi$fire$1(this, continuationImpl);
            }
        } else {
            perfProfilingPerformanceLogApi$fire$1 = new PerfProfilingPerformanceLogApi$fire$1(this, continuationImpl);
        }
        Object objC = perfProfilingPerformanceLogApi$fire$1.f64402a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = perfProfilingPerformanceLogApi$fire$1.f64403c;
        try {
            if (i3 == 0) {
                l.b(objC);
                in.swiggy.android.tejas.feature.dataplatform.model.a aVarI = this.f64404a.i(map);
                perfProfilingPerformanceLogApi$fire$1.f64403c = 1;
                objC = c(aVarI, perfProfilingPerformanceLogApi$fire$1);
                if (objC == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objC);
            }
            Response response = (Response) objC;
            if (response.isSuccessful()) {
                w.e("PerfProfilingPerfLogApi", "PerfProfilingPerformanceLog sent successfully");
            } else {
                w.h("PerfProfilingPerfLogApi", "PerfProfilingPerformanceLog failed: HTTP " + response.code());
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            w.i("PerfProfilingPerfLogApi", "PerfProfilingPerformanceLog send error", e3);
        }
        return Unit.f87273a;
    }

    public final Object c(in.swiggy.android.tejas.feature.dataplatform.model.a aVar, kotlin.coroutines.d dVar) {
        return ((a) this.b.getF87262a()).a(z.c(new in.swiggy.android.tejas.feature.dataplatform.model.a(aVar.getHeader(), aVar.getEvent())), dVar);
    }
}
