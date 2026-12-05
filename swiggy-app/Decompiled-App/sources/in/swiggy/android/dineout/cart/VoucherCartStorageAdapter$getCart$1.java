package in.swiggy.android.dineout.cart;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.dineout.cart.VoucherCartStorageAdapter", f = "VoucherCartStorageAdapter.kt", l = {21}, m = "getCart", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class VoucherCartStorageAdapter$getCart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f41520a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41521c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartStorageAdapter$getCart$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f41520a = obj;
        this.f41521c |= Integer.MIN_VALUE;
        return this.b.a(null, this);
    }
}
