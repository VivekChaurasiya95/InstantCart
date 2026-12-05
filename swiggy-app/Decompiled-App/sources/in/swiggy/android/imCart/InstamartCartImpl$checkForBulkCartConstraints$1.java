package in.swiggy.android.imCart;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.InstamartCartImpl", f = "InstamartCartImpl.kt", l = {793}, m = "checkForBulkCartConstraints", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartCartImpl$checkForBulkCartConstraints$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f51938a;
    public final /* synthetic */ b0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f51939c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartImpl$checkForBulkCartConstraints$1(b0 b0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = b0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f51938a = obj;
        this.f51939c |= Integer.MIN_VALUE;
        return b0.f(this.b, null, 0, null, null, this);
    }
}
