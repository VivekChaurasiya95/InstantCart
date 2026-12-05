package in.swiggy.android.track.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.track.viewmodels.TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$6", f = "TrackOrderActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$6 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67833a;
    public final /* synthetic */ b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$6(d dVar, b bVar) {
        super(2, dVar);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$6 trackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$6 = new TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$6(dVar, this.b);
        trackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$6.f67833a = obj;
        return trackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderActivityViewModel$initiateOrderCancellation$1$invokeSuspend$$inlined$uiScope$6) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        this.b.f67852m.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.v4.navigation.d(false)));
        return Unit.f87273a;
    }
}
