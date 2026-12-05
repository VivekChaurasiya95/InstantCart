package in.swiggy.android.track.v4.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackActionsFragmentViewModel$saveInstructions$1", f = "TrackActionsFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/deliveryInstructions/f;", "response", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class TrackActionsFragmentViewModel$saveInstructions$1 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67354a;
    public final /* synthetic */ i b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackActionsFragmentViewModel$saveInstructions$1(i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackActionsFragmentViewModel$saveInstructions$1 trackActionsFragmentViewModel$saveInstructions$1 = new TrackActionsFragmentViewModel$saveInstructions$1(this.b, dVar);
        trackActionsFragmentViewModel$saveInstructions$1.f67354a = obj;
        return trackActionsFragmentViewModel$saveInstructions$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackActionsFragmentViewModel$saveInstructions$1) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0066  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        in.swiggy.android.tejas.deliveryInstructions.f fVar;
        String message;
        in.swiggy.android.tejas.deliveryInstructions.f fVar2;
        in.swiggy.android.tejas.f fVar3 = (in.swiggy.android.tejas.f) this.f67354a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        i iVar = this.b;
        in.swiggy.android.mvvm.services.k kVar = iVar.f67509j;
        q0 q0Var = iVar.n;
        Boolean bool = Boolean.FALSE;
        q0Var.getClass();
        q0Var.l(null, bool);
        boolean z = fVar3 instanceof in.swiggy.android.tejas.h;
        if (z && (fVar2 = (in.swiggy.android.tejas.deliveryInstructions.f) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar3).c()).getData()) != null && fVar2.getCode() == 0) {
            iVar.V3("toast-delivery-instruction-success");
            iVar.p.postValue(new in.swiggy.android.commons.utils.l(Unit.f87273a));
        } else {
            if (!z || (fVar = (in.swiggy.android.tejas.deliveryInstructions.f) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar3).c()).getData()) == null || (message = fVar.getMessage()) == null) {
                string = kVar.getString(in.swiggy.android.track.n.track_other_error_message_new);
            } else {
                string = StringsKt.T(message) ? null : message;
                if (string == null) {
                    string = kVar.getString(in.swiggy.android.track.n.track_other_error_message_new);
                }
            }
            iVar.V3("toast-delivery-instruction-failure");
            iVar.r.postValue(new in.swiggy.android.commons.utils.l(string));
        }
        iVar.S3();
        return Unit.f87273a;
    }
}
