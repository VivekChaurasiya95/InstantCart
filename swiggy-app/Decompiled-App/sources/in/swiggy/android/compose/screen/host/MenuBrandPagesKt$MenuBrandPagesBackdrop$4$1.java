package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuBrandPagesKt$MenuBrandPagesBackdrop$4$1", f = "MenuBrandPages.kt", l = {152}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuBrandPagesKt$MenuBrandPagesBackdrop$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34108a;
    public final /* synthetic */ androidx.compose.foundation.pager.f0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f34109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f34110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34111e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuBrandPagesKt$MenuBrandPagesBackdrop$4$1(androidx.compose.foundation.pager.f0 f0Var, Function1 function1, Function0 function0, androidx.compose.runtime.h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = f0Var;
        this.f34109c = function1;
        this.f34110d = function0;
        this.f34111e = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuBrandPagesKt$MenuBrandPagesBackdrop$4$1(this.b, this.f34109c, this.f34110d, this.f34111e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuBrandPagesKt$MenuBrandPagesBackdrop$4$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34108a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.f0 f0VarY = androidx.compose.runtime.t.y(new i2(this.b, 5));
            gb gbVar = new gb(this.f34109c, this.f34110d, this.f34111e);
            this.f34108a = 1;
            if (f0VarY.collect(gbVar, this) == coroutineSingletons) {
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
