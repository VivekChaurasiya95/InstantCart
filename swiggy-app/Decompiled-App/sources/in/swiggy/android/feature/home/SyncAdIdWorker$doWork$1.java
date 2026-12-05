package in.swiggy.android.feature.home;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.home.SyncAdIdWorker", f = "SyncAdIdWorker.kt", l = {61}, m = "doWork", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SyncAdIdWorker$doWork$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48977a;
    public final /* synthetic */ SyncAdIdWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48978c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncAdIdWorker$doWork$1(SyncAdIdWorker syncAdIdWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = syncAdIdWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48977a = obj;
        this.f48978c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
