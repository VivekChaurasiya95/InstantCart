package in.swiggy.android.imCart.data;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.data.CartRepositoryImpl", f = "CartRepositoryImpl.kt", l = {51, 52, 53, 54, 55, 59, JPAKEParticipant.STATE_ROUND_3_CREATED, 61}, m = "getLocalCart", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CartRepositoryImpl$getLocalCart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f52213a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f52214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f52215d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartRepositoryImpl$getLocalCart$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f52214c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f52215d |= Integer.MIN_VALUE;
        return this.f52214c.b(this);
    }
}
