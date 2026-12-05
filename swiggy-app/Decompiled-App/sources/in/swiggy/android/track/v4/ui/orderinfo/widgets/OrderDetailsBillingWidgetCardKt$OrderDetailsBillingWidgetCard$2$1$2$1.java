package in.swiggy.android.track.v4.ui.orderinfo.widgets;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.ui.orderinfo.widgets.OrderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$2$1$2$1", f = "OrderDetailsBillingWidgetCard.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OrderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$2$1$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.data.trackactions.g f67315a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$2$1$2$1(in.swiggy.android.track.v4.data.trackactions.g gVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67315a = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OrderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$2$1$2$1(this.f67315a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OrderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$2$1$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        this.f67315a.f66734i.invoke();
        return Unit.f87273a;
    }
}
