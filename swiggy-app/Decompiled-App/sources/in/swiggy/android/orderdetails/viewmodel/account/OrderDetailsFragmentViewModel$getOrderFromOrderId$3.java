package in.swiggy.android.orderdetails.viewmodel.account;

import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.orderdetails.viewmodel.account.OrderDetailsFragmentViewModel$getOrderFromOrderId$3", f = "OrderDetailsFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*,\u0012(\u0012&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/oldapi/network/responses/h0;", "kotlin.jvm.PlatformType", "", "e", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class OrderDetailsFragmentViewModel$getOrderFromOrderId$3 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Throwable f61201a;
    public final /* synthetic */ g b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailsFragmentViewModel$getOrderFromOrderId$3(g gVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OrderDetailsFragmentViewModel$getOrderFromOrderId$3 orderDetailsFragmentViewModel$getOrderFromOrderId$3 = new OrderDetailsFragmentViewModel$getOrderFromOrderId$3(this.b, (kotlin.coroutines.d) obj3);
        orderDetailsFragmentViewModel$getOrderFromOrderId$3.f61201a = (Throwable) obj2;
        return orderDetailsFragmentViewModel$getOrderFromOrderId$3.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = this.f61201a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        this.b.q4(th);
        w.e("OrderDetailsFragment", g.i2);
        w.l("OrderDetailsFragment", th);
        return Unit.f87273a;
    }
}
