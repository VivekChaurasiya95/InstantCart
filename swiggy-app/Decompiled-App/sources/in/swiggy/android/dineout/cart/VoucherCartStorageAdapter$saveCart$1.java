package in.swiggy.android.dineout.cart;

import in.swiggy.android.dovoucher.models.VoucherCartData;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.dineout.cart.VoucherCartStorageAdapter", f = "VoucherCartStorageAdapter.kt", l = {30, 32}, m = "saveCart", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class VoucherCartStorageAdapter$saveCart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f41522a;
    public VoucherCartData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f41523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f41524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41525e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartStorageAdapter$saveCart$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f41524d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f41523c = obj;
        this.f41525e |= Integer.MIN_VALUE;
        return this.f41524d.b(null, null, this);
    }
}
