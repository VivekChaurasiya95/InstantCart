package in.swiggy.android.widget.dynamic.widget.compose;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.dynamic.widget.compose.DynamicWidgetContentKt$DynamicWidgetContent$1$1", f = "DynamicWidgetContent.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DynamicWidgetContentKt$DynamicWidgetContent$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f71107a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.dynamic.widget.compose.kit.e f71108c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetContentKt$DynamicWidgetContent$1$1(h1 h1Var, in.swiggy.android.widget.dynamic.widget.compose.kit.e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = h1Var;
        this.f71108c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DynamicWidgetContentKt$DynamicWidgetContent$1$1 dynamicWidgetContentKt$DynamicWidgetContent$1$1 = new DynamicWidgetContentKt$DynamicWidgetContent$1$1(this.b, this.f71108c, dVar);
        dynamicWidgetContentKt$DynamicWidgetContent$1$1.f71107a = obj;
        return dynamicWidgetContentKt$DynamicWidgetContent$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DynamicWidgetContentKt$DynamicWidgetContent$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f71107a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (this.b.getValue() == null) {
            this.f71108c.f71248g.invoke(d0Var);
        }
        return Unit.f87273a;
    }
}
