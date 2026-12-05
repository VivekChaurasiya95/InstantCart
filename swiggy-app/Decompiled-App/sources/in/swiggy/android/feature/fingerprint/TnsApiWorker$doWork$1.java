package in.swiggy.android.feature.fingerprint;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.fingerprint.TnsApiWorker", f = "TnsApiWorker.kt", l = {127}, m = "doWork", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TnsApiWorker$doWork$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48806a;
    public final /* synthetic */ TnsApiWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48807c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TnsApiWorker$doWork$1(TnsApiWorker tnsApiWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = tnsApiWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48806a = obj;
        this.f48807c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
