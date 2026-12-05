package in.swiggy.android.dovoucher.usecase;

import androidx.databinding.ObservableInt;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.usecase.VoucherCartSyncManager", f = "VoucherCartSyncManager.kt", l = {249, 253}, m = "clearCartItem", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class VoucherCartSyncManager$clearCartItem$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableInt f47410a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f47411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47412d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartSyncManager$clearCartItem$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f47411c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f47412d |= Integer.MIN_VALUE;
        return this.f47411c.a(null, null, this);
    }
}
