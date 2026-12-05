package in.swiggy.android.atlas;

import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.i;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.atlas.BasicMapKt$DragHandler$1$1", f = "BasicMap.kt", l = {215}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BasicMapKt$DragHandler$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30445a;
    public final /* synthetic */ com.google.maps.android.compose.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f30446c;

    /* JADX INFO: renamed from: in.swiggy.android.atlas.BasicMapKt$DragHandler$1$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.atlas.BasicMapKt$DragHandler$1$1$2", f = "BasicMap.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/google/android/gms/maps/model/CameraPosition;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass2 extends SuspendLambda implements Function2<CameraPosition, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f30447a;
        public final /* synthetic */ Function2 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.google.maps.android.compose.c f30448c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(com.google.maps.android.compose.c cVar, kotlin.coroutines.d dVar, Function2 function2) {
            super(2, dVar);
            this.b = function2;
            this.f30448c = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f30448c, dVar, this.b);
            anonymousClass2.f30447a = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CameraPosition) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CameraMoveStartedReason cameraMoveStartedReason;
            CameraPosition cameraPosition = (CameraPosition) this.f30447a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            h hVar = CameraMoveStartedReason.Companion;
            int value = ((com.google.maps.android.compose.CameraMoveStartedReason) ((w2) this.f30448c.b).getValue()).getValue();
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
            LatLng latLng = cameraPosition.f21201a;
            latLng.getClass();
            this.b.invoke(cameraMoveStartedReason, latLng);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicMapKt$DragHandler$1$1(com.google.maps.android.compose.c cVar, kotlin.coroutines.d dVar, Function2 function2) {
        super(2, dVar);
        this.b = cVar;
        this.f30446c = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BasicMapKt$DragHandler$1$1(this.b, dVar, this.f30446c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BasicMapKt$DragHandler$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f30445a;
        if (i2 == 0) {
            l.b(obj);
            com.google.maps.android.compose.c cVar = this.b;
            f0 f0VarY = t.y(new f(cVar, 1));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(cVar, null, this.f30446c);
            this.f30445a = 1;
            if (i.h(f0VarY, anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
