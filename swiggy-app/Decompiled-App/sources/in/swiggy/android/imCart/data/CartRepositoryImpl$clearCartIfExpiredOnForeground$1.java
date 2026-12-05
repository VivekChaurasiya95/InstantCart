package in.swiggy.android.imCart.data;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.data.CartRepositoryImpl", f = "CartRepositoryImpl.kt", l = {67, 69, 71, 72, 73}, m = "clearCartIfExpiredOnForeground", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CartRepositoryImpl$clearCartIfExpiredOnForeground$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f52210a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f52211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f52212d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartRepositoryImpl$clearCartIfExpiredOnForeground$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f52211c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f52212d |= Integer.MIN_VALUE;
        return this.f52211c.a(this);
    }
}
