package in.swiggy.android.services;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.OverlaysEventWorker", f = "OverlaysEventWorker.kt", l = {85}, m = "doWork", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OverlaysEventWorker$doWork$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f64295a;
    public final /* synthetic */ OverlaysEventWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f64296c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlaysEventWorker$doWork$1(OverlaysEventWorker overlaysEventWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = overlaysEventWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f64295a = obj;
        this.f64296c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
