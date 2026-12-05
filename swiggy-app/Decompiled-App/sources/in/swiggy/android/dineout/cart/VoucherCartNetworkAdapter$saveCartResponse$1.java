package in.swiggy.android.dineout.cart;

import com.google.gson.JsonObject;
import in.swiggy.android.dovoucher.models.VoucherCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealCartData;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.dineout.cart.VoucherCartNetworkAdapter", f = "VoucherCartNetworkAdapter.kt", l = {124, 138}, m = "saveCartResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class VoucherCartNetworkAdapter$saveCartResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JsonObject f41510a;
    public StealDealCartData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public VoucherCartData f41511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f41512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f41513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f41514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f41515g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartNetworkAdapter$saveCartResponse$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f41514f = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f41513e = obj;
        this.f41515g |= Integer.MIN_VALUE;
        return this.f41514f.c(null, null, null, 0L, this);
    }
}
