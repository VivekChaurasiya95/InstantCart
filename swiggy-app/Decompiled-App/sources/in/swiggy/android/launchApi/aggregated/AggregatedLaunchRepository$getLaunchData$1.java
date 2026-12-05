package in.swiggy.android.launchApi.aggregated;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.launchApi.aggregated.AggregatedLaunchRepository", f = "AggregatedLaunchRepository.kt", l = {42}, m = "getLaunchData", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AggregatedLaunchRepository$getLaunchData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f55365a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55366c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AggregatedLaunchRepository$getLaunchData$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f55365a = obj;
        this.f55366c |= Integer.MIN_VALUE;
        return this.b.a(null, null, this);
    }
}
