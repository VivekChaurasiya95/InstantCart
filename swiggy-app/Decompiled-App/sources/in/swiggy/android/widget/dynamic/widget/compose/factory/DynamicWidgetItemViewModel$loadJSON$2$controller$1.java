package in.swiggy.android.widget.dynamic.widget.compose.factory;

import com.swiggy.android.dw.schema.model.v2.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.dynamic.widget.compose.factory.DynamicWidgetItemViewModel$loadJSON$2$controller$1", f = "DynamicWidgetItemViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcom/swiggy/android/dw/state/a;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcom/swiggy/android/dw/state/a;"}, k = 3, mv = {2, 2, 0})
final class DynamicWidgetItemViewModel$loadJSON$2$controller$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super com.swiggy.android.dw.state.a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f71180a;
    public final /* synthetic */ i b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetItemViewModel$loadJSON$2$controller$1(l lVar, i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f71180a = lVar;
        this.b = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DynamicWidgetItemViewModel$loadJSON$2$controller$1(this.f71180a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DynamicWidgetItemViewModel$loadJSON$2$controller$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        i iVar = this.b;
        return new com.swiggy.android.dw.state.a(this.f71180a, iVar.f71220a.getProtoBindingJson(), iVar.n);
    }
}
