package in.swiggy.android.widget.dynamic.widget.compose;

import com.swiggy.android.dw.renderer.compose.h;
import in.swiggy.android.compose.instamart.print.composable.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.dynamic.widget.compose.DynamicWidgetContentKt$DynamicWidgetContent$3$1", f = "DynamicWidgetContent.kt", l = {134}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DynamicWidgetContentKt$DynamicWidgetContent$3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f71109a;
    public final /* synthetic */ in.swiggy.android.widget.dynamic.widget.compose.kit.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f71110c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetContentKt$DynamicWidgetContent$3$1(in.swiggy.android.widget.dynamic.widget.compose.kit.e eVar, h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f71110c = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DynamicWidgetContentKt$DynamicWidgetContent$3$1(this.b, this.f71110c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DynamicWidgetContentKt$DynamicWidgetContent$3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f71109a;
        if (i2 == 0) {
            l.b(obj);
            Function1 function1 = this.b.f71251j;
            if (function1 != null) {
                kotlinx.coroutines.flow.d0 d0Var = this.f71110c.f25513k;
                p pVar = new p(function1, 1);
                this.f71109a = 1;
                if (d0Var.f87958a.collect(pVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
