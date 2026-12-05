package in.swiggy.android.discovery.utils.cache;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.utils.cache.DineoutDiscoveryCacheManager", f = "DineoutDiscoveryCacheManager.kt", l = {154}, m = "getCacheResponseState", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DineoutDiscoveryCacheManager$getCacheResponseState$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f43063a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43064c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutDiscoveryCacheManager$getCacheResponseState$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f43063a = obj;
        this.f43064c |= Integer.MIN_VALUE;
        return this.b.S3(this);
    }
}
