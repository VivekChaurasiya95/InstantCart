package in.swiggy.android.orderdetails.viewmodel.account;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.tejas.oldapi.models.order.OrderItem;
import in.swiggy.android.tejas.oldapi.network.responses.h0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.orderdetails.viewmodel.account.OrderDetailsFragmentViewModel$getOrderFromOrderId$1", f = "OrderDetailsFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/oldapi/network/responses/h0;", "response", "", "<anonymous>", "(Lin/swiggy/android/tejas/commons/api/models/a;)V"}, k = 3, mv = {2, 2, 0})
final class OrderDetailsFragmentViewModel$getOrderFromOrderId$1 extends SuspendLambda implements Function2<in.swiggy.android.tejas.commons.api.models.a<h0>, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f61199a;
    public final /* synthetic */ g b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailsFragmentViewModel$getOrderFromOrderId$1(g gVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        OrderDetailsFragmentViewModel$getOrderFromOrderId$1 orderDetailsFragmentViewModel$getOrderFromOrderId$1 = new OrderDetailsFragmentViewModel$getOrderFromOrderId$1(this.b, dVar);
        orderDetailsFragmentViewModel$getOrderFromOrderId$1.f61199a = obj;
        return orderDetailsFragmentViewModel$getOrderFromOrderId$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OrderDetailsFragmentViewModel$getOrderFromOrderId$1) create((in.swiggy.android.tejas.commons.api.models.a) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00ee  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.oldapi.models.order.g gVar;
        in.swiggy.android.tejas.oldapi.models.order.g gVar2;
        List<OrderItem> list;
        List<Order> list2;
        in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) this.f61199a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        boolean zH = aVar.h();
        g gVar3 = this.b;
        if (zH) {
            ObservableField observableField = gVar3.U;
            h0 h0Var = (h0) aVar.getData();
            Order order = (h0Var == null || (list2 = h0Var.mOrders) == null || list2.size() <= 0) ? null : h0Var.mOrders.get(0);
            if (order != null && (list = order.mOrderItems) != null) {
                int i2 = 0;
                for (Object obj2 : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    OrderItem orderItem = (OrderItem) obj2;
                    if ((orderItem.mQuantity <= 0) | (orderItem.e() == null)) {
                        gVar3.e4().h("order_parsing_error", p0.g(new Pair("orderId", order.mOrderId), new Pair("itemId", Integer.valueOf(orderItem.mId)), new Pair("quantity", Integer.valueOf(orderItem.mQuantity)), new Pair("is_veg", orderItem.e())));
                    }
                    i2 = i3;
                }
            }
            observableField.f(order);
            ObservableField observableField2 = gVar3.X1;
            Order order2 = (Order) observableField.b;
            String irctcOrderId = (order2 == null || (gVar2 = order2.irctcData) == null) ? null : gVar2.getIrctcOrderId();
            Order order3 = (Order) observableField.b;
            if ((order3 == null || (gVar = order3.irctcData) == null) ? false : gVar.getFailedIRCTCOrder()) {
                observableField2.f(null);
            } else if (irctcOrderId == null || irctcOrderId.length() == 0) {
                observableField2.f(null);
            } else {
                observableField2.f(gVar3.f4().d(in.swiggy.android.orderdetails.i.irctc_order_reference, irctcOrderId));
            }
            if (order != null) {
                gVar3.w4();
                if (order.g()) {
                    gVar3.s4();
                } else {
                    gVar3.t4();
                }
                ObservableBoolean observableBoolean = gVar3.U1;
                List<Order> list3 = order.childOrders;
                observableBoolean.f(list3 != null && (list3.isEmpty() ^ true));
                gVar3.U3(44);
                gVar3.U3(218);
                gVar3.U3(135);
                gVar3.U3(215);
                gVar3.U3(137);
                gVar3.u4();
                in.swiggy.android.analytics.interfaces.a aVarB4 = gVar3.b4();
                Object obj3 = observableField.b;
                in.swiggy.android.analytics.gtm.c cVarF = aVarB4.f(9999, "order-details", "-", obj3 != null ? ((Order) obj3).mOrderId : "-", gVar3.K2());
                cVarF.getClass();
                gVar3.b4().p(cVarF);
                gVar3.o4(false);
            }
        } else {
            gVar3.q4(null);
        }
        return Unit.f87273a;
    }
}
