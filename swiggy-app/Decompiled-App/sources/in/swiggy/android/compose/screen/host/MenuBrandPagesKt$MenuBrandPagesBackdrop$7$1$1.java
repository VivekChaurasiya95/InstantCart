package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuBrandPagesKt$MenuBrandPagesBackdrop$7$1$1", f = "MenuBrandPages.kt", l = {187}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/t0;", "Landroidx/compose/ui/geometry/b;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/t0;Landroidx/compose/ui/geometry/b;)V"}, k = 3, mv = {2, 2, 0})
final class MenuBrandPagesKt$MenuBrandPagesBackdrop$7$1$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34112a;
    public /* synthetic */ androidx.compose.foundation.gestures.t0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f34113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f34114d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuBrandPagesKt$MenuBrandPagesBackdrop$7$1$1(Function0 function0, Function0 function1, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f34113c = function0;
        this.f34114d = function1;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j2 = ((androidx.compose.ui.geometry.b) obj2).f6991a;
        MenuBrandPagesKt$MenuBrandPagesBackdrop$7$1$1 menuBrandPagesKt$MenuBrandPagesBackdrop$7$1$1 = new MenuBrandPagesKt$MenuBrandPagesBackdrop$7$1$1(this.f34113c, this.f34114d, (kotlin.coroutines.d) obj3);
        menuBrandPagesKt$MenuBrandPagesBackdrop$7$1$1.b = (androidx.compose.foundation.gestures.t0) obj;
        return menuBrandPagesKt$MenuBrandPagesBackdrop$7$1$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        androidx.compose.foundation.gestures.t0 t0Var = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34112a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f34113c.invoke();
            this.b = null;
            this.f34112a = 1;
            if (t0Var.d(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        this.f34114d.invoke();
        return Unit.f87273a;
    }
}
