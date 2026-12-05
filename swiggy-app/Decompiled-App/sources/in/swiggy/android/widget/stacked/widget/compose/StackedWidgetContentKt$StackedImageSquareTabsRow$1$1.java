package in.swiggy.android.widget.stacked.widget.compose;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.stacked.widget.compose.StackedWidgetContentKt$StackedImageSquareTabsRow$1$1", f = "StackedWidgetContent.kt", l = {1316}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class StackedWidgetContentKt$StackedImageSquareTabsRow$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78329a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f78330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f78331d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedWidgetContentKt$StackedImageSquareTabsRow$1$1(List list, androidx.compose.foundation.lazy.d0 d0Var, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = list;
        this.f78330c = d0Var;
        this.f78331d = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new StackedWidgetContentKt$StackedImageSquareTabsRow$1$1(this.b, this.f78330c, this.f78331d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StackedWidgetContentKt$StackedImageSquareTabsRow$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f78329a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (!this.b.isEmpty()) {
                this.f78329a = 1;
                androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.d0.y;
                if (this.f78330c.f(this.f78331d, 0, this) == coroutineSingletons) {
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
        return Unit.f87273a;
    }
}
