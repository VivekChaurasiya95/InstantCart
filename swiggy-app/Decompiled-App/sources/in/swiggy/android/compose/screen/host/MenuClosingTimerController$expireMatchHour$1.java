package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuClosingTimerController$expireMatchHour$1", f = "MenuClosingTimerController.kt", l = {325}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuClosingTimerController$expireMatchHour$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34211a;
    public final /* synthetic */ y9 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ aa f34212c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuClosingTimerController$expireMatchHour$1(y9 y9Var, aa aaVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = y9Var;
        this.f34212c = aaVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuClosingTimerController$expireMatchHour$1(this.b, this.f34212c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuClosingTimerController$expireMatchHour$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34211a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            long j2 = this.b.f35937d;
            if (j2 > 0) {
                this.f34211a = 1;
                if (kotlinx.coroutines.n.l(j2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        aa aaVar = this.f34212c;
        aaVar.f34644m = null;
        aaVar.w = false;
        kotlinx.coroutines.flow.q0 q0Var = aaVar.f34640i;
        in.swiggy.android.widget.menu.header.compose.kit.a aVarD = aaVar.d();
        q0Var.getClass();
        q0Var.l(null, aVarD);
        return Unit.f87273a;
    }
}
