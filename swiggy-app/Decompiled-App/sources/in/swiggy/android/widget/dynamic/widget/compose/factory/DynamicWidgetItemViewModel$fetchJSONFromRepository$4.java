package in.swiggy.android.widget.dynamic.widget.compose.factory;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.k;
import kotlin.l;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.dynamic.widget.compose.factory.DynamicWidgetItemViewModel$fetchJSONFromRepository$4", f = "DynamicWidgetItemViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000f\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lokhttp3/ResponseBody;", "Lkotlin/jvm/internal/EnhancedNullability;", "", "error", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class DynamicWidgetItemViewModel$fetchJSONFromRepository$4 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Throwable f71163a;
    public final /* synthetic */ Ref$ObjectRef b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetItemViewModel$fetchJSONFromRepository$4(Ref$ObjectRef ref$ObjectRef, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.b = ref$ObjectRef;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DynamicWidgetItemViewModel$fetchJSONFromRepository$4 dynamicWidgetItemViewModel$fetchJSONFromRepository$4 = new DynamicWidgetItemViewModel$fetchJSONFromRepository$4(this.b, (kotlin.coroutines.d) obj3);
        dynamicWidgetItemViewModel$fetchJSONFromRepository$4.f71163a = (Throwable) obj2;
        return dynamicWidgetItemViewModel$fetchJSONFromRepository$4.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = this.f71163a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        k kVar = Result.b;
        this.b.f87429a = new Result(l.a(th));
        return Unit.f87273a;
    }
}
