package in.swiggy.android.dovoucher.usecase;

import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.usecase.VoucherCartService", f = "VoucherCartService.kt", l = {109}, m = "setQuantity", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class VoucherCartService$setQuantity$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap f47405a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f47406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f47407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f47408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f47409f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartService$setQuantity$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f47408e = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f47407d = obj;
        this.f47409f |= Integer.MIN_VALUE;
        return this.f47408e.d(null, 0, false, this);
    }
}
