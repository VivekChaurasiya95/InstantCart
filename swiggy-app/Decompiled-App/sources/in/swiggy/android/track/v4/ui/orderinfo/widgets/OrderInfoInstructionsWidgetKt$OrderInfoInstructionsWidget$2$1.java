package in.swiggy.android.track.v4.ui.orderinfo.widgets;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.ui.orderinfo.widgets.OrderInfoInstructionsWidgetKt$OrderInfoInstructionsWidget$2$1", f = "OrderInfoInstructionsWidget.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OrderInfoInstructionsWidgetKt$OrderInfoInstructionsWidget$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.data.trackactions.j f67317a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderInfoInstructionsWidgetKt$OrderInfoInstructionsWidget$2$1(in.swiggy.android.track.v4.data.trackactions.j jVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67317a = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OrderInfoInstructionsWidgetKt$OrderInfoInstructionsWidget$2$1(this.f67317a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OrderInfoInstructionsWidgetKt$OrderInfoInstructionsWidget$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        Function0 function0 = this.f67317a.f66749g;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f87273a;
    }
}
