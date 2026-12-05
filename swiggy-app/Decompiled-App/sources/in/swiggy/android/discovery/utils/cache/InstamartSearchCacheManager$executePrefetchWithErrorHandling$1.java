package in.swiggy.android.discovery.utils.cache;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.utils.cache.InstamartSearchCacheManager", f = "InstamartSearchCacheManager.kt", l = {74}, m = "executePrefetchWithErrorHandling", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartSearchCacheManager$executePrefetchWithErrorHandling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f43107a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43108c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartSearchCacheManager$executePrefetchWithErrorHandling$1(l lVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f43107a = obj;
        this.f43108c |= Integer.MIN_VALUE;
        return l.R3(this.b, null, this);
    }
}
