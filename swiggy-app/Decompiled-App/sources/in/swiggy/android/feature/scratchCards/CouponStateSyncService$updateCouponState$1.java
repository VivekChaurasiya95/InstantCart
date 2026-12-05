package in.swiggy.android.feature.scratchCards;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.feature.scratchCards.CouponStateSyncService", f = "CouponStateSyncService.kt", l = {112}, m = "updateCouponState", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CouponStateSyncService$updateCouponState$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f50062a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f50063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f50064d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponStateSyncService$updateCouponState$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f50063c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f50064d |= Integer.MIN_VALUE;
        return this.f50063c.d(null, this);
    }
}
