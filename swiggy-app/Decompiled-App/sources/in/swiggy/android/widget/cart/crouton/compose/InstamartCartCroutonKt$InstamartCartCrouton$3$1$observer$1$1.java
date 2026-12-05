package in.swiggy.android.widget.cart.crouton.compose;

import androidx.compose.animation.core.w1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.cart.crouton.compose.InstamartCartCroutonKt$InstamartCartCrouton$3$1$observer$1$1", f = "InstamartCartCrouton.kt", l = {124, 125, 126}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartCroutonKt$InstamartCartCrouton$3$1$observer$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69106a;
    public final /* synthetic */ androidx.compose.animation.core.b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartCroutonKt$InstamartCartCrouton$3$1$observer$1$1(androidx.compose.animation.core.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartCartCroutonKt$InstamartCartCrouton$3$1$observer$1$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartCroutonKt$InstamartCartCrouton$3$1$observer$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        if (androidx.compose.animation.core.b.c(r14.b, r8, r9, null, null, r14, 12) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f69106a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f69106a = 1;
            if (kotlinx.coroutines.n.l(800L, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else if (i2 == 2) {
            kotlin.l.b(obj);
            Float f2 = new Float(1.0f);
            w1 w1VarI = androidx.compose.animation.core.c.i(500, 0, e.b, 2);
            this.f69106a = 3;
        } else {
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        this.f69106a = 2;
        if (kotlinx.coroutines.n.l(800L, this) != coroutineSingletons) {
            Float f3 = new Float(1.0f);
            w1 w1VarI2 = androidx.compose.animation.core.c.i(500, 0, e.b, 2);
            this.f69106a = 3;
        }
        return coroutineSingletons;
    }
}
