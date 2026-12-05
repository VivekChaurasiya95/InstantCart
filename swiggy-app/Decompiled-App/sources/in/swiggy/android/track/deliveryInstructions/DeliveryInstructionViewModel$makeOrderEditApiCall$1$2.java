package in.swiggy.android.track.deliveryInstructions;

import androidx.work.impl.model.p;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.deliveryInstructions.DeliveryInstructionViewModel$makeOrderEditApiCall$1$2", f = "DeliveryInstructionViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/deliveryInstructions/f;", "apiResponse", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class DeliveryInstructionViewModel$makeOrderEditApiCall$1$2 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f66272a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f66273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f66274d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryInstructionViewModel$makeOrderEditApiCall$1$2(Function1 function1, c cVar, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = function1;
        this.f66273c = cVar;
        this.f66274d = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DeliveryInstructionViewModel$makeOrderEditApiCall$1$2 deliveryInstructionViewModel$makeOrderEditApiCall$1$2 = new DeliveryInstructionViewModel$makeOrderEditApiCall$1$2(this.b, this.f66273c, this.f66274d, dVar);
        deliveryInstructionViewModel$makeOrderEditApiCall$1$2.f66272a = obj;
        return deliveryInstructionViewModel$makeOrderEditApiCall$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeliveryInstructionViewModel$makeOrderEditApiCall$1$2) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String message;
        in.swiggy.android.tejas.deliveryInstructions.g data;
        in.swiggy.android.tejas.deliveryInstructions.d orderData;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f66272a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        boolean z = fVar instanceof in.swiggy.android.tejas.h;
        Function0 function0 = this.f66274d;
        Address deliveryAddress = null;
        if (z) {
            in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
            in.swiggy.android.tejas.deliveryInstructions.f fVar2 = (in.swiggy.android.tejas.deliveryInstructions.f) ((in.swiggy.android.tejas.commons.api.models.a) hVar.c()).getData();
            Integer num = fVar2 != null ? new Integer(fVar2.getCode()) : null;
            c cVar = this.f66273c;
            if (num != null && num.intValue() == 0) {
                in.swiggy.android.tejas.deliveryInstructions.f fVar3 = (in.swiggy.android.tejas.deliveryInstructions.f) ((in.swiggy.android.tejas.commons.api.models.a) hVar.c()).getData();
                if (fVar3 != null && (data = fVar3.getData()) != null && (orderData = data.getOrderData()) != null) {
                    deliveryAddress = orderData.getDeliveryAddress();
                }
                this.b.invoke(deliveryAddress);
                cVar.K3();
            } else if (num != null && num.intValue() == 3) {
                in.swiggy.android.tejas.deliveryInstructions.f fVar4 = (in.swiggy.android.tejas.deliveryInstructions.f) ((in.swiggy.android.tejas.commons.api.models.a) hVar.c()).getData();
                if (fVar4 != null && (message = fVar4.getMessage()) != null) {
                    cVar.v.setValue(new in.swiggy.android.composer.feature.deliveryInstructions.data.c(message, new a(cVar, 4)));
                }
                cVar.K3();
            } else {
                function0.invoke();
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            function0.invoke();
        }
        return Unit.f87273a;
    }
}
