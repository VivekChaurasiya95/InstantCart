package in.swiggy.android.instamart_widgets.userpasswidget;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart_widgets.userpasswidget.UserPassWidgetViewModel$cartUpdated$$inlined$ioScope$1", f = "UserPassWidgetViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class UserPassWidgetViewModel$cartUpdated$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54929a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f54930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d0 f54931d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPassWidgetViewModel$cartUpdated$$inlined$ioScope$1(kotlin.coroutines.d dVar, f fVar) {
        super(2, dVar);
        this.f54930c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        UserPassWidgetViewModel$cartUpdated$$inlined$ioScope$1 userPassWidgetViewModel$cartUpdated$$inlined$ioScope$1 = new UserPassWidgetViewModel$cartUpdated$$inlined$ioScope$1(dVar, this.f54930c);
        userPassWidgetViewModel$cartUpdated$$inlined$ioScope$1.b = obj;
        return userPassWidgetViewModel$cartUpdated$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserPassWidgetViewModel$cartUpdated$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f54929a;
        if (i2 == 0) {
            l.b(obj);
            this.b = null;
            this.f54931d = d0Var;
            this.f54929a = 1;
            if (n.l(500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d0Var = this.f54931d;
            l.b(obj);
        }
        if (n.u(d0Var)) {
            this.f54930c.n1(new in.swiggy.android.imCart.operations.d(false));
        }
        return Unit.f87273a;
    }
}
