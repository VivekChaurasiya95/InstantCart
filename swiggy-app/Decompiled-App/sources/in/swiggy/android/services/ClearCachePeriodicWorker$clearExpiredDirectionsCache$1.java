package in.swiggy.android.services;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.ClearCachePeriodicWorker", f = "ClearCachePeriodicWorker.kt", l = {233}, m = "clearExpiredDirectionsCache", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ClearCachePeriodicWorker$clearExpiredDirectionsCache$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f64254a;
    public final /* synthetic */ ClearCachePeriodicWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f64255c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClearCachePeriodicWorker$clearExpiredDirectionsCache$1(ClearCachePeriodicWorker clearCachePeriodicWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = clearCachePeriodicWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f64254a = obj;
        this.f64255c |= Integer.MIN_VALUE;
        return this.b.d(this);
    }
}
