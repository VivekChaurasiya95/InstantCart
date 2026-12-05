package in.swiggy.android.eventMigration;

import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@c(c = "in.swiggy.android.eventMigration.EventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1", f = "EventPauseResumeUseCase.kt", l = {38}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class EventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f47597a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f47598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47599d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventPauseResumeUseCase$observeNonConfigEventDispatchResume$1$1$emit$1(a aVar, d dVar) {
        super(dVar);
        this.f47598c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f47599d |= Integer.MIN_VALUE;
        return this.f47598c.b(false, this);
    }
}
