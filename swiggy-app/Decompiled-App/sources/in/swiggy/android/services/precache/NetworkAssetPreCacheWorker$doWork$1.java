package in.swiggy.android.services.precache;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.services.precache.NetworkAssetPreCacheWorker", f = "NetworkAssetPreCacheWorker.kt", l = {83}, m = "doWork", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class NetworkAssetPreCacheWorker$doWork$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f64425a;
    public final /* synthetic */ NetworkAssetPreCacheWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f64426c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkAssetPreCacheWorker$doWork$1(NetworkAssetPreCacheWorker networkAssetPreCacheWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = networkAssetPreCacheWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f64425a = obj;
        this.f64426c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
