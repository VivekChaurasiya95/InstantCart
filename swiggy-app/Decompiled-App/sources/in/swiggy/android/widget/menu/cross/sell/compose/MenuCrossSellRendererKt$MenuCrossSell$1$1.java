package in.swiggy.android.widget.menu.cross.sell.compose;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.cross.sell.compose.MenuCrossSellRendererKt$MenuCrossSell$1$1", f = "MenuCrossSellRenderer.kt", l = {160}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuCrossSellRendererKt$MenuCrossSell$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75034a;
    public final /* synthetic */ y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f75035c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCrossSellRendererKt$MenuCrossSell$1$1(h1 h1Var, y2 y2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = y2Var;
        this.f75035c = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuCrossSellRendererKt$MenuCrossSell$1$1(this.f75035c, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuCrossSellRendererKt$MenuCrossSell$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f75034a;
        h1 h1Var = this.f75035c;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.c cVar = i.f75097a;
            if (((Boolean) this.b.getValue()).booleanValue()) {
                h1Var.setValue(Boolean.TRUE);
            } else {
                this.f75034a = 1;
                if (n.l(150L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.c cVar2 = i.f75097a;
        h1Var.setValue(Boolean.FALSE);
        return Unit.f87273a;
    }
}
