package in.swiggy.android.compose.screen.host;

import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuComposeScreen$7$startSheetAnimation$1$1$1", f = "MenuComposeScreen.kt", l = {415}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeScreenKt$MenuComposeScreen$7$startSheetAnimation$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34275a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f34276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.q2 f34277d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeScreenKt$MenuComposeScreen$7$startSheetAnimation$1$1$1(float f2, Function0 function0, androidx.compose.runtime.q2 q2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = f2;
        this.f34276c = function0;
        this.f34277d = q2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeScreenKt$MenuComposeScreen$7$startSheetAnimation$1$1$1(this.b, this.f34276c, this.f34277d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeScreenKt$MenuComposeScreen$7$startSheetAnimation$1$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MenuComposeScreenKt$MenuComposeScreen$7$startSheetAnimation$1$1$1 menuComposeScreenKt$MenuComposeScreen$7$startSheetAnimation$1$1$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34275a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            androidx.compose.runtime.q2 q2Var = this.f34277d;
            androidx.compose.animation.core.b bVarA = androidx.compose.animation.core.c.a(q2Var.i());
            Float f2 = new Float(this.b);
            androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6);
            na naVar = new na(q2Var, 2);
            this.f34275a = 1;
            menuComposeScreenKt$MenuComposeScreen$7$startSheetAnimation$1$1$1 = this;
            if (androidx.compose.animation.core.b.c(bVarA, f2, w1VarI, null, naVar, menuComposeScreenKt$MenuComposeScreen$7$startSheetAnimation$1$1$1, 4) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            menuComposeScreenKt$MenuComposeScreen$7$startSheetAnimation$1$1$1 = this;
        }
        menuComposeScreenKt$MenuComposeScreen$7$startSheetAnimation$1$1$1.f34276c.invoke();
        return Unit.f87273a;
    }
}
