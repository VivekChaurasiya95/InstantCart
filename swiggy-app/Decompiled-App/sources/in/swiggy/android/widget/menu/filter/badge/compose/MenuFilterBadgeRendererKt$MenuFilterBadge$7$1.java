package in.swiggy.android.widget.menu.filter.badge.compose;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.filter.badge.compose.MenuFilterBadgeRendererKt$MenuFilterBadge$7$1", f = "MenuFilterBadgeRenderer.kt", l = {223}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuFilterBadgeRendererKt$MenuFilterBadge$7$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75180a;
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f75181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.menu.filter.badge.compose.kit.j f75182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f75183e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFilterBadgeRendererKt$MenuFilterBadge$7$1(androidx.compose.foundation.lazy.d0 d0Var, h1 h1Var, in.swiggy.android.widget.menu.filter.badge.compose.kit.j jVar, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = d0Var;
        this.f75181c = h1Var;
        this.f75182d = jVar;
        this.f75183e = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuFilterBadgeRendererKt$MenuFilterBadge$7$1(this.b, this.f75181c, this.f75182d, this.f75183e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFilterBadgeRendererKt$MenuFilterBadge$7$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f75180a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.g gVarI = kotlinx.coroutines.flow.i.i(androidx.compose.runtime.t.y(new androidx.compose.foundation.lazy.e(this.b, 21)));
            h hVar = new h(this.f75182d, this.f75183e, 0);
            this.f75180a = 1;
            Object objCollect = gVarI.collect(new h(hVar, this.f75181c, 1), this);
            if (objCollect != coroutineSingletons) {
                objCollect = Unit.f87273a;
            }
            if (objCollect == coroutineSingletons) {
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
