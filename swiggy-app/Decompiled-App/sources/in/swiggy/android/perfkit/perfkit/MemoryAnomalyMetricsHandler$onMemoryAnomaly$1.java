package in.swiggy.android.perfkit.perfkit;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.perfkit.jankstats.i;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.perfkit.perfkit.MemoryAnomalyMetricsHandler$onMemoryAnomaly$1", f = "MemoryAnomalyMetricsHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MemoryAnomalyMetricsHandler$onMemoryAnomaly$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f61937a;
    public final /* synthetic */ Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f61938c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryAnomalyMetricsHandler$onMemoryAnomaly$1(Map map, c cVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = map;
        this.f61938c = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MemoryAnomalyMetricsHandler$onMemoryAnomaly$1 memoryAnomalyMetricsHandler$onMemoryAnomaly$1 = new MemoryAnomalyMetricsHandler$onMemoryAnomaly$1(this.b, this.f61938c, dVar);
        memoryAnomalyMetricsHandler$onMemoryAnomaly$1.f61937a = obj;
        return memoryAnomalyMetricsHandler$onMemoryAnomaly$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MemoryAnomalyMetricsHandler$onMemoryAnomaly$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String name;
        d0 d0Var = (d0) this.f61937a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (d0Var.getClass().isAnonymousClass()) {
            name = d0Var.getClass().getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = d0Var.getClass().getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        Map map = this.b;
        w.e(name, "attrs: ".concat(CollectionsKt.a0(map.entrySet(), ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE, "[", "]", 60, "…", new i(5))));
        Object obj2 = this.f61938c.f61947a.get();
        obj2.getClass();
        ((in.swiggy.android.analytics.newrelic.b) obj2).j("swiggy_memory_anomaly", null, map);
        return Unit.f87273a;
    }
}
