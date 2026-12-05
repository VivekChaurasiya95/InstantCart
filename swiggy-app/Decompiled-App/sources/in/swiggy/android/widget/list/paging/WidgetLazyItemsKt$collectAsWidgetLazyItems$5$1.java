package in.swiggy.android.widget.list.paging;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.list.paging.WidgetLazyItemsKt$collectAsWidgetLazyItems$5$1", f = "WidgetLazyItems.kt", l = {90}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class WidgetLazyItemsKt$collectAsWidgetLazyItems$5$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74615a;
    public final /* synthetic */ c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.grid.y f74616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f74617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f74618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f74619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f74620g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetLazyItemsKt$collectAsWidgetLazyItems$5$1(c0 c0Var, androidx.compose.foundation.lazy.grid.y yVar, c0 c0Var2, Function0 function0, Map map, Function0 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = c0Var;
        this.f74616c = yVar;
        this.f74617d = c0Var2;
        this.f74618e = function0;
        this.f74619f = map;
        this.f74620g = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new WidgetLazyItemsKt$collectAsWidgetLazyItems$5$1(this.b, this.f74616c, this.f74617d, this.f74618e, this.f74619f, this.f74620g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WidgetLazyItemsKt$collectAsWidgetLazyItems$5$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f74615a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            c0 c0Var = this.b;
            kotlinx.coroutines.flow.j0 j0Var = c0Var.C;
            l lVar = new l(c0Var, this.f74616c, this.f74617d, this.f74618e, this.f74619f, this.f74620g);
            this.f74615a = 1;
            j0Var.getClass();
            if (kotlinx.coroutines.flow.j0.l(j0Var, lVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.work.impl.model.p.e();
        return null;
    }
}
