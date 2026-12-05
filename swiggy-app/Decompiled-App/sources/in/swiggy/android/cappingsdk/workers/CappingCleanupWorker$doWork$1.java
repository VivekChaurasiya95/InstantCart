package in.swiggy.android.cappingsdk.workers;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.cappingsdk.workers.CappingCleanupWorker", f = "CappingCleanupWorker.kt", l = {31}, m = "doWork", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CappingCleanupWorker$doWork$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31041a;
    public final /* synthetic */ CappingCleanupWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31042c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CappingCleanupWorker$doWork$1(CappingCleanupWorker cappingCleanupWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = cappingCleanupWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31041a = obj;
        this.f31042c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
