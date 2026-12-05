package in.swiggy.android.cappingsdk.core;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.cappingsdk.core.SchedulerImpl", f = "SchedulerImpl.kt", l = {42, SkeinParameters.PARAM_TYPE_MESSAGE}, m = "scheduleWorkersIfRequired", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SchedulerImpl$scheduleWorkersIfRequired$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.cappingsdk.data.models.d f30850a;
    public in.swiggy.android.cappingsdk.data.models.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f30851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f30852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30853e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchedulerImpl$scheduleWorkersIfRequired$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f30852d = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f30851c = obj;
        this.f30853e |= Integer.MIN_VALUE;
        return this.f30852d.a(this);
    }
}
