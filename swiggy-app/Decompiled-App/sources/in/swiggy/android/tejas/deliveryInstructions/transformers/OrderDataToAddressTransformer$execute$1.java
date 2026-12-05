package in.swiggy.android.tejas.deliveryInstructions.transformers;

import defpackage.e;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.tejas.oldapi.network.responses.h0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.tejas.deliveryInstructions.transformers.OrderDataToAddressTransformer$execute$1", f = "OrderDataToAddressTransformer.kt", l = {32}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/address/model/Address;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class OrderDataToAddressTransformer$execute$1 extends SuspendLambda implements Function2<h, d<? super Unit>, Object> {
    final /* synthetic */ in.swiggy.android.tejas.commons.api.models.a<h0> $parameters;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDataToAddressTransformer$execute$1(in.swiggy.android.tejas.commons.api.models.a aVar, d dVar) {
        super(2, dVar);
        this.$parameters = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        OrderDataToAddressTransformer$execute$1 orderDataToAddressTransformer$execute$1 = new OrderDataToAddressTransformer$execute$1(this.$parameters, dVar);
        orderDataToAddressTransformer$execute$1.L$0 = obj;
        return orderDataToAddressTransformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OrderDataToAddressTransformer$execute$1) create((h) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Address address;
        h hVar = (h) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.tejas.commons.api.models.a<h0> aVar = this.$parameters;
            f.a aVar2 = f.Companion;
            Integer num = new Integer(0);
            h0 h0Var = (h0) aVar.getData();
            if (h0Var == null) {
                address = null;
            } else {
                List<Order> list = h0Var.mOrders;
                Order order = (list == null || list.size() <= 0) ? null : h0Var.mOrders.get(0);
                if (order != null) {
                    address = order.mDeliveryAddress;
                } else {
                    address = null;
                }
            }
            in.swiggy.android.tejas.h hVarB = f.a.b(aVar2, new in.swiggy.android.tejas.commons.api.models.a(num, null, address), null, 6);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.I$0 = 0;
            this.I$1 = 0;
            this.label = 1;
            if (hVar.emit(hVarB, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
