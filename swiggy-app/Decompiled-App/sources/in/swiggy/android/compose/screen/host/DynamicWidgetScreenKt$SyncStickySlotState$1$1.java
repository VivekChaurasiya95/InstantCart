package in.swiggy.android.compose.screen.host;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.DynamicWidgetScreenKt$SyncStickySlotState$1$1", f = "DynamicWidgetScreen.kt", l = {329}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DynamicWidgetScreenKt$SyncStickySlotState$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33922a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f33923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.grid.y f33924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f33926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f33927g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetScreenKt$SyncStickySlotState$1$1(List list, androidx.compose.runtime.h1 h1Var, androidx.compose.foundation.lazy.grid.y yVar, int i2, Map map, Map map2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = list;
        this.f33923c = h1Var;
        this.f33924d = yVar;
        this.f33925e = i2;
        this.f33926f = map;
        this.f33927g = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DynamicWidgetScreenKt$SyncStickySlotState$1$1(this.b, this.f33923c, this.f33924d, this.f33925e, this.f33926f, this.f33927g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DynamicWidgetScreenKt$SyncStickySlotState$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33922a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            boolean zIsEmpty = this.b.isEmpty();
            androidx.compose.runtime.h1 h1Var = this.f33923c;
            if (zIsEmpty) {
                ((Function1) h1Var.getValue()).invoke(EmptyList.f87280a);
                return Unit.f87273a;
            }
            kotlinx.coroutines.flow.g gVarI = kotlinx.coroutines.flow.i.i(androidx.compose.runtime.t.y(new d4(this.b, this.f33924d, this.f33925e, this.f33926f, this.f33927g)));
            de deVar = new de(1, this.f33926f, h1Var);
            this.f33922a = 1;
            if (gVarI.collect(deVar, this) == coroutineSingletons) {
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
