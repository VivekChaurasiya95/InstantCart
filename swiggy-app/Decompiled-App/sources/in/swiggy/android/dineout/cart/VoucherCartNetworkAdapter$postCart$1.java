package in.swiggy.android.dineout.cart;

import in.swiggy.android.dovoucher.models.VoucherCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealCartData;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.dineout.cart.VoucherCartNetworkAdapter", f = "VoucherCartNetworkAdapter.kt", l = {59, 68, 78, 82, 89}, m = "postCart", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class VoucherCartNetworkAdapter$postCart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public VoucherCartData f41503a;
    public StealDealCartData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public StealDealCartData f41504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f41505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f41506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41507f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartNetworkAdapter$postCart$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f41506e = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f41505d = obj;
        this.f41507f |= Integer.MIN_VALUE;
        return this.f41506e.b(null, null, this);
    }
}
