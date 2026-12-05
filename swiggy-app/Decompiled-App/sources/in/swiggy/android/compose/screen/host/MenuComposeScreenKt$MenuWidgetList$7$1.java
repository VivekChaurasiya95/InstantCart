package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuWidgetList$7$1", f = "MenuComposeScreen.kt", l = {1172}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeScreenKt$MenuWidgetList$7$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34330a;
    public final /* synthetic */ androidx.compose.runtime.y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.y2 f34331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34335g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeScreenKt$MenuWidgetList$7$1(androidx.compose.runtime.y2 y2Var, androidx.compose.runtime.y2 y2Var2, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, androidx.compose.runtime.h1 h1Var3, androidx.compose.runtime.h1 h1Var4, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = y2Var;
        this.f34331c = y2Var2;
        this.f34332d = h1Var;
        this.f34333e = h1Var2;
        this.f34334f = h1Var3;
        this.f34335g = h1Var4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeScreenKt$MenuWidgetList$7$1(this.b, this.f34331c, this.f34332d, this.f34333e, this.f34334f, this.f34335g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeScreenKt$MenuWidgetList$7$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34330a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            final androidx.compose.runtime.y2 y2Var = this.b;
            final androidx.compose.runtime.y2 y2Var2 = this.f34331c;
            final androidx.compose.runtime.h1 h1Var = this.f34332d;
            final androidx.compose.runtime.h1 h1Var2 = this.f34333e;
            final androidx.compose.runtime.h1 h1Var3 = this.f34334f;
            kotlinx.coroutines.flow.g gVarI = kotlinx.coroutines.flow.i.i(androidx.compose.runtime.t.y(new Function0() { // from class: in.swiggy.android.compose.screen.host.jb
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    androidx.compose.runtime.h1 h1Var4 = h1Var;
                    return new xf(((Boolean) h1Var4.getValue()).booleanValue(), ((Boolean) h1Var4.getValue()).booleanValue() && ((Boolean) y2Var.getValue()).booleanValue(), ((Boolean) h1Var4.getValue()).booleanValue() && ((Boolean) y2Var2.getValue()).booleanValue(), ((Boolean) h1Var2.getValue()).booleanValue(), (String) h1Var3.getValue());
                }
            }));
            eb ebVar = new eb(2, this.f34335g);
            this.f34330a = 1;
            if (gVarI.collect(ebVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
