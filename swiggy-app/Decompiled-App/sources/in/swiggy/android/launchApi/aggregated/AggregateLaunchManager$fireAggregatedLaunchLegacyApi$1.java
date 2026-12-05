package in.swiggy.android.launchApi.aggregated;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.launchApi.aggregated.AggregateLaunchManager", f = "AggregateLaunchManager.kt", l = {58}, m = "fireAggregatedLaunchLegacyApi", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AggregateLaunchManager$fireAggregatedLaunchLegacyApi$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f55363a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55364c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AggregateLaunchManager$fireAggregatedLaunchLegacyApi$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f55363a = obj;
        this.f55364c |= Integer.MIN_VALUE;
        return this.b.b(null, null, this);
    }
}
