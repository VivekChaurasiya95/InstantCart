package in.swiggy.android.feature.dineout.overlay;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.dineout.overlay.FullScreenOverlayUseCase$startWelcomeLottiePreload$1$downloadResult$1", f = "FullScreenOverlayUseCase.kt", l = {153}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Z"}, k = 3, mv = {2, 2, 0})
final class FullScreenOverlayUseCase$startWelcomeLottiePreload$1$downloadResult$1 extends SuspendLambda implements Function2<d0, d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48561a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f48562c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenOverlayUseCase$startWelcomeLottiePreload$1$downloadResult$1(c cVar, String str, d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f48562c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new FullScreenOverlayUseCase$startWelcomeLottiePreload$1$downloadResult$1(this.b, this.f48562c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FullScreenOverlayUseCase$startWelcomeLottiePreload$1$downloadResult$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f48561a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        this.f48561a = 1;
        c cVar = this.b;
        cVar.getClass();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        Object objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new FullScreenOverlayUseCase$downloadLottieComposition$2(cVar, this.f48562c, null), this);
        return objD == coroutineSingletons ? coroutineSingletons : objD;
    }
}
