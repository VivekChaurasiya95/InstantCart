package in.swiggy.android.services.precache;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.services.precache.AssetPreCacheWorker", f = "AssetPreCacheWorker.kt", l = {84}, m = "doWork", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AssetPreCacheWorker$doWork$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f64420a;
    public final /* synthetic */ AssetPreCacheWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f64421c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssetPreCacheWorker$doWork$1(AssetPreCacheWorker assetPreCacheWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = assetPreCacheWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f64420a = obj;
        this.f64421c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
