package in.swiggy.android.feature.dineout.overlay;

import android.os.SystemClock;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.dineout.overlay.FullScreenOverlayUseCase$startWelcomeLottiePreload$1", f = "FullScreenOverlayUseCase.kt", l = {152}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FullScreenOverlayUseCase$startWelcomeLottiePreload$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48558a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f48559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f48560d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenOverlayUseCase$startWelcomeLottiePreload$1(c cVar, String str, d dVar) {
        super(2, dVar);
        this.f48559c = cVar;
        this.f48560d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        FullScreenOverlayUseCase$startWelcomeLottiePreload$1 fullScreenOverlayUseCase$startWelcomeLottiePreload$1 = new FullScreenOverlayUseCase$startWelcomeLottiePreload$1(this.f48559c, this.f48560d, dVar);
        fullScreenOverlayUseCase$startWelcomeLottiePreload$1.b = obj;
        return fullScreenOverlayUseCase$startWelcomeLottiePreload$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FullScreenOverlayUseCase$startWelcomeLottiePreload$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f48558a;
        c cVar = this.f48559c;
        if (i2 == 0) {
            l.b(obj);
            long j2 = cVar.z;
            FullScreenOverlayUseCase$startWelcomeLottiePreload$1$downloadResult$1 fullScreenOverlayUseCase$startWelcomeLottiePreload$1$downloadResult$1 = new FullScreenOverlayUseCase$startWelcomeLottiePreload$1$downloadResult$1(cVar, this.f48560d, null);
            this.b = d0Var;
            this.f48558a = 1;
            obj = f0.h(j2, fullScreenOverlayUseCase$startWelcomeLottiePreload$1$downloadResult$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        Boolean bool = (Boolean) obj;
        if (!n.u(d0Var)) {
            return Unit.f87273a;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - cVar.u;
        if (Intrinsics.e(bool, Boolean.TRUE) && cVar.o != null) {
            cVar.v = FullScreenOverlayUseCase$WelcomeLottiePreloadState.ReadyToShow;
            n.w(cVar.f48571c, null, null, new FullScreenOverlayUseCase$scheduleWelcomeLottiePreloadFinished$1(cVar, true, null), 3);
        } else if (bool == null) {
            cVar.g(FullScreenOverlayUseCase$WelcomeLottiePreloadMissOutcome.BYPASSED_TIMEOUT, jElapsedRealtime);
        } else {
            cVar.g(FullScreenOverlayUseCase$WelcomeLottiePreloadMissOutcome.DOWNLOAD_FAILED, jElapsedRealtime);
        }
        return Unit.f87273a;
    }
}
