package in.swiggy.android.cachemanager;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@c(c = "in.swiggy.android.cachemanager.CacheCleanUpWorker", f = "CacheCleanUpWorker.kt", l = {23}, m = "doWork", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CacheCleanUpWorker$doWork$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f30826a;
    public final /* synthetic */ CacheCleanUpWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30827c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheCleanUpWorker$doWork$1(CacheCleanUpWorker cacheCleanUpWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = cacheCleanUpWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f30826a = obj;
        this.f30827c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
