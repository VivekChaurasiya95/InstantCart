package in.swiggy.android.track.deliveryInstructions;

import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.model.p;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.deliveryInstructions.DeliveryInstructionViewModel$refreshAddress$2", f = "DeliveryInstructionViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/address/model/Address;", "apiResponse", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class DeliveryInstructionViewModel$refreshAddress$2 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f66278a;
    public final /* synthetic */ c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryInstructionViewModel$refreshAddress$2(c cVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DeliveryInstructionViewModel$refreshAddress$2 deliveryInstructionViewModel$refreshAddress$2 = new DeliveryInstructionViewModel$refreshAddress$2(this.b, dVar);
        deliveryInstructionViewModel$refreshAddress$2.f66278a = obj;
        return deliveryInstructionViewModel$refreshAddress$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeliveryInstructionViewModel$refreshAddress$2) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f66278a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        boolean z = fVar instanceof in.swiggy.android.tejas.h;
        c cVar = this.b;
        if (z) {
            Address address = (Address) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c()).getData();
            if (address != null) {
                cVar.f66289h = address;
                String voiceDirectionsUri = address.getVoiceDirectionsUri();
                boolean z2 = !(voiceDirectionsUri == null || voiceDirectionsUri.length() == 0);
                MutableLiveData mutableLiveData = cVar.x;
                in.swiggy.android.composer.feature.deliveryInstructions.data.d dVar = (in.swiggy.android.composer.feature.deliveryInstructions.data.d) mutableLiveData.getValue();
                mutableLiveData.setValue(dVar != null ? in.swiggy.android.composer.feature.deliveryInstructions.data.d.a(dVar, null, z2, 7) : null);
            }
            cVar.f66290i.setValue(new in.swiggy.android.composer.feature.deliveryInstructions.data.b(false, ""));
            cVar.K3();
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            c.J3(cVar);
        }
        return Unit.f87273a;
    }
}
