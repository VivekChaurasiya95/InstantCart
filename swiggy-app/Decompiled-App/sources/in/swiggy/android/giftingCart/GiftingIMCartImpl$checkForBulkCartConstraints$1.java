package in.swiggy.android.giftingCart;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.giftingCart.GiftingIMCartImpl", f = "GiftingIMCartImpl.kt", l = {264}, m = "checkForBulkCartConstraints", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class GiftingIMCartImpl$checkForBulkCartConstraints$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f51612a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f51613c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftingIMCartImpl$checkForBulkCartConstraints$1(g gVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f51612a = obj;
        this.f51613c |= Integer.MIN_VALUE;
        return g.f(this.b, null, 0, null, null, this);
    }
}
