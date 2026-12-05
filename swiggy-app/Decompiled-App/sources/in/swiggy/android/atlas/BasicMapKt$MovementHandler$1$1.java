package in.swiggy.android.atlas;

import androidx.compose.runtime.w2;
import com.google.android.gms.maps.model.CameraPosition;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.atlas.BasicMapKt$MovementHandler$1$1", f = "BasicMap.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BasicMapKt$MovementHandler$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f30449a;
    public final /* synthetic */ com.google.maps.android.compose.c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicMapKt$MovementHandler$1$1(com.google.maps.android.compose.c cVar, kotlin.coroutines.d dVar, Function2 function2) {
        super(2, dVar);
        this.f30449a = function2;
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BasicMapKt$MovementHandler$1$1(this.b, dVar, this.f30449a);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BasicMapKt$MovementHandler$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CameraMoveStartedReason cameraMoveStartedReason;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        com.google.maps.android.compose.c cVar = this.b;
        CameraPosition cameraPosition = (CameraPosition) ((w2) cVar.f23399c).getValue();
        h hVar = CameraMoveStartedReason.Companion;
        int value = ((com.google.maps.android.compose.CameraMoveStartedReason) ((w2) cVar.b).getValue()).getValue();
        hVar.getClass();
        CameraMoveStartedReason[] cameraMoveStartedReasonArrValues = CameraMoveStartedReason.values();
        int length = cameraMoveStartedReasonArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                cameraMoveStartedReason = null;
                break;
            }
            cameraMoveStartedReason = cameraMoveStartedReasonArrValues[i2];
            if (cameraMoveStartedReason.getValue() == value) {
                break;
            }
            i2++;
        }
        if (cameraMoveStartedReason == null) {
            cameraMoveStartedReason = CameraMoveStartedReason.UNKNOWN;
        }
        this.f30449a.invoke(cameraPosition, cameraMoveStartedReason);
        return Unit.f87273a;
    }
}
