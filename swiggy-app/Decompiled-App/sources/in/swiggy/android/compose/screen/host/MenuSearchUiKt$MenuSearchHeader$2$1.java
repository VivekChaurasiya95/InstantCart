package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuSearchUiKt$MenuSearchHeader$2$1", f = "MenuSearchUi.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuSearchUiKt$MenuSearchHeader$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vf f34509a;
    public final /* synthetic */ androidx.compose.ui.focus.r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.f2 f34510c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuSearchUiKt$MenuSearchHeader$2$1(vf vfVar, androidx.compose.ui.focus.r rVar, androidx.compose.ui.platform.f2 f2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34509a = vfVar;
        this.b = rVar;
        this.f34510c = f2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuSearchUiKt$MenuSearchHeader$2$1(this.f34509a, this.b, this.f34510c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuSearchUiKt$MenuSearchHeader$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        vf vfVar = this.f34509a;
        if (vfVar.f35810a && !vfVar.f35813e) {
            androidx.compose.ui.focus.r.a(this.b);
            androidx.compose.ui.platform.f2 f2Var = this.f34510c;
            if (f2Var != null) {
                ((androidx.compose.ui.platform.j1) f2Var).b();
            }
        }
        return Unit.f87273a;
    }
}
