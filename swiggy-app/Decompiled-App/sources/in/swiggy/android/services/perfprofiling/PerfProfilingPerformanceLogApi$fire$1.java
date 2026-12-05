package in.swiggy.android.services.perfprofiling;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.perfprofiling.PerfProfilingPerformanceLogApi", f = "PerfProfilingPerformanceLogApi.kt", l = {40}, m = "fire", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PerfProfilingPerformanceLogApi$fire$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f64402a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f64403c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerfProfilingPerformanceLogApi$fire$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f64402a = obj;
        this.f64403c |= Integer.MIN_VALUE;
        return this.b.a(null, this);
    }
}
