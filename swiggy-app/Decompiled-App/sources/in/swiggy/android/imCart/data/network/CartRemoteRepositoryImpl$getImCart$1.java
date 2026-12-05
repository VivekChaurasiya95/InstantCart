package in.swiggy.android.imCart.data.network;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.data.network.CartRemoteRepositoryImpl", f = "CartRemoteRepositoryImpl.kt", l = {69}, m = "getImCart", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CartRemoteRepositoryImpl$getImCart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f52286a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f52287c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartRemoteRepositoryImpl$getImCart$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f52286a = obj;
        this.f52287c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
