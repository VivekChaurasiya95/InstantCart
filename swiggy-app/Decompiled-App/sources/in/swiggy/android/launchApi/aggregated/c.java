package in.swiggy.android.launchApi.aggregated;

import in.swiggy.android.tejas.r;
import java.util.Map;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f55369a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.launchApi.aggregated.transformers.error.a f55370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.launchApi.aggregated.transformers.a f55371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.launchApi.aggregated.transformers.abuse.a f55372e;

    public c(e eVar, f fVar, in.swiggy.android.launchApi.aggregated.transformers.error.a aVar, in.swiggy.android.launchApi.aggregated.transformers.a aVar2, in.swiggy.android.launchApi.aggregated.transformers.abuse.a aVar3) {
        this.f55369a = eVar;
        this.b = fVar;
        this.f55370c = aVar;
        this.f55371d = aVar2;
        this.f55372e = aVar3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Map map, in.swiggy.android.tejas.oldapi.network.requests.e eVar, ContinuationImpl continuationImpl) {
        AggregatedLaunchRepository$getLaunchData$1 aggregatedLaunchRepository$getLaunchData$1;
        if (continuationImpl instanceof AggregatedLaunchRepository$getLaunchData$1) {
            aggregatedLaunchRepository$getLaunchData$1 = (AggregatedLaunchRepository$getLaunchData$1) continuationImpl;
            int i2 = aggregatedLaunchRepository$getLaunchData$1.f55366c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aggregatedLaunchRepository$getLaunchData$1.f55366c = i2 - Integer.MIN_VALUE;
            } else {
                aggregatedLaunchRepository$getLaunchData$1 = new AggregatedLaunchRepository$getLaunchData$1(this, continuationImpl);
            }
        } else {
            aggregatedLaunchRepository$getLaunchData$1 = new AggregatedLaunchRepository$getLaunchData$1(this, continuationImpl);
        }
        Object objA = aggregatedLaunchRepository$getLaunchData$1.f55365a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = aggregatedLaunchRepository$getLaunchData$1.f55366c;
        if (i3 == 0) {
            l.b(objA);
            aggregatedLaunchRepository$getLaunchData$1.f55366c = 1;
            objA = this.f55369a.a(map, eVar, aggregatedLaunchRepository$getLaunchData$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objA);
        }
        return r.INSTANCE.b((Response) objA, this.f55370c, this.f55371d, this.f55372e);
    }
}
