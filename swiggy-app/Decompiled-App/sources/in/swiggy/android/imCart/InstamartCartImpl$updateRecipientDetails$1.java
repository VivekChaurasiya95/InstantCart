package in.swiggy.android.imCart;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.InstamartCartImpl", f = "InstamartCartImpl.kt", l = {416, 427, 428, 430, 431, 433, 436}, m = "updateRecipientDetails", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartCartImpl$updateRecipientDetails$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.imCart.data.f f51987a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f51988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f51989d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartImpl$updateRecipientDetails$1(b0 b0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f51988c = b0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f51989d |= Integer.MIN_VALUE;
        return this.f51988c.v(null, null, null, this);
    }
}
