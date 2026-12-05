package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuClosingTimerController$startTicker$1", f = "MenuClosingTimerController.kt", l = {197}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuClosingTimerController$startTicker$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34213a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ aa f34214c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuClosingTimerController$startTicker$1(aa aaVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34214c = aaVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MenuClosingTimerController$startTicker$1 menuClosingTimerController$startTicker$1 = new MenuClosingTimerController$startTicker$1(this.f34214c, dVar);
        menuClosingTimerController$startTicker$1.b = obj;
        return menuClosingTimerController$startTicker$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuClosingTimerController$startTicker$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        aa aaVar;
        x9 x9Var;
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34213a;
        if (i2 != 0 && i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        while (kotlinx.coroutines.n.u(d0Var) && (x9Var = (aaVar = this.f34214c).f34644m) != null) {
            aaVar.h(x9Var);
            if (!((in.swiggy.android.widget.menu.header.compose.kit.a) aaVar.f34640i.getValue()).b) {
                break;
            }
            this.b = d0Var;
            this.f34213a = 1;
            if (kotlinx.coroutines.n.l(1000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }
}
