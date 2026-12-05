package in.swiggy.android.discovery.utils.cache;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.utils.cache.GiftingDiscoveryCacheManager", f = "GiftingDiscoveryCacheManager.kt", l = {141}, m = "getCacheResponseState", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class GiftingDiscoveryCacheManager$getCacheResponseState$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f43083a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43084c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftingDiscoveryCacheManager$getCacheResponseState$1(h hVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f43083a = obj;
        this.f43084c |= Integer.MIN_VALUE;
        return this.b.S3(this);
    }
}
