package in.swiggy.android.imCart;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.InstamartCartImpl", f = "InstamartCartImpl.kt", l = {1016, 1018}, m = "getInstamartCartWithLayoutDetails", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartCartImpl$getInstamartCartWithLayoutDetails$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f51944a;
    public in.swiggy.android.imCart.models.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f51945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f51946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f51947e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartImpl$getInstamartCartWithLayoutDetails$1(b0 b0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f51946d = b0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f51945c = obj;
        this.f51947e |= Integer.MIN_VALUE;
        return this.f51946d.s(false, this);
    }
}
