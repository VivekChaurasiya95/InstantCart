package in.swiggy.address.formV2.statemanagers.voiceDirections;

import android.media.MediaPlayer;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceDirectionsHandler$launchTimerJobForPlayback$2", f = "VoiceDirectionsHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlinx/coroutines/g1;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlinx/coroutines/g1;"}, k = 3, mv = {2, 2, 0})
final class VoiceDirectionsHandler$launchTimerJobForPlayback$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super g1>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f28093a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceDirectionsHandler$launchTimerJobForPlayback$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceDirectionsHandler$launchTimerJobForPlayback$2$1", f = "VoiceDirectionsHandler.kt", l = {282}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    @Instrumented
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28094a;
        public final /* synthetic */ f b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(f fVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f28094a;
            f fVar = this.b;
            if (i2 == 0) {
                l.b(obj);
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                try {
                    l.b(obj);
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception e3) {
                    LogInstrumentation.e("VoiceDirectionsHandler", "launchTimerJobForPlayback: " + e3.getMessage());
                    fVar.g(e3);
                }
            }
            do {
                MediaPlayer mediaPlayer = fVar.n;
                if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                    return Unit.f87273a;
                }
                MediaPlayer mediaPlayer2 = fVar.n;
                if (mediaPlayer2 != null) {
                    q0 q0Var = fVar.v;
                    String strE = f.e(mediaPlayer2.getCurrentPosition() / 1000);
                    q0Var.getClass();
                    q0Var.l(null, strE);
                }
                this.f28094a = 1;
            } while (n.l(400L, this) != coroutineSingletons);
            return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceDirectionsHandler$launchTimerJobForPlayback$2(f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        VoiceDirectionsHandler$launchTimerJobForPlayback$2 voiceDirectionsHandler$launchTimerJobForPlayback$2 = new VoiceDirectionsHandler$launchTimerJobForPlayback$2(this.b, dVar);
        voiceDirectionsHandler$launchTimerJobForPlayback$2.f28093a = obj;
        return voiceDirectionsHandler$launchTimerJobForPlayback$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoiceDirectionsHandler$launchTimerJobForPlayback$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f28093a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        return n.w(d0Var, null, null, new AnonymousClass1(this.b, null), 3);
    }
}
