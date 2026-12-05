package in.swiggy.android.dovoucher.usecase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.usecase.VoucherCartService", f = "VoucherCartService.kt", l = {137}, m = "clearCart", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class VoucherCartService$clearCart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47399a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47400c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartService$clearCart$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f47399a = obj;
        this.f47400c |= Integer.MIN_VALUE;
        return this.b.b(null, this);
    }
}
