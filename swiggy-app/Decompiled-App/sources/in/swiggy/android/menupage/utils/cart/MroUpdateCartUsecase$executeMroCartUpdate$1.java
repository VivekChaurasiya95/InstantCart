package in.swiggy.android.menupage.utils.cart;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.utils.cart.MroUpdateCartUsecase", f = "MroUpdateCartUsecase.kt", l = {93, 95}, m = "executeMroCartUpdate", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MroUpdateCartUsecase$executeMroCartUpdate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f56735a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f56736c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MroUpdateCartUsecase$executeMroCartUpdate$1(l lVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f56735a = obj;
        this.f56736c |= Integer.MIN_VALUE;
        return l.c(this.b, null, null, this);
    }
}
