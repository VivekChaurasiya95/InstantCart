package in.swiggy.android.menupage.utils.cart;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.utils.cart.MroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2", f = "MroPrefetchService.kt", l = {50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f56726a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.bureau.base.extensions.a f56727c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MroPrefetchService$prefetchStateForScope$lambda$0$$inlined$map$1$2$1(com.bureau.base.extensions.a aVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f56727c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f56726a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f56727c.emit(null, this);
    }
}
