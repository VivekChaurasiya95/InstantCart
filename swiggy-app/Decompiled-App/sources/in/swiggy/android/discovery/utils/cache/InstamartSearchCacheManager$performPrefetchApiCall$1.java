package in.swiggy.android.discovery.utils.cache;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.utils.cache.InstamartSearchCacheManager", f = "InstamartSearchCacheManager.kt", l = {82, 88}, m = "performPrefetchApiCall", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartSearchCacheManager$performPrefetchApiCall$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.koordinates.core.e f43109a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f43110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f43111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f43112e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartSearchCacheManager$performPrefetchApiCall$1(l lVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f43111d = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f43110c = obj;
        this.f43112e |= Integer.MIN_VALUE;
        return this.f43111d.T3(null, 0L, this);
    }
}
