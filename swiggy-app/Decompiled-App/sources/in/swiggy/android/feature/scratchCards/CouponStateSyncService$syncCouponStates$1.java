package in.swiggy.android.feature.scratchCards;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@c(c = "in.swiggy.android.feature.scratchCards.CouponStateSyncService", f = "CouponStateSyncService.kt", l = {102}, m = "syncCouponStates", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CouponStateSyncService$syncCouponStates$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f50058a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f50059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f50060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f50061e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponStateSyncService$syncCouponStates$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f50060d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f50059c = obj;
        this.f50061e |= Integer.MIN_VALUE;
        return this.f50060d.b(this);
    }
}
