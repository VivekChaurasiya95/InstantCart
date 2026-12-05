package in.swiggy.android.track.v4.deeplink.impl;

import androidx.work.impl.model.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.deeplink.impl.TrackIRCTCModifyOrderDeeplinkProcessor$updateOrderDetails$1", f = "TrackIRCTCModifyOrderDeeplinkProcessor.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/deliveryInstructions/f;", "apiResponse", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class TrackIRCTCModifyOrderDeeplinkProcessor$updateOrderDetails$1 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f66790a;
    public final /* synthetic */ m b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackIRCTCModifyOrderDeeplinkProcessor$updateOrderDetails$1(m mVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackIRCTCModifyOrderDeeplinkProcessor$updateOrderDetails$1 trackIRCTCModifyOrderDeeplinkProcessor$updateOrderDetails$1 = new TrackIRCTCModifyOrderDeeplinkProcessor$updateOrderDetails$1(this.b, dVar);
        trackIRCTCModifyOrderDeeplinkProcessor$updateOrderDetails$1.f66790a = obj;
        return trackIRCTCModifyOrderDeeplinkProcessor$updateOrderDetails$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackIRCTCModifyOrderDeeplinkProcessor$updateOrderDetails$1) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f66790a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        boolean z = fVar instanceof in.swiggy.android.tejas.h;
        m mVar = this.b;
        if (z) {
            in.swiggy.android.tejas.deliveryInstructions.f fVar2 = (in.swiggy.android.tejas.deliveryInstructions.f) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c()).getData();
            Integer num = fVar2 != null ? new Integer(fVar2.getCode()) : null;
            if (num != null && num.intValue() == 0) {
                ((in.swiggy.android.track.viewmodels.b) mVar.b.D0()).W3();
            } else {
                mVar.c();
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            mVar.c();
        }
        return Unit.f87273a;
    }
}
