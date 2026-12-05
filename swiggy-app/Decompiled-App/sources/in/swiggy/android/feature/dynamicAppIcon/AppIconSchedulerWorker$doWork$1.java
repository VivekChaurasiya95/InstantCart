package in.swiggy.android.feature.dynamicAppIcon;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.dynamicAppIcon.AppIconSchedulerWorker", f = "AppIconSchedulerWorker.kt", l = {193}, m = "doWork", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AppIconSchedulerWorker$doWork$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48612a;
    public final /* synthetic */ AppIconSchedulerWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48613c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppIconSchedulerWorker$doWork$1(AppIconSchedulerWorker appIconSchedulerWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = appIconSchedulerWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48612a = obj;
        this.f48613c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
