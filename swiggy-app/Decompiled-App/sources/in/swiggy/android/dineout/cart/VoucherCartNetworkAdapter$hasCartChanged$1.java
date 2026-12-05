package in.swiggy.android.dineout.cart;

import in.swiggy.android.dovoucher.models.VoucherCartData;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.dineout.cart.VoucherCartNetworkAdapter", f = "VoucherCartNetworkAdapter.kt", l = {173}, m = "hasCartChanged", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class VoucherCartNetworkAdapter$hasCartChanged$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public VoucherCartData f41500a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f41501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41502d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartNetworkAdapter$hasCartChanged$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f41501c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f41502d |= Integer.MIN_VALUE;
        return this.f41501c.a(null, this);
    }
}
