package in.swiggy.android.widget.list.paging;

import androidx.compose.runtime.y2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.list.paging.WidgetLazyItemsKt$collectAsWidgetLazyItems$4$1", f = "WidgetLazyItems.kt", l = {84}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class WidgetLazyItemsKt$collectAsWidgetLazyItems$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74612a;
    public final /* synthetic */ y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.grid.y f74613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f74614d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetLazyItemsKt$collectAsWidgetLazyItems$4$1(y2 y2Var, androidx.compose.foundation.lazy.grid.y yVar, c0 c0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = y2Var;
        this.f74613c = yVar;
        this.f74614d = c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new WidgetLazyItemsKt$collectAsWidgetLazyItems$4$1(this.b, this.f74613c, this.f74614d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WidgetLazyItemsKt$collectAsWidgetLazyItems$4$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f74612a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            y2 y2Var = this.b;
            androidx.compose.foundation.lazy.grid.y yVar = this.f74613c;
            c0 c0Var = this.f74614d;
            kotlinx.coroutines.flow.g gVarI = kotlinx.coroutines.flow.i.i(androidx.compose.runtime.t.y(new in.swiggy.android.referral.y(24, y2Var, yVar, c0Var)));
            k kVar = new k(c0Var);
            this.f74612a = 1;
            if (gVarI.collect(kVar, this) == coroutineSingletons) {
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
