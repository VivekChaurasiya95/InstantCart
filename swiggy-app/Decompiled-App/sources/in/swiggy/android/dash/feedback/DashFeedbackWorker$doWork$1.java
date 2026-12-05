package in.swiggy.android.dash.feedback;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.dash.feedback.DashFeedbackWorker", f = "DashFeedbackWorker.kt", l = {57}, m = "doWork", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DashFeedbackWorker$doWork$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f40791a;
    public final /* synthetic */ DashFeedbackWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40792c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashFeedbackWorker$doWork$1(DashFeedbackWorker dashFeedbackWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = dashFeedbackWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f40791a = obj;
        this.f40792c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
