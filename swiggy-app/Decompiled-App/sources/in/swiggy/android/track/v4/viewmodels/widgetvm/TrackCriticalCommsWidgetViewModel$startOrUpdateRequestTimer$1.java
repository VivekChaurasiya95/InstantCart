package in.swiggy.android.track.v4.viewmodels.widgetvm;

import androidx.lifecycle.MutableLiveData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.widgetvm.TrackCriticalCommsWidgetViewModel$startOrUpdateRequestTimer$1", f = "TrackCriticalCommsWidgetViewModel.kt", l = {148}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackCriticalCommsWidgetViewModel$startOrUpdateRequestTimer$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67629a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Long f67630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f67631d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackCriticalCommsWidgetViewModel$startOrUpdateRequestTimer$1(Long l2, q qVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67630c = l2;
        this.f67631d = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackCriticalCommsWidgetViewModel$startOrUpdateRequestTimer$1 trackCriticalCommsWidgetViewModel$startOrUpdateRequestTimer$1 = new TrackCriticalCommsWidgetViewModel$startOrUpdateRequestTimer$1(this.f67630c, this.f67631d, dVar);
        trackCriticalCommsWidgetViewModel$startOrUpdateRequestTimer$1.b = obj;
        return trackCriticalCommsWidgetViewModel$startOrUpdateRequestTimer$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackCriticalCommsWidgetViewModel$startOrUpdateRequestTimer$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67629a;
        if (i2 != 0 && i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        while (kotlinx.coroutines.n.u(d0Var)) {
            Long l2 = this.f67630c;
            long jLongValue = l2.longValue();
            q qVar = this.f67631d;
            long jLongValue2 = jLongValue - ((Number) qVar.f67778l.invoke()).longValue();
            if (jLongValue2 < 0) {
                jLongValue2 = 0;
            }
            String strT3 = q.T3(q.S3(jLongValue2));
            MutableLiveData mutableLiveData = qVar.u;
            if (!Intrinsics.e(mutableLiveData.getValue(), strT3)) {
                mutableLiveData.setValue(strT3);
            }
            if (jLongValue2 == 0) {
                qVar.W3(l2.longValue());
                break;
            }
            this.b = d0Var;
            this.f67629a = 1;
            if (kotlinx.coroutines.n.l(((jLongValue2 - 1) % 1000) + 1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }
}
