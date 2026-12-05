package in.swiggy.android.imCart.data.network;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.data.network.CartRemoteRepositoryImpl", f = "CartRemoteRepositoryImpl.kt", l = {254}, m = "getInstamartCartWithLayoutDetails", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f52288a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f52289c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f52288a = obj;
        this.f52289c |= Integer.MIN_VALUE;
        return this.b.b(null, null, null, null, false, this);
    }
}
