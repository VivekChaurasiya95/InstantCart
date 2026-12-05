package in.swiggy.android.discovery.gifting;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.gifting.GiftingDiscoveryRepository", f = "GiftingDiscoveryRepository.kt", l = {39}, m = "getAggregatedEntity", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class GiftingDiscoveryRepository$getAggregatedEntity$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f41949a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41950c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftingDiscoveryRepository$getAggregatedEntity$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f41949a = obj;
        this.f41950c |= Integer.MIN_VALUE;
        return this.b.a(null, null, null, null, this);
    }
}
