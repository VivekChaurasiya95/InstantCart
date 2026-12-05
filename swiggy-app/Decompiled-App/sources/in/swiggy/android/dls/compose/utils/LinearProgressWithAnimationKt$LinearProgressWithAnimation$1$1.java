package in.swiggy.android.dls.compose.utils;

import androidx.compose.animation.core.w1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dls.compose.utils.LinearProgressWithAnimationKt$LinearProgressWithAnimation$1$1", f = "LinearProgressWithAnimation.kt", l = {39}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 6, 0})
final class LinearProgressWithAnimationKt$LinearProgressWithAnimation$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44939a;
    public final /* synthetic */ androidx.compose.animation.core.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f44941d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearProgressWithAnimationKt$LinearProgressWithAnimation$1$1(androidx.compose.animation.core.b bVar, int i2, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f44940c = i2;
        this.f44941d = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LinearProgressWithAnimationKt$LinearProgressWithAnimation$1$1(this.b, this.f44940c, this.f44941d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LinearProgressWithAnimationKt$LinearProgressWithAnimation$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LinearProgressWithAnimationKt$LinearProgressWithAnimation$1$1 linearProgressWithAnimationKt$LinearProgressWithAnimation$1$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f44939a;
        if (i2 == 0) {
            l.b(obj);
            Float f2 = new Float(1.0f);
            w1 w1VarI = androidx.compose.animation.core.c.i(this.f44940c, 0, null, 6);
            this.f44939a = 1;
            linearProgressWithAnimationKt$LinearProgressWithAnimation$1$1 = this;
            if (androidx.compose.animation.core.b.c(this.b, f2, w1VarI, null, null, linearProgressWithAnimationKt$LinearProgressWithAnimation$1$1, 12) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            linearProgressWithAnimationKt$LinearProgressWithAnimation$1$1 = this;
        }
        Function0 function0 = linearProgressWithAnimationKt$LinearProgressWithAnimation$1$1.f44941d;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f87273a;
    }
}
