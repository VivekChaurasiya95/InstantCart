package in.swiggy.android.utils.locationdefaulting;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.utils.locationdefaulting.AddressReDefaultingUtil", f = "AddressReDefaultingUtil.kt", l = {218}, m = "isDistanceThresholdBreached", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AddressReDefaultingUtil$isDistanceThresholdBreached$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f68052a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f68053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68054d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressReDefaultingUtil$isDistanceThresholdBreached$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f68053c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f68054d |= Integer.MIN_VALUE;
        return this.f68053c.k(0L, this);
    }
}
