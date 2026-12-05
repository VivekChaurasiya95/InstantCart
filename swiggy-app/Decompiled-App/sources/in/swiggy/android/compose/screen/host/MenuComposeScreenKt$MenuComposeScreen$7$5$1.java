package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuComposeScreen$7$5$1", f = "MenuComposeScreen.kt", l = {521}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeScreenKt$MenuComposeScreen$7$5$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34267a;
    public final /* synthetic */ in.swiggy.android.widget.list.paging.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.y2 f34268c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeScreenKt$MenuComposeScreen$7$5$1(in.swiggy.android.widget.list.paging.j jVar, androidx.compose.runtime.y2 y2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f34268c = y2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeScreenKt$MenuComposeScreen$7$5$1(this.b, this.f34268c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeScreenKt$MenuComposeScreen$7$5$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34267a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (((pc) this.f34268c.getValue()).f35383c) {
                androidx.compose.foundation.lazy.grid.y yVar = this.b.b;
                this.f34267a = 1;
                androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.grid.y.w;
                if (yVar.j(0, 0, this) == coroutineSingletons) {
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
