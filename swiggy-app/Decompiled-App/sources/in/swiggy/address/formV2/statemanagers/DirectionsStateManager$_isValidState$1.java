package in.swiggy.address.formV2.statemanagers;

import in.swiggy.address.formV2.statemanagers.common.y;
import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.DirectionsStateManager$_isValidState$1", f = "DirectionsStateManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/address/formV2/statemanagers/common/a;", "textState", "Lin/swiggy/address/formV2/statemanagers/voiceDirections/VoiceRecordingState;", "voiceRecordingState", "", "<anonymous>", "(Lin/swiggy/address/formV2/statemanagers/common/a;Lin/swiggy/address/formV2/statemanagers/voiceDirections/VoiceRecordingState;)Z"}, k = 3, mv = {2, 2, 0})
final class DirectionsStateManager$_isValidState$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ in.swiggy.address.formV2.statemanagers.common.a f27876a;
    public /* synthetic */ VoiceRecordingState b;

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DirectionsStateManager$_isValidState$1 directionsStateManager$_isValidState$1 = new DirectionsStateManager$_isValidState$1(3, (kotlin.coroutines.d) obj3);
        directionsStateManager$_isValidState$1.f27876a = (in.swiggy.address.formV2.statemanagers.common.a) obj;
        directionsStateManager$_isValidState$1.b = (VoiceRecordingState) obj2;
        return directionsStateManager$_isValidState$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.address.formV2.statemanagers.common.a aVar = this.f27876a;
        VoiceRecordingState voiceRecordingState = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        boolean z = false;
        boolean z2 = d.f28000a[voiceRecordingState.ordinal()] != 1;
        if (Intrinsics.e(aVar.f27967h, y.f27998a) && z2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
