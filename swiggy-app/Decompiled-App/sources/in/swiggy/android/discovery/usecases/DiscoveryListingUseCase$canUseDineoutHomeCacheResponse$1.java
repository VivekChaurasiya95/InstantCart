package in.swiggy.android.discovery.usecases;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryListingUseCase", f = "DiscoveryListingUseCase.kt", l = {2147}, m = "canUseDineoutHomeCacheResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DiscoveryListingUseCase$canUseDineoutHomeCacheResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42647a;
    public final /* synthetic */ o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42648c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryListingUseCase$canUseDineoutHomeCacheResponse$1(o0 o0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = o0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f42647a = obj;
        this.f42648c |= Integer.MIN_VALUE;
        return o0.R3(this.b, this);
    }
}
