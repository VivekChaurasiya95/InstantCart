package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.PathwayUseCase$setOnBoardingData$1$2", f = "PathwayUseCase.kt", l = {556, 559, 560}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PathwayUseCase$setOnBoardingData$1$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42753a;
    public final /* synthetic */ t1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathwayUseCase$setOnBoardingData$1$2(t1 t1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = t1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PathwayUseCase$setOnBoardingData$1$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PathwayUseCase$setOnBoardingData$1$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (kotlinx.coroutines.n.l(300, r9) == r2) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        t1 t1Var = this.b;
        ObservableBoolean observableBoolean = t1Var.F;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42753a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f42753a = 1;
            if (kotlinx.coroutines.n.l(6200L, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else if (i2 == 2) {
            kotlin.l.b(obj);
            this.f42753a = 3;
        } else {
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        observableBoolean.f(false);
        t1Var.E.f(false);
        com.facebook.appevents.internal.e.P(t1Var.f42975l, "pathway_onboarding_sharef", "true");
        return Unit.f87273a;
        observableBoolean.f(true);
        t1Var.V3();
        this.f42753a = 2;
        if (kotlinx.coroutines.n.l(1200L, this) != coroutineSingletons) {
            this.f42753a = 3;
        }
        return coroutineSingletons;
    }
}
